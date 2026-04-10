package V3;

import S3.g;
import android.content.ContentValues;
import android.net.Uri;
import java.util.Optional;
import p4.C3134a;

/* JADX INFO: loaded from: classes2.dex */
public interface s1 extends S3.a {
    @Deprecated
    static s1 a() {
        return (s1) g.a.f8386a.c(s1.class);
    }

    static Optional<s1> impl() {
        return g.a.f8386a.d(s1.class);
    }

    void F8(boolean z4);

    void Hc();

    boolean K4();

    void b();

    void c();

    void d();

    void f();

    void g(Uri uri, String str);

    void h();

    ContentValues i();

    void o();

    void p(ContentValues contentValues);

    void updateRecordingTime(String str);

    C3134a w();

    void y();

    void z0(com.xiaomi.microfilm.vlogpro.vp.a aVar);
}
