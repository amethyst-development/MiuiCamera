package com.faceunity.toolbox.hook;

import We.p;
import android.content.Context;
import com.faceunity.toolbox.file.FUFileUtils;
import com.faceunity.toolbox.utils.FULogger;
import dalvik.system.DexFile;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00012\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00182\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/faceunity/toolbox/hook/FUSoFileUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "dirPath", "LWe/s;", "addCustomSoFiles", "(Landroid/content/Context;Ljava/lang/String;)V", "", "(Landroid/content/Context;)Z", "pathList", "Ljava/io/File;", "customSoDir", "updateNativeLibraryPathElementsP", "(Ljava/lang/Object;Ljava/io/File;)Z", "updateNativeLibraryPathElementsN", "updateNativeLibraryDirectories", "(Ljava/lang/Object;Ljava/io/File;)V", "obj", "getPathList", "(Ljava/lang/Object;)Ljava/lang/Object;", "Ljava/lang/Class;", "cls", "str", "getField", "(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "value", "setField", "(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V", "TAG", "Ljava/lang/String;", "lib_toolbox_release"}, k = 1, mv = {1, 4, 0})
public final class FUSoFileUtils {
    public static final FUSoFileUtils INSTANCE = new FUSoFileUtils();
    private static final String TAG = "KIT_FUSoFileUtils";

    private FUSoFileUtils() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void addCustomSoFiles(Context context, String dirPath) {
        l.g(context, "context");
        l.g(dirPath, "dirPath");
        File dir = context.getDir("libs", 0);
        l.b(dir, "dir");
        String absolutePath = dir.getAbsolutePath();
        l.b(absolutePath, "dir.absolutePath");
        FULogger.i(TAG, "addCustomSoDir dirPath:" + dirPath + "  fileCount:" + FUFileUtils.copyExternalDir(dirPath, absolutePath));
        addCustomSoFiles(context);
    }

    private final Object getField(Object obj, Class<?> cls, String str) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = cls.getDeclaredField(str);
        l.b(declaredField, "cls.getDeclaredField(str)");
        declaredField.setAccessible(true);
        Object obj2 = declaredField.get(obj);
        if (obj2 != null) {
            return obj2;
        }
        l.l();
        throw null;
    }

    private final Object getPathList(Object obj) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException {
        return getField(obj, Class.forName("dalvik.system.BaseDexClassLoader"), "pathList");
    }

    private final void setField(Object obj, Class<?> cls, String str, Object value) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = cls.getDeclaredField(str);
        l.b(declaredField, "cls.getDeclaredField(str)");
        declaredField.setAccessible(true);
        declaredField.set(obj, value);
    }

    private final void updateNativeLibraryDirectories(Object pathList, File customSoDir) {
        try {
            Object field = getField(pathList, pathList.getClass(), "nativeLibraryDirectories");
            if (field == null) {
                throw new p("null cannot be cast to non-null type kotlin.collections.List<java.io.File>");
            }
            List list = (List) field;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (l.a(((File) it.next()).getAbsolutePath(), customSoDir.getAbsolutePath())) {
                    return;
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(customSoDir);
            arrayList.addAll(list);
            setField(pathList, pathList.getClass(), "nativeLibraryDirectories", arrayList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final boolean updateNativeLibraryPathElementsN(Object pathList, File customSoDir) {
        try {
            Object field = getField(pathList, pathList.getClass(), "nativeLibraryPathElements");
            Class<?> cls = Class.forName("dalvik.system.DexPathList$Element");
            Constructor<?> constructor = cls.getConstructor(File.class, Boolean.TYPE, File.class, DexFile.class);
            l.b(constructor, "clazz.getConstructor(Fil…ava, DexFile::class.java)");
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(customSoDir, Boolean.TRUE, null, null);
            if (field == null) {
                throw new p("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            }
            Object objNewInstance2 = Array.newInstance(cls, ((Object[]) field).length + 1);
            l.b(objNewInstance2, "java.lang.reflect.Array.…as Array<Any?>).size + 1)");
            Array.set(objNewInstance2, 0, objNewInstance);
            int length = ((Object[]) field).length + 1;
            for (int i10 = 1; i10 < length; i10++) {
                Array.set(objNewInstance2, i10, ((Object[]) field)[i10 - 1]);
            }
            setField(pathList, pathList.getClass(), "nativeLibraryPathElements", objNewInstance2);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private final boolean updateNativeLibraryPathElementsP(Object pathList, File customSoDir) {
        try {
            Object field = getField(pathList, pathList.getClass(), "nativeLibraryPathElements");
            Class<?> cls = Class.forName("dalvik.system.DexPathList$NativeLibraryElement");
            Constructor<?> constructor = cls.getConstructor(File.class);
            l.b(constructor, "clazz.getConstructor(File::class.java)");
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(customSoDir);
            if (field == null) {
                throw new p("null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            }
            Object objNewInstance2 = Array.newInstance(cls, ((Object[]) field).length + 1);
            l.b(objNewInstance2, "java.lang.reflect.Array.…as Array<Any?>).size + 1)");
            Array.set(objNewInstance2, 0, objNewInstance);
            int length = ((Object[]) field).length + 1;
            for (int i10 = 1; i10 < length; i10++) {
                Array.set(objNewInstance2, i10, ((Object[]) field)[i10 - 1]);
            }
            setField(pathList, pathList.getClass(), "nativeLibraryPathElements", objNewInstance2);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static final boolean addCustomSoFiles(Context context) {
        l.g(context, "context");
        try {
            File customSoDir = context.getDir("libs", 0);
            ClassLoader classLoader = context.getClassLoader();
            if (classLoader != null) {
                FUSoFileUtils fUSoFileUtils = INSTANCE;
                Object pathList = fUSoFileUtils.getPathList((PathClassLoader) classLoader);
                l.b(customSoDir, "customSoDir");
                fUSoFileUtils.updateNativeLibraryDirectories(pathList, customSoDir);
                boolean zUpdateNativeLibraryPathElementsP = fUSoFileUtils.updateNativeLibraryPathElementsP(pathList, customSoDir);
                return !zUpdateNativeLibraryPathElementsP ? fUSoFileUtils.updateNativeLibraryPathElementsN(pathList, customSoDir) : zUpdateNativeLibraryPathElementsP;
            }
            throw new p("null cannot be cast to non-null type dalvik.system.PathClassLoader");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
