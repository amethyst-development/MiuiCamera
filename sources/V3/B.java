package V3;

import S3.g;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.android.camera.fragment.film.FilmItem;
import com.xiaomi.microfilm.vlog.vv.VVItem;
import com.xiaomi.microfilm.vlogpro.vp.VPItem;
import java.util.List;
import java.util.Optional;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public interface B extends S3.a {
    @Deprecated
    static B a() {
        return (B) g.a.f8386a.c(B.class);
    }

    static Optional<B> impl() {
        return g.a.f8386a.d(B.class);
    }

    void A4(String str);

    void A8(boolean z4);

    void Ad();

    void Ah(boolean z4);

    void B1(int i10, String str);

    void Bg(String str);

    boolean C(MotionEvent motionEvent);

    void C7();

    void C8();

    void Cc(float f10);

    void Cg();

    void D0(String str);

    void D5(boolean z4);

    void D7();

    void D9(String str);

    void Da();

    void E1(String str);

    void Fa();

    void Fd(boolean... zArr);

    boolean G8();

    void Gb(String str, boolean z4);

    void Gc(String str);

    void Hf(int i10);

    void I8();

    void Ie(String str);

    void J0();

    void J5();

    void J8(int i10);

    void K7();

    void Kf();

    void Kh();

    boolean Le(float f10);

    void Lf(boolean z4);

    void M5();

    void M6(float[] fArr);

    void Mb();

    void N7();

    void Nh(String str, String str2, boolean z4);

    void O0();

    void O1(int i10, int i11);

    void O3(String str);

    AlertDialog O7(Context context);

    void P6();

    void Pb();

    void Pc();

    void Q0(String str);

    void Q1(String str);

    void Qf(b0.E0 e02, String str, String str2);

    void Qg();

    void R0(String str);

    void R2();

    void R3();

    void R8();

    void Rg(int i10);

    void S1();

    void S4();

    void S6(int i10);

    void S7();

    void Sh(Bundle bundle);

    void T2();

    void Ta(String str);

    void U0(int i10);

    void U9();

    void Uh(boolean z4);

    void V(int i10);

    void V0();

    void Vg(int i10, String str);

    void W6();

    void X1(String str);

    boolean X7();

    void X8();

    void Xe();

    void Yg(int i10, int i11, int i12);

    void Yh();

    void a6();

    void a7();

    void b1();

    void b3(String str);

    void b4();

    void bd(int i10, boolean z4);

    void be(int i10, boolean z4);

    void bf();

    void bi();

    void c1(FilmItem filmItem, boolean z4);

    void c9();

    void cc();

    void ce();

    void dg();

    void di();

    boolean ed();

    boolean f0(int i10);

    void f2();

    void f8(int i10);

    void fb(String str);

    void fc(String str, int... iArr);

    void findBestWatermarkItem(int i10);

    void g2(int i10);

    void g5(int i10);

    void gb();

    void gi();

    void h3();

    void i7(int i10);

    void id();

    void jg();

    void k2(VVItem vVItem, boolean z4, boolean z7);

    void k8(boolean z4);

    void l6(boolean z4, boolean z7);

    void l8();

    void lh(List<com.android.camera.data.data.d> list, int i10, String str);

    void m2(VPItem vPItem, boolean z4, boolean z7);

    boolean mc(@NonNull MotionEvent motionEvent, float f10);

    void n4(com.android.camera.data.data.d dVar);

    void n8();

    void nf(String str);

    void nh();

    void ni(boolean z4);

    void oe(String str);

    void p8();

    void pf();

    void q3();

    void q5();

    void qa(String str, boolean z4);

    void qb();

    void qc();

    void qd(String str);

    void qe(String str);

    void r6();

    void s4(boolean z4);

    void t2();

    void t5();

    void t8();

    void ua();

    void v1(int i10, boolean z4);

    void v5();

    void va(String str);

    void vf(String str);

    void vh();

    void w2();

    void w8();

    boolean x5(int i10);

    void x8(int i10);

    void x9();

    void y8();

    void yg(int i10, boolean z4);

    void zd();
}
