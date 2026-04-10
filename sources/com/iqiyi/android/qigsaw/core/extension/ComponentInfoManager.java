package com.iqiyi.android.qigsaw.core.extension;

import androidx.concurrent.futures.a;
import com.xiaomi.onetrack.util.ab;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
final class ComponentInfoManager {
    private static final String ACTIVITIES_SUFFIX = "_ACTIVITIES";
    private static final String APPLICATION_SUFFIX = "_APPLICATION";
    private static final String CLASS_ComponentInfo = "com.iqiyi.android.qigsaw.core.extension.ComponentInfo";
    private static final String RECEIVERS_SUFFIX = "_RECEIVERS";
    private static final String SERVICES_SUFFIX = "_SERVICES";

    private static Class getComponentInfoClass() throws ClassNotFoundException {
        return Class.forName(CLASS_ComponentInfo);
    }

    public static String[] getSplitActivities(String str) {
        try {
            Field field = getComponentInfoClass().getField(a.g(str, ACTIVITIES_SUFFIX));
            field.setAccessible(true);
            String str2 = (String) field.get(null);
            if (str2 != null) {
                return str2.split(ab.b);
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
        }
        return null;
    }

    public static String getSplitApplication(String str) {
        try {
            Field field = getComponentInfoClass().getField(a.g(str, APPLICATION_SUFFIX));
            field.setAccessible(true);
            return (String) field.get(null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
            return null;
        }
    }

    public static String[] getSplitReceivers(String str) {
        try {
            Field field = getComponentInfoClass().getField(a.g(str, RECEIVERS_SUFFIX));
            field.setAccessible(true);
            String str2 = (String) field.get(null);
            if (str2 != null) {
                return str2.split(ab.b);
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
        }
        return null;
    }

    public static String[] getSplitServices(String str) {
        try {
            Field field = getComponentInfoClass().getField(a.g(str, SERVICES_SUFFIX));
            field.setAccessible(true);
            String str2 = (String) field.get(null);
            if (str2 != null) {
                return str2.split(ab.b);
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
        }
        return null;
    }
}
