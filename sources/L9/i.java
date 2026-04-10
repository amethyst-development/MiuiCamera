package L9;

import A.B2;
import A.X;
import A3.C0690h1;
import A3.C0736w;
import L0.C0920l;
import Xe.u;
import android.content.Context;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import n9.C3012E;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AtomicInteger f4835a;
    public static List<K9.a> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static AtomicLong f4836c;
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final AtomicBoolean e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final OkHttpClient f4837f = new OkHttpClient();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Boolean f4838g = Boolean.TRUE;

    public class a implements b<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f4839a;
        public final /* synthetic */ int b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(Context context, int i10) {
            this.f4839a = context;
            this.b = i10;
        }

        @Override // L9.i.b
        public final void a(Serializable serializable) {
            Boolean bool = (Boolean) serializable;
            boolean zBooleanValue = bool.booleanValue();
            Context context = this.f4839a;
            if (!zBooleanValue) {
                int i10 = this.b;
                if (i10 < 3) {
                    i.e(context, i10 + 1);
                    return;
                } else {
                    Log.d("CloudWmUtils", "downloadCloudWatermarks failed after 3 times", new Object[0]);
                    return;
                }
            }
            if (i.c(context, "watermarks/", "")) {
                Log.d("CloudWmUtils", "downloadCloudWatermarks Success: " + bool, new Object[0]);
                try {
                    File file = i.f4838g.booleanValue() ? new File(context.getExternalFilesDir(null), "watermark") : new File(context.getFilesDir(), "watermark");
                    i.a(file, C3012E.f26697j.toFile());
                    i.b(file);
                } catch (IOException unused) {
                    Log.d("CloudWmUtils", "saveFail: ", new Object[0]);
                }
                i.d();
                C3012E c3012e = C3012E.f26691a;
                C3012E.o(true);
                Ag.a.l("WmManager", "notifyDataChange: ");
                C3012E.f26701n = true;
            }
        }
    }

    public interface b<T> {
        void a(Serializable serializable);
    }

    public static void a(File file, File file2) throws IOException {
        if (!file2.exists() && !file2.mkdirs()) {
            throw new IOException(Mf.f.e(file2, new StringBuilder("Failed to create directory: ")));
        }
        Log.d("CloudWmUtils", "copyFolderRecursively: ", new Object[0]);
        for (File file3 : file.listFiles()) {
            if (file3.isDirectory()) {
                a(file3, new File(file2, file3.getName()));
            } else {
                File file4 = new File(file2, file3.getName());
                try {
                    FileInputStream fileInputStream = new FileInputStream(file3);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file4);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i10 = fileInputStream.read(bArr);
                                if (i10 <= 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i10);
                                }
                            }
                            fileOutputStream.close();
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (Throwable th4) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                } catch (IOException e2) {
                    Log.d("CloudWmUtils", X.h(e2, new StringBuilder("copyFolderRecursively: ")), new Object[0]);
                }
            }
        }
    }

    public static void b(File file) {
        File[] fileArrListFiles;
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    b(file2);
                } else if (!file2.delete()) {
                    Log.d("CloudWmUtils", Mf.f.e(file2, new StringBuilder("文件删除失败: ")), new Object[0]);
                    return;
                }
            }
        }
        file.delete();
    }

    public static boolean c(Context context, String str, String str2) {
        File file = f4838g.booleanValue() ? new File(context.getExternalFilesDir(null), B2.g(str, "/", str2)) : new File(context.getFilesDir(), B2.g(str, "/", str2));
        return file.exists() && file.isDirectory();
    }

    public static void d() {
        C3012E c3012e = C3012E.f26691a;
        List<K9.a> list = b;
        ArrayList arrayList = new ArrayList();
        list.forEach(new C0690h1(arrayList, 4));
        C3012E.f26699l.a();
        if (arrayList.isEmpty()) {
            return;
        }
        C3012E.f26693f.b(u.a0(arrayList, ab.b, null, null, null, 62));
        Ag.a.l("WmManager", "saveCurrentWatermarkList: " + arrayList);
    }

    public static void e(Context context, int i10) {
        if (c(context, "watermarks/", "")) {
            if (f4838g.booleanValue()) {
                b(new File(context.getExternalFilesDir(null), "watermark"));
            } else {
                b(new File(context.getFilesDir(), "watermark"));
            }
            a aVar = new a(context, i10);
            f4835a = new AtomicInteger(0);
            b.forEach(new C0736w(context, 4));
            e.set(false);
            b.forEach(new C0920l(1, context, aVar));
        }
    }
}
