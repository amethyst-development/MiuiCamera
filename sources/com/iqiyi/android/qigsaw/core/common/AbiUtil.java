package com.iqiyi.android.qigsaw.core.common;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class AbiUtil {
    private static List<String> abis = null;
    private static final String armv5 = "armeabi";
    private static final String armv7 = "armeabi-v7a";
    private static final String armv8 = "arm64-v8a";
    private static final String x86 = "x86";
    private static final String x86_64 = "x86_64";

    public static String findBasePrimaryAbi(@Nullable List<String> list) {
        List<String> supportedAbis = getSupportedAbis();
        if (list == null) {
            return supportedAbis.get(0);
        }
        for (String str : supportedAbis) {
            if (list.contains(str)) {
                return str;
            }
        }
        throw new RuntimeException("No supported abi for this device.");
    }

    public static String findSplitPrimaryAbi(@NonNull String str, @NonNull List<String> list) {
        if (list.contains(str)) {
            return str;
        }
        if (str.contains(armv8)) {
            if (list.contains(armv8)) {
                return armv8;
            }
            return null;
        }
        if (str.contains(x86_64)) {
            if (list.contains(x86_64)) {
                return x86_64;
            }
            return null;
        }
        if (str.contains(x86)) {
            if (list.contains(x86)) {
                return x86;
            }
            if (list.contains(armv5)) {
                return armv5;
            }
        } else if (str.contains(armv7)) {
            if (list.contains(armv7)) {
                return armv7;
            }
            if (list.contains(armv5)) {
                return armv5;
            }
        } else if (str.contains(armv5)) {
            if (list.contains(armv5)) {
                return armv5;
            }
            if (getSupportedAbis().contains(armv7) && list.contains(armv7)) {
                return armv7;
            }
        }
        return null;
    }

    private static List<String> getSupportedAbis() {
        List<String> list = abis;
        if (list != null) {
            return list;
        }
        List<String> listAsList = Arrays.asList(Build.SUPPORTED_ABIS);
        abis = listAsList;
        return listAsList;
    }
}
