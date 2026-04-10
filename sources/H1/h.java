package H1;

import A.C0594m2;
import A.N;
import P5.C0998h;
import V1.C1055f;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import b0.C1329w;
import b0.C1335z;
import b0.D;
import b0.F;
import b0.L;
import b0.O;
import b0.U;
import b0.W0;
import c1.AbstractC1414c;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.capture.A;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import defpackage.C0491;
import f0.C2310l;
import f0.b0;
import f0.d0;
import f0.q0;
import g6.C2634a;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import p2.c;
import p2.f;
import p2.g;
import r2.g;
import s0.C3290b;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;
import w9.C3596a;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends AbstractC1414c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b f3264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final N f3265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d f3266k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final c f3267l;

    public class a implements c1.j {
        @Override // c1.j
        public final boolean a() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final boolean c() {
            return true;
        }

        @Override // c1.j
        public final boolean d() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.c();
        }

        @Override // c1.j
        public final boolean e() {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            return C3594c.d();
        }

        @Override // c1.j
        public final int g() {
            return c1.j.f11619a;
        }

        @Override // c1.j
        public final int h() {
            return 3;
        }
    }

    public class b implements c.b {
        public b() {
        }

        @Override // p2.c.b
        @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
        public final void a(View view) {
            int valueSelectedDrawable;
            TextView textView;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = 81;
            ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
            String strC = v.c();
            valueSelectedDrawable = ((C2310l) Z.a.i().v(C2310l.class)).getValueSelectedDrawable(160);
            h.this.getClass();
            strC.getClass();
            switch (strC) {
                case "0":
                    valueSelectedDrawable = R.drawable.ic_layer_drawable_beauty_lens_1;
                    break;
                case "1":
                    valueSelectedDrawable = R.drawable.ic_layer_drawable_beauty_lens_3;
                    break;
                case "2":
                    valueSelectedDrawable = R.drawable.ic_layer_drawable_beauty_lens_2;
                    break;
                case "3":
                    valueSelectedDrawable = R.drawable.ic_layer_drawable_beauty_lens_4;
                    break;
                case "4":
                    valueSelectedDrawable = R.drawable.ic_layer_drawable_beauty_lens_0;
                    break;
            }
            imageView.setImageResource(valueSelectedDrawable);
            textView = (TextView) view.findViewById(R.id.tip_text);
            C2634a.i(textView, null, 700);
            textView.setVisibility(0);
            textView.setTextSize(0, r15.f11609a.getResources().getDimensionPixelSize(R.dimen.bbr));
            switch (strC) {
                case "0":
                case "2":
                    textView.setText("f1.2");
                    break;
                case "1":
                case "3":
                    textView.setText("f1.4");
                    break;
                case "4":
                    textView.setText("f" + v.i0());
                    break;
            }
            A.e(view);
            M.i.m(view);
        }
    }

    public class c implements c.b {
        public c() {
        }

        @Override // p2.c.b
        @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
        public final void a(View view) {
            Context context;
            ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = 8388691;
            String strE = v.e();
            ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
            StrokeAdaptiveTextView strokeAdaptiveTextView = (StrokeAdaptiveTextView) view.findViewById(R.id.tip_text);
            C2634a.f(strokeAdaptiveTextView, MiThemeCompat.getImpl().getOperationCommon().getCustomFont(), 700);
            strokeAdaptiveTextView.setEnableStroke(!Y.a.f10219f.b);
            boolean zG = com.android.camera.data.data.m.g();
            h hVar = h.this;
            if (zG) {
                MiThemeCompat.getImpl().getOperationNewTopMenu().updateCustomViewEntranceItemCvlensFour(view, imageView, strokeAdaptiveTextView, hVar.f11609a, true);
            } else {
                context = hVar.f11609a;
                strE.getClass();
                switch (strE) {
                    case "0":
                        imageView.setImageResource(R.drawable.ic_vector_cv_lens);
                        view.setContentDescription(context.getResources().getText(R.string.equ));
                        break;
                    case "1":
                        imageView.setImageResource(R.drawable.ic_vector_cv_lens_50mm);
                        view.setContentDescription(context.getResources().getText(R.string.gxk));
                        break;
                    case "2":
                        imageView.setImageResource(R.drawable.ic_vector_cv_lens_90mm);
                        view.setContentDescription(context.getResources().getText(R.string.gxm));
                        break;
                    case "3":
                        imageView.setImageResource(R.drawable.ic_vector_cv_lens_35mm);
                        view.setContentDescription(context.getResources().getText(R.string.gxj));
                        break;
                    case "4":
                        imageView.setImageResource(R.drawable.ic_vector_cv_lens_75mm);
                        view.setContentDescription(context.getResources().getText(R.string.gxl));
                        break;
                }
                A.g(imageView, !strE.equals(SessionDescription.SUPPORTED_SDP_VERSION));
            }
            hVar.getClass();
            p2.c cVar = (p2.c) view.getTag();
            if (cVar != null) {
                cVar.f27385m = v.D();
                A.e(view);
            }
            if (com.android.camera.data.data.m.f()) {
                imageView.setImageResource(R.drawable.ic_vector_cv_lens);
                A.g(imageView, v.D());
            }
            M.i.i(view);
        }
    }

    public h(Context context) {
        super(context);
        this.f3264i = new b();
        this.f3265j = new N(2);
        this.f3266k = new d(this, 0);
        this.f3267l = new c();
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        c1.j jVarF = f();
        boolean z4 = false;
        boolean z7 = C3290b.U() && jVarF.e();
        if (z7) {
            arrayList.add(this.d.b());
        }
        if (C3290b.U() && !this.f11610c.e && jVarF.c() && ((C1335z) Z.a.a().v(C1335z.class)).g()) {
            z4 = true;
        }
        if (z4) {
            arrayList.add(this.d.a());
        }
        if (z7 || z4) {
            arrayList.add(this.d.c());
        }
        if (((D) Z.a.a().v(D.class)).G()) {
            g.a flashItemBuilder = TopConfigItemUtil.INSTANCE.getFlashItemBuilder();
            flashItemBuilder.b = GravityCompat.START;
            androidx.constraintlayout.core.a.h(flashItemBuilder, arrayList);
        }
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.W0() != 0 && Z.a.f().I() && !((L) Z.a.a().v(L.class)).b) {
            g.a motionCaptureItemBuilder = TopConfigItemUtil.INSTANCE.getMotionCaptureItemBuilder();
            C0594m2.o(motionCaptureItemBuilder, motionCaptureItemBuilder, arrayList);
        }
        if (((O) w0A.v(O.class)).b) {
            g.a portraitRepairItemBuilder = TopConfigItemUtil.INSTANCE.getPortraitRepairItemBuilder();
            C0594m2.o(portraitRepairItemBuilder, portraitRepairItemBuilder, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a menuIndicatorItemBuilder = topConfigItemUtil.getMenuIndicatorItemBuilder();
        menuIndicatorItemBuilder.getClass();
        arrayList.add(new r2.g(menuIndicatorItemBuilder));
        if (!((C1329w) w0A.v(C1329w.class)).isEmpty() && c3593b.e.c3() && Z.a.f().I()) {
            g.a cvTypeItemBuilder = topConfigItemUtil.getCvTypeItemBuilder();
            C0594m2.o(cvTypeItemBuilder, cvTypeItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final C1055f c() {
        boolean z4 = C3593b.f29847h;
        C0491 c0491 = C3593b.C0436b.f29857a.e;
        c0491.getClass();
        return new C1055f(this.f11612g.u(), this.f11612g.f(), this.f11612g.o(f()), this.f11612g.g(c0491.U4() ? (C3593b.G() && C3299k.b()) ? 203 : 193 : 192));
    }

    @Override // c1.AbstractC1414c, c1.l
    public final SparseArray<List<Integer>> d() {
        super.d();
        if (C3593b.C0436b.f29857a.f(Z.a.f().K()).length >= 2) {
            m(4, 4085);
        }
        return this.b;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        W0 w0A = Z.a.a();
        if (((F) w0A.v(F.class)).f11204c) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.l6() && Z.a.f().O()) {
                g.a hdrItemBuilder = TopConfigItemUtil.INSTANCE.getHdrItemBuilder();
                C0594m2.o(hdrItemBuilder, hdrItemBuilder, arrayList);
            }
        }
        if (((U) w0A.v(U.class)).n()) {
            g.a ratioItemBuilder = TopConfigItemUtil.INSTANCE.getRatioItemBuilder();
            C0594m2.o(ratioItemBuilder, ratioItemBuilder, arrayList);
        }
        TopConfigItemUtil topConfigItemUtil = TopConfigItemUtil.INSTANCE;
        g.a timerItemBuilder = topConfigItemUtil.getTimerItemBuilder();
        timerItemBuilder.getClass();
        arrayList.add(new r2.g(timerItemBuilder));
        g.a watermarkItemBuilder = topConfigItemUtil.getWatermarkItemBuilder();
        watermarkItemBuilder.getClass();
        arrayList.add(new r2.g(watermarkItemBuilder));
        if (MiThemeCompat.getImpl().getOperationNewTopMenu().supportShine()) {
            g.a beautyItemBuilder = topConfigItemUtil.getBeautyItemBuilder();
            C0594m2.o(beautyItemBuilder, beautyItemBuilder, arrayList);
        }
        if (K2.j.l()) {
            g.a settingItemBuilder = topConfigItemUtil.getSettingItemBuilder();
            C0594m2.o(settingItemBuilder, settingItemBuilder, arrayList);
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final c1.j f() {
        if (this.f11613h == null) {
            this.f11613h = new a();
        }
        return this.f11613h;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 171;
    }

    @Override // c1.AbstractC1414c, c1.l
    public final List<C3132a> i() {
        int i10 = 0;
        ArrayList arrayList = new ArrayList(6);
        boolean zD = v.D();
        int iA = com.android.camera.data.data.m.a();
        boolean zD2 = v.D();
        boolean z4 = Z.a.i().f21941h && C0998h.J1();
        if (((!v.u() && !zD2 && !z4) || (zD2 && com.android.camera.data.data.m.a() > 2)) && ((d0) Z.a.i().v(d0.class)).P()) {
            p2.i iVar = this.f11611f;
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            C3596a c3596a = ((b0) Z.a.i().v(b0.class)).f21786a;
            arrayList.add(iVar.e(3, (v.D() && (c3596a == null || c3596a.f29879l == 0)) ? false : true));
        }
        if (Z.a.f().I() && C3593b.C0436b.f29857a.p1()) {
            arrayList.add(this.f11611f.a());
        }
        if (((C2310l) Z.a.i().v(C2310l.class)).b == 2) {
            f.a aVar = new f.a(8);
            aVar.f27412s = R.layout.e7w;
            aVar.f27413t = this.f3265j;
            aVar.f27402n = 1;
            aVar.f27392a = new f(this, 0);
            aVar.f27395g = R.string.f23;
            arrayList.add(new p2.f(aVar));
        } else if (v.U()) {
            f.a aVar2 = new f.a(8);
            aVar2.f27412s = R.layout.e7w;
            aVar2.f27413t = this.f3266k;
            aVar2.f27402n = 1;
            aVar2.f27392a = new f(this, 0);
            aVar2.f27395g = R.string.equ;
            arrayList.add(new p2.f(aVar2));
        } else if (v.d0()) {
            boolean z10 = iA == 3 || iA == 4;
            f.a aVar3 = new f.a(3);
            aVar3.f27412s = R.layout.e7w;
            aVar3.f27413t = this.f3267l;
            aVar3.f27402n = 2;
            aVar3.f27392a = z10 ? new f(this, 0) : new g(this, i10);
            aVar3.f27398j = zD;
            aVar3.f27395g = R.string.equ;
            arrayList.add(new p2.f(aVar3));
        }
        boolean zF = com.android.camera.data.data.m.f();
        if (((q0) Z.a.i().v(q0.class)).f21923o) {
            return arrayList;
        }
        boolean z11 = Z.a.i().f21941h && C0998h.J1();
        boolean zI = Z.a.f().I();
        if ((!zD && !z11) || (zD && !zF && iA > 2)) {
            if (((C2310l) Z.a.i().v(C2310l.class)).b == 1) {
                f.a aVar4 = new f.a(1);
                aVar4.f27412s = R.layout.e7w;
                aVar4.f27402n = 0;
                aVar4.f27413t = this.f3264i;
                aVar4.f27398j = true;
                aVar4.f27392a = new f(this, 0);
                aVar4.f27395g = R.string.etm;
                arrayList.add(new p2.f(aVar4));
            } else {
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.getClass();
                if (!C3594c.d() && zI && Z.a.f().O() && c3593b.e.G4() && !com.android.camera.data.data.h.Q0(171)) {
                    boolean zG = Z.a.a().g("pref_ultra_wide_bokeh_enabled", false);
                    g.a aVar5 = new g.a(34);
                    aVar5.f27402n = 0;
                    aVar5.d = zG ? R.drawable.ic_ultra_wide_bokeh : R.drawable.ic_wide_bokeh;
                    aVar5.f27395g = zG ? R.string.eqk : R.string.eqj;
                    aVar5.f27392a = new e(0);
                    arrayList.add(aVar5.a());
                }
            }
        }
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        boolean zI0 = c3593b2.i0();
        C0491 c0491 = c3593b2.e;
        if ((zI0 || ((zI && c3593b2.S()) || (!zI && c0491.Q0() == C0491.a.b))) && !v.c0()) {
            c0491.getClass();
            if (!zI || (iA < 3 && !zD)) {
                arrayList.add(this.f11611f.c(v.d0() ? 2 : 1));
            }
        }
        return arrayList;
    }

    @Override // c1.AbstractC1414c, c1.l
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final ArrayList k() {
        ArrayList arrayListK = super.k();
        if (v.u()) {
            g.a parameterDescriptionTip = TopBarUtils.getParameterDescriptionTip();
            C0594m2.o(parameterDescriptionTip, parameterDescriptionTip, arrayListK);
        }
        return arrayListK;
    }
}
