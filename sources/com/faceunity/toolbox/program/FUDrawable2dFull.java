package com.faceunity.toolbox.program;

import com.faceunity.toolbox.program.core.FUDrawable2d;

/* JADX INFO: loaded from: classes2.dex */
public class FUDrawable2dFull extends FUDrawable2d {
    private static final float[] FULL_RECTANGLE_COORDS = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    private static final float[] FULL_RECTANGLE_TEX_COORDS = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    public FUDrawable2dFull() {
        super(FULL_RECTANGLE_COORDS, FULL_RECTANGLE_TEX_COORDS);
    }
}
