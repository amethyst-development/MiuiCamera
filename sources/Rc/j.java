package Rc;

import S3.g;
import android.content.ContentValues;
import android.net.Uri;
import java.util.Optional;

/* JADX INFO: loaded from: classes6.dex */
public interface j extends S3.a {
    static Optional<j> impl() {
        return g.a.f8386a.d(j.class);
    }

    void W();

    void d3();

    void g(Uri uri, String str);

    void hide();

    ContentValues i();

    boolean isShowing();

    void onHibernate();

    void p(ContentValues contentValues);

    void p0();

    void show();
}
