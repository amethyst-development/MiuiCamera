package com.xiaomi.milab.videosdk.utils;

import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
public class Device {
    public static final String MODULE = Build.MODEL;
    private static final String VENDOR_QCOM = "qcom";
    private static final boolean IS_VENDOR_QCOM = VENDOR_QCOM.equals(vendorName());
    private static final String VENDOR_MTK = "mediatek";
    private static final boolean IS_VENDOR_MTK = VENDOR_MTK.equals(vendorName());

    public static boolean isMTKPlatform() {
        return IS_VENDOR_MTK;
    }

    public static boolean isQcomPlatform() {
        return IS_VENDOR_QCOM;
    }

    private static String vendorName() {
        String str = Build.HARDWARE;
        return (!str.matches(VENDOR_QCOM) && str.matches("mt[0-9]*")) ? VENDOR_MTK : VENDOR_QCOM;
    }
}
