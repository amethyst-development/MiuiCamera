package d2;

import A.C0542c0;
import A.C0581k;
import A.C0624s3;
import A.N2;
import V3.InterfaceC1098u0;
import V3.L;
import V3.R0;
import V3.c1;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.capture.A;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.LogU;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.CombineSlideView;
import com.android.camera.ui.J;
import com.android.camera2.compat.theme.MiThemeCompat;
import f0.C2292E;
import f0.b0;
import i2.InterfaceC2753i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import r5.C3226a;
import s0.C3290b;
import s0.C3294f;
import s5.C3316a;
import w9.C3596a;

/* JADX INFO: loaded from: classes2.dex */
public class j implements h, InterfaceC2753i, AbstractC1571c.e, View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f20639a;
    public final CombineSlideView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public J f20640c;
    public int d;
    public final C2292E e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f20641f;

    public j(Context context, LinearLayout linearLayout, int i10) {
        this.f20639a = linearLayout;
        this.d = i10;
        boolean zBooleanValue = ((Boolean) L.impl().map(new C0581k(20)).orElse(Boolean.FALSE)).booleanValue();
        this.f20641f = zBooleanValue;
        this.e = (C2292E) Z.a.i().v(C2292E.class);
        CombineSlideView combineSlideView = (CombineSlideView) linearLayout.findViewById(R.id.fnumber_slider);
        this.b = combineSlideView;
        if (combineSlideView == null) {
            ViewStub viewStub = (ViewStub) linearLayout.findViewById(R.id.adjust_parent);
            viewStub.setLayoutResource(R.layout.e9l);
            viewStub.inflate();
            this.b = (CombineSlideView) linearLayout.findViewById(R.id.fnumber_slider);
        }
        if (C3290b.S() || C3290b.L() || (C3290b.Z() && !C3290b.Y())) {
            ((FrameLayout.LayoutParams) this.b.getLayoutParams()).gravity = 80;
        } else if (C3290b.U()) {
            o(context);
        } else if (C3290b.N()) {
            i(context);
        } else if (C3290b.P()) {
            n(context);
        } else if (C3290b.Y()) {
            p(context);
        }
        if (C3290b.U() || C3290b.Y()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        if (zBooleanValue) {
            CombineSlideView combineSlideView2 = this.b;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cc9);
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.cc9);
            combineSlideView2.getClass();
            MiThemeCompat.getImpl().getOperationSeekbar().setSlideViewPadding(combineSlideView2.b, dimensionPixelSize, 0, dimensionPixelSize2, 0);
        }
        layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.dhr);
        this.b.setLayoutParams(layoutParams);
    }

    public final void a() {
        boolean zI = this.e.i(171);
        StringBuilder sb2 = new StringBuilder("changeFNumberStatus ");
        sb2.append(!zI);
        LogU.i("FnumberStateContainer", sb2.toString());
        String strValueOf = String.valueOf(-Float.parseFloat(v.i0()));
        if (zI) {
            this.b.h(3, false);
            this.b.k(-3.0f, true);
        } else {
            this.b.h(3, true);
            this.b.k(-2.0f, true);
        }
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        interfaceC1098u0A.fd(strValueOf);
    }

    @Override // d2.h
    public final void b() {
        O.b.d(this.b);
    }

    public void c() {
        String strG = N2.g("f", v.i0());
        c1 c1VarA = c1.a();
        if (c1VarA != null) {
            c1VarA.alertUpdateValue(4, 0, strG);
        }
    }

    @Override // d2.h
    public boolean d() {
        CombineSlideView combineSlideView = this.b;
        return combineSlideView != null && combineSlideView.getVisibility() == 0;
    }

    @Override // d2.h
    public final void e(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int i10 = this.d;
        if (i10 == 90) {
            motionEvent.setLocation(-y10, x2);
        } else if (i10 == 180) {
            motionEvent.setLocation(-x2, -y10);
        } else if (i10 == 270) {
            motionEvent.setLocation(y10, x2);
        }
    }

    @Override // d2.h
    public final View f() {
        return this.b;
    }

    @Override // d2.h
    public final void g(Context context) {
        boolean z4;
        C3316a[] c3316aArr;
        ArrayList<w9.b> arrayList;
        String strI0 = v.i0();
        C2292E c2292e = (C2292E) Z.a.i().v(C2292E.class);
        String[] strArr = c2292e.b;
        this.e.getClass();
        C3596a c3596a = ((b0) Z.a.i().v(b0.class)).f21786a;
        if (c3596a == null || (arrayList = c3596a.f29875h) == null) {
            z4 = false;
        } else {
            Iterator<w9.b> it = arrayList.iterator();
            while (it.hasNext()) {
                if (it.next().f29893k) {
                    z4 = true;
                    break;
                }
            }
            z4 = false;
        }
        if (z4 && (!this.f20641f)) {
            strI0 = v.E() ? null : String.valueOf(Math.abs(Float.parseFloat(strI0)));
            ArrayList arrayList2 = new ArrayList();
            C3316a.C0399a c0399a = new C3316a.C0399a(3);
            c0399a.f28250f = this.e.i(171);
            c0399a.e = true;
            c0399a.f28259o = this.b.getResources().getDimensionPixelSize(R.dimen.dk1);
            c0399a.f28256l = A.a();
            c0399a.f28253i = 1;
            c0399a.f28254j = MiThemeCompat.getImpl().getOperationSeekbar().getSeekbarButtonId(3);
            c0399a.f28249c = R.string.f48;
            c0399a.f28252h = this.d;
            c0399a.f28248a = this;
            c0399a.f28258n = new C0542c0(16);
            arrayList2.add(new C3316a(c0399a));
            c3316aArr = (C3316a[]) arrayList2.toArray(new C3316a[1]);
        } else {
            if (v.E()) {
                strI0 = null;
            }
            c3316aArr = null;
        }
        J fnumberSeekbarAdapter = MiThemeCompat.getImpl().getOperationSeekbar().getFnumberSeekbarAdapter(context, 171, c2292e, strI0, this);
        s5.d dVar = new s5.d();
        dVar.f28267a = null;
        dVar.b = R.string.glu;
        dVar.f28268c = null;
        dVar.d = -1;
        dVar.f28269f = null;
        dVar.e = 0;
        fnumberSeekbarAdapter.initDataList(dVar, Arrays.asList(strArr), ((C2292E) Z.a.i().v(C2292E.class)).f21756c);
        this.f20640c = fnumberSeekbarAdapter;
        if (strI0 == null) {
            this.b.b(fnumberSeekbarAdapter, -2.0f, c3316aArr);
            this.b.h(3, false);
        } else {
            this.b.b(fnumberSeekbarAdapter, (int) fnumberSeekbarAdapter.mapValueToPosition(strI0), c3316aArr);
        }
        if (this.e.i(171)) {
            this.b.k(-2.0f, false);
        }
        this.b.setListener(this);
        this.b.setContentDescription(context.getResources().getString(R.string.guf));
        this.b.l(Y.a.f10219f.h());
    }

    @Override // d2.h
    public final boolean h() {
        return m(this.b);
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void i(Context context) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((FrameLayout) this.f20639a.findViewById(R.id.adjust_parent_layout)).getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.gravity = 80;
        layoutParams.topMargin = 0;
        this.b.setLayoutType(AbstractC1571c.b.f16843a);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = context.getResources().getDimensionPixelSize(R.dimen.dhr);
        layoutParams2.gravity = 80;
        layoutParams2.bottomMargin = 0;
    }

    @Override // d2.h
    public final void j(Context context) {
        if (C3290b.U()) {
            o(context);
        } else if (C3290b.N()) {
            i(context);
        } else if (C3290b.P()) {
            n(context);
        } else if (C3290b.Y()) {
            p(context);
        }
        g(context);
        if (this.b.getVisibility() == 0) {
            this.b.l(Y.a.f10219f.h());
        }
    }

    @Override // d2.h
    public final void k(Context context) {
        g(context);
        O.a.d(this.b);
    }

    @Override // d2.h
    public void l() {
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void n(Context context) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((FrameLayout) this.f20639a.findViewById(R.id.adjust_parent_layout)).getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.gravity = 80;
        layoutParams.topMargin = 0;
        this.b.setLayoutType(AbstractC1571c.b.f16843a);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams2.width = -1;
        layoutParams2.height = context.getResources().getDimensionPixelSize(R.dimen.dhr);
        layoutParams2.gravity = 80;
        layoutParams2.bottomMargin = 0;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void o(Context context) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((FrameLayout) this.f20639a.findViewById(R.id.adjust_parent_layout)).getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.d_g);
        layoutParams.gravity = 48;
        int iC = C3294f.f28108n ? C3290b.e() ? androidx.appcompat.widget.a.c(R.dimen.d3x, context, C3290b.p(1).top) : androidx.appcompat.widget.a.c(R.dimen.d44, context, C3290b.p(0).top) : C3290b.e() ? androidx.appcompat.widget.a.c(R.dimen.d3y, context, C3290b.p(0).top) : androidx.appcompat.widget.a.c(R.dimen.d43, context, C3290b.p(4).top);
        boolean z4 = this.f20641f;
        layoutParams.leftMargin = Math.max(0, C3226a.d(C3226a.f(context, !z4)) - context.getResources().getDimensionPixelSize(R.dimen.d6c));
        layoutParams.topMargin = (C3294f.f28100f - iC) - layoutParams.height;
        this.b.setLayoutType(AbstractC1571c.b.b);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams2.width = context.getResources().getDimensionPixelSize(R.dimen.d5p);
        layoutParams2.height = context.getResources().getDimensionPixelSize(R.dimen.d_g);
        layoutParams2.bottomMargin = 0;
        layoutParams2.gravity = 80;
        if (z4) {
            CombineSlideView combineSlideView = this.b;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.d6e);
            combineSlideView.getClass();
            MiThemeCompat.getImpl().getOperationSeekbar().setSlideViewPadding(combineSlideView.b, dimensionPixelSize, 0, 0, 0);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Optional<R0> optionalImpl = R0.impl();
        if (!optionalImpl.isPresent() || optionalImpl.get().isDoingAction()) {
            return;
        }
        a();
    }

    @Override // d2.h
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public final void onCustomWheelScroll(boolean z4) {
        J j10 = this.f20640c;
        if (j10 != null) {
            j10.onCustomWheelScroll(z4);
            CombineSlideView combineSlideView = this.b;
            J j11 = this.f20640c;
            combineSlideView.f16018a.d((int) j11.mapValueToPosition(j11.getCurrentValue()), true);
        }
    }

    @Override // i2.InterfaceC2753i
    public final void onManuallyDataChanged(String str, int i10) {
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A == null) {
            return;
        }
        if (this.e.i(171)) {
            a();
        } else {
            interfaceC1098u0A.fd(str);
        }
        c();
    }

    @Override // com.android.camera.ui.AbstractC1571c.e
    public final void onTouchUpState(int i10) {
        G4.a.f("attr_bokeh_ratio", v.i0(), "click", "none");
    }

    @Override // i2.InterfaceC2753i
    public final void onZoomItemSlideOn(int i10, boolean z4, int i11) {
        C0624s3.a().i(0.5f, 8);
        C1439d.f().b();
    }

    public final void p(Context context) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((FrameLayout) this.f20639a.findViewById(R.id.adjust_parent_layout)).getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -1;
        layoutParams.gravity = GravityCompat.END;
        this.b.setLayoutType(AbstractC1571c.b.f16844c);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams2.width = context.getResources().getDimensionPixelSize(R.dimen.d6d);
        layoutParams2.height = -1;
        layoutParams2.rightMargin = -context.getResources().getDimensionPixelSize(R.dimen.dg0);
        layoutParams2.gravity = GravityCompat.END;
    }

    @Override // d2.h
    public final void provideRotateItem(List<View> list, int i10) {
        this.d = i10;
        CombineSlideView combineSlideView = this.b;
        if (combineSlideView != null) {
            combineSlideView.setRotate(i10);
        }
    }
}
