package com.xiaomi.camera.mivi.mtk;

import A.N2;
import A.X;
import Bg.l;
import P9.o;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.MIVICaptureManagerImpl;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class MIVICaptureManagerMtkImpl extends MIVICaptureManagerImpl {
    private static final String TAG = "OfflineCaptureManager";
    private ConcurrentHashMap<String, MIVICaptureManager.BgCallBackListener> mBgCallBackListenerMap = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, MIVICaptureManager.JpegListener> mJpegListenerMap = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyCaptureCompleted$0(String str, long j10) {
        MIVICaptureManager.BgCallBackListener bgCallBackListener = this.mBgCallBackListenerMap.get(str);
        if (bgCallBackListener == null) {
            Log.e(TAG, N2.g("notifyCaptureCompleted: with null callback, key is ", str), new Object[0]);
            return;
        }
        LogK.d(TAG, "notifyCaptureCompleted: ready pictureName = " + str);
        bgCallBackListener.onCaptureCompleted(str, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyCaptureFailed$1(String str, long j10, String str2) {
        MIVICaptureManager.BgCallBackListener bgCallBackListener = this.mBgCallBackListenerMap.get(str);
        if (bgCallBackListener == null) {
            Log.e(TAG, N2.g("notifyCaptureFailed: with null callback, key is ", str), new Object[0]);
            return;
        }
        LogK.d(TAG, "notifyCaptureFailed: ready pictureName" + str);
        bgCallBackListener.onCaptureFailed(str, j10, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyDataReady$2(String str, long j10, long j11) {
        String strCreateKey = createKey(str, j10);
        MIVICaptureManager.JpegListener jpegListener = this.mJpegListenerMap.get(strCreateKey);
        if (jpegListener != null) {
            LogK.d(TAG, "notifyDataReady: ready");
            jpegListener.onDataReady(j11);
        } else {
            LogK.w(TAG, "notifyDataReady: with null callback, key is " + strCreateKey);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$notifyFinish$3(String str, o oVar) {
        if (str.equals("JPEG") && oVar.f7772j == null) {
            return;
        }
        if (str.equals("RAW") && oVar.f7774k == null) {
            return;
        }
        String strCreateKey = createKey(oVar.f7753W, oVar.f7759b0);
        MIVICaptureManager.JpegListener jpegListener = this.mJpegListenerMap.get(strCreateKey);
        if (jpegListener == null) {
            LogK.w(TAG, "notifyFinish: with null callback, key is " + strCreateKey);
        } else {
            LogK.d(TAG, "notifyFinish: key = " + strCreateKey);
            jpegListener.onImageReceived(oVar, str.equals("JPEG") ? oVar.f7772j : oVar.f7774k, str);
        }
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void addJpegListener(MIVICaptureManager.JpegListener jpegListener, long j10, String str) {
        if (jpegListener == null) {
            return;
        }
        String strCreateKey = createKey(str, j10);
        this.mJpegListenerMap.put(strCreateKey, jpegListener);
        LogK.i(TAG, "addJpegListener: " + strCreateKey);
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void addListener(String str, MIVICaptureManager.BgCallBackListener bgCallBackListener) {
        if (bgCallBackListener == null) {
            return;
        }
        this.mBgCallBackListenerMap.put(str, bgCallBackListener);
        LogK.i(TAG, "addListener: " + str);
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public int getJpegListenerMapSize() {
        return this.mJpegListenerMap.size();
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public String getTaskSize() {
        Locale locale = Locale.ENGLISH;
        return X.g(this.mBgCallBackListenerMap.size(), this.mJpegListenerMap.size(), "{\"mBgCallBackListenerMapSize\": ", ", \"mJpegListenerMapSize\": ", "}");
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void notifyCaptureCompleted(final String str, final long j10) {
        l.u(MIVISDKConfig.getInstance().getImageProcessScheduler(), new Runnable() { // from class: com.xiaomi.camera.mivi.mtk.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f18476a.lambda$notifyCaptureCompleted$0(str, j10);
            }
        });
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void notifyCaptureFailed(final String str, final long j10, final String str2) {
        if (str == null) {
            Log.e(TAG, "notifyCaptureFailed: pictureName is null", new Object[0]);
        } else {
            l.u(MIVISDKConfig.getInstance().getImageProcessScheduler(), new Runnable() { // from class: com.xiaomi.camera.mivi.mtk.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18478a.lambda$notifyCaptureFailed$1(str, j10, str2);
                }
            });
        }
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void notifyDataReady(long j10, String str, long j11) {
        l.u(MIVISDKConfig.getInstance().getImageProcessScheduler(), new com.google.android.exoplayer2.video.c(this, str, j10, j11, 1));
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void notifyFinish(o oVar, String str) {
        l.u(MIVISDKConfig.getInstance().getImageProcessScheduler(), new S0.a(this, str, oVar));
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void removeJpegListener(long j10, String str) {
        if (str == null || j10 == -1) {
            Log.w(TAG, "removeJpegListener: imageName =" + str + " frameNumber =" + j10, new Object[0]);
            return;
        }
        String strCreateKey = createKey(str, j10);
        this.mJpegListenerMap.remove(strCreateKey);
        LogK.i(TAG, "removeJpegListener: " + strCreateKey + "; size: " + this.mJpegListenerMap.size());
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void removeListener(String str) {
        if (str == null) {
            Log.w(TAG, "removeListener: imageName is null", new Object[0]);
            return;
        }
        this.mBgCallBackListenerMap.remove(str);
        LogK.i(TAG, "removeListener: " + str + "; size: " + this.mBgCallBackListenerMap.size());
    }
}
