package Yh;

import K2.j;
import android.os.Process;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f10399a;

    static {
        String strA;
        int iMyPid = Process.myPid();
        Locale locale = Locale.US;
        String strG = j.g(iMyPid, "/proc/", "/cmdline");
        try {
            strA = a(strG);
            int iIndexOf = strA.indexOf(0);
            if (iIndexOf >= 0) {
                strA = strA.substring(0, iIndexOf);
            }
        } catch (IOException e) {
            Log.e("Config", "Fail to read cmdline: ".concat(strG), e);
            strA = null;
        }
        f10399a = strA;
    }

    public static String a(String str) throws Throwable {
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, "r");
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((int) randomAccessFile2.length());
                byte[] bArr = new byte[8192];
                while (true) {
                    int i10 = randomAccessFile2.read(bArr);
                    if (i10 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    randomAccessFile2.close();
                } catch (IOException unused) {
                }
                return new String(byteArray, Charset.forName("UTF-8"));
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = randomAccessFile2;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
