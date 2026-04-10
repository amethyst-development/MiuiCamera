package com.iqiyi.android.qigsaw.core.splitload;

/* JADX INFO: loaded from: classes3.dex */
public class SplitDelegateClassLoaderFactory {
    public static ClassLoader instantiateClassLoader(ClassLoader classLoader) {
        return new SplitDelegateClassloader(classLoader);
    }
}
