package com.faceunity.toolbox.program.core;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: loaded from: classes2.dex */
public class FUWindowSurface extends FUEglSurfaceBase {
    private boolean mReleaseSurface;
    private Surface mSurface;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public FUWindowSurface(FUEglCore fUEglCore, Surface surface, boolean z4) {
        super(fUEglCore);
        createWindowSurface(surface);
        this.mSurface = surface;
        this.mReleaseSurface = z4;
    }

    public void recreate(FUEglCore fUEglCore) {
        Surface surface = this.mSurface;
        if (surface == null) {
            throw new RuntimeException("not yet implemented for SurfaceTexture");
        }
        this.mEglCore = fUEglCore;
        createWindowSurface(surface);
    }

    public void release() {
        releaseEglSurface();
        Surface surface = this.mSurface;
        if (surface != null) {
            if (this.mReleaseSurface) {
                surface.release();
            }
            this.mSurface = null;
        }
    }

    public FUWindowSurface(FUEglCore fUEglCore, SurfaceTexture surfaceTexture) {
        super(fUEglCore);
        createWindowSurface(surfaceTexture);
    }
}
