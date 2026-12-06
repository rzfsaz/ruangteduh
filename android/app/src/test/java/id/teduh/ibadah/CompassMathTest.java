package id.teduh.ibadah;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CompassMathTest {
    @Test public void headingIsAlwaysNormalized() {
        assertEquals(350f, CompassMath.normalize(-10f), 0.001f);
        assertEquals(10f, CompassMath.normalize(370f), 0.001f);
    }

    @Test public void qiblaNeedleUsesRelativeTrueHeading() {
        assertEquals(10f, CompassMath.relativeBearing(300f, 290f), 0.001f);
        assertEquals(350f, CompassMath.relativeBearing(280f, 290f), 0.001f);
    }
}
