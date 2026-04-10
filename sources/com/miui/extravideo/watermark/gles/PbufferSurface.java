package com.miui.extravideo.watermark.gles;

/* JADX INFO: loaded from: classes4.dex */
public class PbufferSurface extends EglSurfaceBase {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PbufferSurface(EglCore eglCore) {
        super(eglCore);
    }

    public void release() {
        releaseEglSurface();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public PbufferSurface(EglCore eglCore, int i10, int i11) {
        super(eglCore);
        createPbufferSurface(i10, i11);
    }
}
