package com.xiaomi.continuity.jni;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class NObject {
    private static final ConcurrentHashMap<Long, WeakReference<NObject>> sNObjMap;
    private long mNDataHandle;

    static {
        System.loadLibrary("micontinuity_sdk");
        setFallbackClassLoader(NObject.class.getClassLoader());
        sNObjMap = new ConcurrentHashMap<>();
    }

    private void attachNData(long j10) {
        this.mNDataHandle = j10;
        sNObjMap.put(Long.valueOf(j10), new WeakReference<>(this));
    }

    private static native void freeNData(long j10);

    private long getNDataHandle() {
        return this.mNDataHandle;
    }

    private static NObject getNObject(long j10) {
        ConcurrentHashMap<Long, WeakReference<NObject>> concurrentHashMap = sNObjMap;
        WeakReference<NObject> weakReference = concurrentHashMap.get(Long.valueOf(j10));
        if (weakReference == null) {
            return null;
        }
        NObject nObject = weakReference.get();
        if (nObject != null) {
            return nObject;
        }
        concurrentHashMap.remove(Long.valueOf(j10));
        return null;
    }

    public static native void setClassLoader(ClassLoader classLoader);

    private static native void setFallbackClassLoader(ClassLoader classLoader);

    public void finalize() throws Throwable {
        super.finalize();
        freeNData(this.mNDataHandle);
        sNObjMap.remove(Long.valueOf(this.mNDataHandle));
        this.mNDataHandle = 0L;
    }
}
