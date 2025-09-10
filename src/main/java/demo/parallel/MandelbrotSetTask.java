/*
 * Copyright (c) 2013, 2014, Oracle and/or its affiliates. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *   - Redistributions of source code must retain the above copyright
 *     notice, this list of conditions and the following disclaimer.
 *
 *   - Redistributions in binary form must reproduce the above copyright
 *     notice, this list of conditions and the following disclaimer in the
 *     documentation and/or other materials provided with the distribution.
 *
 *   - Neither the name of Oracle nor the names of its
 *     contributors may be used to endorse or promote products derived
 *     from this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS
 * IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR
 * PURPOSE ARE DISCLAIMED.  IN NO EVENT SHALL THE COPYRIGHT OWNER OR
 * CONTRIBUTORS BE LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL,
 * EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO,
 * PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR
 * PROFITS; OR BUSINESS INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF
 * LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING
 * NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS
 * SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */
package demo.parallel;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;
import javafx.concurrent.Task;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

/**
 * Task to render Mandelbrot set using given parameters. See {@link 
 * #MandelbrotRendererTask(boolean, javafx.scene.image.PixelWriter, int, int, 
 * double, double, double, double, double, double, double, double, boolean) 
 * constructor} for parameters list. The task returns time in milliseconds as 
 * its calculated value.
 * 
 * <p><i>
 * This source code is provided to illustrate the usage of a given feature
 * or technique and has been deliberately simplified. Additional steps
 * required for a production-quality application, such as security checks,
 * input validation and proper error handling, might not be present in
 * this sample code.</i>
 * 
 * @author Alexander Kouznetsov, Tristan Yan
 */
class MandelbrotSetTask extends Task<Long> {
    
    private static final int CAL_MAX_COUNT = 256;
    private static final double LENGTH_BOUNDARY = 6d;
    private static final int ANTIALIASING_BASE = 3;
    private final boolean parallel;
    private final boolean antialiased;
    private final int width, height;
    private final double minX, minY, maxX, maxY;
    private final double minR, minI, maxR, maxI;
    private final PixelWriter pixelWriter;
    private volatile boolean hasUpdates;
    private volatile long startTime = -1;
    private volatile long taskTime = -1;
    private final AtomicInteger progress = new AtomicInteger(0);

    public MandelbrotSetTask(boolean parallel, PixelWriter pixelWriter, int width, int height, double minR, double minI, double maxR, double maxI, double minX, double minY, double maxX, double maxY, boolean fast) {
        this.parallel = parallel;
        this.pixelWriter = pixelWriter;
        this.width = width;
        this.height = height;
        this.maxX = maxX;
        this.minX = minX;
        this.maxY = maxY;
        this.minY = minY;
        this.minR = minR;
        this.maxR = maxR;
        this.minI = minI;
        this.maxI = maxI;
        this.antialiased = !fast;
        updateProgress(0, 0);
    }

    public boolean hasUpdates() { return hasUpdates; }
    public boolean isParallel() { return parallel; }
    public void clearHasUpdates() { hasUpdates = false; }

    @Override
    protected void failed() {
        super.failed();
        getException().printStackTrace(System.err);
    }

    public long getTime() {
        if (taskTime != -1) return taskTime;
        if (startTime == -1) return 0;
        return System.currentTimeMillis() - startTime;
    }

    @Override
    protected Long call() throws Exception {
        synchronized(pixelWriter) {
            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    pixelWriter.setColor(x, y, Color.TRANSPARENT);
                }
            }
        }
        startTime = System.currentTimeMillis();
        IntStream yStream = IntStream.range(0, height);
        yStream = parallel ? yStream.parallel() : yStream.sequential();
        updateProgress(0, height);
        yStream.forEach((int y) -> {
            for (int x = 0; x < width; x++) {
                if (!(x >= maxX || x < minX || y >= maxY || y < minY)) {
                    continue;
                }
                Color c = antialiased ? calcAntialiasedPixel(x, y) : calcPixel(x, y);
                if (isCancelled()) return;
                synchronized(pixelWriter) { pixelWriter.setColor(x, y, c); }
                hasUpdates = true;
            }
            updateProgress(progress.incrementAndGet(), height);
        });
        taskTime = getTime();
        return taskTime;
    }

    private int calc(Complex comp) {
        int count = 0;
        Complex z = new Complex(0, 0);
        do {
            // New fractal equation using extended ops: z_{n+1} = z^3 - z/2 + c
            Complex z3 = new Complex(z).cube();      // z^3
            Complex halfZ = new Complex(z).divide(2);  // z/2
            z = new Complex(z3).minus(halfZ).plus(comp);
            count++;
        } while (count < CAL_MAX_COUNT && z.lengthSQ() < LENGTH_BOUNDARY);
        return count;
    }

    private Color calcPixel(double x, double y) {
        double re = (minR * (width - x) + x * maxR) / width;
        double im = (minI * (height - y) + y * maxI) / height;
        Complex calPixel = new Complex(re, im);
        return getColor(calc(calPixel));
    }

    private Color calcAntialiasedPixel(int x, int y) {
        double step = 1d / ANTIALIASING_BASE;
        double N = ANTIALIASING_BASE * ANTIALIASING_BASE;
        double r = 0, g = 0, b = 0;
        for (int i = 0; i < ANTIALIASING_BASE; i++) {
            for (int j = 0; j < ANTIALIASING_BASE; j++) {
                Color c = calcPixel(x + step * (i + 0.5) - 0.5, y + step * (j + 0.5) - 0.5);
                r += c.getRed() / N;
                g += c.getGreen() / N;
                b += c.getBlue() / N;
            }
        }
        return new Color(clamp(r), clamp(g), clamp(b), 1);
    }

    private double clamp(double val) { return val > 1 ? 1 : val < 0 ? 0 : val; }

    private Color getColor(int count) {
        if (count >= colors.length) return Color.BLACK;
        return colors[count];
    }
    
    static final Color[] colors = new Color[256];

    static {
        // New cool palette: deep navy -> blue -> cyan -> magenta -> white
        Color[] cc = {
            Color.rgb(5, 10, 30),     // deep navy
            Color.rgb(20, 40, 120),   // dark blue
            Color.rgb(0, 120, 215),   // accent blue
            Color.CYAN,               // cyan
            Color.MAGENTA,            // magenta
            Color.WHITE               // white
        };
        double[] cp = { 0.0, 0.20, 0.40, 0.65, 0.85, 1.0 };

        int j = 0;
        for (int i = 0; i < colors.length; i++) {
            double p = (double) i / (colors.length - 1);
            while (j + 1 < cp.length && p > cp[j + 1]) {
                j++;
            }
            double span = cp[Math.min(j + 1, cp.length - 1)] - cp[j];
            double val = span == 0 ? 0 : (p - cp[j]) / span;
            Color from = cc[Math.min(j, cc.length - 1)];
            Color to = cc[Math.min(j + 1, cc.length - 1)];
            colors[i] = from.interpolate(to, val);
        }
    }
}
