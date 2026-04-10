package com.xiaomi.camera.perftools.memory.loader;

import Hg.g;
import android.util.Log;
import androidx.annotation.Keep;
import dalvik.system.DelegateLastClassLoader;
import dalvik.system.PathClassLoader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class CamLibLoader {
    private static final Map<String, a> LIBS = new HashMap();
    private static final String LIB_NAME = "camera_memory_util_jni";
    private static final String TAG = "CamLibLoader";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f18549a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ReentrantLock f18550c = new ReentrantLock(true);
        public int b = 0;

        public a(String str) {
            this.f18549a = str;
        }
    }

    static {
        System.loadLibrary(LIB_NAME);
    }

    private CamLibLoader() {
    }

    private static native int closeLibrary(String str);

    private static String findLibrary(String str) {
        ClassLoader classLoader = CamLibLoader.class.getClassLoader();
        if (classLoader == null) {
            Log.e(TAG, "class loader is null");
            return null;
        }
        try {
            Method declaredMethod = ClassLoader.class.getDeclaredMethod("findLibrary", String.class);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(classLoader, str);
            String str2 = objInvoke != null ? (String) objInvoke : null;
            return (str2 == null && (classLoader.getClass() == PathClassLoader.class || classLoader.getClass() == DelegateLastClassLoader.class)) ? System.mapLibraryName(str) : str2;
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            Log.e(TAG, "findLibrary fail: " + e);
            return null;
        }
    }

    public static synchronized boolean isLibLoaded(String str) {
        return LIBS.containsKey(str);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[INVOKE]}, finally: {[INVOKE, INVOKE, IF] complete} */
    public static void loadLibrary(String str, Class<?>... clsArr) {
        Map<String, a> map;
        a aVar;
        String strFindLibrary;
        ReentrantLock reentrantLock;
        boolean zIsHeldByCurrentThread;
        if (str == null) {
            throw new NullPointerException("libSimpleName can't be null");
        }
        synchronized (CamLibLoader.class) {
            try {
                map = LIBS;
                aVar = map.get(str);
                if (aVar == null && (strFindLibrary = findLibrary(str)) != null) {
                    aVar = new a(strFindLibrary);
                    map.put(str, aVar);
                } else {
                    if (aVar == null) {
                        Locale locale = Locale.ENGLISH;
                        throw new UnsatisfiedLinkError("find library fail: ".concat(str));
                    }
                    strFindLibrary = aVar.f18549a;
                }
                reentrantLock = aVar.f18550c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        try {
            reentrantLock.lock();
            int i10 = aVar.b;
            if (i10 > 0) {
                aVar.b = i10 + 1;
                if (zIsHeldByCurrentThread) {
                    return;
                } else {
                    return;
                }
            }
            long jLoadLibraryImpl = loadLibraryImpl(strFindLibrary, clsArr);
            synchronized (CamLibLoader.class) {
                if (jLoadLibraryImpl == 0) {
                    map.remove(str);
                    Locale locale2 = Locale.ENGLISH;
                    throw new UnsatisfiedLinkError("native load library fail: ".concat(str));
                }
                aVar.b = 1;
                map.put(str, aVar);
            }
            if (reentrantLock.isHeldByCurrentThread()) {
                reentrantLock.unlock();
            }
        } finally {
            if (reentrantLock.isHeldByCurrentThread()) {
                reentrantLock.unlock();
            }
        }
    }

    private static long loadLibraryImpl(String str, Class<?>... clsArr) {
        ArrayList arrayList = new ArrayList();
        for (Class<?> cls : clsArr) {
            arrayList.add(cls.getName().replace(NameUtil.PERIOD, '/'));
        }
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> cls2 : clsArr) {
            Method[] declaredMethods = cls2.getDeclaredMethods();
            ArrayList arrayList3 = new ArrayList();
            for (Method method : declaredMethods) {
                if (method.getAnnotation(NativeMethod.class) != null) {
                    StringBuilder sb2 = new StringBuilder("(");
                    for (Class<?> cls3 : method.getParameterTypes()) {
                        sb2.append(g.p(cls3.getTypeName()));
                    }
                    sb2.append(')');
                    sb2.append(g.p(method.getReturnType().getTypeName()));
                    String string = sb2.toString();
                    arrayList3.add(method.getName());
                    arrayList3.add(string);
                }
            }
            String[] strArr2 = new String[arrayList3.size()];
            arrayList3.toArray(strArr2);
            arrayList2.add(strArr2);
        }
        String[][] strArr3 = new String[arrayList2.size()][];
        arrayList2.toArray(strArr3);
        return openLibrary(str, strArr, strArr3);
    }

    private static native long openLibrary(String str, String[] strArr, String[][] strArr2);

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, INVOKE, IF, INVOKE] complete} */
    public static void unloadLibrary(String str) {
        synchronized (CamLibLoader.class) {
            try {
                Map<String, a> map = LIBS;
                a aVar = map.get(str);
                if (aVar == null) {
                    return;
                }
                String str2 = aVar.f18549a;
                ReentrantLock reentrantLock = aVar.f18550c;
                try {
                    reentrantLock.lock();
                    int i10 = aVar.b;
                    if (i10 > 1) {
                        aVar.b = i10 - 1;
                        if (reentrantLock.isHeldByCurrentThread()) {
                            reentrantLock.unlock();
                            return;
                        }
                        return;
                    }
                    if (i10 == 0) {
                        if (reentrantLock.isHeldByCurrentThread()) {
                            reentrantLock.unlock();
                            return;
                        }
                        return;
                    }
                    if (unloadLibraryImpl(str2) == 0) {
                        aVar.b = 0;
                        synchronized (CamLibLoader.class) {
                            map.remove(str);
                        }
                    } else {
                        Log.e(TAG, "unload library fail: " + aVar.f18549a);
                    }
                } finally {
                    if (reentrantLock.isHeldByCurrentThread()) {
                        reentrantLock.unlock();
                    }
                }
            } finally {
            }
        }
    }

    private static int unloadLibraryImpl(String str) {
        return closeLibrary(str);
    }
}
