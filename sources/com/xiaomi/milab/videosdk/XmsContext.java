package com.xiaomi.milab.videosdk;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import com.xiaomi.milab.videosdk.interfaces.AudioExtractCallback;
import com.xiaomi.milab.videosdk.interfaces.ExportCallback;
import com.xiaomi.milab.videosdk.interfaces.PlayCallback;
import com.xiaomi.milab.videosdk.interfaces.TimelineCallback;
import com.xiaomi.milab.videosdk.message.DirectHandler;
import com.xiaomi.milab.videosdk.message.IHandler;
import com.xiaomi.milab.videosdk.message.LooperHandler;
import com.xiaomi.milab.videosdk.message.MsgProxy;
import com.xiaomi.milab.videosdk.utils.HandlerThreadHolder;

/* JADX INFO: loaded from: classes6.dex */
public class XmsContext extends XmsNativeObject {
    public static final String TAG;
    private static XmsContext mInstance;
    private static Object mObj;
    private boolean bHasInit = false;
    private Context mContext;
    private Surface mCurrentSurface;
    private IHandler mDirectHandler;
    private int mHeight;
    private IHandler mLooperHandler;
    private int mWidth;
    private XmsTimeline xmsTimeline;

    static {
        System.loadLibrary("MiVideoSDK");
        TAG = "XmsContext";
        mObj = new Object();
    }

    private XmsContext() {
        createContext();
    }

    private void createContext() {
        this.xmsTimeline = null;
        this.mNativePtr = nativeCreateContext();
    }

