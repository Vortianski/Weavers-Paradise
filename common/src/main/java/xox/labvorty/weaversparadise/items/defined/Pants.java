package xox.labvorty.weaversparadise.items.defined;

public interface Pants {
    Type getType();
    String getMaterial();

    enum Type {
        PANTS,
        SHORTS,
        OVERALLS
    }
}
