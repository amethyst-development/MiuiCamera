package com.xiaomi.Video2GifEditer;

import A3.H2;
import android.media.Image;
import android.util.Log;
import androidx.appcompat.widget.a;
import java.nio.ByteBuffer;
import javax.microedition.khronos.egl.EGLContext;

/* JADX INFO: loaded from: classes4.dex */
public class MediaEffectCamera {
    private static String TAG = "MediaEffectCamera";
    private long mMediaFilterCamera;
    EffectCameraNotifier mMediaFilterCameraNotify;

    public MediaEffectCamera() {
        Log.d(TAG, "construct MediaEffectCamera");
        this.mMediaFilterCamera = 0L;
        this.mMediaFilterCameraNotify = null;
    }

    private static native void CancelRecordingJni(long j10);

    private static native long ConstructMediaEffectCameraJni(EGLContext eGLContext, int i10, int i11, int i12, int i13, EffectCameraNotifier effectCameraNotifier);

    private static native void DestructMediaEffectCameraJni(long j10);

    private static native int GetRecordingStatusJni(long j10);

    private static native void PauseRecordingJni(long j10);

    private static native void PushExtraYAndUVFrameJni(long j10, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i10, int i11, long j11);

    private static native void ResumeRecordingJni(long j10);

    private static native void SetOrientationJni(long j10, int i10);

    private static native void StartRecordingJni(long j10, int i10, String str, String str2, String str3, String str4, long j11);

    private static native void StopRecordingJni(long j10);

    public static String Version() {
        return VersionJni();
    }

    private static native String VersionJni();

    public void CancelRecording() {
        a.j(this.mMediaFilterCamera, TAG, new StringBuilder("Cancel MediaFilterCamera: "));
        CancelRecordingJni(this.mMediaFilterCamera);
    }

    public void ConstructMediaEffectCamera(int i10, int i11, int i12, int i13, EffectCameraNotifier effectCameraNotifier) {
        this.mMediaFilterCameraNotify = effectCameraNotifier;
        this.mMediaFilterCamera = ConstructMediaEffectCameraJni(null, i10, i11, i12, i13, effectCameraNotifier);
        a.j(this.mMediaFilterCamera, TAG, new StringBuilder("construct MediaFilterCamera: "));
    }

    public void DestructMediaEffectCamera() {
        a.j(this.mMediaFilterCamera, TAG, new StringBuilder("destruct MediaEffectCamera: "));
        DestructMediaEffectCameraJni(this.mMediaFilterCamera);
        this.mMediaFilterCamera = 0L;
        this.mMediaFilterCameraNotify = null;
    }

    public RecordingStatus GetRecordingStatus() {
        Log.d(TAG, "GetRecordingStatus ");
        return RecordingStatus.int2enum(GetRecordingStatusJni(this.mMediaFilterCamera));
    }

    public void PauseRecording() {
        a.j(this.mMediaFilterCamera, TAG, new StringBuilder("Pause MediaFilterCamera: "));
        PauseRecordingJni(this.mMediaFilterCamera);
    }

    public void PushExtraYAndUVFrame(Image image) {
        Log.d(TAG, "PushExtraYUVFrame MediaFilterCamera: " + this.mMediaFilterCamera);
        Image.Plane[] planes = image.getPlanes();
        PushExtraYAndUVFrameJni(this.mMediaFilterCamera, planes[0].getBuffer(), planes[2].getBuffer(), planes[0].getRowStride(), image.getHeight(), image.getTimestamp() / 1000000);
    }

    public void ResumeRecording() {
        a.j(this.mMediaFilterCamera, TAG, new StringBuilder("Resume MediaFilterCamera: "));
        ResumeRecordingJni(this.mMediaFilterCamera);
    }

    public void SetOrientation(int i10) {
        H2.m(i10, "SetOrientation MediaFilterCamera: ", TAG);
        SetOrientationJni(this.mMediaFilterCamera, i10);
    }

    public void StartRecording(int i10, String str, String str2, String str3, String str4, long j10) {
        Log.d(TAG, "Start MediaFilterCamera: " + this.mMediaFilterCamera + " filePath: " + str);
        StartRecordingJni(this.mMediaFilterCamera, i10, str, str2, str3, str4, j10);
    }

    public void StopRecording() {
        a.j(this.mMediaFilterCamera, TAG, new StringBuilder("Stop MediaFilterCamera: "));
        StopRecordingJni(this.mMediaFilterCamera);
    }
}
