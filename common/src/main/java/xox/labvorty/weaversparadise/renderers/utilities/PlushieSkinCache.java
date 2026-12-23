package xox.labvorty.weaversparadise.renderers.utilities;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.mojang.authlib.properties.Property;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.world.item.component.ResolvableProfile;

import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class PlushieSkinCache {
    private static final UUID DEFAULT_ID = new UUID(0, 0);
    private static final long REFRESH_INTERVAL = TimeUnit.MINUTES.toNanos(5);
    private static final long RETRY_INTERVAL = TimeUnit.MINUTES.toNanos(1);

    private static final Cache<ProfileKey, Entry> SKINS = CacheBuilder.newBuilder()
            .maximumSize(1024)
            .build();

    private static final Cache<String, PlayerSkin> LAST_SKINS = CacheBuilder.newBuilder()
            .maximumSize(1024)
            .build();

    private static SkinManager skinManager;

    public static PlayerSkin get(ResolvableProfile profile) {
        if (profile == null || profile.id().filter(DEFAULT_ID::equals).isPresent()) {
            return DefaultPlayerSkin.get(DEFAULT_ID);
        }

        SkinManager manager = Minecraft.getInstance().getSkinManager();
        if (skinManager != manager) {
            skinManager = manager;
            SKINS.invalidateAll();
            LAST_SKINS.invalidateAll();
        }

        String identity = profile.id().map(UUID::toString)
                .orElseGet(() -> "name:" + profile.name().orElse("").toLowerCase(Locale.ROOT));
        ProfileKey key = new ProfileKey(identity, List.copyOf(profile.properties().get("textures")));

        Entry entry = SKINS.getIfPresent(key);
        if (entry == null) {
            entry = new Entry();
            SKINS.put(key, entry);
        }

        long now = System.nanoTime();

        if (entry.pending == null && (entry.nextAttempt == 0 || now - entry.nextAttempt >= 0)) {
            try {
                entry.pending = manager.getOrLoad(profile.gameProfile()).copy().orTimeout(30, TimeUnit.SECONDS);
            } catch (RuntimeException exception) {
                entry.nextAttempt = now + RETRY_INTERVAL;
            }
        }

        if (entry.pending != null && entry.pending.isDone()) {
            PlayerSkin loaded = null;
            if (!entry.pending.isCompletedExceptionally() && !entry.pending.isCancelled()) {
                loaded = entry.pending.getNow(null);
            }
            entry.pending = null;

            if (loaded != null && loaded.textureUrl() != null) {
                entry.skin = loaded;
                LAST_SKINS.put(identity, loaded);
                entry.nextAttempt = now + REFRESH_INTERVAL;
            } else {
                entry.nextAttempt = now + RETRY_INTERVAL;
            }
        }

        if (entry.skin != null) return entry.skin;

        PlayerSkin lastSkin = LAST_SKINS.getIfPresent(identity);
        return lastSkin != null ? lastSkin : DefaultPlayerSkin.get(profile.gameProfile());
    }

    private record ProfileKey(String identity, List<Property> textures) {}

    private static class Entry {
        private PlayerSkin skin;
        private CompletableFuture<PlayerSkin> pending;
        private long nextAttempt;
    }
}
