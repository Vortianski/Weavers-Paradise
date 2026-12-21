package xox.labvorty.weaversparadise.items.dye;


import net.minecraft.world.item.Item;

public class StencilItem extends Item {
    private final String stencil;

    public StencilItem(String stencil) {
        super(new Properties().stacksTo(1));
        this.stencil = stencil;
    }

    public String getStencil() {
        return stencil;
    }
}
