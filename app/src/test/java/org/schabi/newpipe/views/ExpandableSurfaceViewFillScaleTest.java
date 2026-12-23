package org.schabi.newpipe.views;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ExpandableSurfaceViewFillScaleTest {
    private static final float DELTA = 0.001f;

    @Test
    public void wideVideoOnFoldableInnerScreenCropsTheSides() {
        // Galaxy Z Fold inner screen in landscape (2448x1848), a 16:9 video fitted to its width.
        assertEquals(1848f / 1377f,
                ExpandableSurfaceView.computeFillScale(2448, 1848, 2448, 1377), DELTA);
    }

    @Test
    public void cinemascopeVideoOnPhoneCropsTheSides() {
        // 2.39:1 video on a 16:9 screen: letterboxed top and bottom.
        assertEquals(1080f / 803f,
                ExpandableSurfaceView.computeFillScale(1920, 1080, 1920, 803), DELTA);
    }

    @Test
    public void narrowVideoOnWideScreenCropsTopAndBottom() {
        // 4:3 video on a 20:9 screen: pillarboxed left and right.
        assertEquals(2400f / 1440f,
                ExpandableSurfaceView.computeFillScale(2400, 1080, 1440, 1080), DELTA);
    }

    @Test
    public void matchingAspectRatioNeedsNoZoom() {
        assertEquals(1.0f, ExpandableSurfaceView.computeFillScale(1920, 1080, 1920, 1080), DELTA);
    }

    @Test
    public void unknownSizesNeverZoom() {
        assertEquals(1.0f, ExpandableSurfaceView.computeFillScale(0, 0, 1920, 1080), DELTA);
        assertEquals(1.0f, ExpandableSurfaceView.computeFillScale(1920, 1080, 0, 0), DELTA);
        assertEquals(1.0f,
                ExpandableSurfaceView.computeFillScale(1920, 1080, Float.NaN, 1080), DELTA);
    }

    @Test
    public void contentLargerThanTheBoxIsNeverShrunk() {
        assertEquals(1.0f, ExpandableSurfaceView.computeFillScale(1000, 1000, 2000, 2000), DELTA);
    }
}
