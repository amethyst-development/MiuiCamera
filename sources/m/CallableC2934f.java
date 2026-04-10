package m;

import android.content.Context;
import androidx.core.util.Pair;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;
import v.C3443b;
import v.C3444c;
import v.EnumC3442a;
import y.C3648c;

/* JADX INFO: renamed from: m.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC2934f implements Callable<q<C2932d>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f23921a;
    public final /* synthetic */ String b;

    public CallableC2934f(Context context, String str) {
        this.f23921a = context;
        this.b = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: F */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: S */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final q<C2932d> call() throws Exception {
        Pair pair;
        q<C2932d> qVarB;
        File file;
        EnumC3442a enumC3442a;
        C3444c c3444c = new C3444c(this.f23921a, this.b);
        EnumC3442a enumC3442a2 = EnumC3442a.ZIP;
        C3443b c3443b = c3444c.b;
        String str = c3443b.b;
        C2932d c2932d = null;
        try {
            Context context = c3443b.f28925a;
            File cacheDir = context.getCacheDir();
            enumC3442a = EnumC3442a.JSON;
            file = new File(cacheDir, C3443b.a(str, enumC3442a, false));
            if (!file.exists()) {
                file = new File(context.getCacheDir(), C3443b.a(str, enumC3442a2, false));
                if (!file.exists()) {
                    file = null;
                }
            }
        } catch (FileNotFoundException unused) {
        }
        if (file == null) {
            pair = null;
        } else {
            FileInputStream fileInputStream = new FileInputStream(file);
            if (file.getAbsolutePath().endsWith(SplitConstants.DOT_ZIP)) {
                enumC3442a = enumC3442a2;
            }
            file.getAbsolutePath();
            C3648c.a();
            pair = new Pair(enumC3442a, fileInputStream);
        }
        if (pair != null) {
            EnumC3442a enumC3442a3 = (EnumC3442a) pair.first;
            InputStream inputStream = (InputStream) pair.second;
            String str2 = c3444c.f28926a;
            if (enumC3442a3 == enumC3442a2) {
                ZipInputStream zipInputStream = new ZipInputStream(inputStream);
                try {
                    qVarB = C2933e.e(zipInputStream, str2);
                } finally {
                    y.g.b(zipInputStream);
                }
            } else {
                qVarB = C2933e.b(inputStream, str2);
            }
            C2932d c2932d2 = qVarB.f23988a;
            if (c2932d2 != null) {
                c2932d = c2932d2;
            }
        }
        if (c2932d != null) {
            return new q<>(c2932d);
        }
        C3648c.a();
        try {
            return c3444c.a();
        } catch (IOException e) {
            return new q<>((Throwable) e);
        }
    }
}
