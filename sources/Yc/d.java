package Yc;

import S3.g;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.StringRes;

/* JADX INFO: loaded from: classes6.dex */
public interface d extends S3.a {
    @Deprecated
    static d a() {
        return (d) g.a.f8386a.c(d.class);
    }

    void Ag();

    void Fe(int i10, @StringRes int i11, long j10);

    void N0(int i10, String str);

    void N4();

    Bitmap O4();

    String Xh();

    void Y4(String... strArr);

    void Z1(long j10);

    boolean d6();

    Uri eb();

    void fg();

    void rb(boolean z4);

    void requestRender();

    void s6();

    void w0(Bitmap bitmap);

    void x1(Uri uri);
}
