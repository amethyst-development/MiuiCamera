package com.faceunity.toolbox.program.core;

/* JADX INFO: loaded from: classes2.dex */
public class FUOffscreenSurface extends FUEglSurfaceBase {
    public FUOffscreenSurface(FUEglCore fUEglCore, int i10, int i11) {
        super(fUEglCore);
        createOffscreenSurface(i10, i11);
    }

    public void release() {
        releaseEglSurface();
    }
}
