package v;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: v.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3443b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f28925a;
    public final String b;

    public C3443b(Context context, String str) {
        this.f28925a = context.getApplicationContext();
        this.b = str;
    }

    public static String a(String str, EnumC3442a enumC3442a, boolean z4) {
        StringBuilder sb2 = new StringBuilder("lottie_cache_");
        sb2.append(str.replaceAll("\\W+", ""));
        String strConcat = enumC3442a.f28924a;
        if (z4) {
            strConcat = ".temp".concat(strConcat);
        }
        sb2.append(strConcat);
        return sb2.toString();
    }

    public final File b(InputStream inputStream, EnumC3442a enumC3442a) throws IOException {
        File file = new File(this.f28925a.getCacheDir(), a(this.b, enumC3442a, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                }
            } catch (Throwable th2) {
                fileOutputStream.close();
                throw th2;
            }
        } finally {
            inputStream.close();
        }
    }
}
