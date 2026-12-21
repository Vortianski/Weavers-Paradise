package xox.labvorty.weaversparadise.items.defined;

public interface Upperwear {
    Type getType();
    String getMaterial();

    enum Type {
        SHIRT,
        T_SHIRT,
        PULLOVER,
        PONCHO,
        CROP_TOP_LONG_SLEEVED,
        CROP_TOP_SHORT_SLEEVED,
        HOODIE,
        TOP,
        COLD_SHOULDER_TOP;
    }
}
