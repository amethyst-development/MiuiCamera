package com.xiaomi.camera.mivi.qcom;

import A.B2;
import A.C0550d3;
import A.O;
import Bg.l;
import P9.o;
import android.media.Image;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.camera.mivi.ImagePoolAdapter;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.MIVICaptureManagerImpl;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;
import com.xiaomi.camera.mivi.util.LogPrefixUtil;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import l0.C2862b;
import l4.C;
import l4.D;
import m0.C2940b;
import o0.C3074b;
import q0.C3170a;

/* JADX INFO: loaded from: classes5.dex */
public class MIVICaptureManagerQcomImpl extends MIVICaptureManagerImpl {
    private static final int MAX_DSAC_TIMEOUT = 14400000;
    private static final int MAX_GET_PARALLEL_TASK_DATA_WAIT_TIME = 2000;
    private static final int MAX_WAITING_FINAL_IMAG_TIME_MS = 40000;
    private static final int MSG_CHECK_FINAL_IMAG_TIMEOUT_TASK = 1;
    private static final String TAG = "MIVICaptureManager";
    private Handler mHandler;
    private boolean mIsLongExp;
    private MIVICaptureManager.FinalPictureListener mPassedProcessPictureListener;
    private HandlerThread mWorkThread;
    private static ConcurrentHashMap<Integer, MIVICaptureManager.FinalPictureListener> mListenerMap = new ConcurrentHashMap<>();
    public static Lock mListenerLock = new ReentrantLock(true);
    private ConcurrentHashMap<String, o> mParallelTaskDataMap = new ConcurrentHashMap<>();
    private final Object mParallelTaskDataLock = new Object();
    private final ConcurrentHashMap<Long, Image> mPendingEarlyImage = new ConcurrentHashMap<>();

