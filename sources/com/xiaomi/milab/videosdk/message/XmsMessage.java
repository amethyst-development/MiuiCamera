package com.xiaomi.milab.videosdk.message;

/* JADX INFO: loaded from: classes6.dex */
public class XmsMessage {
    private static final String TAG = "XmsMessage";

    public static native void OnUserCommand(int i10, int i11, int i12, int i13);

    public static void destroy() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void postMessage(int i10, int i11, int i12, int i13) {
        MsgProxy.dispatchMessage(i10, i11, i12, Integer.valueOf(i13));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static void postMessage(int i10, int i11, int i12, Object obj) {
        MsgProxy.dispatchMessage(i10, i11, i12, obj);
    }
}
