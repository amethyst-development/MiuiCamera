package com.xiaomi.camera.features.ocr.ui.fragments;

import A.C0535a3;
import A.C0587l0;
import A.C0628t2;
import A.O;
import A.P;
import A.W2;
import A.b4;
import Ib.i;
import K2.e;
import S3.g;
import Ui.j;
import V3.InterfaceC1065d0;
import V3.Y;
import V9.a;
import Xb.C1113c;
import Yb.b;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.data.data.v;
import com.android.camera.fragment.top.C1523j;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.ColorImageView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.features.ocr.ui.utils.OCRContentAccessHelper;
import com.xiaomi.camera.features.ocr.ui.widgets.OCRContentView;
import com.xiaomi.camera.features.ocr.ui.widgets.OCRTransitionView;
import com.xiaomi.camera.features.ocr.ui.widgets.ParticleAnimView;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.dualcam.mode.d;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import f0.C2288A;
import gd.h;
import i5.g;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.Functions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import k2.C2831d;
import kotlin.jvm.internal.l;
import lb.InterfaceC2898a;
import pa.C3151b;
import pa.C3153d;
import pa.f;
import qa.C3189a;
import ra.C3233a;
import s0.C3290b;
import s0.C3294f;
import ta.C3376d;
import ta.RunnableC3375c;
import va.C3498a;
import w7.C3593b;
import w7.C3594c;
import y9.RunnableC3705b;

/* JADX INFO: loaded from: classes5.dex */
public class FragmentOCRContent extends BaseFragmentV2 implements InterfaceC2898a, Y, OCRTransitionView.a, OCRContentView.a, View.OnClickListener {
    public View d;
    public OCRTransitionView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ParticleAnimView f18378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f18379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public OCRContentView f18380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f18381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorImageView f18382j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f18383k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Guideline f18384l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View[] f18385m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ValueAnimator f18386n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ValueAnimator f18387o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f18388p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f18389q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f18390r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f18391s;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Disposable f18394w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f18376a = new j();
    public final Handler b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<View, Integer> f18377c = new HashMap<>();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final RunnableC3705b f18392t = new RunnableC3705b(this, 1);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final h f18393u = new h(this, 6);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f18395x = 0;

    public class a implements b {
        public a() {
        }
    }

    public static void Cb(FragmentOCRContent fragmentOCRContent) {
        Log.d(fragmentOCRContent.TAG, "onParticleAnimTimeout: enter", new Object[0]);
        fragmentOCRContent.f18391s = true;
        fragmentOCRContent.ac();
    }

