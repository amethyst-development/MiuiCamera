package com.iqiyi.android.qigsaw.core.splitload;

import android.os.Build;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class SplitCompatLibraryLoader {
    private static final String TAG = "SplitCompatLibraryLoader";

    public static final class V14 {
        private V14() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void load(ClassLoader classLoader, File file) throws Throwable {
            Object obj = HiddenApiReflection.findField(classLoader, "pathList").get(classLoader);
            Field fieldFindField = HiddenApiReflection.findField(obj, "nativeLibraryDirectories");
            File[] fileArr = (File[]) fieldFindField.get(obj);
            ArrayList arrayList = new ArrayList(fileArr.length + 1);
            arrayList.add(file);
            for (File file2 : fileArr) {
                if (!file.equals(file2)) {
                    arrayList.add(file2);
                }
            }
            fieldFindField.set(obj, arrayList.toArray(new File[0]));
        }
    }

    public static final class V23 {
        private V23() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void load(ClassLoader classLoader, File file) throws Throwable {
            Object obj = HiddenApiReflection.findField(classLoader, "pathList").get(classLoader);
            List arrayList = (List) HiddenApiReflection.findField(obj, "nativeLibraryDirectories").get(obj);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (file.equals((File) it.next())) {
                    it.remove();
                    break;
                }
            }
            arrayList.add(0, file);
            List arrayList2 = (List) HiddenApiReflection.findField(obj, "systemNativeLibraryDirectories").get(obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(2);
            }
            ArrayList arrayList3 = new ArrayList(arrayList2.size() + arrayList.size() + 1);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            HiddenApiReflection.findField(obj, "nativeLibraryPathElements").set(obj, (Object[]) HiddenApiReflection.findMethod(obj, "makePathElements", (Class<?>[]) new Class[]{List.class, File.class, List.class}).invoke(obj, arrayList3, null, new ArrayList()));
        }
    }

    public static final class V25 {
        private V25() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void load(ClassLoader classLoader, File file) throws Throwable {
            Object obj = HiddenApiReflection.findField(classLoader, "pathList").get(classLoader);
            List arrayList = (List) HiddenApiReflection.findField(obj, "nativeLibraryDirectories").get(obj);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (file.equals((File) it.next())) {
                    it.remove();
                    break;
                }
            }
            arrayList.add(0, file);
            List arrayList2 = (List) HiddenApiReflection.findField(obj, "systemNativeLibraryDirectories").get(obj);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList(2);
            }
            ArrayList arrayList3 = new ArrayList(arrayList2.size() + arrayList.size() + 1);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            HiddenApiReflection.findField(obj, "nativeLibraryPathElements").set(obj, (Object[]) HiddenApiReflection.findMethod(obj, "makePathElements", (Class<?>[]) new Class[]{List.class}).invoke(obj, arrayList3));
        }
    }

    public static void load(ClassLoader classLoader, File file) throws Throwable {
        if (file == null || !file.exists()) {
            SplitLog.e(TAG, "load, folder %s is illegal", file);
            return;
        }
        try {
            V25.load(classLoader, file);
        } catch (Throwable th2) {
            SplitLog.e(TAG, "load, v25 fail, sdk: %d, error: %s, try to fallback to V23", Integer.valueOf(Build.VERSION.SDK_INT), th2.getMessage());
            V23.load(classLoader, file);
        }
    }
}
