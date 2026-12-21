package xox.labvorty.weaversparadise.renderers.utilities;

import org.joml.Vector3f;

public record RenderingData(
        Vector3f scale,
        Vector3f preRotation,
        Vector3f translation,
        Vector3f rotation,
        boolean worn
) {
    public RenderingData(Vector3f scale, Vector3f preRotation, Vector3f translation, Vector3f rotation) {
        this(scale, preRotation, translation, rotation, false);
    }

    public RenderingData asWorn() {
        return new RenderingData(scale, preRotation, translation, rotation, true);
    }
}