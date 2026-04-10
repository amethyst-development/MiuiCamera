package ob;

import android.util.Log;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f27165a;

    public interface a {
        void a(String str);

        void b();

        void c();

        void d(int i10, String str, byte[] bArr);

        void e();
    }

    public static String a(long j10) {
        if (j10 >= 100000) {
            return String.format(Locale.US, "%.2f MB", Float.valueOf((j10 / 1000.0f) / 1000.0f));
        }
        if (j10 >= 100) {
            return String.format(Locale.US, "%.1f KB", Float.valueOf(j10 / 1000.0f));
        }
        Locale locale = Locale.US;
        return j10 + " B";
    }

    public static byte[] b(int i10) {
        return new byte[]{(byte) ((i10 >> 24) & 255), (byte) ((i10 >> 16) & 255), (byte) ((i10 >> 8) & 255), (byte) (i10 & 255)};
    }

    public static int c(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = new byte[4];
        if (bufferedInputStream.read(bArr) == -1) {
            boolean z4 = t.f27213a;
            Log.println(5, "FileChannel", "readInteger -1");
        }
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            i10 += (bArr[i11] & 255) << ((3 - i11) * 8);
        }
        return i10;
    }
}
