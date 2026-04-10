package V3;

import S3.g;
import android.content.ContentValues;
import android.net.Uri;
import com.android.camera.fragment.clone.DoubleSlideSeekBar;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface A extends S3.a {
    @Deprecated
    static A a() {
        return (A) g.a.f8386a.c(A.class);
    }

    static Optional<A> impl() {
        return g.a.f8386a.d(A.class);
    }

    void Dc();

    void H7(String str, boolean z4);

    void H8(float f10);

    void I(int i10, boolean z4);

    void L7();

    void N(boolean z4);

    void Na();

    boolean Ob();

    void Q3();

    void Q8();

    void U(Uri uri);

    void U1();

    void V6();

    void a3(boolean z4);

    void b();

    void c();

    boolean canSnap();

    void d();

    void d2();

    void e6();

    W1.k getStatus();

    boolean isAdded();

    void kb(float f10, float f11);

    void m3(DoubleSlideSeekBar.a aVar);

    void n0(ContentValues contentValues);

    void onThumbnailResult(byte[] bArr, int i10, int i11, int i12);

    void p4(boolean z4);

    void showStopAndCancel();

    void u7(int i10);

    void vc(boolean z4);

    void x3();

    void y();
}
