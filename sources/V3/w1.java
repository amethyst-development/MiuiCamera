package V3;

import S3.g;
import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.annotation.StringRes;

/* JADX INFO: loaded from: classes2.dex */
public interface w1 extends S3.a {
    @Deprecated
    static w1 a() {
        return (w1) g.a.f8386a.c(w1.class);
    }

    void Bh(Bitmap bitmap, Rect rect, Rect rect2);

    void S5(int i10, boolean z4, boolean z7);

    void initPreviewLayout();

    void m0();

    void od(@StringRes int i10);

    void requestRender();

    void xb();
}
