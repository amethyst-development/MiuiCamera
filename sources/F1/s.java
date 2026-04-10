package F1;

import android.util.Size;
import java.io.File;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2630a = androidx.concurrent.futures.a.g(X.g.f9968a, "instantPhoto/");
    public static final Size b = new Size(1040, 1560);

    public static final boolean a() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return C3594c.c() && C3294f.t() && !Q1.e.c().d();
    }

    public static final double b(String filePath) {
        kotlin.jvm.internal.l.f(filePath, "filePath");
        return Ti.b.j(Xb.t.f(new File(filePath)), Xb.D.f10109a);
    }
}
