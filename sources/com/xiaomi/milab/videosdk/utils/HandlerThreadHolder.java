package com.xiaomi.milab.videosdk.utils;

import android.os.HandlerThread;
import android.util.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes6.dex */
public class HandlerThreadHolder {
    private static final String TAG = "HandlerThreadHolder";
    private static HandlerThread handlerThread;

    public static synchronized HandlerThread getHandlerThread() {
        try {
            if (handlerThread == null) {
                HandlerThread handlerThread2 = new HandlerThread("HandlerThread");
                handlerThread = handlerThread2;
                handlerThread2.start();
                Log.d(TAG, TtmlNode.START);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return handlerThread;
    }

    public static synchronized void release() {
        if (handlerThread != null) {
            Log.d(TAG, "quit");
            handlerThread.quitSafely();
            handlerThread = null;
        }
    }
}
