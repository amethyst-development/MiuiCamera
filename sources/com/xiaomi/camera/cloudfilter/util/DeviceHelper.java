package com.xiaomi.camera.cloudfilter.util;

import P9.B;
import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceHelper {
    private static final String[] sLeiCaList = {B.g(-1898253120, "\uf4b2\uf4b5\uf4b9\uf4a9"), B.g(-1898253120, "\uf4a7\uf4af\uf4ab\uf4b5"), B.g(-1898253120, "\uf4a3\uf4a8\uf4a5\uf4ae\uf4a6\uf4a5\uf4ae\uf4a7"), B.g(-1898253120, "\uf4a1\uf4b5\uf4b2\uf4af\uf4b2\uf4a1")};
    private static final String[] sNotLeiCaList = {B.g(-1898253120, "\uf4b2\uf4af\uf4b4\uf4a8\uf4ab\uf4af")};

    private DeviceHelper() {
    }

    public static boolean isLeiCaDevice() {
        String str = Build.DEVICE;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : sLeiCaList) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isNotLeiCaDevice() {
        String str = Build.DEVICE;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : sNotLeiCaList) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
