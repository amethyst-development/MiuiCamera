package com.xiaomi.mediaprocess;

import A3.C0675d2;
import A3.H2;
import android.util.Log;
import androidx.appcompat.widget.a;
import java.nio.ByteBuffer;
import javax.microedition.khronos.egl.EGLContext;

/* JADX INFO: loaded from: classes6.dex */
public class MediaEffectCamera {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f18741a;

    public MediaEffectCamera() {
        Log.d("MediaEffectCamera", "construct MediaEffectCamera");
        this.f18741a = 0L;
    }

    private static native void CancelRecordingJni(long j10);

    private static native long ConstructMediaEffectCameraJni(EGLContext eGLContext, int i10, int i11, int i12, int i13, EffectCameraNotifier effectCameraNotifier);

    private static native void DestructMediaEffectCameraJni(long j10);

    private static native int GetRecordingStatusJni(long j10);

    private static native void NeedProcessTextureJni(long j10, long j11);

    private static native void PauseRecordingJni(long j10);

    private static native void PushExtraYAndUVFrameJni(long j10, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i10, int i11, long j11);

    private static native void ResumeRecordingJni(long j10);

    private static native void SetOrientationJni(long j10, int i10);

    private static native void StartRecordingJni(long j10, int i10, String str, String str2, long j11);

    private static native void StopRecordingJni(long j10);

    private static native String VersionJni();

    public static String g() {
        return VersionJni();
    }

    public final void a(C0675d2 c0675d2) {
        this.f18741a = ConstructMediaEffectCameraJni(null, 1920, 1080, 14680064, 30, c0675d2);
        a.j(this.f18741a, "MediaEffectCamera", new StringBuilder("construct MediaFilterCamera: "));
    }

    public final void b() {
        a.j(this.f18741a, "MediaEffectCamera", new StringBuilder("destruct MediaEffectCamera: "));
        DestructMediaEffectCameraJni(this.f18741a);
        this.f18741a = 0L;
    }

    public final void c(long j10) {
        a.j(this.f18741a, "MediaEffectCamera", new StringBuilder("NeedProcessTexture: "));
        NeedProcessTextureJni(this.f18741a, j10);
    }

    public final void d(int i10) {
        H2.m(i10, "SetOrientation MediaFilterCamera: ", "MediaEffectCamera");
        SetOrientationJni(this.f18741a, i10);
    }

    public final void e(int i10, long j10, String str, String str2) {
        Log.d("MediaEffectCamera", "Start MediaFilterCamera: " + this.f18741a + " filePath: " + str);
        StartRecordingJni(this.f18741a, i10, str, str2, j10);
    }

    public final void f() {
        a.j(this.f18741a, "MediaEffectCamera", new StringBuilder("Stop MediaFilterCamera: "));
        StopRecordingJni(this.f18741a);
    }
}
