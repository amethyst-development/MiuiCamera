package com.android.camera2.compat.theme.custom.mm.friend.utils;

import A.b4;
import Wb.f;
import Xb.G;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.basic.Global;

/* JADX INFO: loaded from: classes2.dex */
public class FriendModeUtils {
    public static final boolean DEBUG = f.c("camera.debug.friendMode", false);
    private static String sHostIP;
    private static String sHostParam;

    private FriendModeUtils() {
    }

    public static String getHostIP() {
        return sHostIP;
    }

    public static String getHostParams() {
        return sHostParam;
    }

    public static void setHostIP(String str) {
        sHostIP = str;
    }

    public static void setHostInitParam(String str) {
        sHostParam = str;
    }

    @JacocoForceIgnore
    public static void showDebugToast(String str) {
        if (DEBUG) {
            G.a();
            b4.e(Global.getApplication(), str, true);
        }
    }
}
