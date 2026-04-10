package com.xiaomi.inceptionmediaprocess;

import A3.H2;
import android.media.Image;
import android.util.Log;
import androidx.appcompat.widget.a;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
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

    private static native void EnableFilmPictureJni(long j10, boolean z4);

    private static native int GetRecordingStatusJni(long j10);

    private static native void NeedProcessTextureJni(long j10, long j11, int i10, int i11);

    private static native void PauseRecordingJni(long j10);

    private static native void PushExtraYAndUVFrameJni(long j10, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i10, int i11, long j11);

    private static native void ResumeRecordingJni(long j10);

    private static native boolean SetEncoderTypeJni(String str);

    private static native void SetOrientationJni(long j10, int i10, boolean z4);

    private static native void StartRecordingJni(long j10, int i10, String str, String str2, String str3, String str4, long j11, float f10, long j12);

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

    public void EnableFilmPicture(boolean z4) {
        Log.d(TAG, "enablefilmpicture MediaFilterCamera: " + z4);
        EnableFilmPictureJni(this.mMediaFilterCamera, z4);
    }

    public RecordingStatus GetRecordingStatus() {
        Log.d(TAG, "GetRecordingStatus ");
        return RecordingStatus.int2enum(GetRecordingStatusJni(this.mMediaFilterCamera));
    }

    public void NeedProcessTexture(long j10, int i10, int i11) {
        a.j(this.mMediaFilterCamera, TAG, new StringBuilder("NeedProcessTexture: "));
        NeedProcessTextureJni(this.mMediaFilterCamera, j10, i10, i11);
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

    public boolean SetEncoderType(String str) {
        Log.d(TAG, "SetEncoderType: " + str);
        return SetEncoderTypeJni(str);
    }

    public void SetOrientation(int i10, boolean z4) {
        H2.m(i10, "SetOrientation MediaFilterCamera: ", TAG);
        SetOrientationJni(this.mMediaFilterCamera, i10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void StartRecording(int i10, String str, String str2, String str3, String str4, long j10, float f10) {
        Log.d(TAG, "Start MediaFilterCamera: " + this.mMediaFilterCamera + " filePath: " + str);
        StartRecordingJni(this.mMediaFilterCamera, i10, str, str2, str3, str4, j10, f10, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
    }

    public void StopRecording() {
        a.j(this.mMediaFilterCamera, TAG, new StringBuilder("Stop MediaFilterCamera: "));
        StopRecordingJni(this.mMediaFilterCamera);
    }

    public void StartRecording(String str, String str2, String str3, String str4, long j10, float f10, long j11) {
        Log.d(TAG, "Start MediaFilterCamera: " + this.mMediaFilterCamera + " filePath: " + str + "record_video_max_duration:" + j11);
        StartRecordingJni(this.mMediaFilterCamera, 0, str, str2, str3, str4, j10, f10, j11);
    }

    public void StartRecording(String str, String str2, String str3, String str4) {
        Log.d(TAG, "Start MediaFilterCamera: " + this.mMediaFilterCamera + " filePath: " + str);
        StartRecordingJni(this.mMediaFilterCamera, 0, str, str2, str3, str4, 0L, 1.0f, WorkRequest.MIN_BACKOFF_MILLIS);
    }
}
