package com.iqiyi.android.qigsaw.core.splitload;

import android.text.TextUtils;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.net.URL;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class SplitDexClassLoader extends BaseDexClassLoader {
    private static final String TAG = "SplitDexClassLoader";
    private Set<SplitDexClassLoader> dependenciesLoaders;
    private final String moduleName;

    private SplitDexClassLoader(String str, List<String> list, File file, String str2, List<String> list2, ClassLoader classLoader) throws Throwable {
        super(list == null ? "" : TextUtils.join(File.pathSeparator, list), file, str2, classLoader);
        this.moduleName = str;
        this.dependenciesLoaders = SplitApplicationLoaders.getInstance().getClassLoaders(list2);
        SplitUnKnownFileTypeDexLoader.loadDex(this, list, file);
    }

    public static SplitDexClassLoader create(String str, List<String> list, File file, File file2, List<String> list2) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SplitDexClassLoader splitDexClassLoader = new SplitDexClassLoader(str, list, file, file2 == null ? null : file2.getAbsolutePath(), list2, SplitDexClassLoader.class.getClassLoader());
        SplitLog.d(TAG, "Cost %d ms to load %s code", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), str);
        return splitDexClassLoader;
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Class<?> findClass(String str) throws ClassNotFoundException {
        try {
            return super.findClass(str);
        } catch (ClassNotFoundException e) {
            if (this.dependenciesLoaders != null) {
                Iterator<SplitDexClassLoader> it = this.dependenciesLoaders.iterator();
                while (it.hasNext()) {
                    SplitDexClassLoader next = it.next();
                    try {
                        return next.loadClassItself(str);
                    } catch (ClassNotFoundException unused) {
                        SplitLog.w(TAG, "SplitDexClassLoader: Class %s is not found in %s ClassLoader", str, next.moduleName());
                    }
                }
            }
            throw e;
        }
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public String findLibrary(String str) {
        Set<SplitDexClassLoader> set;
        String strFindLibrary = super.findLibrary(str);
        if (strFindLibrary == null && (set = this.dependenciesLoaders) != null) {
            Iterator<SplitDexClassLoader> it = set.iterator();
            while (it.hasNext() && (strFindLibrary = it.next().findLibrary(str)) == null) {
            }
        }
        return (strFindLibrary == null && (getParent() instanceof BaseDexClassLoader)) ? ((BaseDexClassLoader) getParent()).findLibrary(str) : strFindLibrary;
    }

    public String findLibraryItself(String str) {
        return super.findLibrary(str);
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public URL findResource(String str) {
        Set<SplitDexClassLoader> set;
        URL urlFindResource = super.findResource(str);
        if (urlFindResource == null && (set = this.dependenciesLoaders) != null) {
            Iterator<SplitDexClassLoader> it = set.iterator();
            while (it.hasNext() && (urlFindResource = it.next().findResourceItself(str)) == null) {
            }
        }
        return urlFindResource;
    }

    public URL findResourceItself(String str) {
        return super.findResource(str);
    }

    @Override // dalvik.system.BaseDexClassLoader, java.lang.ClassLoader
    public Enumeration<URL> findResources(String str) {
        Set<SplitDexClassLoader> set;
        Enumeration<URL> enumerationFindResources = super.findResources(str);
        if (enumerationFindResources == null && (set = this.dependenciesLoaders) != null) {
            Iterator<SplitDexClassLoader> it = set.iterator();
            while (it.hasNext() && (enumerationFindResources = it.next().findResourcesItself(str)) == null) {
            }
        }
        return enumerationFindResources;
    }

    public Enumeration<URL> findResourcesItself(String str) {
        return super.findResources(str);
    }

    public Class<?> loadClassItself(String str) throws ClassNotFoundException {
        Class<?> clsFindLoadedClass = findLoadedClass(str);
        return clsFindLoadedClass != null ? clsFindLoadedClass : super.findClass(str);
    }

    public String moduleName() {
        return this.moduleName;
    }
}
