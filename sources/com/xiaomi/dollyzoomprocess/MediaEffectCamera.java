package com.xiaomi.dollyzoomprocess;

import android.media.Image;
import com.android.camera.log.Log;
import java.io.FileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class MediaEffectCamera {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f18676a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18677c = 0;
    public int d = 0;
    public int e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18678f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18679g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18680h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18681i = 3840;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f18682j = 2160;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public double f18683k = 0.15d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public double f18684l = 0.75d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public double f18685m = 0.15d;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double f18686n = 0.8d;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f18687o = false;

    static {
        System.loadLibrary("DollyZoom");
    }

    public MediaEffectCamera() {
        Log.d("DollyZoomCamera", "construct MediaEffectCamera", new Object[0]);
        this.b = 0L;
        this.f18676a = 0L;
    }

    private static native long ConstructRenderAndPipelineJni(int i10, int i11, double d, double d10, double d11, double d12, int i12, int i13, int i14);

    private static native long ConstructRenderJni();

    private static native void DestructDollyZoomBlockJni(long j10);

    private static native void DestructRenderJni(long j10);

    private static native long DoSomethingAtStopJni(long j10);

    private static native boolean GetLastSetOPIsOK(long j10);

    private static native int GetNowBoxStateJni(long j10);

    private static native int GetNowEncoderStateJni(long j10);

    private static native double GetNowScaleJni(long j10);

    private static native int GetNowStateJni(long j10);

    private static native void InitRenderJni(long j10, int i10, int i11, int i12, int i13, boolean z4);

    private static native long PausePipelineJni(long j10);

    private static native long PushExtraYAndUVFrameJni(long j10, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i10, int i11, long j11, int i12);

    private static native long RecoverPipelineJni(long j10);

    private static native void RenderFrameJni(long j10);

    private static native long ResetDollyZoomStateJni(long j10);

    private static native long SetDollyZoomMovingStateJni(long j10, int i10, double d);

    private static native long SetDollyZoomOrientationJni(long j10, int i10, double d, double d10, double d11, double d12);

    private static native long SetDollyZoomOutputConfigJni(long j10, String str, int i10, int i11);

    private static native long SetDollyZoomOutputFDJni(long j10, FileDescriptor fileDescriptor);

    public final void a(int i10, int i11, int i12, int i13) {
        this.f18681i = i10;
        this.f18682j = i11;
        this.f18678f = i12;
        this.f18679g = i13;
        if (this.f18687o) {
            return;
        }
        k();
        this.b = ConstructRenderAndPipelineJni(this.f18681i, this.f18682j, this.f18683k, this.f18684l, this.f18685m, this.f18686n, 3, this.f18678f, this.f18679g);
        Log.d("DollyZoomCamera", "construct mDollyZoomBlock: " + this.b, new Object[0]);
        this.f18687o = true;
    }

    public final void b() {
        Log.d("DollyZoomCamera", "construct ConstructRender", new Object[0]);
        this.f18676a = ConstructRenderJni();
    }

    public final void c() {
        Log.d("DollyZoomCamera", "destruct mDollyZoomBlock: " + this.b, new Object[0]);
        if (this.f18687o) {
            DestructDollyZoomBlockJni(this.b);
            this.b = 0L;
            this.f18687o = false;
        }
    }

    public final void d() {
        Log.d("DollyZoomCamera", "construct DestructRender", new Object[0]);
        DestructRenderJni(this.f18676a);
        this.f18676a = 0L;
    }

    public final int e() {
        return GetNowBoxStateJni(this.b);
    }

    public final int f() {
        return GetNowEncoderStateJni(this.b);
    }

    public final double g() {
        return GetNowScaleJni(this.b);
    }

    public final int h() {
        return GetNowStateJni(this.b);
    }

    public final void i(int i10, int i11, int i12, int i13, boolean z4) {
        Log.d("DollyZoomCamera", "construct InitRender", new Object[0]);
        InitRenderJni(this.f18676a, i10, i11, i12, i13, z4);
    }

    public final void j(Image image) {
        Image.Plane[] planes = image.getPlanes();
        int rowStride = planes[0].getRowStride();
        if (this.f18687o) {
            this.b = PushExtraYAndUVFrameJni(this.b, planes[0].getBuffer(), planes[2].getBuffer(), rowStride, image.getHeight(), image.getTimestamp() / 1000000, this.d);
        }
    }

    public final void k() {
        int i10 = this.f18680h;
        if (i10 == 0 || i10 == 180) {
            this.f18683k = 0.4d;
            this.f18684l = 0.6d;
            this.f18685m = 0.17d;
            this.f18686n = 0.87d;
            return;
        }
        if (i10 == 90 || i10 == 270) {
            this.f18683k = 0.23d;
            this.f18684l = 0.78d;
            this.f18685m = 0.2d;
            this.f18686n = 0.9d;
        }
    }

    public final void l() {
        RenderFrameJni(this.f18676a);
    }

    public final void m(int i10) {
        this.e = i10;
        long jSetDollyZoomOutputConfigJni = SetDollyZoomOutputConfigJni(this.b, "/sdcard/default_dz_video.mp4", i10, this.f18677c);
        this.b = jSetDollyZoomOutputConfigJni;
        GetLastSetOPIsOK(jSetDollyZoomOutputConfigJni);
    }

    public final void n(int i10) {
        this.f18677c = i10;
        long jSetDollyZoomOutputConfigJni = SetDollyZoomOutputConfigJni(this.b, "/sdcard/default_dz_video.mp4", this.e, i10);
        this.b = jSetDollyZoomOutputConfigJni;
        GetLastSetOPIsOK(jSetDollyZoomOutputConfigJni);
    }

    public final void o(int i10) {
        this.f18680h = i10;
        k();
        long jSetDollyZoomOrientationJni = SetDollyZoomOrientationJni(this.b, this.f18680h, this.f18683k, this.f18684l, this.f18685m, this.f18686n);
        this.b = jSetDollyZoomOrientationJni;
        GetLastSetOPIsOK(jSetDollyZoomOrientationJni);
    }

    public final void p(FileDescriptor fileDescriptor) {
        Log.d("DollyZoomCamera", "SetSavePathFd valid check: " + fileDescriptor.valid(), new Object[0]);
        long jSetDollyZoomOutputFDJni = SetDollyZoomOutputFDJni(this.b, fileDescriptor);
        this.b = jSetDollyZoomOutputFDJni;
        GetLastSetOPIsOK(jSetDollyZoomOutputFDJni);
    }

    public final void q() {
        this.b = ResetDollyZoomStateJni(this.b);
        this.d = 1;
    }

    public final void r() {
        this.b = DoSomethingAtStopJni(this.b);
        this.d = 0;
    }
}
