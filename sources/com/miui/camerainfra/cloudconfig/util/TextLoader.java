package com.miui.camerainfra.cloudconfig.util;

/* JADX INFO: loaded from: classes4.dex */
public class TextLoader {
    static {
        System.loadLibrary("cloud_text_loader");
    }

    public static void a(byte b, byte[] bArr) {
        nativeLoadString(b, bArr);
    }

    private static native void nativeLoadString(byte b, byte[] bArr);
}
