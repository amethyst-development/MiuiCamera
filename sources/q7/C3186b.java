package q7;

import We.r;
import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import q7.k;
import t7.C3368a;
import v7.C3495a;

/* JADX INFO: renamed from: q7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3186b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static C3186b f27627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static DownloadManager f27628g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k.d f27629a;
    public d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27630c = -1;
    public final HandlerC0386b d;
    public final Context e;

    /* JADX INFO: renamed from: q7.b$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27631a;
        public String b;

        @SuppressLint({"InlinedApi"})
        public static a a(Cursor cursor) {
            try {
                int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_id");
                int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("status");
                int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(com.xiaomi.onetrack.h.b.a.f20279g);
                int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("bytes_so_far");
                int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow("total_size");
                int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow(C3495a.f29122p >= 11 ? "local_filename" : "file_path");
                a aVar = new a();
                cursor.getLong(columnIndexOrThrow);
                aVar.f27631a = cursor.getInt(columnIndexOrThrow2);
                cursor.getInt(columnIndexOrThrow3);
                cursor.getInt(columnIndexOrThrow4);
                cursor.getInt(columnIndexOrThrow5);
                aVar.b = cursor.getString(columnIndexOrThrow6);
                return aVar;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: q7.b$b, reason: collision with other inner class name */
    public class HandlerC0386b extends Handler {
        public HandlerC0386b(Looper looper) {
            super(looper);
        }
    }

    public C3186b(Context context) {
        String str;
        Method method;
        C3495a.b(context);
        Context applicationContext = context.getApplicationContext();
        this.e = applicationContext;
        DownloadManager downloadManager = (DownloadManager) applicationContext.getSystemService("download");
        f27628g = downloadManager;
        if (C3495a.f29122p >= 24) {
            Class cls = Void.TYPE;
            Class[] clsArr = {Boolean.TYPE};
            ConcurrentHashMap concurrentHashMap = v7.f.f29135a;
            try {
                Class<?>[] clsArr2 = t7.c.f28528a;
                str = "(" + t7.c.a(clsArr[0]) + ')' + t7.c.a(cls);
            } catch (Throwable th2) {
                Log.e("MarketManager", th2.toString());
                str = "";
            }
            Object[] objArr = {Boolean.TRUE};
            try {
                C3368a c3368aA = v7.f.a(str);
                if (c3368aA != null && (method = c3368aA.f28526a) != null) {
                    try {
                        method.setAccessible(true);
                        method.invoke(downloadManager, objArr);
                    } catch (IllegalAccessException e) {
                        throw new r(e.getMessage());
                    } catch (InvocationTargetException e2) {
                        throw new r(e2.getMessage());
                    }
                }
            } catch (Throwable th3) {
                Log.e("ReflectUtils", "Exception: " + th3);
            }
        }
        HandlerThread handlerThread = new HandlerThread("Worker Thread");
        handlerThread.start();
        this.d = new HandlerC0386b(handlerThread.getLooper());
    }
}
