package id.teduh.ibadah;

/** Small, deterministic compass helpers. Angles are clockwise from true north. */
public final class CompassMath {
    private CompassMath() {}

    static float normalize(float degrees) {
        float result = degrees % 360f;
        return result < 0f ? result + 360f : result;
    }

    static float relativeBearing(float qiblaBearing, float deviceHeading) {
        return normalize(qiblaBearing - deviceHeading);
    }
}
