package v7;

import android.app.DownloadManager;
import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;
import t7.C3368a;
import t7.C3369b;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f29135a = new ConcurrentHashMap();

    static {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public static C3368a a(String str) {
        try {
            String str2 = DownloadManager.class.toString() + "/setAccessFilename/" + str;
            ConcurrentHashMap concurrentHashMap = f29135a;
            C3368a c3368a = (C3368a) concurrentHashMap.get(str2);
            if (c3368a == null) {
                try {
                    try {
                        c3368a = new C3368a(DownloadManager.class.getMethod("setAccessFilename", C3369b.a(str)));
                        concurrentHashMap.put(str2, c3368a);
                    } catch (ClassNotFoundException e) {
                        throw new NoSuchMethodException(e.getMessage());
                    }
                } catch (NoSuchMethodException e2) {
                    throw new NoSuchMethodException(e2.getMessage());
                }
            }
            return c3368a;
        } catch (Throwable th2) {
            Log.e("ReflectUtils", "Exception e: " + th2);
            return null;
        }
    }
}
