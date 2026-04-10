package com.miui.extravideoxmalgo.xiaomiAlgoInterpolator;

import android.graphics.Bitmap;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.miui.extravideoxmalgo.XiaomiAlgoVideoInterpolatorImp.XiaomiAlgoVideoInterpolatorImp;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class XiaomiVideoInterpolator {
    private static final String TAG = "XiaomiVideoInterpolator";

    @JacocoForceIgnore
    private XiaomiVideoInterpolator() {
    }

    public static boolean doDecodeAndEncodeSyncWithWatermark(int i10, int i11, String str, String str2, int i12, int i13, int i14, long j10, Bitmap bitmap, float[] fArr, boolean z4, boolean z7) {
        String str3;
        final boolean[] zArr = new boolean[1];
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        XiaomiAlgoVideoInterpolatorImp xiaomiAlgoVideoInterpolatorImp = new XiaomiAlgoVideoInterpolatorImp(i10, i11, str, str2, i12, i13, i14, j10, bitmap, fArr, z4, z7);
        xiaomiAlgoVideoInterpolatorImp.setEncodeListener(new EncodeListener() { // from class: com.miui.extravideoxmalgo.xiaomiAlgoInterpolator.XiaomiVideoInterpolator.1
            @Override // com.miui.extravideoxmalgo.xiaomiAlgoInterpolator.EncodeListener
            public void onEncodeFinish() {
                reentrantLock.lock();
                zArr[0] = true;
                try {
                    conditionNewCondition.signal();
                } finally {
                    reentrantLock.unlock();
                }
            }

            @Override // com.miui.extravideoxmalgo.xiaomiAlgoInterpolator.EncodeListener
            @JacocoForceIgnore
            public void onError() {
                reentrantLock.lock();
                zArr[0] = false;
                try {
                    conditionNewCondition.signal();
                } finally {
                    reentrantLock.unlock();
                }
            }
        });
        reentrantLock.lock();
        try {
            try {
                xiaomiAlgoVideoInterpolatorImp.doDecodeAndEncode();
                conditionNewCondition.await();
                reentrantLock.unlock();
                str3 = TAG;
            } catch (Exception e) {
                str3 = TAG;
                Log.w(str3, e);
                zArr[0] = false;
                reentrantLock.unlock();
            }
            Log.d(str3, " return success[0]  =  " + zArr[0], new Object[0]);
            return zArr[0];
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static boolean doXiaomiAlgoDecodeAndEncodeSync(int i10, int i11, String str, String str2, int i12, int i13, int i14, long j10, boolean z4, boolean z7) {
        return doDecodeAndEncodeSyncWithWatermark(i10, i11, str, str2, i12, i13, i14, j10, null, null, z4, z7);
    }
}
