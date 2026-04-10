package Vh;

import A.W;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9458a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public File f9459c;
    public FileOutputStream d;
    public OutputStreamWriter e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9460f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9461g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9462h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f9463i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f9464j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9465k;

    public final void a() {
        a aVar;
        String path;
        if (this.f9459c == null || (aVar = this.f9464j) == null) {
            return;
        }
        aVar.getClass();
        if (this.f9463i < aVar.b) {
            path = null;
        } else {
            File file = this.f9459c;
            Log.d("FileRolloverStrategy", "Start to rollover");
            String str = file.getPath() + NameUtil.PERIOD;
            for (int i10 = aVar.f9457a - 1; i10 > 0; i10--) {
                File file2 = new File(str + i10);
                if (file2.exists()) {
                    StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
                    sbG.append(i10 + 1);
                    file2.renameTo(new File(sbG.toString()));
                }
            }
            file.renameTo(new File(str + 1));
            Log.d("FileRolloverStrategy", "Rollover done");
            path = file.getPath();
        }
        this.f9465k = path;
        if (path != null) {
            b();
        }
    }

    public final synchronized void b() {
        this.f9459c = null;
        this.f9462h = 0;
        this.d = null;
        OutputStreamWriter outputStreamWriter = this.e;
        if (outputStreamWriter != null) {
            try {
                outputStreamWriter.close();
            } catch (IOException unused) {
            }
        }
        this.e = null;
        this.f9463i = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        if (this.f9462h >= 10) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.f9461g <= 30000) {
                return;
            } else {
                this.f9461g = jElapsedRealtime;
            }
        }
        this.f9462h++;
        String strH = this.f9465k;
        if (strH == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f9458a);
            sb2.append("/");
            strH = W.h(sb2, this.b, ".log");
        }
        File file = null;
        if (strH == null) {
            Log.e("FileManager", "Fail to build log path");
        } else {
            File file2 = new File(strH);
            File parentFile = file2.getParentFile();
            if (parentFile == null) {
                if (!file2.exists()) {
                    try {
                        if (!file2.createNewFile() && !file2.exists()) {
                            Log.e("FileManager", "Fail to create LogFile: ".concat(strH));
                        }
                    } catch (IOException e) {
                        Log.e("FileManager", "Fail to create LogFile: ".concat(strH), e);
                    }
                } else if (file2.isFile()) {
                    file = file2;
                } else {
                    Log.e("FileManager", "LogFile is not a file: ".concat(strH));
                }
            } else if (parentFile.exists()) {
                if (!parentFile.isDirectory()) {
                    Log.e("FileManager", "LogDir is not a directory: " + parentFile.getPath());
                }
            } else if (!parentFile.mkdirs() && !parentFile.exists()) {
                Log.e("FileManager", "Fail to create directory: " + parentFile.getPath());
            }
        }
        this.f9459c = file;
        if (file != null) {
            try {
                this.d = new FileOutputStream(this.f9459c, true);
                this.e = new OutputStreamWriter(this.d);
                this.f9462h = 0;
                this.f9463i = this.f9459c.length();
            } catch (FileNotFoundException e2) {
                Log.e("FileManager", "Fail to create writer: " + this.f9459c.getPath(), e2);
            }
        }
    }

    public final synchronized void d(String str) {
        try {
            if (this.e == null) {
                c();
            } else {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (jElapsedRealtime - this.f9460f > 1000) {
                    this.f9460f = jElapsedRealtime;
                    if (!this.f9459c.exists()) {
                        Log.d("FileManager", "Repair writer for log file is missing");
                        b();
                        c();
                    }
                }
            }
            OutputStreamWriter outputStreamWriter = this.e;
            if (outputStreamWriter == null) {
                Log.e("FileManager", "Fail to append log for writer is null");
            } else {
                try {
                    outputStreamWriter.write(str);
                    this.e.flush();
                    this.f9463i += (long) str.length();
                } catch (IOException e) {
                    Log.w("FileManager", "Retry to write log", e);
                    b();
                    c();
                    OutputStreamWriter outputStreamWriter2 = this.e;
                    if (outputStreamWriter2 == null) {
                        Log.e("FileManager", "Fail to append log for writer is null when retry");
                    } else {
                        try {
                            outputStreamWriter2.write(str);
                            this.e.flush();
                            this.f9463i += (long) str.length();
                        } catch (IOException e2) {
                            Log.e("FileManager", "Fail to append log for writer is null when retry", e2);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
