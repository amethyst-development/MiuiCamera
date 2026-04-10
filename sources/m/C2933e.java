package m;

import A.M;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PathMeasure;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.Okio;
import r.C3205g;
import x.AbstractC3610b;
import x.C3611c;

/* JADX INFO: renamed from: m.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2933e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f23917a = new HashMap();

    /* JADX INFO: renamed from: m.e$a */
    public class a implements n<C2932d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f23918a;

        public a(String str) {
            this.f23918a = str;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // m.n
        public final void onResult(C2932d c2932d) {
            C2933e.f23917a.remove(this.f23918a);
        }
    }

    /* JADX INFO: renamed from: m.e$b */
    public class b implements n<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f23919a;

        public b(String str) {
            this.f23919a = str;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // m.n
        public final void onResult(Throwable th2) {
            C2933e.f23917a.remove(this.f23919a);
        }
    }

    /* JADX INFO: renamed from: m.e$c */
    public class c implements Callable<q<C2932d>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C2932d f23920a;

        public c(C2932d c2932d) {
            this.f23920a = c2932d;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.concurrent.Callable
        public final q<C2932d> call() throws Exception {
            return new q<>(this.f23920a);
        }
    }

    public static s<C2932d> a(@Nullable String str, Callable<q<C2932d>> callable) {
        C2932d c2932d = str == null ? null : C3205g.b.f27792a.get(str);
        if (c2932d != null) {
            return new s<>(new c(c2932d));
        }
        HashMap map = f23917a;
        if (str != null && map.containsKey(str)) {
            return (s) map.get(str);
        }
        s<C2932d> sVar = new s<>(callable);
        if (str != null) {
            sVar.b(new a(str));
            sVar.a(new b(str));
            map.put(str, sVar);
        }
        return sVar;
    }

    @WorkerThread
    public static q<C2932d> b(InputStream inputStream, @Nullable String str) {
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStream));
            String[] strArr = AbstractC3610b.e;
            return c(new C3611c(bufferedSourceBuffer), str, true);
        } finally {
            y.g.b(inputStream);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE] complete} */
    public static q c(C3611c c3611c, @Nullable String str, boolean z4) {
        try {
            try {
                C2932d c2932dA = w.t.a(c3611c);
                if (str != null) {
                    C3205g.b.f27792a.put(str, c2932dA);
                }
                q qVar = new q(c2932dA);
                if (z4) {
                    y.g.b(c3611c);
                }
                return qVar;
            } catch (Exception e) {
                q qVar2 = new q((Throwable) e);
                if (z4) {
                    y.g.b(c3611c);
                }
                return qVar2;
            }
        } catch (Throwable th2) {
            if (z4) {
                y.g.b(c3611c);
            }
            throw th2;
        }
    }

    @WorkerThread
    public static q<C2932d> d(Context context, @RawRes int i10) {
        try {
            return b(context.getResources().openRawResource(i10), f(context, i10));
        } catch (Resources.NotFoundException e) {
            return new q<>((Throwable) e);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v25, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    public static q<C2932d> e(ZipInputStream zipInputStream, @Nullable String str) {
        m mVar;
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            C2932d c2932d = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(SplitConstants.DOT_JSON)) {
                    BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(zipInputStream));
                    String[] strArr = AbstractC3610b.e;
                    c2932d = (C2932d) c(new C3611c(bufferedSourceBuffer), null, false).f23988a;
                } else if (name.contains(FUMediaConstants.IMAGE_FORMAT_PNG) || name.contains(".webp")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (c2932d == null) {
                return new q<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Iterator it = c2932d.d.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        mVar = null;
                        break;
                    }
                    mVar = (m) it.next();
                    if (mVar.f23964c.equals(str2)) {
                        break;
                    }
                }
                if (mVar != null) {
                    Bitmap bitmap = (Bitmap) entry.getValue();
                    PathMeasure pathMeasure = y.g.f30220a;
                    int width = bitmap.getWidth();
                    int i10 = mVar.f23963a;
                    int i11 = mVar.b;
                    if (width != i10 || bitmap.getHeight() != i11) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
                        bitmap.recycle();
                        bitmap = bitmapCreateScaledBitmap;
                    }
                    mVar.d = bitmap;
                }
            }
            for (Map.Entry entry2 : c2932d.d.entrySet()) {
                if (((m) entry2.getValue()).d == null) {
                    return new q<>((Throwable) new IllegalStateException("There is no image for ".concat(((m) entry2.getValue()).f23964c)));
                }
            }
            if (str != null) {
                C3205g.b.f27792a.put(str, c2932d);
            }
            return new q<>(c2932d);
        } catch (IOException e) {
            return new q<>((Throwable) e);
        }
    }

    public static String f(Context context, @RawRes int i10) {
        return M.g(new StringBuilder("rawRes"), (context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_", i10);
    }
}
