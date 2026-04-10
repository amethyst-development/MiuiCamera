package V3;

import S3.g;
import android.content.ContentValues;
import android.net.Uri;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface S extends S3.a {
    @Deprecated
    static S a() {
        return (S) g.a.f8386a.c(S.class);
    }

    static Optional<S> impl() {
        return g.a.f8386a.d(S.class);
    }

    void K(int i10);

    void Lc(Uri uri);

    void b();

    void c();

    void d();

    void f();

    void g(Uri uri, String str);

    void h();

    void o();

    void setTitle(String str);

    void xh(ContentValues contentValues);
}
