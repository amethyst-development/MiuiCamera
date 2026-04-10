package V3;

import S3.g;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Pair;
import android.util.Size;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import com.android.camera.module.BaseModule;
import java.util.ArrayList;
import java.util.Optional;
import x3.C3619e;

/* JADX INFO: renamed from: V3.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1087o0 extends S3.a, InterfaceC1062c {
    @Deprecated
    static InterfaceC1087o0 a() {
        return (InterfaceC1087o0) g.a.f8386a.c(InterfaceC1087o0.class);
    }

    static Optional<InterfaceC1087o0> impl() {
        return g.a.f8386a.d(InterfaceC1087o0.class);
    }

    void De(boolean z4);

    void E3();

    boolean E7();

    boolean F9();

    void Fg();

    boolean Hb(P5.J[] jArr, C3619e c3619e, Rect rect, Rect rect2);

    void I3(boolean z4);

    boolean If(boolean z4);

    void Kb();

    void L8();

    int M3();

    boolean Nc();

    boolean Ne();

    boolean O8(boolean z4, @NonNull Point point);

    void O9(ArrayList arrayList, boolean z4, boolean z7);

    void P9(int i10);

    void Q();

    void Rc(boolean z4);

    void Rh();

    void S9(boolean z4, boolean z7);

    void T0(int i10);

    void U4();

    void V9(Rect rect);

    void Vf(int i10);

    void Wd();

    void X2(boolean z4);

    void Yc(int i10, int i11, int i12);

    RectF[] Z8(Size size);

    void Ze(int i10);

    RectF ag(int i10);

    void b();

    void b8(int i10, int i11, int i12);

    void c();

    void ca(P5.J[] jArr);

    void e2(d5.m mVar);

    void e8(int i10);

    boolean ec();

    void f3();

    boolean ff(MotionEvent motionEvent, int i10);

    boolean g3(int i10);

    void h6(boolean z4);

    void ha(float f10);

    boolean i3();

    void ig(boolean z4);

    void j2();

    void j4(boolean z4);

    void k0(boolean z4);

    Pair<Integer, Rect> ki(int i10, int i11, boolean z4);

    int l3();

    void l7(int i10);

    void md(Rect rect, Rect rect2, float f10, boolean z4);

    void mg(BaseModule baseModule);

    void onUserInteraction();

    void pa(MeteringRectangle[] meteringRectangleArr, Rect rect, float f10, boolean z4);

    void pb();

    void pc(MotionEvent motionEvent);

    P5.J[] ra();

    void rc();

    void u1(boolean z4);

    void u3();

    RectF[] v8(Size size);

    void w9(boolean z4);

    void wd();

    void wh();

    RectF xf();

    void y4(int i10, boolean z4, boolean z7, boolean z10, boolean z11);

    int y9();

    boolean z2();
}
