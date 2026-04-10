package w8;

import Eg.J;
import We.s;
import android.content.res.Resources;
import android.os.Looper;
import android.util.TypedValue;
import androidx.annotation.RestrictTo;
import com.miui.camerainfra.rl.xx.ResourceLoader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import kotlin.jvm.internal.l;
import s8.C3320a;
import s8.d;
import t8.C3370a;

/* JADX INFO: renamed from: w8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3595a {
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final InputStream a(Resources resources, int i10, TypedValue typedValue) {
        l.f(resources, "resources");
        if (resources instanceof d) {
            throw new IllegalArgumentException("Not supported for application use");
        }
        InputStream inputStreamOpenRawResource = typedValue == null ? resources.openRawResource(i10) : resources.openRawResource(i10, typedValue);
        l.c(inputStreamOpenRawResource);
        return C3320a.a(resources).contains(Integer.valueOf(i10)) ? ResourceLoader.a(inputStreamOpenRawResource) : inputStreamOpenRawResource;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[GOTO]}, finally: {[GOTO, THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static File b(InputStream inputStream, String str, int i10) throws C3370a {
        File parentFile;
        if (l.a(Thread.currentThread(), Looper.getMainLooper().getThread())) {
            throw new C3370a("Only the IO thread that get raw resource file");
        }
        String strIntern = (i10 + "_" + str).intern();
        l.e(strIntern, "intern(...)");
        File file = new File(C3320a.f28294c.getCacheDir(), "res_guard/raw/".concat(strIntern));
        synchronized (strIntern) {
            try {
            } catch (Throwable th2) {
                throw th2;
            }
            if (!file.exists()) {
                File parentFile2 = file.getParentFile();
                if ((parentFile2 == null || !parentFile2.exists()) && (parentFile = file.getParentFile()) != null) {
                    parentFile.mkdirs();
                }
                if (file.exists()) {
                    file.delete();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i11 = inputStream.read(bArr);
                        if (i11 == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i11);
                        throw th2;
                    }
                    s sVar = s.f9920a;
                    J.b(fileOutputStream, null);
                } finally {
                }
            }
            s sVar2 = s.f9920a;
        }
        return file;
    }
}