    public static XmsContext getInstance() {
        XmsContext xmsContext;
        synchronized (mObj) {
            try {
                if (mInstance == null) {
                    mInstance = new XmsContext();
                }
                xmsContext = mInstance;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xmsContext;
    }

    private void initLooperHandler() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            this.mLooperHandler = new LooperHandler(looperMyLooper);
        } else {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                this.mLooperHandler = new LooperHandler(mainLooper);
            } else {
                this.mLooperHandler = null;
            }
        }
        MsgProxy.registerMessageHandler(10001, this.mLooperHandler);
        Log.i(TAG, "initEventHandler registerMessageHandler");
    }

    private static native void nativeAttachPreviewGLThread(long j10);

    private static native void nativeCancelExport(long j10, long j11);

    private static native long nativeCreateContext();

    private static native long nativeCreateTimeline(long j10);

    private static native void nativeExportTimeline(long j10, long j11, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17);

    private static native void nativeExportTimelineCbr(long j10, long j11, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17);

    private static native void nativeExportTimelineFd(long j10, long j11, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native String nativeGetSdkVersion(long j10);

    private static native long nativeGetTimelineCurrentPosition(long j10, long j11);

    private static native void nativeInitContext(long j10);

    private static native void nativePauseTimeline(long j10, long j11);

    private static native void nativePauseToBackground(long j10, long j11);

    private static native void nativePlayTimeline(long j10, long j11);

    private static native void nativePlayTimelineByStart(long j10, long j11, int i10);

    private static native void nativePlayTimelinePrepare(long j10, long j11, int i10);

    private static native void nativeRelease(long j10);

    private static native void nativeReleaseGraphicBuffer(long j10, int i10);

    private static native void nativeRemoveTimeline(long j10, long j11);

    private static native void nativeResumeTimeline(long j10, long j11);

    private static native void nativeResumeToForeground(long j10, long j11);

    private static native void nativeSeekTimeline(long j10, long j11, long j12, int i10);

    private static native void nativeSetLogLevel(long j10, int i10);

    private static native void nativeSkipPauseTimeline(long j10, long j11);

    private static native void nativeTheExportTimeline(long j10, long j11, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z4, boolean z7, boolean z10, int i18, int i19, boolean z11, int i20);

    private void unregisterMessageHandler(IHandler iHandler) {
        MsgProxy.unRegisterMessageHandler(10001, iHandler);
        MsgProxy.unRegisterMessageHandler(10006, iHandler);
        MsgProxy.unRegisterMessageHandler(10002, iHandler);
        MsgProxy.unRegisterMessageHandler(10003, iHandler);
        MsgProxy.unRegisterMessageHandler(10006, iHandler);
    }

    public void attachPreviewGLThread() {
        if (isNULL()) {
            return;
        }
        nativeAttachPreviewGLThread(this.mNativePtr);
    }

    public void attachSurface(final XmsTimeline xmsTimeline, final XmsSurface xmsSurface, final int i10) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        if (xmsSurface != null && xmsSurface.isCreated()) {
            xmsTimeline.attachSurface(xmsSurface.getSurface());
            xmsTimeline.setProfile(xmsSurface.getWidth(), xmsSurface.getHeight(), i10);
            initContext();
        }
        xmsSurface.getHolder().addCallback(new SurfaceHolder.Callback() { // from class: com.xiaomi.milab.videosdk.XmsContext.1
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder surfaceHolder, int i11, int i12, int i13) {
                XmsContext.this.mCurrentSurface = surfaceHolder.getSurface();
                xmsTimeline.attachSurface(surfaceHolder.getSurface());
                xmsTimeline.setProfile(xmsSurface.getWidth(), xmsSurface.getHeight(), i10);
                XmsContext.this.initContext();
                xmsTimeline.surfaceChanged(xmsSurface.getSurface(), i12, i13);
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder surfaceHolder) {
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            }
        });
    }

    public void attachTexture(final XmsTimeline xmsTimeline, final XmsTextureView xmsTextureView, final int i10) {
        Log.i(TAG, "attachTexture width " + this.mWidth + " height " + this.mHeight);
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        if (xmsTextureView != null && xmsTextureView.isCreated()) {
            xmsTimeline.attachSurface(xmsTextureView.getSurface());
            this.mCurrentSurface = xmsTextureView.getSurface();
            xmsTimeline.setProfile(xmsTextureView.getWidth(), xmsTextureView.getHeight(), i10);
            this.mWidth = xmsTextureView.getWidth();
            this.mHeight = xmsTextureView.getHeight();
            initContext();
            this.bHasInit = true;
        }
        xmsTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: com.xiaomi.milab.videosdk.XmsContext.2
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
                Log.i(XmsContext.TAG, "onSurfaceTextureAvailable width " + i11 + "height " + i12);
                if (XmsContext.this.bHasInit) {
                    Surface surface = new Surface(surfaceTexture);
                    XmsContext.this.mCurrentSurface = surface;
                    xmsTextureView.setSurface(surface);
                    xmsTimeline.surfaceChanged(surface, i11, i12);
                    XmsContext.this.mWidth = i11;
                    XmsContext.this.mHeight = i12;
                    return;
                }
                Surface surface2 = new Surface(surfaceTexture);
                XmsContext.this.mCurrentSurface = surface2;
                xmsTextureView.setSurface(surface2);
                xmsTimeline.attachSurface(surface2);
                XmsContext.this.mWidth = i11;
                XmsContext.this.mHeight = i12;
                xmsTimeline.setProfile(i11, i12, i10);
                XmsContext.this.initContext();
                XmsContext.this.bHasInit = true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                return false;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
                Log.i(XmsContext.TAG, "onSurfaceTextureSizeChanged width " + i11 + "height " + i12);
                Surface surface = new Surface(surfaceTexture);
                XmsContext.this.mCurrentSurface = surface;
                xmsTextureView.setSurface(surface);
                xmsTimeline.surfaceChanged(xmsTextureView.getSurface(), i11, i12);
                XmsContext.this.mWidth = i11;
                XmsContext.this.mHeight = i12;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        });
    }

    public void cancelExport(XmsTimeline xmsTimeline) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativeCancelExport(this.mNativePtr, xmsTimeline.mNativePtr);
    }

    public long creatTimeline() {
        if (isNULL()) {
            return 0L;
        }
        return nativeCreateTimeline(this.mNativePtr);
    }

    public XmsTimeline createTimeline() {
        XmsTimeline xmsTimelineCreateTimeline = XmsTimeline.createTimeline();
        this.xmsTimeline = xmsTimelineCreateTimeline;
        return xmsTimelineCreateTimeline;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void exportTimeline(XmsTimeline xmsTimeline, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativeExportTimeline(this.mNativePtr, xmsTimeline.mNativePtr, str, i10, i11, i12, i13, i14, i15, i16, i17);
    }

    public void exportTimelineCbr(XmsTimeline xmsTimeline, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativeExportTimelineCbr(this.mNativePtr, xmsTimeline.mNativePtr, str, i10, i11, i12, i13, i14, i15, i16, i17);
    }

    public void flushTimeline(XmsTimeline xmsTimeline) {
        XmsTimeline xmsTimeline2;
        if (isNULL() || (xmsTimeline2 = this.xmsTimeline) == null || xmsTimeline2.isNULL() || this.mCurrentSurface == null) {
            return;
        }
        xmsTimeline.updateRender();
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getSdkVersion() {
        return isNULL() ? "" : nativeGetSdkVersion(this.mNativePtr);
    }

    public long getTimelineCurrentPosition(XmsTimeline xmsTimeline) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return -1L;
        }
        return nativeGetTimelineCurrentPosition(this.mNativePtr, xmsTimeline.mNativePtr);
    }

    public XmsTimeline getXmsTimeline() {
        return this.xmsTimeline;
    }

    public void initContext() {
        nativeInitContext(this.mNativePtr);
    }

    public void initLister() {
        if (isNULL()) {
            return;
        }
        initLooperHandler();
    }

    public void pause(XmsTimeline xmsTimeline) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativePauseTimeline(this.mNativePtr, xmsTimeline.mNativePtr);
    }

    public void pauseToBackground(XmsTimeline xmsTimeline) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativePauseToBackground(this.mNativePtr, xmsTimeline.mNativePtr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void playTimeline(XmsTimeline xmsTimeline) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativePlayTimeline(this.mNativePtr, xmsTimeline.mNativePtr);
    }

    public void prepareTimeline(XmsTimeline xmsTimeline, int i10) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativePlayTimelinePrepare(this.mNativePtr, xmsTimeline.mNativePtr, i10);
    }

    public void release() {
        synchronized (mObj) {
            nativeRelease(this.mNativePtr);
            mInstance = null;
            this.mNativePtr = 0L;
        }
        this.xmsTimeline = null;
        MsgProxy.destroy();
        HandlerThreadHolder.release();
    }

    public void releaseGraphicBuffer(int i10) {
        if (isNULL()) {
            return;
        }
        nativeReleaseGraphicBuffer(this.mNativePtr, i10);
    }

    public void removeTimeline(XmsTimeline xmsTimeline) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        if (!isNULL()) {
            xmsTimeline.clearMap();
            nativeRemoveTimeline(this.mNativePtr, xmsTimeline.mNativePtr);
            xmsTimeline.mNativePtr = 0L;
            xmsTimeline.releaseAction();
            return;
        }
        Log.e(TAG, this + " is null when try to do remove " + xmsTimeline);
    }

    public void resume(XmsTimeline xmsTimeline) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativeResumeTimeline(this.mNativePtr, xmsTimeline.mNativePtr);
    }

    public void resumeToForeground(XmsTimeline xmsTimeline) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativeResumeToForeground(this.mNativePtr, xmsTimeline.mNativePtr);
    }

    public void seekTimeline(XmsTimeline xmsTimeline, long j10, int i10) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativeSeekTimeline(this.mNativePtr, xmsTimeline.mNativePtr, j10, i10);
    }

    public void setAudioExtractCallback(AudioExtractCallback audioExtractCallback) {
        if (isNULL()) {
            return;
        }
        IHandler iHandler = this.mLooperHandler;
        if (iHandler == null) {
            Log.i(TAG, "setAudioExtractCallback mEventHandler null");
            return;
        }
        MsgProxy.registerMessageHandler(10004, iHandler);
        Log.i(TAG, "setAudioExtractCallback ");
        this.mLooperHandler.setAudioExtractCallback(audioExtractCallback);
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void setExportCallback(ExportCallback exportCallback) {
        if (isNULL()) {
            return;
        }
        IHandler iHandler = this.mLooperHandler;
        if (iHandler == null) {
            Log.i(TAG, "setExportCallback mEventHandler null");
            return;
        }
        MsgProxy.registerMessageHandler(10002, iHandler);
        Log.i(TAG, "setExportCallback ");
        this.mLooperHandler.setExportCallback(exportCallback);
    }

    public void setLogLevel(int i10) {
        if (isNULL()) {
            return;
        }
        nativeSetLogLevel(this.mNativePtr, i10);
    }

    public void setPlayCallback(PlayCallback playCallback) {
        if (isNULL()) {
            return;
        }
        if (this.mLooperHandler == null) {
            Log.i(TAG, "setPlayCallback mEventHandler null");
        } else {
            Log.i(TAG, "setPlayCallback ");
            this.mLooperHandler.setPlayCallback(playCallback);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setPreviewRecordCallback(ExportCallback exportCallback) {
        if (isNULL()) {
            return;
        }
        setPreviewRecordCallback(exportCallback, false);
    }

    public void setTimelineCallback(TimelineCallback timelineCallback) {
        if (isNULL()) {
            return;
        }
        IHandler iHandler = this.mLooperHandler;
        if (iHandler == null) {
            Log.i(TAG, "setTimelineCallback mEventHandler null");
            return;
        }
        MsgProxy.registerMessageHandler(10005, iHandler);
        Log.i(TAG, "setTimelineCallback ");
        this.mLooperHandler.setTimelineCallback(timelineCallback);
    }

    public void skipPause(XmsTimeline xmsTimeline) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativeSkipPauseTimeline(this.mNativePtr, xmsTimeline.mNativePtr);
    }

    public void stop(XmsTimeline xmsTimeline) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        xmsTimeline.stop();
    }

    public void unRegisterMessageHandler() {
        if (isNULL()) {
            return;
        }
        Log.i(TAG, "unRegisterMessageHandler");
        unregisterMessageHandler(this.mLooperHandler);
        IHandler iHandler = this.mDirectHandler;
        if (iHandler != null) {
            unregisterMessageHandler(iHandler);
        }
    }

    public void exportTimeline(XmsTimeline xmsTimeline, String str, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z4, int i18) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativeTheExportTimeline(this.mNativePtr, xmsTimeline.mNativePtr, str, i10, i11, i12, i13, i14, i15, i16, i17, false, false, false, -1, 0, z4, i18);
    }

    public void playTimeline(XmsTimeline xmsTimeline, int i10) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativePlayTimelineByStart(this.mNativePtr, xmsTimeline.mNativePtr, i10);
    }

    public void setPreviewRecordCallback(ExportCallback exportCallback, boolean z4) {
        if (isNULL()) {
            return;
        }
        String str = TAG;
        Log.i(str, "setPreviewExportCallback " + z4);
        if (!z4) {
            IHandler iHandler = this.mLooperHandler;
            if (iHandler == null) {
                Log.i(str, "setExportCallback mEventHandler null");
                return;
            } else {
                MsgProxy.registerMessageHandler(10006, iHandler);
                this.mLooperHandler.setPreviewExportCallback(exportCallback);
                return;
            }
        }
        if (this.mDirectHandler == null) {
            this.mDirectHandler = new DirectHandler();
        }
        MsgProxy.registerMessageHandler(10006, this.mDirectHandler);
        this.mDirectHandler.setPreviewExportCallback(exportCallback);
    }

    public void exportTimeline(XmsTimeline xmsTimeline, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, boolean z4, int i20) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativeTheExportTimeline(this.mNativePtr, xmsTimeline.mNativePtr, "", i11, i12, i13, i14, i15, i16, i17, i18, false, false, true, i10, i19, z4, i20);
    }

    public void exportTimeline(XmsTimeline xmsTimeline, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        if (isNULL() || xmsTimeline == null || xmsTimeline.isNULL()) {
            return;
        }
        nativeExportTimelineFd(this.mNativePtr, xmsTimeline.mNativePtr, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19);
    }
}
