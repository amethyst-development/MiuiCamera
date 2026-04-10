package com.android.camera.panorama;

import V3.E0;
import Wc.a;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class NativeMemoryAllocator {
    public static final String TAG = "NativeMemoryAllocator";

    static {
        try {
            System.loadLibrary("morpho_memory_allocator");
        } catch (UnsatisfiedLinkError e) {
            Log.w(TAG, "can't loadLibrary morpho_memory_allocator", e);
            E0.impl().ifPresent(new a(20));
        }
    }

    @JacocoForceIgnore
    private NativeMemoryAllocator() {
    }

    public static native ByteBuffer allocateBuffer(int i10);

    public static native void freeBuffer(ByteBuffer byteBuffer);

    public static native long getAddress(ByteBuffer byteBuffer);
}
