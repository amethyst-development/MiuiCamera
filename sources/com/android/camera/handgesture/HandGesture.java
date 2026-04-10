package com.android.camera.handgesture;

import androidx.annotation.Keep;
import com.xiaomi.camera.perftools.memory.loader.NativeMethod;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class HandGesture {
    @NativeMethod
    public final native int detectGesture(byte[] bArr, int i10, int i11, int i12);

    @NativeMethod
    public final native void init(String str);

    @NativeMethod
    public final native void unInit();
}