    public static void Db(final FragmentOCRContent fragmentOCRContent) {
        OCRData.Location[] locationArr;
        fragmentOCRContent.setClickEnable(false);
        fragmentOCRContent.ud(true);
        OCRData.RegionData regionDataB = C3189a.f27673g.b();
        if (regionDataB == null || regionDataB.regionImg == null || (locationArr = regionDataB.texts_locations) == null || locationArr.length == 0) {
            Log.w(fragmentOCRContent.TAG, "showOCRContent: regionData null", new Object[0]);
            b4.e(fragmentOCRContent.requireContext(), fragmentOCRContent.getString(f.msg_toast_doc4_text_not_found), false);
            fragmentOCRContent.sc();
            return;
        }
        fragmentOCRContent.f18390r = false;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        fragmentOCRContent.f18395x = jElapsedRealtime;
        fragmentOCRContent.f18394w = Maybe.fromCallable(new e(regionDataB, 1)).filter(new K2.j(17)).subscribeOn(CameraSchedulers.sCameraWorkScheduler).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Consumer() { // from class: ta.a
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.f28530a.wc((OCRData.OCRResult) obj, jElapsedRealtime);
            }
        }, Functions.ON_ERROR_MISSING, new Action() { // from class: ta.b
            @Override // io.reactivex.functions.Action
            public final void run() {
                this.f28531a.wc(null, jElapsedRealtime);
            }
        });
        Log.d(fragmentOCRContent.TAG, "showOCRContent: start showing content", new Object[0]);
        a.c.b.a();
        if (Z.a.f().g("pref_need_ocr_first_use_bubble", true)) {
            P.i("pref_need_ocr_first_use_bubble", false);
        }
        fragmentOCRContent.e.setVisibility(0);
        fragmentOCRContent.e.b(regionDataB, new Rect(fragmentOCRContent.f18383k.getLeft(), fragmentOCRContent.f18383k.getTop(), fragmentOCRContent.f18383k.getRight(), fragmentOCRContent.f18383k.getBottom()), fragmentOCRContent.f18376a, fragmentOCRContent);
        fragmentOCRContent.Zc(false);
    }

    public final void Ac(OCRData.RegionData regionData, RectF rectF, float f10) {
        Log.i(this.TAG, "onTransitionEnd: finalBmpBound=" + rectF, new Object[0]);
        OCRContentView oCRContentView = this.f18380h;
        Bitmap bitmap = regionData.regionImg;
        oCRContentView.f18402g.set(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
        oCRContentView.e(rectF);
        if (this.f18390r) {
            jc();
            return;
        }
        Log.d(this.TAG, "onTransitionEnd: waiting ocr recognition, play particle anim and return", new Object[0]);
        float f11 = f10 / 2.0f;
        this.f18378f.setBound(new Rect((int) (rectF.left + f11), (int) (rectF.top + f11), (int) (rectF.right - f11), (int) (rectF.bottom - f11)));
        this.f18389q = SystemClock.elapsedRealtime();
        ParticleAnimView particleAnimView = this.f18378f;
        if (!particleAnimView.f18439f) {
            Log.d("ParticleAnimView", "startAnim: ", new Object[0]);
            for (ParticleAnimView.a aVar : particleAnimView.f18437a) {
                aVar.getClass();
                aVar.f18440a = (float) ((Math.random() * 0.6000000238418579d) + 0.30000001192092896d);
                aVar.f18441c = 0.0f;
                aVar.d = 0.1f;
                aVar.f18443g = (long) (-(Math.random() * 1000.0d));
                aVar.a();
            }
            particleAnimView.postDelayed(particleAnimView.d, 10L);
            particleAnimView.setVisibility(0);
            particleAnimView.f18439f = true;
        }
        this.b.postDelayed(this.f18392t, 5000L);
    }

    @Override // lb.InterfaceC2898a
    public final boolean Ib() {
        OCRTransitionView oCRTransitionView = this.e;
        return oCRTransitionView != null && oCRTransitionView.getVisibility() == 0;
    }

    @Override // lb.InterfaceC2898a
    public final void Mg() {
        OCRContentView oCRContentView = this.f18380h;
        if (oCRContentView != null) {
            oCRContentView.a();
        }
        Zb();
    }

    public final void Zb() {
        if (Ib()) {
            View[] viewArr = this.f18385m;
            l.f(viewArr, "<this>");
            for (View view : viewArr) {
                if (view != null) {
                    view.setVisibility(8);
                    view.setAlpha(1.0f);
                }
            }
            OCRTransitionView oCRTransitionView = this.e;
            oCRTransitionView.setBackgroundColor(0);
            oCRTransitionView.d.reset();
            oCRTransitionView.e.reset();
            oCRTransitionView.f18434h = null;
            oCRTransitionView.invalidate();
            ud(false);
            Zc(true);
            if (this.f18391s) {
                Context context = getContext();
                if (context != null) {
                    b4.e(context, getString(f.msg_toast_doc4_recognition_failed), false);
                }
                this.f18391s = false;
            }
            a.c.b.b(true);
            sc();
        }
    }

    public final void Zc(boolean z4) {
        Log.d(this.TAG, O.b("showOrHideOtherViews: show=", z4), new Object[0]);
        if (z4) {
            InterfaceC1065d0.impl().ifPresent(new d(13));
        } else {
            a4.b.impl().ifPresent(new C0587l0(13));
            InterfaceC1065d0.impl().ifPresent(new C2831d(3));
        }
    }

    public final void ac() {
        if (Yb.e.b(this.f18386n)) {
            Log.d(this.TAG, "hideOCRContentWithAnim: anim running, return", new Object[0]);
            return;
        }
        setClickEnable(false);
        this.f18380h.setEnabled(false);
        this.f18380h.a();
        C1113c.a(new Animator[]{this.f18387o, this.f18388p}, Yb.d.f10301a);
        this.f18386n = Yb.e.c(new Yb.a(200L, this.f18376a, new a(), this.f18385m), false);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 268435448;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return pa.e.fragment_ocr_content;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentOCRContent";
    }

    @Override // com.xiaomi.camera.features.ocr.ui.widgets.OCRTransitionView.a
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void i1(RectF rectF) {
        Log.d(this.TAG, "onBoundChanged: newBmpBound=" + rectF, new Object[0]);
        this.f18380h.e(rectF);
        jc();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.d = view;
        this.e = (OCRTransitionView) view.findViewById(C3153d.transition_view);
        this.f18378f = (ParticleAnimView) view.findViewById(C3153d.particle_view);
        this.f18380h = (OCRContentView) view.findViewById(C3153d.ocr_content_view);
        this.f18379g = (TextView) view.findViewById(C3153d.hint);
        this.f18381i = view.findViewById(C3153d.panel_entrance_root);
        this.f18382j = (ColorImageView) view.findViewById(C3153d.btn_close);
        this.f18383k = view.findViewById(C3153d.content_bound);
        this.f18384l = (Guideline) view.findViewById(C3153d.preview_top);
        OCRTransitionView oCRTransitionView = this.e;
        int i10 = 3;
        this.f18385m = new View[]{oCRTransitionView, this.f18378f, this.f18380h, this.f18379g, this.f18382j};
        oCRTransitionView.setOnClickListener(this);
        this.e.setPreviewSize(C3189a.f27673g.e);
        this.f18380h.setEventListener(this);
        this.f18380h.setEnabled(false);
        this.f18382j.setOnClickListener(this);
        T3.b.impl().ifPresent(new d3.f(this, 1));
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        int[] iArr = {1, 2, 4, 5, 6, 7, 9, 10, 11, 12, 13, 20, 21, 30, 31, 32, 33, C3594c.d() ? 22 : 8};
        HashMap<View, Integer> map = this.f18377c;
        map.clear();
        for (int i11 = 0; i11 < 18; i11++) {
            View viewFindViewById = activity.findViewById(((Integer) InterfaceC1065d0.impl().map(new N0.e(iArr[i11], i10)).orElse(Integer.valueOf(PsExtractor.VIDEO_STREAM_MASK))).intValue());
            if (viewFindViewById != null) {
                map.put(viewFindViewById, Integer.valueOf(viewFindViewById.getImportantForAccessibility()));
            }
        }
    }

    public final void jc() {
        int i10 = 2;
        Log.d(this.TAG, "launchContentView: ready", new Object[0]);
        OCRContentView oCRContentView = this.f18380h;
        C3233a c3233a = oCRContentView.b;
        ArrayList<C3233a.d> arrayList = c3233a.f27889a;
        arrayList.clear();
        if (c3233a.f27897l != null) {
            int i11 = 0;
            while (true) {
                OCRData.OCRParagraph[] oCRParagraphArr = c3233a.f27897l.paragraphs;
                if (i11 >= oCRParagraphArr.length) {
                    break;
                }
                for (OCRData.OCRLine oCRLine : oCRParagraphArr[i11].lines) {
                    arrayList.add(new C3233a.d(oCRLine, c3233a.f27891f));
                }
                i11++;
            }
        }
        C3233a.b bVar = c3233a.f27890c;
        bVar.f27899a = -1;
        bVar.b = -1;
        C3233a.b bVar2 = c3233a.d;
        bVar2.f27899a = -1;
        bVar2.b = -1;
        c3233a.j();
        OCRContentAccessHelper oCRContentAccessHelper = oCRContentView.f18400c;
        ArrayList arrayList2 = oCRContentAccessHelper.f18398c;
        arrayList2.clear();
        List listUnmodifiableList = Collections.unmodifiableList(oCRContentAccessHelper.f18397a.f27889a);
        for (int i12 = 0; i12 < listUnmodifiableList.size(); i12++) {
            arrayList2.add(C0535a3.u(((C3233a.d) listUnmodifiableList.get(i12)).b));
        }
        ViewCompat.setAccessibilityDelegate(oCRContentView, oCRContentAccessHelper);
        if (C0628t2.f402f.d) {
            oCRContentAccessHelper.sendEventForVirtualView(0, 8);
        }
        this.f18380h.setVisibility(0);
        this.f18380h.setEnabled(true);
        ParticleAnimView particleAnimView = this.f18378f;
        if (particleAnimView.f18439f) {
            Log.d("ParticleAnimView", "stopAnim: ", new Object[0]);
            particleAnimView.removeCallbacks(particleAnimView.d);
            particleAnimView.setVisibility(8);
            particleAnimView.f18439f = false;
        }
        this.b.removeCallbacks(this.f18392t);
        setClickEnable(true);
        if (this.f18380h.b.c()) {
            this.f18379g.setText(f.title_doc4_recognize_page_hint);
            OCRContentView oCRContentView2 = this.f18380h;
            if (!Yb.e.b(oCRContentView2.f18409n)) {
                oCRContentView2.f18409n = new AnimatorSet();
                int i13 = oCRContentView2.f18399a;
                ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(0, i13);
                valueAnimatorOfArgb.addUpdateListener(new g(oCRContentView2, i10));
                ValueAnimator valueAnimatorOfArgb2 = ValueAnimator.ofArgb(i13, 0);
                valueAnimatorOfArgb2.addUpdateListener(new C1523j(oCRContentView2, i10));
                oCRContentView2.f18409n.addListener(new C3498a(oCRContentView2));
                oCRContentView2.f18409n.playSequentially(valueAnimatorOfArgb, valueAnimatorOfArgb2);
                oCRContentView2.f18409n.setInterpolator(new Ui.g());
                oCRContentView2.f18409n.setDuration(500L);
                oCRContentView2.f18409n.start();
            }
        } else {
            Log.d(this.TAG, "launchContentView: ocr result null", new Object[0]);
            this.f18379g.setText(f.msg_toast_doc4_text_not_found);
            i iVar = new i();
            iVar.f3746a = "key_common_tips";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("M_capture_", "attr_module_name");
            iVar.a(new Lb.a(null, "ocr_notextdetected_tip"));
            iVar.d();
        }
        this.f18387o = Yb.e.c(new Yb.a(500L, this.f18376a, new View[]{this.f18379g, this.f18382j}, 4), true);
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 != 1 || !Ib()) {
            return false;
        }
        if (isEnableClick()) {
            Log.d(this.TAG, "onBackEvent: hide ocr content", new Object[0]);
            ac();
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Ib()) {
            int id2 = view.getId();
            if (id2 == C3153d.transition_view) {
                if (!isEnableClick() || Yb.e.b(this.f18387o)) {
                    return;
                }
                Log.d(this.TAG, "onClick: transition view", new Object[0]);
                ac();
                return;
            }
            if (id2 == C3153d.btn_close && isEnableClick() && view.getVisibility() == 0) {
                Log.d(this.TAG, "onClick: close button", new Object[0]);
                ac();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (Yb.e.b(this.f18386n)) {
            this.f18386n.cancel();
        } else {
            this.f18380h.a();
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if ((i11 & 4) != 0 || ((i11 & 8) != 0 && C3290b.L())) {
            Zb();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        g.a.f8386a.a(InterfaceC2898a.class, this);
        registerBackStack(this);
    }

    public final void sc() {
        Log.d(this.TAG, "onDismiss", new Object[0]);
        InterfaceC1065d0.impl().ifPresent(new C2288A(7));
        setClickEnable(true);
        Disposable disposable = this.f18394w;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        this.f18394w.dispose();
    }

    public final void ud(boolean z4) {
        HashMap<View, Integer> map = this.f18377c;
        if (z4) {
            ViewCompat.setImportantForAccessibility(this.d, 1);
            map.forEach(new C3376d());
        } else {
            ViewCompat.setImportantForAccessibility(this.d, 4);
            map.forEach(new ta.e());
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        g.a.f8386a.b(InterfaceC2898a.class, this);
        unRegisterBackStack(this);
        if (Yb.e.b(this.f18386n)) {
            this.f18386n.cancel();
            return;
        }
        Handler handler = this.b;
        h hVar = this.f18393u;
        if (handler.hasCallbacks(hVar)) {
            handler.removeCallbacks(hVar);
            ParticleAnimView particleAnimView = this.f18378f;
            if (particleAnimView.f18439f) {
                Log.d("ParticleAnimView", "stopAnim: ", new Object[0]);
                particleAnimView.removeCallbacks(particleAnimView.d);
                particleAnimView.setVisibility(8);
                particleAnimView.f18439f = false;
            }
            handler.removeCallbacks(this.f18392t);
        } else {
            this.f18380h.a();
            C1113c.a(new Animator[]{this.f18387o, this.f18388p}, Yb.d.f10301a);
        }
        Zb();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        int i10 = 0;
        super.updateView(view, bundle);
        this.f18380h.a();
        if (C3290b.P() || C3290b.K() || C3290b.L()) {
            Zb();
            return;
        }
        this.f18379g.setVisibility(4);
        this.f18382j.setVisibility(4);
        Rect rectI = C3290b.U() ? v.i() : C3290b.t(0);
        int iMax = Math.max(C3290b.G(), rectI.top);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C3151b.ocr_content_bound_top_margin);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(C3151b.ocr_content_bound_bottom_margin);
        int i11 = rectI.bottom;
        int iMin = (dimensionPixelSize2 + i11) - Math.min(i11, C3294f.f28100f - C3294f.i());
        int dimensionPixelSize3 = C3290b.N() ? getResources().getDimensionPixelSize(C3151b.ocr_content_bound_horizontal_margin_gallery_mode) : getResources().getDimensionPixelSize(C3151b.ocr_content_bound_horizontal_margin);
        this.f18384l.setGuidelineBegin(iMax);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f18383k.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = dimensionPixelSize;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = ((rectI.height() - (iMax - rectI.top)) - dimensionPixelSize) - iMin;
        ((ViewGroup.MarginLayoutParams) layoutParams).width = rectI.width() - (dimensionPixelSize3 * 2);
        this.f18383k.setLayoutParams(layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f18381i.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = C3290b.e() ? C3290b.F(getContext()) : C3290b.l();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.f18382j.getLayoutParams();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.T() && C3290b.U()) {
            layoutParams3.gravity = 3;
            this.f18381i.setPadding(0, 0, 0, 0);
            if (C3290b.e()) {
                if (C3294f.f28108n) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = getResources().getDimensionPixelSize(C3151b.pad_bottom_popup_tips_margin_left_land) + C3290b.p(1).left;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = getResources().getDimensionPixelSize(C3151b.pad_bottom_popup_tips_bottom_margin_land) + androidx.constraintlayout.core.a.d(1, C3294f.f28100f, 2);
                    ((ViewGroup.MarginLayoutParams) layoutParams2).width = C3290b.p(0).width() - ((C3290b.p(1).height() - C3290b.p(5).height()) / 2);
                } else {
                    int i12 = C3290b.p(1).left;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = i12;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = i12;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = getResources().getDimensionPixelSize(C3151b.pad_bottom_popup_tips_bottom_margin) + androidx.constraintlayout.core.a.d(0, C3294f.f28100f, 2);
                }
            } else if (C3294f.f28108n) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = getResources().getDimensionPixelSize(C3151b.bottom_popup_tips_left_margin_bottom);
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = androidx.constraintlayout.core.a.d(0, C3294f.f28100f, 2);
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = 0;
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = androidx.constraintlayout.core.a.d(4, C3294f.f28100f, 2);
            }
        } else {
            layoutParams3.gravity = GravityCompat.START;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = C3290b.z();
        }
        this.f18382j.setLayoutParams(layoutParams3);
        this.f18381i.setLayoutParams(layoutParams2);
        if (Ib()) {
            this.f18383k.post(new RunnableC3375c(this, i10));
        } else {
            this.f18383k.post(new W2(this, 28));
        }
    }

    public final void wc(OCRData.OCRResult oCRResult, long j10) {
        Log.d(this.TAG, "onOCRRecognitionDone: ", new Object[0]);
        if (!Ib() || this.f18395x != j10) {
            Log.w(this.TAG, "onOCRRecognitionDone: ocr content dismissed, or task out of date, ignore the result", new Object[0]);
            return;
        }
        this.f18390r = true;
        this.f18380h.setOCRResult(oCRResult);
        ValueAnimator valueAnimator = this.e.f18435i;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - this.f18389q >= 600) {
                jc();
                return;
            }
            Handler handler = this.b;
            h hVar = this.f18393u;
            handler.removeCallbacks(hVar);
            handler.postDelayed(hVar, 600 - jElapsedRealtime);
        }
    }

    @Override // com.xiaomi.camera.features.ocr.ui.widgets.OCRContentView.a
    public final void x0(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (this.f18379g.getVisibility() == 0 && zIsEmpty) {
            return;
        }
        if (this.f18379g.getVisibility() == 0 || zIsEmpty) {
            if (Yb.e.b(this.f18388p)) {
                this.f18388p.cancel();
            }
            if (zIsEmpty) {
                this.f18388p = Yb.e.a(this.f18379g);
            } else {
                this.f18388p = Yb.e.c(new Yb.a(0L, (j) null, new View[]{this.f18379g}, 7), false);
            }
        }
    }
}
