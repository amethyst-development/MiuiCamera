package Ih;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    static {
        Pattern.compile("[\\w%+,./=_-]+");
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static void a(InputStream inputStream, File file) {
        try {
            if (file.exists() && !file.delete()) {
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 < 0) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i10);
                    }
                }
                fileOutputStream.flush();
                try {
                    fileOutputStream.getFD().sync();
                } catch (IOException unused) {
                }
                try {
                    fileOutputStream.close();
                } catch (IOException unused2) {
                }
            } finally {
            }
        } catch (IOException unused3) {
        }
    }
}
