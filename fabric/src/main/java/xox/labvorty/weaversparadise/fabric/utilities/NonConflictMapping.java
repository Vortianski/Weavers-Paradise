package xox.labvorty.weaversparadise.fabric.utilities;

import net.minecraft.client.KeyMapping;

public class NonConflictMapping extends KeyMapping {
    public NonConflictMapping(String string, int i, String string2) {
        super(string, i, string2);
    }

    @Override
    public boolean same(KeyMapping keyMapping) {
        return false;
    }
}
