package I9;

import P9.B;
import We.k;
import We.l;
import android.app.Application;
import com.android.camera.log.Log;
import hf.C2712j;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Application f3735a;

    public static final class a {
    }

    public final Map<String, Object> a() {
        Object objA;
        try {
            Application application = this.f3735a;
            File file = application == null ? null : new File(application.getCacheDir(), B.g(-1898253120, "\uf4a4\uf4a5\uf4a2\uf4b5\uf4a7\uf49f\uf4ad\uf4a9\uf4b6\uf4a9\uf49f\uf4a9\uf4ae\uf4a6\uf4af\uf4ee\uf4aa\uf4b3\uf4af\uf4ae"));
            objA = file != null ? (Map) F9.b.a().fromJson(C2712j.M(file, Cg.a.b)) : null;
        } catch (Throwable th2) {
            objA = l.a(th2);
        }
        Throwable thA = k.a(objA);
        if (thA != null) {
            Log.e("LocalDebugMivi4InfoDataSource", "get local debug mivi info failed\n", thA);
        }
        return (Map) (objA instanceof k.a ? null : objA);
    }
}
