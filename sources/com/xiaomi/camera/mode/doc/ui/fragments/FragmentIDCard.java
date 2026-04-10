package com.xiaomi.camera.mode.doc.ui.fragments;

import A.C0554e2;
import A.C0600n3;
import A.J;
import A.O;
import A.RunnableC0532a0;
import A.S3;
import A3.C0671c2;
import M9.c;
import S3.g;
import Sa.f;
import Sa.h;
import V3.InterfaceC1108z0;
import V3.R0;
import V3.Y;
import X0.e;
import Xb.C1113c;
import Xb.C1116f;
import Z.a;
import Za.d;
import android.animation.Animator;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.Size;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import cb.C1435a;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.mode.doc.ui.widgets.IDCardView;
import com.xiaomi.camera.mode.doc.ui.widgets.PrivacyWatermarkView;
import io.reactivex.Completable;
import j0.C2784a;
import j6.C2802g;
import java.util.List;
import kb.InterfaceC2845a;
import kb.b;
import l4.C;
import miuix.appcompat.app.AlertDialog;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public class FragmentIDCard extends BaseFragmentV2 implements InterfaceC2845a, b, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IDCardView f18494a;
    public TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PrivacyWatermarkView f18495c;
    public View d;
    public String e = "ID_CARD_PICTURE_1";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18498h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f18499i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f18500j;

    public static void Cb(FragmentIDCard fragmentIDCard, boolean z4) {
        String string;
        int i10;
        if (z4) {
            Log.d(fragmentIDCard.TAG, "ensureMediaEditorUseful: require editor installed.", new Object[0]);
            return;
        }
        Log.d(fragmentIDCard.TAG, "ensureMediaEditorUseful: require editor not installed.", new Object[0]);
        fragmentIDCard.Fb(false);
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.m0()) {
            i10 = a.i().f21950q;
            if (i10 == 0) {
                i10 = 186;
            }
            string = fragmentIDCard.getString(h.pref_document_mode);
        } else {
            string = fragmentIDCard.getString(h.module_name_capture);
            i10 = 163;
        }
        ((C2784a.C0314a) a.h()).b.Y(163);
        InterfaceC1108z0.impl().ifPresent(new d(i10, string, 0));
    }

    public final void Db(boolean z4) {
        IDCardView iDCardView = this.f18494a;
        if (iDCardView.b != null) {
            iDCardView.c(z4);
            iDCardView.invalidate();
        }
        if (z4) {
            this.b.setText(h.id_card_mode_hint_front);
            this.e = "ID_CARD_PICTURE_1";
        } else {
            this.b.setText(h.id_card_mode_hint_back);
            this.e = "ID_CARD_PICTURE_2";
        }
        Log.d(this.TAG, O.b("changeIDCardView: id card page changed, isFirst=", z4), new Object[0]);
    }

    @Override // kb.InterfaceC2845a
    public final String Dd() {
        return this.e;
    }

    public final void Fb(boolean z4) {
        if (z4) {
            Yb.e.a(this.f18494a);
            Yb.e.a(this.b);
        } else {
            this.f18494a.setVisibility(4);
            this.b.setVisibility(4);
        }
    }

    @Override // kb.InterfaceC2845a
    public final void J2() {
        if (this.e.equals("ID_CARD_PICTURE_2")) {
            Db(true);
            return;
        }
        Fb(false);
        int i10 = a.i().f21950q;
        if (i10 == 0) {
            i10 = 186;
        }
        InterfaceC1108z0.impl().ifPresent(new C0554e2(this, i10, 2));
    }

    @Override // kb.b
    public final void W8(boolean z4) {
        if (z4) {
            PrivacyWatermarkView privacyWatermarkView = this.f18495c;
            if (privacyWatermarkView.getVisibility() != 0 && !Yb.e.b(privacyWatermarkView.d)) {
                privacyWatermarkView.d = Yb.e.a(privacyWatermarkView);
            }
        } else {
            PrivacyWatermarkView privacyWatermarkView2 = this.f18495c;
            C1113c.a(new Animator[]{privacyWatermarkView2.d}, Yb.d.f10301a);
            privacyWatermarkView2.setVisibility(4);
        }
        c2(z4);
    }

    @Override // kb.InterfaceC2845a
    public final boolean Zd() {
        return this.f18496f;
    }

    @Override // kb.b
    public final void c2(boolean z4) {
        if (this.f18497g) {
            boolean zN = C1116f.n(((C1116f) getCameraMainViewModel().f18262c.getValue()).f10117a);
            if (!z4 || (zN && C2802g.e())) {
                O.b.e(this.d);
            } else if (this.d.getVisibility() != 0) {
                Completable.create(new O.a(this.d)).subscribe();
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 1048560;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return f.fragment_id_card;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentIDCard";
    }

    @Override // kb.b
    public final void ia() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            getCameraMainViewModel().d().a(c.b);
            C1435a.a(activity);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f18494a = (IDCardView) view.findViewById(Sa.d.id_card_view);
        this.b = (TextView) view.findViewById(Sa.d.hint);
        this.f18495c = (PrivacyWatermarkView) view.findViewById(Sa.d.privacy_watermark_view);
        this.f18500j = getResources().getDimension(Sa.b.id_card_hint_margin_top);
        View viewFindViewById = view.findViewById(Sa.d.popup_tip_privacy_watermark_edit);
        this.d = viewFindViewById;
        viewFindViewById.setBackgroundResource(Sa.c.btn_bottom_capsule_tip_bg_cv);
        ((ImageView) this.d.findViewById(Sa.d.popup_tips_enter_button)).setImageResource(Sa.c.ic_enter_popup_tip_cv);
        ((TextView) this.d.findViewById(Sa.d.popup_tips_text)).setShadowLayer(1.0f, 0.0f, 0.0f, Sa.a.text_shadow_color_cv);
        this.d.setOnClickListener(new L2.a(this, 2));
        W8(false);
        this.f18497g = false;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        Log.d(this.TAG, "notifyAfterFrameAvailable: ", new Object[0]);
        IDCardView iDCardView = this.f18494a;
        if (iDCardView != null) {
            iDCardView.d(v.i());
            this.b.post(new RunnableC0532a0(this, 13));
            if (!this.f18496f) {
                Db(C.p(this.e));
                Fb(true);
                this.f18496f = true;
            }
            this.f18498h = true;
            boolean zP = C0671c2.p();
            Rect rectI = v.i();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f18495c.getLayoutParams();
            layoutParams.topMargin = rectI.top;
            layoutParams.leftMargin = rectI.left;
            this.f18495c.setLayoutParams(layoutParams);
            this.f18495c.setRotation(!C3294f.z() ? 90 : 0);
            PrivacyWatermarkView privacyWatermarkView = this.f18495c;
            int iWidth = rectI.width();
            int iHeight = rectI.height();
            privacyWatermarkView.getClass();
            Size size = new Size(iWidth, iHeight);
            Size size2 = privacyWatermarkView.f18543c;
            if (size2 == null || !size2.equals(size)) {
                privacyWatermarkView.f18543c = size;
                privacyWatermarkView.requestLayout();
                privacyWatermarkView.invalidate();
            }
            this.f18495c.setPrivacyWatermark(C0671c2.j());
            if (zP) {
                PrivacyWatermarkView privacyWatermarkView2 = this.f18495c;
                if (privacyWatermarkView2.getVisibility() != 0 && !Yb.e.b(privacyWatermarkView2.d)) {
                    privacyWatermarkView2.d = Yb.e.a(privacyWatermarkView2);
                }
            } else {
                PrivacyWatermarkView privacyWatermarkView3 = this.f18495c;
                C1113c.a(new Animator[]{privacyWatermarkView3.d}, Yb.d.f10301a);
                privacyWatermarkView3.setVisibility(4);
            }
            this.d.post(new S3(this, 19));
        }
        if (this.f18499i == null) {
            this.f18499i = new e(getActivity());
        }
        this.f18499i.b(new C0600n3(this));
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 != 1) {
            return false;
        }
        if (((Boolean) R0.impl().map(new J(22)).orElse(Boolean.FALSE)).booleanValue()) {
            return true;
        }
        J2();
        return true;
    }

    @Override // com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    @JacocoIgnore(ignore = false, key = "supportMultiWindow", type = 0)
    public final void onConfigurationChanged(@NonNull @io.reactivex.annotations.NonNull Configuration configuration) {
        this.f18498h = true;
        super.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        AlertDialog alertDialog;
        super.onStop();
        c2(false);
        Fb(false);
        this.e = "ID_CARD_PICTURE_1";
        this.f18496f = false;
        e eVar = this.f18499i;
        if (eVar == null || (alertDialog = eVar.b) == null) {
            return;
        }
        alertDialog.dismiss();
        eVar.b = null;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        Log.d(this.TAG, "provideAnimateElement: ", new Object[0]);
        PrivacyWatermarkView privacyWatermarkView = this.f18495c;
        C1113c.a(new Animator[]{privacyWatermarkView.d}, Yb.d.f10301a);
        privacyWatermarkView.setVisibility(4);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        g gVar = g.a.f8386a;
        gVar.a(InterfaceC2845a.class, this);
        gVar.a(b.class, this);
        registerBackStack(this);
    }

    @Override // kb.InterfaceC2845a
    public final void t1() {
        if (C.p(this.e)) {
            Db(false);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        g gVar = g.a.f8386a;
        gVar.b(InterfaceC2845a.class, this);
        gVar.b(b.class, this);
        unRegisterBackStack(this);
    }
}
