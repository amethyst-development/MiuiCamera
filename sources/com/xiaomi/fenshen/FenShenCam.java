package com.xiaomi.fenshen;

import A.C0589l2;
import A3.H2;
import android.media.Image;
import android.text.TextUtils;
import android.util.Log;
import androidx.concurrent.futures.a;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.FileDescriptor;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class FenShenCam {
    public static boolean IS_MTK_PLATFORM = false;
    public static final int MAX_PHOTO_SUBJECT_COUNT = 4;
    public static final int MAX_VIDEO_SUBJECT_COUNT = 2;
    public static int MTK_APU_VERSION = 0;
    private static Listener listener;
    public static boolean sIsEdit;
    private static volatile boolean sReleased;
    private static final String TAG = "CloneSDK";
    public static boolean DEBUG = Log.isLoggable(TAG, 3);
    public static int mTimeFreezeStartPos = 0;
    public static int mTimeFreezeStopPos = 0;
    public static int mTimeFreezeTotalFrames = 0;
    public static float mCurrentPlayPos = 0.0f;

    public interface Listener {
        void onMessage(Message message);

        void onPhotoResult(byte[] bArr);

        void onStartPreview();

        void onStopPreview();

        void onStopRecord();

        void onSubjectCount(int i10);

        void onThumbnailResult(byte[] bArr, int i10, int i11, int i12);

        void onVideoSaved(int i10);

        void requestRender();
    }

    public enum Message {
        START,
        PREVIEW_NO_PERSON,
        ALIGN_OK,
        ALIGN_WARNING,
        ALIGN_TOO_LARGE_OR_FAILED,
        NO_PERSON,
        MOVE_OUTSIDE,
        DYNAMIC_SCENE,
        ERROR_INIT,
        ERROR_RUNTIME,
        PREVIEW_PERSON,
        SAVE_VIDEO_SUCCESS,
        EDIT_DONE,
        PAUSED,
        NOPERSON_INCLICKPOS,
        EDIT_POS,
        THUMBNAIL_SUCCESS,
        PLAY_ONE_TIME,
        PLAY_CURRENT_POS
    }

    public enum Mode {
        PHOTO,
        VIDEO,
        MCOPY,
        TIMEFREEZE
    }

    public enum TEventType {
        CLICK_UP,
        CLICK_DOWN,
        GENERIC_UP,
        DRAG,
        SCALE
    }

    static {
        MTK_APU_VERSION = -1;
        try {
            String str = Utils.get("ro.board.platform");
            int i10 = Integer.parseInt(Utils.get("ro.build.version.release"));
            Log.i(TAG, "platform is " + str + ", androidVersion: " + i10);
            if (TextUtils.isEmpty(str)) {
                throw new RuntimeException("Read platform failed.");
            }
            if (str.startsWith("mt")) {
                IS_MTK_PLATFORM = true;
                if (i10 <= 10) {
                    if (str.toLowerCase().startsWith("mt67")) {
                        MTK_APU_VERSION = 1;
                    } else {
                        MTK_APU_VERSION = 2;
                    }
                } else if (i10 != 11 || str.toLowerCase().startsWith("mt689") || str.toLowerCase().startsWith("mt6877")) {
                    MTK_APU_VERSION = 4;
                } else {
                    MTK_APU_VERSION = 3;
                }
                Log.i(TAG, "MTK_APU_VERSION: " + MTK_APU_VERSION);
            } else {
                IS_MTK_PLATFORM = false;
            }
            Runtime.getRuntime().loadLibrary("c++_shared");
            if (!IS_MTK_PLATFORM) {
                Runtime.getRuntime().loadLibrary("fenshen_snpe");
                return;
            }
            int i11 = MTK_APU_VERSION;
            if (i11 == 4) {
                Runtime.getRuntime().loadLibrary("fenshen_apu_v4");
            } else if (i11 == 3) {
                Runtime.getRuntime().loadLibrary("fenshen_apu_v3");
            } else {
                throw new RuntimeException("Unsupported fenshen apu version:" + MTK_APU_VERSION);
            }
        } catch (Throwable th2) {
            Log.e(TAG, "Load native library failed: " + th2.toString());
        }
    }

    public static void addPhoto(Image image) {
        if (nativeGetCurrentSubjectCount() >= 4) {
            Log.i(TAG, "AddPhoto: reached max subjects count, ignore");
        } else {
            Log.d(TAG, "addPhoto " + image + ", " + image.getWidth() + "x" + image.getHeight());
            long timestamp = image.getTimestamp();
            if (image.getFormat() != 35) {
                throw new RuntimeException("illegal image format, expect YUV image");
            }
            nativeAddPhoto(timestamp, image.getPlanes()[0].getBuffer(), image.getPlanes()[0].getRowStride(), image.getPlanes()[1].getBuffer(), image.getPlanes()[1].getRowStride(), image.getPlanes()[2].getBuffer(), image.getPlanes()[2].getRowStride(), image.getWidth(), image.getHeight());
        }
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.requestRender();
        }
    }

    public static synchronized void addPreviewFrame(Image image) {
        if (sReleased) {
            Log.i(TAG, "ignore render, released");
            return;
        }
        if (DEBUG) {
            Log.d(TAG, "addPreviewFrame " + image + ", " + image.getWidth() + "x" + image.getHeight());
        }
        long timestamp = image.getTimestamp();
        if (image.getFormat() != 35) {
            throw new RuntimeException("illegal image format, expect YUV image");
        }
        nativeAddPreviewFrame(timestamp, image.getPlanes()[0].getBuffer(), image.getPlanes()[0].getRowStride(), image.getPlanes()[1].getBuffer(), image.getPlanes()[1].getRowStride(), image.getPlanes()[2].getBuffer(), image.getPlanes()[2].getRowStride(), image.getWidth(), image.getHeight());
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.requestRender();
        } else {
            Log.w(TAG, "addPreviewFrame, can't requestRender since listener is null");
        }
    }

    public static void cancelEdit() {
        Log.d(TAG, "cancelEdit");
        nativeCancelEdit();
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.requestRender();
        }
        sIsEdit = false;
    }

    public static void cancelPhoto() {
        Log.d(TAG, "cancelPhoto");
        nativeCancelPhoto();
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.requestRender();
        }
    }

    public static void cancelVideo() {
        Log.d(TAG, "cancelVideo");
        nativeCancelVideo();
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.requestRender();
        }
    }

    public static void editMultiCopy() {
        Log.d(TAG, "editMultiCopy");
        nativeEditMultiCopy();
        sIsEdit = true;
    }

    public static void finishPhoto() {
        nativeFinishPhoto();
    }

    public static void generateThumbnails(int i10) {
        H2.m(i10, "generateThumbnails: ", TAG);
        nativeGenerateThumbnails(i10);
    }

    public static int getCurrentSubjectCount() {
        return nativeGetCurrentSubjectCount();
    }

    public static byte[] getThumbnailByIndex(int i10, int i11) {
        Log.d(TAG, "getThumbnailByIndex: " + i10 + ", " + i11);
        return nativeGetThumbnailByIndex(i10, i11);
    }

    public static void init(int i10, int i11, String str, String str2) {
        sReleased = false;
        sIsEdit = false;
        Log.d(TAG, "init previewWidth " + i10 + ", previewHeight = " + i11);
        nativeInit(i10, i11, str, str2);
    }

    public static boolean isPlaying() {
        return nativeIsPlaying();
    }

    private static native void nativeAddPhoto(long j10, ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14);

    private static native void nativeAddPreviewFrame(long j10, ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14);

    private static native void nativeCancelEdit();

    private static native void nativeCancelPhoto();

    private static native void nativeCancelVideo();

    private static native void nativeEditMultiCopy();

    private static native void nativeFinishPhoto();

    private static native void nativeGenerateThumbnails(int i10);

    private static native int nativeGetCurrentSubjectCount();

    private static native byte[] nativeGetResultJpeg();

    private static native byte[] nativeGetThumbnailByIndex(int i10, int i11);

    private static native int nativeInit(int i10, int i11, String str, String str2);

    private static native boolean nativeIsPlaying();

    private static native void nativeMoveDoubleSeekBar(float f10, float f11);

    private static native void nativePausePlayEffect();

    private static native void nativePlayPreview();

    private static native String nativePullCmd();

    private static native void nativeRelease();

    private static native int nativeRender();

    private static native int nativeRenderInit(int i10, int i11, int i12, int i13, int i14, int i15);

    private static native void nativeResetEdit();

    private static native void nativeResumePlayEffect();

    private static native void nativeSaveEdit();

    private static native void nativeSaveVideo(String str);

    private static native void nativeSaveVideoFd(FileDescriptor fileDescriptor);

    public static native void nativeSendTouchEvent(int i10, float f10, float f11, float f12, float f13, float f14);

    private static native void nativeSetFilmFormat(boolean z4);

    private static native void nativeSetMode(int i10);

    private static native void nativeSetPhotoQuality(int i10);

    private static native void nativeSetPreviewFrameIndex(int i10);

    private static native void nativeSetThumbnailPath(String str);

    private static native void nativeSetVideoCodec(String str);

    private static native void nativeStart();

    private static native void nativeStartRecordVideo();

    private static native void nativeStartTimeFreeze();

    private static native void nativeStopRecordVideo();

    private static native void nativeStopTimeFreeze();

    public static void onMoveDoubleSeekBar(float f10, float f11) {
        nativeMoveDoubleSeekBar(f10, f11);
    }

    public static void pausePlayEffect() {
        nativePausePlayEffect();
    }

    public static void playPreview() {
        nativePlayPreview();
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.requestRender();
        }
    }

    public static synchronized void release() {
        if (sReleased) {
            Log.w(TAG, "ignore release twice");
            return;
        }
        Log.d(TAG, "release");
        sReleased = true;
        nativeRelease();
    }

    public static synchronized void render() {
        if (sReleased) {
            Log.i(TAG, "ignore render, released");
            return;
        }
        nativeRender();
        if (DEBUG) {
            Log.d(TAG, "nativeRender ");
        }
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.onSubjectCount(nativeGetCurrentSubjectCount());
        }
        while (true) {
            String strNativePullCmd = nativePullCmd();
            if (strNativePullCmd == null) {
                break;
            }
            if (DEBUG) {
                Log.d(TAG, "render cmd " + strNativePullCmd);
            }
            if (listener != null) {
                if (strNativePullCmd.equals("dexcam_nullptr")) {
                    break;
                }
                if (strNativePullCmd.equals("request_render")) {
                    listener.requestRender();
                } else if (strNativePullCmd.equals("start_preview")) {
                    listener.onStartPreview();
                } else if (strNativePullCmd.equals("stop_preview")) {
                    listener.onStopPreview();
                } else if (strNativePullCmd.equals("stop_record")) {
                    listener.onStopRecord();
                } else if (strNativePullCmd.equals("jpg_available")) {
                    listener.onPhotoResult(nativeGetResultJpeg());
                } else if (strNativePullCmd.startsWith("video_saved")) {
                    listener.onVideoSaved(Integer.parseInt(strNativePullCmd.substring(12)));
                } else if (strNativePullCmd.equals("msg_start")) {
                    listener.onMessage(Message.START);
                } else if (strNativePullCmd.equals("align_ok")) {
                    listener.onMessage(Message.ALIGN_OK);
                } else if (strNativePullCmd.equals("align_warning")) {
                    listener.onMessage(Message.ALIGN_WARNING);
                } else if (strNativePullCmd.equals("align_fail")) {
                    listener.onMessage(Message.ALIGN_TOO_LARGE_OR_FAILED);
                } else if (strNativePullCmd.equals("preview_no_person")) {
                    listener.onMessage(Message.PREVIEW_NO_PERSON);
                } else if (strNativePullCmd.equals("no_person")) {
                    listener.onMessage(Message.NO_PERSON);
                } else if (strNativePullCmd.equals("move_outside")) {
                    listener.onMessage(Message.MOVE_OUTSIDE);
                } else if (strNativePullCmd.equals("dynamic_scene")) {
                    listener.onMessage(Message.DYNAMIC_SCENE);
                } else if (strNativePullCmd.equals("init_error")) {
                    listener.onMessage(Message.ERROR_INIT);
                } else if (strNativePullCmd.equals("runtime_error")) {
                    listener.onMessage(Message.ERROR_RUNTIME);
                } else if (strNativePullCmd.equals("success_target_detect")) {
                    listener.onMessage(Message.PREVIEW_PERSON);
                } else if (strNativePullCmd.equals("failed_target_detect")) {
                    listener.onMessage(Message.PREVIEW_NO_PERSON);
                } else if (strNativePullCmd.equals("save_video_success")) {
                    listener.onMessage(Message.SAVE_VIDEO_SUCCESS);
                } else if (strNativePullCmd.equals("edit_done")) {
                    listener.onMessage(Message.EDIT_DONE);
                } else if (strNativePullCmd.equals("paused")) {
                    listener.onMessage(Message.PAUSED);
                } else if (strNativePullCmd.equals("noperson_inclickpos")) {
                    listener.onMessage(Message.NOPERSON_INCLICKPOS);
                } else if (strNativePullCmd.startsWith("edit_pos")) {
                    String[] strArrSplit = strNativePullCmd.split(" ");
                    mTimeFreezeStartPos = Integer.parseInt(strArrSplit[1]);
                    mTimeFreezeStopPos = Integer.parseInt(strArrSplit[2]);
                    mTimeFreezeTotalFrames = Integer.parseInt(strArrSplit[3]);
                    listener.onMessage(Message.EDIT_POS);
                } else if (strNativePullCmd.equals("thumbnail_success")) {
                    listener.onMessage(Message.THUMBNAIL_SUCCESS);
                } else if (strNativePullCmd.startsWith("get_one_thumbnail")) {
                    String[] strArrSplit2 = strNativePullCmd.split(" ");
                    int i10 = Integer.parseInt(strArrSplit2[1]);
                    int i11 = Integer.parseInt(strArrSplit2[2]);
                    int i12 = Integer.parseInt(strArrSplit2[3]);
                    listener.onThumbnailResult(getThumbnailByIndex(i10, i11 * i12 * 4), i10, i11, i12);
                } else if (strNativePullCmd.equals("play_one_time")) {
                    listener.onMessage(Message.PLAY_ONE_TIME);
                } else if (strNativePullCmd.startsWith("current_pos")) {
                    mCurrentPlayPos = Float.parseFloat(strNativePullCmd.split(" ")[1]);
                    listener.onMessage(Message.PLAY_CURRENT_POS);
                }
            }
        }
    }

    public static void renderInit(int i10, int i11, int i12, int i13, int i14, int i15) {
        StringBuilder sbB = C0589l2.b(i10, i11, "renderInit screenW ", ", screenH ", ", drawX = ");
        a.h(sbB, i12, ", drawY = ", i13, ", drawW = ");
        sbB.append(i14);
        sbB.append(", drawH = ");
        sbB.append(i15);
        Log.d(TAG, sbB.toString());
        nativeRenderInit(i10, i11, i12, i13, i14, i15);
    }

    public static void resetEdit() {
        Log.d(TAG, "resetEdit");
        nativeResetEdit();
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.requestRender();
        }
    }

    public static void resumePlayEffect() {
        nativeResumePlayEffect();
    }

    public static void saveDraft() {
        Log.d(TAG, "saveDraft");
        nativeSaveEdit();
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.requestRender();
        }
    }

    public static void saveEdit() {
        Log.d(TAG, "saveEdit");
        nativeSaveEdit();
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.requestRender();
        }
        sIsEdit = false;
    }

    public static void saveVideo(String str) {
        Log.d(TAG, "saveVideo");
        nativeSaveVideo(str);
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.requestRender();
        }
    }

    public static void saveVideoFd(FileDescriptor fileDescriptor) {
        nativeSaveVideoFd(fileDescriptor);
        Listener listener2 = listener;
        if (listener2 != null) {
            listener2.requestRender();
        }
    }

    public static void sendTouchEvent(TEventType tEventType, float f10, float f11, float f12, float f13, float f14) {
        nativeSendTouchEvent(tEventType.ordinal(), f10, f11, f12, f13, f14);
    }

    public static void setFilmFormat(boolean z4) {
        nativeSetFilmFormat(z4);
    }

    public static void setListener(Listener listener2) {
        Log.d(TAG, "setListener " + listener2);
        listener = listener2;
    }

    public static void setMode(Mode mode) {
        Log.d(TAG, "setMode " + mode.name());
        nativeSetMode(mode.ordinal());
    }

    public static void setPhotoQuality(int i10) {
        nativeSetPhotoQuality(i10);
    }

    public static void setPreviewFrameIndex(int i10) {
        nativeSetPreviewFrameIndex(i10);
    }

    public static void setThumbnailPath(String str) {
        Log.d(TAG, "setThumbnailPath: " + str);
        nativeSetThumbnailPath(str);
    }

    public static void setVideoCodec(String str) {
        nativeSetVideoCodec(str);
    }

    public static void start() {
        Log.d(TAG, TtmlNode.START);
        nativeStart();
    }

    public static void startRecordVideo() {
        Log.d(TAG, "startRecordVideo");
        nativeStartRecordVideo();
    }

    public static void startTimeFreeze() {
        nativeStartTimeFreeze();
    }

    public static void stopRecordVideo() {
        Log.d(TAG, "stopRecordVideo");
        nativeStopRecordVideo();
    }

    public static void stopTimeFreeze() {
        nativeStopTimeFreeze();
    }
}
