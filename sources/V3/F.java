package V3;

import S3.g;
import android.content.ContentValues;
import android.net.Uri;
import p4.C3134a;

/* JADX INFO: loaded from: classes2.dex */
public interface F extends S3.a {
    @Deprecated
    static F a() {
        return (F) g.a.f8386a.c(F.class);
    }

    void I(int i10, boolean z4);

    void N(boolean z4);

    void U(Uri uri);

    void Wf();

    void X5();

    void ad(C3134a c3134a);

    void b();

    void b0(boolean z4);

    void c();

    boolean canSnap();

    void d();

    boolean isAdded();

    boolean jd();

    C3134a ld();

    void n0(ContentValues contentValues);

    void onBackPressed();
}
