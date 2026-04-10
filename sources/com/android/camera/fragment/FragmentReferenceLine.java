package com.android.camera.fragment;

import A3.C0740x0;
import V3.P0;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.CenterMarkDrawer;
import com.android.camera.ui.GradienterDrawer;
import com.android.camera.ui.ReferenceLineDrawer;
import com.android.camera.ui.SecurityLineDrawer;
import d0.C2189b;
import f0.u0;
import io.reactivex.Completable;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentReferenceLine extends BaseFragment implements P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f13436a;
    public ReferenceLineDrawer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public GradienterDrawer f13437c;
    public CenterMarkDrawer d;
    public SecurityLineDrawer e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13438f = -1;

    public class a implements b {
        public a() {
        }
    }

    public interface b {
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // V3.P0
    @JacocoIgnore(ignore = false, key = "isSupportGradienter", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F5() {
        boolean z4;
        ReferenceLineDrawer referenceLineDrawer;
        if (((ActivityBase) getContext()) == null) {
            return;
        }
        ActivityBase activityBase = (ActivityBase) getContext();
        if (activityBase != null && !com.android.camera.data.data.o.n().equals("off")) {
            Intent intent = activityBase.Zb().f10117a;
            if (intent == null) {
                z4 = !Z.a.f().N() && ((C2189b) Z.a.g().v(C2189b.class)).isSupportMode(this.mCurrentMode);
            } else {
                String action = intent.getAction();
                if ("com.android.camera.action.QR_CODE_CAPTURE".equals(action) || "com.google.zxing.client.android.SCAN".equals(action)) {
                }
            }
        }
        boolean zK = com.android.camera.data.data.o.K();
        boolean zT = com.android.camera.data.data.j.T();
        if (this.f13437c == null || (referenceLineDrawer = this.b) == null) {
            return;
        }
        referenceLineDrawer.setTargetUiStyle(this.f13438f);
        this.f13437c.setTargetUiStyle(this.f13438f);
        this.b.setGradienterEnabled(zK);
        this.f13437c.setReferenceLineEnabled(z4);
        this.b.setVisibility(z4 ? 0 : 8);
        if (zK) {
            Rect rectP = C3290b.p(this.f13438f);
            GradienterDrawer gradienterDrawer = this.f13437c;
            int iWidth = rectP.width();
            int iHeight = rectP.height();
            gradienterDrawer.f16339h = iWidth;
            gradienterDrawer.f16340i = iHeight;
            gradienterDrawer.f16342k = zT;
            gradienterDrawer.f16354x = GradienterDrawer.a.f16356a;
            gradienterDrawer.f16344m.setColor(com.android.camera.data.data.o.x());
            gradienterDrawer.b();
        }
        this.f13437c.setVisibility(zK ? 0 : 8);
    }

    @Override // V3.P0
    public final void R(int i10) {
        this.f13438f = i10;
        if (this.f13436a == null || i10 == -1) {
            return;
        }
        wc(C3290b.p(i10));
    }

    @Override // V3.P0
    public final void d4() {
        boolean zK0 = com.android.camera.data.data.h.K0();
        SecurityLineDrawer securityLineDrawer = this.e;
        if (securityLineDrawer != null) {
            securityLineDrawer.setVisibility(zK0 ? 0 : 8);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 268435442;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ed5;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentReferenceLine";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13436a = view;
        ReferenceLineDrawer referenceLineDrawer = (ReferenceLineDrawer) view.findViewById(R.id.v6_reference_grid);
        this.b = referenceLineDrawer;
        referenceLineDrawer.getClass();
        referenceLineDrawer.f16496a = Math.max(3, 1);
        referenceLineDrawer.b = Math.max(3, 1);
        referenceLineDrawer.f16502j = new Paint();
        referenceLineDrawer.f16503k = new Paint();
        referenceLineDrawer.f16508p = new Paint();
        referenceLineDrawer.f16504l = new Paint();
        referenceLineDrawer.f16502j.setStrokeWidth(1.0f);
        referenceLineDrawer.f16508p.setStrokeWidth(1.0f);
        referenceLineDrawer.f16503k.setStrokeWidth(1.0f);
        referenceLineDrawer.f16504l.setStrokeWidth(1.0f);
        Paint paint = referenceLineDrawer.f16502j;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        referenceLineDrawer.f16508p.setStyle(style);
        Paint paint2 = referenceLineDrawer.f16503k;
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        referenceLineDrawer.f16504l.setStyle(style);
        referenceLineDrawer.f16502j.setColor(referenceLineDrawer.e);
        referenceLineDrawer.f16508p.setColor(referenceLineDrawer.f16498f);
        Paint paint3 = referenceLineDrawer.f16503k;
        int i10 = referenceLineDrawer.f16500h;
        paint3.setColor(i10);
        referenceLineDrawer.f16504l.setColor(referenceLineDrawer.f16499g);
        Paint paint4 = new Paint();
        referenceLineDrawer.f16506n = paint4;
        paint4.setStyle(style2);
        referenceLineDrawer.f16506n.setAntiAlias(true);
        referenceLineDrawer.f16506n.setColor(referenceLineDrawer.f16501i);
        referenceLineDrawer.f16506n.setStrokeWidth(ReferenceLineDrawer.f16493t);
        Paint paint5 = new Paint();
        referenceLineDrawer.f16507o = paint5;
        paint5.setStyle(style2);
        referenceLineDrawer.f16507o.setAntiAlias(true);
        referenceLineDrawer.f16507o.setColor(i10);
        referenceLineDrawer.f16507o.setStrokeWidth(ReferenceLineDrawer.f16494u + ReferenceLineDrawer.f16495w);
        ReferenceLineDrawer referenceLineDrawer2 = this.b;
        if (referenceLineDrawer2.f16497c || referenceLineDrawer2.d) {
            referenceLineDrawer2.f16497c = false;
            referenceLineDrawer2.d = false;
            referenceLineDrawer2.invalidate();
        }
        this.b.setLineColor(-2130706433);
        CenterMarkDrawer centerMarkDrawer = (CenterMarkDrawer) view.findViewById(R.id.v6_center_mark);
        this.d = centerMarkDrawer;
        centerMarkDrawer.getClass();
        centerMarkDrawer.d = new Paint();
        Paint paint6 = new Paint();
        centerMarkDrawer.f16013c = paint6;
        paint6.setStrokeWidth(1.0f);
        centerMarkDrawer.d.setStrokeWidth(1.0f);
        centerMarkDrawer.f16013c.setStyle(style);
        centerMarkDrawer.d.setStyle(style2);
        centerMarkDrawer.f16013c.setColor(centerMarkDrawer.f16012a);
        centerMarkDrawer.d.setColor(centerMarkDrawer.b);
        SecurityLineDrawer securityLineDrawer = (SecurityLineDrawer) view.findViewById(R.id.v6_security_line);
        this.e = securityLineDrawer;
        securityLineDrawer.getClass();
        securityLineDrawer.f16515c = new Paint();
        securityLineDrawer.d = new Paint();
        securityLineDrawer.f16515c.setStrokeWidth(1.0f);
        securityLineDrawer.d.setStrokeWidth(1.0f);
        securityLineDrawer.f16515c.setStyle(style);
        securityLineDrawer.d.setStyle(style2);
        securityLineDrawer.f16515c.setColor(securityLineDrawer.f16514a);
        securityLineDrawer.d.setColor(securityLineDrawer.b);
        GradienterDrawer gradienterDrawer = (GradienterDrawer) view.findViewById(R.id.v6_reference_gradienter);
        this.f13437c = gradienterDrawer;
        gradienterDrawer.setListener(new a());
        R(this.f13438f);
    }

    @Override // V3.P0
    public final void k7() {
        if (this.b.getVisibility() == 0) {
            this.f13437c.setReferenceLineEnabled(false);
            this.b.setVisibility(8);
        }
        GradienterDrawer gradienterDrawer = this.f13437c;
        if (gradienterDrawer != null && gradienterDrawer.getVisibility() == 0) {
            this.b.setGradienterEnabled(false);
            this.f13437c.setVisibility(8);
        }
        CenterMarkDrawer centerMarkDrawer = this.d;
        if (centerMarkDrawer != null && centerMarkDrawer.getVisibility() == 0) {
            this.d.setVisibility(8);
        }
        SecurityLineDrawer securityLineDrawer = this.e;
        if (securityLineDrawer == null || securityLineDrawer.getVisibility() != 0) {
            return;
        }
        this.e.setVisibility(8);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        F5();
        s3();
        d4();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 != 4) {
            baseUpdateView(getView(), getArguments());
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public final void notifyPreviewRectChange(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        if (this.mCurrentMode != 226) {
            wc(rect);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (this.b.getVisibility() == 0) {
            this.f13437c.setReferenceLineEnabled(false);
            this.b.setVisibility(8);
        }
        GradienterDrawer gradienterDrawer = this.f13437c;
        if (gradienterDrawer != null && gradienterDrawer.getVisibility() == 0) {
            this.b.setGradienterEnabled(false);
            this.f13437c.setVisibility(8);
        }
        CenterMarkDrawer centerMarkDrawer = this.d;
        if (centerMarkDrawer != null && centerMarkDrawer.getVisibility() == 0) {
            this.d.setVisibility(8);
        }
        SecurityLineDrawer securityLineDrawer = this.e;
        if (securityLineDrawer == null || securityLineDrawer.getVisibility() != 0) {
            return;
        }
        this.e.setVisibility(8);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 & 256) != 256) {
            k7();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(P0.class, this);
    }

    @Override // V3.P0
    public final void s3() {
        boolean zE = com.android.camera.data.data.o.E();
        CenterMarkDrawer centerMarkDrawer = this.d;
        if (centerMarkDrawer != null) {
            centerMarkDrawer.setCenterMarkEnabled(zE);
            this.d.setVisibility(zE ? 0 : 8);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(P0.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        if (this.mCurrentMode != 226) {
            R(((u0) Z.a.i().v(u0.class)).b());
        } else {
            S3.d.impl().ifPresent(new C0740x0(this, 10));
        }
        F5();
        s3();
        d4();
    }

    public final void wc(Rect rect) {
        GradienterDrawer gradienterDrawer = this.f13437c;
        int iWidth = rect.width();
        int iHeight = rect.height();
        gradienterDrawer.f16339h = iWidth;
        gradienterDrawer.f16340i = iHeight;
        gradienterDrawer.f16354x = GradienterDrawer.a.f16356a;
        gradienterDrawer.b();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f13436a.getLayoutParams();
        layoutParams.topMargin = rect.top;
        layoutParams.height = rect.height();
        layoutParams.width = rect.width();
        layoutParams.setMarginStart(rect.left);
        this.f13436a.setLayoutParams(layoutParams);
    }
}
