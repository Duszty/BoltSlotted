package com.boltslotted.gui;

public class Animation {

    // Cubic ease out (smooth deceleration)
    public static float easeOutCubic(float t) {
        return 1 - (float)Math.pow(1 - t, 3);
    }

    // Cubic ease in (smooth acceleration)
    public static float easeInCubic(float t) {
        return (float)Math.pow(t, 3);
    }

    // Cubic ease in-out (smooth start and end)
    public static float easeInOutCubic(float t) {
        return t < 0.5 ? 4 * t * t * t : 1 - (float)Math.pow(-2 * t + 2, 3) / 2;
    }

    // Optional: linear easing for quick transitions
    public static float linear(float t) {
        return t;
    }
}
