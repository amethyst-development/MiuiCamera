package V3;

import S3.g;
import android.view.View;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoIgnore;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface j1 extends S3.a, X3.a {
    static void A9() {
        InterfaceC1065d0.impl().ifPresent(new i1(0));
    }

    @Deprecated
    static j1 a() {
        return (j1) g.a.f8386a.c(j1.class);
    }

    static Optional<j1> impl() {
        return g.a.f8386a.d(j1.class);
    }

    void C6();

    void H0(int i10);

    void I0(int... iArr);

    void M7();

    boolean Mc();

    int R7();

    @JacocoIgnore(ignore = false, key = "supportTimerBurst", type = 0)
    void R9();

    boolean Wh();

    void a5(float f10);

    void onConfigItemsUpdate();

    void onFlashClick(View view);

    void refreshTopMenu();

    void ue(@Nullable View view);

    void xa(com.android.camera.data.data.c cVar, View view, int i10);

    void z3(String[] strArr, int[] iArr);

    void ze(float f10);
}
