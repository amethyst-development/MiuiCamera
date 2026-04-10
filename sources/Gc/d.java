package Gc;

import S3.g;
import android.content.ContentValues;
import android.net.Uri;
import d0.k;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface d extends S3.a {
    @Deprecated
    static d a() {
        return (d) g.a.f8386a.c(d.class);
    }

    List<k> Wc();

    void g(Uri uri, String str);

    void gh(ContentValues contentValues, List<k> list, String str);

    void hide();

    ContentValues i();

    boolean isShowing();

    void onHibernate();

    void p0();

    void show();
}
