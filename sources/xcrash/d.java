package xcrash;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final d f30113i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30114a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30115c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AtomicInteger f30118h;

    public class a implements FilenameFilter {
        public a() {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            d.this.getClass();
            if (str.startsWith("placeholder_")) {
                d dVar = d.f30113i;
                if (str.endsWith(".dirty.xcrash")) {
                    return true;
                }
            }
            return false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d.this.c();
        }
    }

    public class c extends TimerTask {
        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            d.this.c();
        }
    }

    /* JADX INFO: renamed from: xcrash.d$d, reason: collision with other inner class name */
    public class C0447d implements FilenameFilter {
        public C0447d() {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            d.this.getClass();
            if (str.startsWith("placeholder_")) {
                d dVar = d.f30113i;
                if (str.endsWith(".clean.xcrash")) {
                    return true;
                }
            }
            return false;
        }
    }

    public class e implements FilenameFilter {
        public e() {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            d.this.getClass();
            if (str.startsWith("placeholder_")) {
                d dVar = d.f30113i;
                if (str.endsWith(".clean.xcrash")) {
                    return true;
                }
            }
            return false;
        }
    }

    public class f implements FilenameFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f30124a;

        public f(String str) {
            this.f30124a = str;
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("tombstone_") && str.endsWith(this.f30124a);
        }
    }

    public class g implements Comparator<File> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(File file, File file2) {
            return file.getName().compareTo(file2.getName());
        }
    }

    public class h implements FilenameFilter {
        public h() {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            d.this.getClass();
            if (str.startsWith("placeholder_")) {
                d dVar = d.f30113i;
                if (str.endsWith(".clean.xcrash")) {
                    return true;
                }
            }
            return false;
        }
    }

    public class i implements FilenameFilter {
        public i() {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            d.this.getClass();
            if (str.startsWith("placeholder_")) {
                d dVar = d.f30113i;
                if (str.endsWith(".dirty.xcrash")) {
                    return true;
                }
            }
            return false;
        }
    }

    public class j implements FilenameFilter {
        public j() {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            d.this.getClass();
            if (str.startsWith("placeholder_")) {
                d dVar = d.f30113i;
                if (str.endsWith(".clean.xcrash")) {
                    return true;
                }
            }
            return false;
        }
    }

    static {
        d dVar = new d();
        dVar.f30114a = null;
        dVar.b = 0;
        dVar.f30115c = 0;
        dVar.d = 0;
        dVar.e = 0;
        dVar.f30116f = 0;
        dVar.f30117g = 0;
        dVar.f30118h = new AtomicInteger();
        f30113i = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(File file) throws Throwable {
        boolean zRenameTo = false;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    byte[] bArr = new byte[1024];
                    Arrays.fill(bArr, (byte) 0);
                    long j10 = this.f30116f;
                    long length = file.length();
                    if (length > this.f30116f * 1024) {
                        j10 = length / 1024;
                        if (length % 1024 != 0) {
                            j10++;
                        }
                    }
                    FileOutputStream fileOutputStream2 = new FileOutputStream(file.getAbsoluteFile(), false);
                    int i10 = 0;
                    while (i10 < j10) {
                        i10++;
                        if (i10 == j10) {
                            try {
                                if (length % 1024 != 0) {
                                    fileOutputStream2.write(bArr, 0, (int) (length % 1024));
                                }
                            } catch (Exception e2) {
                                e = e2;
                                fileOutputStream = fileOutputStream2;
                                ((Ae.b) XCrash.d).getClass();
                                Log.e("xcrash", "FileManager cleanTheDirtyFile failed", e);
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (!zRenameTo) {
                                }
                                return zRenameTo;
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream = fileOutputStream2;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (Exception unused) {
                                    }
                                }
                                throw th;
                            }
                        }
                        fileOutputStream2.write(bArr);
                    }
                    fileOutputStream2.flush();
                    Locale locale = Locale.US;
                    String str = this.f30114a;
                    long time = new Date().getTime() * 1000;
                    AtomicInteger atomicInteger = this.f30118h;
                    int iIncrementAndGet = atomicInteger.incrementAndGet();
                    if (iIncrementAndGet >= 999) {
                        atomicInteger.set(0);
                    }
                    zRenameTo = file.renameTo(new File(String.format(locale, "%s/%s_%020d%s", str, "placeholder", Long.valueOf(time + ((long) iIncrementAndGet)), ".clean.xcrash")));
                    fileOutputStream2.close();
                } catch (Exception unused2) {
                }
            } catch (Exception e4) {
                e = e4;
            }
            if (!zRenameTo) {
                try {
                    file.delete();
                } catch (Exception unused3) {
                }
            }
            return zRenameTo;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final File b(String str) {
        String str2 = this.f30114a;
        if (str2 == null || !xcrash.i.a(str2)) {
            return null;
        }
        File file = new File(str);
        File[] fileArrListFiles = new File(this.f30114a).listFiles(new C0447d());
        if (fileArrListFiles != null) {
            for (int length = fileArrListFiles.length; length > 0; length--) {
                File file2 = fileArrListFiles[length - 1];
                try {
                } catch (Exception e2) {
                    ((Ae.b) XCrash.d).getClass();
                    Log.e("xcrash", "FileManager createLogFile by renameTo failed", e2);
                }
                if (file2.renameTo(file)) {
                    return file;
                }
                file2.delete();
            }
        }
        try {
            if (file.createNewFile()) {
                return file;
            }
            ((Ae.b) XCrash.d).getClass();
            Log.e("xcrash", "FileManager createLogFile by createNewFile failed, file already exists");
            return null;
        } catch (Exception e4) {
            ((Ae.b) XCrash.d).getClass();
            Log.e("xcrash", "FileManager createLogFile by createNewFile failed", e4);
            return null;
        }
    }

    public final void c() {
        if (xcrash.i.a(this.f30114a)) {
            File file = new File(this.f30114a);
            try {
                e(file, ".native.xcrash", this.f30115c);
                e(file, ".java.xcrash", this.b);
                e(file, ".anr.xcrash", this.d);
                e(file, ".trace.xcrash", 1);
            } catch (Exception e2) {
                ((Ae.b) XCrash.d).getClass();
                Log.e("xcrash", "FileManager doMaintainTombstone failed", e2);
            }
            try {
                d(file);
            } catch (Exception e4) {
                ((Ae.b) XCrash.d).getClass();
                Log.e("xcrash", "FileManager doMaintainPlaceholder failed", e4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0088 A[LOOP:0: B:9:0x001f->B:32:0x0088, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x008f A[EDGE_INSN: B:59:0x008f->B:34:0x008f BREAK  A[LOOP:0: B:9:0x001f->B:32:0x0088], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(File file) {
        File[] fileArrListFiles;
        File[] fileArr;
        File[] fileArr2;
        File[] fileArrListFiles2;
        File[] fileArrListFiles3;
        File[] fileArrListFiles4 = file.listFiles(new h());
        if (fileArrListFiles4 == null || (fileArrListFiles = file.listFiles(new i())) == null) {
            return;
        }
        int length = fileArrListFiles4.length;
        int length2 = fileArrListFiles.length;
        int i10 = 0;
        while (true) {
            if (length >= this.e) {
                fileArr = fileArrListFiles4;
                fileArr2 = fileArrListFiles;
                break;
            }
            if (length2 > 0) {
                if (a(fileArrListFiles[length2 - 1])) {
                    length++;
                }
                length2--;
            } else {
                try {
                    Locale locale = Locale.US;
                    String str = this.f30114a;
                    long time = new Date().getTime() * 1000;
                    AtomicInteger atomicInteger = this.f30118h;
                    int iIncrementAndGet = atomicInteger.incrementAndGet();
                    fileArr = fileArrListFiles4;
                    if (iIncrementAndGet >= 999) {
                        try {
                            atomicInteger.set(0);
                        } catch (Exception unused) {
                            fileArr2 = fileArrListFiles;
                        }
                    }
                    fileArr2 = fileArrListFiles;
                    try {
                        File file2 = new File(String.format(locale, "%s/%s_%020d%s", str, "placeholder", Long.valueOf(time + ((long) iIncrementAndGet)), ".dirty.xcrash"));
                        if (file2.createNewFile() && a(file2)) {
                            length++;
                        }
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    fileArr = fileArrListFiles4;
                }
                i10++;
                if (i10 <= this.e * 2) {
                    break;
                }
                fileArrListFiles = fileArr2;
                fileArrListFiles4 = fileArr;
            }
            fileArr = fileArrListFiles4;
            fileArr2 = fileArrListFiles;
            i10++;
            if (i10 <= this.e * 2) {
            }
        }
        if (i10 > 0) {
            fileArrListFiles3 = file.listFiles(new j());
            fileArrListFiles2 = file.listFiles(new a());
        } else {
            fileArrListFiles2 = fileArr2;
            fileArrListFiles3 = fileArr;
        }
        if (fileArrListFiles3 != null && fileArrListFiles3.length > this.e) {
            for (int i11 = 0; i11 < fileArrListFiles3.length - this.e; i11++) {
                fileArrListFiles3[i11].delete();
            }
        }
        if (fileArrListFiles2 != null) {
            for (File file3 : fileArrListFiles2) {
                file3.delete();
            }
        }
    }

    public final boolean e(File file, String str, int i10) {
        File[] fileArrListFiles = file.listFiles(new f(str));
        boolean z4 = true;
        if (fileArrListFiles != null && fileArrListFiles.length > i10) {
            if (i10 > 0) {
                Arrays.sort(fileArrListFiles, new g());
            }
            for (int i11 = 0; i11 < fileArrListFiles.length - i10; i11++) {
                if (!h(fileArrListFiles[i11])) {
                    z4 = false;
                }
            }
        }
        return z4;
    }

    public final void f(String str, int i10, int i11, int i12, int i13, int i14, int i15) {
        File[] fileArrListFiles;
        this.f30114a = str;
        this.b = i10;
        this.f30115c = i11;
        this.d = i12;
        this.e = i13;
        this.f30116f = i14;
        this.f30117g = i15;
        try {
            File file = new File(str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        String name = file2.getName();
                        if (!name.startsWith("tombstone_")) {
                            if (name.startsWith("placeholder_")) {
                                if (name.endsWith(".clean.xcrash")) {
                                    i20++;
                                } else if (name.endsWith(".dirty.xcrash")) {
                                    i21++;
                                }
                            }
                        } else if (name.endsWith(".java.xcrash")) {
                            i16++;
                        } else if (name.endsWith(".native.xcrash")) {
                            i17++;
                        } else if (name.endsWith(".anr.xcrash")) {
                            i18++;
                        } else if (name.endsWith(".trace.xcrash")) {
                            i19++;
                        }
                    }
                }
                int i22 = this.b;
                if (i16 <= i22 && i17 <= this.f30115c && i18 <= this.d && i19 <= 1 && i20 == this.e && i21 == 0) {
                    this.f30117g = -1;
                    return;
                }
                if (i16 <= i22 + 10) {
                    int i23 = this.f30115c;
                    if (i17 <= i23 + 10) {
                        int i24 = this.d;
                        if (i18 <= i24 + 10 && i19 <= 11) {
                            int i25 = this.e;
                            if (i20 <= i25 + 10 && i21 <= 10) {
                                if (i16 > i22 || i17 > i23 || i18 > i24 || i19 > 1 || i20 > i25 || i21 > 0) {
                                    this.f30117g = 0;
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
                c();
                this.f30117g = -1;
            }
        } catch (Exception e2) {
            ((Ae.b) XCrash.d).getClass();
            Log.e("xcrash", "FileManager init failed", e2);
        }
    }

    public final void g() {
        int i10;
        if (this.f30114a == null || (i10 = this.f30117g) < 0) {
            return;
        }
        try {
            if (i10 == 0) {
                new Thread(new b(), "xcrash_file_mgr").start();
            } else {
                new Timer("xcrash_file_mgr").schedule(new c(), this.f30117g);
            }
        } catch (Exception e2) {
            ((Ae.b) XCrash.d).getClass();
            Log.e("xcrash", "FileManager maintain start failed", e2);
        }
    }

    public final boolean h(File file) {
        if (file == null) {
            return false;
        }
        if (this.f30114a == null || this.e <= 0) {
            try {
                return file.delete();
            } catch (Exception unused) {
                return false;
            }
        }
        try {
            File[] fileArrListFiles = new File(this.f30114a).listFiles(new e());
            if (fileArrListFiles != null && fileArrListFiles.length >= this.e) {
                try {
                    return file.delete();
                } catch (Exception unused2) {
                    return false;
                }
            }
            Locale locale = Locale.US;
            String str = this.f30114a;
            long time = new Date().getTime() * 1000;
            AtomicInteger atomicInteger = this.f30118h;
            int iIncrementAndGet = atomicInteger.incrementAndGet();
            if (iIncrementAndGet >= 999) {
                atomicInteger.set(0);
            }
            File file2 = new File(String.format(locale, "%s/%s_%020d%s", str, "placeholder", Long.valueOf(time + ((long) iIncrementAndGet)), ".dirty.xcrash"));
            if (file.renameTo(file2)) {
                return a(file2);
            }
            try {
                return file.delete();
            } catch (Exception unused3) {
                return false;
            }
        } catch (Exception e2) {
            ((Ae.b) XCrash.d).getClass();
            Log.e("xcrash", "FileManager recycleLogFile failed", e2);
            try {
                return file.delete();
            } catch (Exception unused4) {
                return false;
            }
        }
    }
}