    public MIVICaptureManagerQcomImpl() {
        HandlerThread handlerThread = new HandlerThread("MIVICaptureManagerThread");
        this.mWorkThread = handlerThread;
        handlerThread.start();
        this.mHandler = new Handler(this.mWorkThread.getLooper()) { // from class: com.xiaomi.camera.mivi.qcom.MIVICaptureManagerQcomImpl.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    MIVICaptureManagerQcomImpl.this.checkTimeoutTask();
                }
            }
        };
    }

    private void addParallelTaskData(String str, o oVar, String str2) {
        synchronized (this.mParallelTaskDataLock) {
            Log.d(TAG, str2 + "addParallelTaskData: " + oVar + ", key: " + str + ", size: " + this.mParallelTaskDataMap.size(), new Object[0]);
            this.mParallelTaskDataMap.put(str, oVar);
            this.mParallelTaskDataLock.notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkTimeoutTask() {
        if (MIVISDKConfig.getInstance().isSupportSmallPicCheck()) {
            Log.w(TAG, "checkTimeoutTask, ignore", new Object[0]);
            return;
        }
        if (this.mIsLongExp || !this.mWorkThread.isAlive() || this.mHandler == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.mParallelTaskDataLock) {
            try {
                for (o oVar : this.mParallelTaskDataMap.values()) {
                    long j10 = jCurrentTimeMillis - oVar.f7764f;
                    if (j10 > 40000) {
                        Log.d(TAG, LogPrefixUtil.getPrefix(oVar.f7753W) + "checkTimeoutTask, timestamp: " + oVar.f7764f + ", cost: " + j10 + "ms, savePath: " + oVar.f7786q, new Object[0]);
                        this.mParallelTaskDataMap.remove(createKey(oVar.f7753W, oVar.f7759b0));
                        MIVICaptureManager.notifyCaptureFailed(oVar.f7753W, oVar.f7759b0, MIVICaptureManager.SMALL_REASON_TIMEOUT);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        D.b().a(MIVICaptureManager.SMALL_REASON_TIMEOUT, true, false);
        if (MIVISDKConfig.getInstance().isMiuiCamera()) {
            int size = this.mParallelTaskDataMap.size();
            ArrayList arrayListR = C2862b.b().r();
            int size2 = arrayListR == null ? 0 : arrayListR.size();
            Log.d(TAG, B2.e(size, size2, "checkTimeoutTask, leftDataCount: ", ", leftTaskCount: "), new Object[0]);
            if (size > 0 || size2 > 0) {
                sendCheckTimeout(true, 0L);
            }
        }
    }

    @JacocoForceIgnore
    private void judgeWaitIfNull(String str, boolean z4) {
        if (this.mParallelTaskDataMap.containsKey(str) || !z4) {
            return;
        }
        try {
            Log.d(TAG, "getParallelTaskData: start wait for parallel task data , key: " + str, new Object[0]);
            this.mParallelTaskDataLock.wait(2000L);
        } catch (InterruptedException unused) {
            Log.w(TAG, "getParallelTaskData: timeout(2s)", new Object[0]);
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getTaskSize$3(AtomicInteger atomicInteger, StringBuffer stringBuffer, String str, o oVar) {
        atomicInteger.addAndGet(oVar.c());
        stringBuffer.append(str);
        stringBuffer.append("|");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$handleDSACTimeoutRecords$4() {
        try {
            for (C2940b c2940b : C2862b.b().r()) {
                if (System.currentTimeMillis() - c2940b.b.longValue() > 14400000 && SystemClock.elapsedRealtime() > 14400000) {
                    Log.i(TAG, "handleTimeoutRecords: " + c2940b.d, new Object[0]);
                    C.C(new File(c2940b.f24005j), MIVICaptureManager.SMALL_REASON_TIMEOUT);
                    C3170a.c(MIVISDKConfig.getInstance().getContext(), c2940b);
                }
            }
        } catch (Exception e) {
            Log.w(TAG, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyCaptureCompleted$0(String str, long j10) {
        String strCreateKey = createKey(str, j10);
        mListenerLock.lock();
        MIVICaptureManager.FinalPictureListener finalPictureListener = mListenerMap.get(Integer.valueOf(strCreateKey.hashCode()));
        Locale locale = Locale.ENGLISH;
        LogC.v(TAG, String.format(locale, String.format("notifyCaptureCompleted: key: %s, listener: %s", strCreateKey, finalPictureListener), new Object[0]), new Object[0]);
        if (finalPictureListener != null) {
            finalPictureListener.onCaptureCompleted();
        } else {
            MIVICaptureManager.FinalPictureListener finalPictureListener2 = mListenerMap.get(Integer.valueOf(str.hashCode()));
            LogC.v(TAG, String.format(locale, String.format("notifyCaptureCompleted: pictureName: %s, listener: %s", str, finalPictureListener2), new Object[0]), new Object[0]);
            if (finalPictureListener2 != null) {
                finalPictureListener2.onCaptureCompleted();
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(LogPrefixUtil.getPrefix(str));
                sb2.append("notifyCaptureCompleted: with null listener,pictureName: " + str + ", frameNumber: " + j10);
                Log.w(TAG, sb2.toString(), new Object[0]);
            }
        }
        mListenerLock.unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyCaptureFailed$2(String str, String str2, long j10) {
        if (MIVISDKConfig.getInstance().isMiuiCamera()) {
            String strC = C.c(str);
            C3074b c3074bB = C2862b.b();
            int iB = r9.d.b();
            c3074bB.getClass();
            C3074b.C(iB, strC, str2);
        }
        String strCreateKey = createKey(str, j10);
        mListenerLock.lock();
        MIVICaptureManager.FinalPictureListener finalPictureListener = mListenerMap.get(Integer.valueOf(strCreateKey.hashCode()));
        String prefix = LogPrefixUtil.getPrefix(str);
        StringBuilder sbG = androidx.constraintlayout.core.a.g(prefix);
        sbG.append(String.format("notifyCaptureFailed: key: %s, listener: %s", strCreateKey, finalPictureListener));
        Log.d(TAG, sbG.toString(), new Object[0]);
        if (finalPictureListener != null) {
            Log.w(TAG, androidx.concurrent.futures.a.g(prefix, "notifyCaptureFailed: miHalBufferReceiveError"), new Object[0]);
            finalPictureListener.onCaptureFailed(str2);
            mListenerMap.remove(Integer.valueOf(strCreateKey.hashCode()));
        } else {
            MIVICaptureManager.FinalPictureListener finalPictureListener2 = mListenerMap.get(Integer.valueOf(str.hashCode()));
            StringBuilder sbG2 = androidx.constraintlayout.core.a.g(prefix);
            sbG2.append(String.format(Locale.ENGLISH, String.format("notifyFinish: pictureName: %s,listener: %s", str, finalPictureListener2), new Object[0]));
            Log.d(TAG, sbG2.toString(), new Object[0]);
            if (finalPictureListener2 != null) {
                finalPictureListener2.onCaptureFailed(str2);
            } else {
                StringBuilder sbG3 = androidx.constraintlayout.core.a.g(prefix);
                sbG3.append("notifyCaptureFailed: with null listener,pictureName: " + str + ", frameNumber: " + j10);
                Log.w(TAG, sbG3.toString(), new Object[0]);
            }
        }
        mListenerLock.unlock();
        releaseData(str, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyFinish$1(ResultOutputData resultOutputData, String str) {
        if (resultOutputData == null) {
            return;
        }
        String pictureName = resultOutputData.getPictureName();
        String strCreateKey = createKey(pictureName, resultOutputData.getFrameNumber());
        MIVICaptureManager.FinalPictureListener finalPictureListener = mListenerMap.get(Integer.valueOf(strCreateKey.hashCode()));
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        Locale locale = Locale.ENGLISH;
        sbG.append(String.format(locale, "notifyFinish: key: %s, listener: %s", strCreateKey, finalPictureListener));
        Log.d(TAG, sbG.toString(), new Object[0]);
        if (resultOutputData.getParallelTaskData() == null && MIVISDKConfig.getInstance().isMiuiCamera()) {
            Log.d(TAG, androidx.concurrent.futures.a.g(str, "notifyFinish: release data for final image timeout!"), new Object[0]);
            releaseData(resultOutputData);
            return;
        }
        sendCheckTimeout(true, 0L);
        if (finalPictureListener != null) {
            LogC.v(TAG, "notifyFinish: finish", new Object[0]);
            finalPictureListener.onImageReceived(resultOutputData);
            return;
        }
        if (pictureName == null) {
            releaseData(resultOutputData);
            Log.e(TAG, "notifyFinish: xiaomi.snapshot.imageName is null, hal reasons", new Object[0]);
            return;
        }
        MIVICaptureManager.FinalPictureListener finalPictureListener2 = mListenerMap.get(Integer.valueOf(resultOutputData.getPictureName().hashCode()));
        StringBuilder sbG2 = androidx.constraintlayout.core.a.g(str);
        sbG2.append(String.format(locale, String.format("notifyFinish: pictureName: %s,listener: %s", resultOutputData.getPictureName(), finalPictureListener2), new Object[0]));
        Log.d(TAG, sbG2.toString(), new Object[0]);
        if (finalPictureListener2 != null) {
            finalPictureListener2.onImageReceived(resultOutputData);
            return;
        }
        Log.w(TAG, str + "notifyFinish: with null listener, key: " + strCreateKey + ", data client id: " + resultOutputData.getClientId() + ", passed process picture listener: " + this.mPassedProcessPictureListener, new Object[0]);
        MIVICaptureManager.FinalPictureListener finalPictureListener3 = this.mPassedProcessPictureListener;
        if (finalPictureListener3 != null) {
            finalPictureListener3.onImageReceived(resultOutputData);
        }
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void addAll(long j10, String str, o oVar, MIVICaptureManager.FinalPictureListener finalPictureListener, String str2) {
        addParallelTaskData(createKey(str, j10), oVar, str2);
        mListenerLock.lock();
        addListener(j10, str, finalPictureListener, str2);
        mListenerLock.unlock();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void addListener(String str, MIVICaptureManager.FinalPictureListener finalPictureListener, String str2) {
        mListenerLock.lock();
        if (!mListenerMap.containsKey(Integer.valueOf(str.hashCode()))) {
            Log.d(TAG, str2 + "addListener: pictureName: " + str + ", listener: " + finalPictureListener, new Object[0]);
            mListenerMap.put(Integer.valueOf(str.hashCode()), finalPictureListener);
        }
        mListenerLock.unlock();
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void addPassedProcessPictureListener(MIVICaptureManager.FinalPictureListener finalPictureListener) {
        this.mPassedProcessPictureListener = finalPictureListener;
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void clearAllParallelTaskData() {
        synchronized (this.mParallelTaskDataLock) {
            Log.w(TAG, "clearAllParallelTaskData", new Object[0]);
            this.mParallelTaskDataMap.clear();
        }
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void clearAllParallelTaskDataAndSaveTaskByProviderDied() {
        synchronized (this.mParallelTaskDataLock) {
            Log.w(TAG, "clear all ParallelTaskData and SaveTask by provider died.", new Object[0]);
            this.mParallelTaskDataMap.clear();
        }
        D.b().a(MIVICaptureManager.SMALL_REASON_PROVIDER_DIED, true, true);
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void clearPendingEarlyImage() {
        Iterator<Map.Entry<Long, Image>> it = this.mPendingEarlyImage.entrySet().iterator();
        while (it.hasNext()) {
            releaseUnuseEarlyImage(it.next().getKey().longValue());
        }
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public int getListenerMapSize() {
        return mListenerMap.size();
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public o getParallelTaskData(String str, long j10, boolean z4) {
        long jB;
        o oVar;
        if (!MIVISDKConfig.getInstance().isMiuiCamera()) {
            return null;
        }
        synchronized (this.mParallelTaskDataLock) {
            try {
                String strCreateKey = createKey(str, j10);
                String prefix = LogPrefixUtil.getPrefix(str);
                Log.d(TAG, prefix + "getParallelTaskData:  key: " + strCreateKey, new Object[0]);
                synchronized (C0550d3.f281a) {
                    C0550d3.f281a.getClass();
                    jB = C0550d3.a.b(str);
                }
                long jCurrentTimeMillis = jB > 0 ? System.currentTimeMillis() - jB : 0L;
                if (jCurrentTimeMillis < 40000) {
                    judgeWaitIfNull(strCreateKey, z4);
                } else {
                    Log.d(TAG, prefix + "getParallelTaskData: elapsedTime = " + jCurrentTimeMillis + ", dateTaken: " + jB, new Object[0]);
                }
                oVar = this.mParallelTaskDataMap.get(strCreateKey);
                Log.d(TAG, prefix + "getParallelTaskData: return data: " + oVar, new Object[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return oVar;
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public Image getPendingEarlyImage(long j10) {
        return this.mPendingEarlyImage.get(Long.valueOf(j10));
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public String getTaskSize() {
        String str;
        final AtomicInteger atomicInteger = new AtomicInteger();
        synchronized (this.mParallelTaskDataLock) {
            final StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("_");
            this.mParallelTaskDataMap.forEach(new BiConsumer() { // from class: com.xiaomi.camera.mivi.qcom.c
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    MIVICaptureManagerQcomImpl.lambda$getTaskSize$3(atomicInteger, stringBuffer, (String) obj, (o) obj2);
                }
            });
            Locale locale = Locale.ENGLISH;
            str = "{\"mParallelTaskHashMap\": " + (this.mParallelTaskDataMap.size() + stringBuffer.toString()) + ", \"byteSize\": " + atomicInteger.get() + "}";
        }
        return str;
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void handleDSACTimeoutRecords() {
        l.u(Schedulers.io(), new com.android.camera2.compat.theme.custom.mm.top.editor.a(2));
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public boolean hasParallelTaskData() {
        return !this.mParallelTaskDataMap.isEmpty();
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void notifyCaptureCompleted(final String str, final long j10) {
        l.u(MIVISDKConfig.getInstance().getImageProcessScheduler(), new Runnable() { // from class: com.xiaomi.camera.mivi.qcom.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f18485a.lambda$notifyCaptureCompleted$0(str, j10);
            }
        });
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void notifyCaptureFailed(final String str, final long j10, final String str2) {
        l.u(MIVISDKConfig.getInstance().getImageProcessScheduler(), new Runnable() { // from class: com.xiaomi.camera.mivi.qcom.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f18483a.lambda$notifyCaptureFailed$2(str, str2, j10);
            }
        });
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void notifyFinish(ResultOutputData resultOutputData, String str) {
        l.u(MIVISDKConfig.getInstance().getImageProcessScheduler(), new F3.d(2, this, resultOutputData, str));
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void putPendingEarlyImage(Image image) {
        try {
            if (ImagePoolAdapter.isHalPoolImageQueueFull(4)) {
                Log.w(TAG, "putPendingEarlyImage isHalPoolImageQueueFull", new Object[0]);
                Iterator<Map.Entry<Long, Image>> it = this.mPendingEarlyImage.entrySet().iterator();
                while (it.hasNext()) {
                    releaseUnuseEarlyImage(it.next().getKey().longValue());
                }
            }
            Image imageQueueImageToHalPool = ImagePoolAdapter.queueImageToHalPool(image, 4, true);
            if (imageQueueImageToHalPool != null) {
                this.mPendingEarlyImage.put(Long.valueOf(imageQueueImageToHalPool.getTimestamp()), imageQueueImageToHalPool);
                Log.d(TAG, "putPendingEarlyImage: timestamp: " + imageQueueImageToHalPool.getTimestamp() + " size: " + this.mPendingEarlyImage.size(), new Object[0]);
            }
        } catch (Exception e) {
            Log.w(TAG, "putPendingEarlyImage error", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void releaseData(ResultOutputData resultOutputData) {
        if (resultOutputData != null) {
            resultOutputData.clearOutputData();
            releaseData(resultOutputData.getPictureName(), resultOutputData.getFrameNumber());
        }
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void releaseUnuseEarlyImage(long j10) {
        try {
            Image pendingEarlyImage = getPendingEarlyImage(j10);
            this.mPendingEarlyImage.remove(Long.valueOf(j10));
            if (pendingEarlyImage != null) {
                pendingEarlyImage.close();
                ImagePoolAdapter.releaseHalPoolImage(pendingEarlyImage);
                Log.i(TAG, LogPrefixUtil.getPrefix("CAPTURE", 8, null) + "releaseUnuseEarlyImage: timestamp: " + j10 + " size: " + this.mPendingEarlyImage.size(), new Object[0]);
            }
        } catch (Exception e) {
            Log.w(TAG, "releaseUnuseEarlyImage error", e);
        }
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void removePendingEarlyImage(long j10) {
        this.mPendingEarlyImage.remove(Long.valueOf(j10));
        Log.d(TAG, "removePendingEarlyImage: timestamp: " + j10 + " size: " + this.mPendingEarlyImage.size(), new Object[0]);
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    @JacocoIgnore(ignore = false, key = "!isSupportSmallPicCheckInMivi", type = 2)
    public void sendCheckTimeout(boolean z4, long j10) {
        if (MIVISDKConfig.getInstance().isSupportSmallPicCheck() || !this.mWorkThread.isAlive() || this.mHandler == null) {
            return;
        }
        Log.d(TAG, O.b("sendCheckTimeout, reClocked: ", z4), new Object[0]);
        if (z4) {
            this.mHandler.removeMessages(1);
        }
        this.mHandler.sendEmptyMessageDelayed(1, j10 + 40000);
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void setIsLongExp(boolean z4) {
        this.mIsLongExp = z4;
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void releaseData(String str, long j10) {
        MIVICaptureManager.MIVIStatusListener mIVIStatusListener;
        String strCreateKey = createKey(str, j10);
        mListenerMap.remove(Integer.valueOf(strCreateKey.hashCode()));
        if (MIVISDKConfig.getInstance().isMiuiCamera()) {
            synchronized (this.mParallelTaskDataLock) {
                Log.d(TAG, LogPrefixUtil.getPrefix(str) + "releaseData: " + this.mParallelTaskDataMap.remove(strCreateKey) + ", key: " + strCreateKey + ", size: " + this.mParallelTaskDataMap.size() + ", mListenerMap.size = " + mListenerMap.size(), new Object[0]);
            }
            if (hasParallelTaskData() || (mIVIStatusListener = this.mMIVIStatusListener) == null) {
                return;
            }
            mIVIStatusListener.onIdle();
        }
    }

    @Override // com.xiaomi.camera.mivi.MIVICaptureManagerImpl
    public void addListener(long j10, String str, MIVICaptureManager.FinalPictureListener finalPictureListener, String str2) {
        if (finalPictureListener == null) {
            return;
        }
        String strCreateKey = createKey(str, j10);
        mListenerLock.lock();
        Log.d(TAG, str2 + String.format(Locale.ENGLISH, "addListener: key: %s, listener: %s", strCreateKey, finalPictureListener), new Object[0]);
        mListenerMap.put(Integer.valueOf(strCreateKey.hashCode()), finalPictureListener);
        if (mListenerMap.containsKey(Integer.valueOf(str.hashCode()))) {
            Log.d(TAG, B2.g(str2, "addListener: remove FinalPictureListener from mListenerMap ", str), new Object[0]);
            mListenerMap.remove(Integer.valueOf(str.hashCode()));
        }
        mListenerLock.unlock();
    }
}
