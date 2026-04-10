package com.xiaomi.fenshen;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class Utils {
    private static final String TAG = "Utils";
    private static Class<?> mClassType;
    private static Method mGetMethod;

    public static String get(String str) {
        init();
        try {
            return (String) mGetMethod.invoke(mClassType, str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static void init() {
        try {
            if (mClassType == null) {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                mClassType = cls;
                mGetMethod = cls.getDeclaredMethod("get", String.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
