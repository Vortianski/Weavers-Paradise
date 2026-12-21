package xox.labvorty.weaversparadise.neoforge.utilities;

import net.minecraft.client.KeyMapping;
import org.jetbrains.annotations.NotNull;

public class NonConflictMapping extends KeyMapping {
    public NonConflictMapping(String string, int i, String string2) {
        super(string, i, string2);
    }

    @Override
    public boolean same(@NotNull KeyMapping keyMapping) {
        return false;
    }
}
