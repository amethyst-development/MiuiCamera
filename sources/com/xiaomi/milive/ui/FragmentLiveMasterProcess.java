package com.xiaomi.milive.ui;

import A.C;
import A.C0534a2;
import A.C0558f1;
import A.C0563g1;
import A.C0580j3;
import A.C0617r1;
import A.C0622s1;
import A.C0628t2;
import A.C0635v;
import A.F;
import A.H;
import A.P0;
import A.RunnableC0532a0;
import A.W;
import A.Z;
import A.b4;
import A3.B;
import A3.C0665b0;
import A3.C0671c2;
import A3.C0680f;
import A3.C0727t;
import A3.C0737w0;
import A3.C0742y;
import A3.H2;
import Dh.n;
import K2.j;
import Oc.a;
import Qc.a;
import Qc.w;
import Rc.f;
import Rc.h;
import Sc.c;
import Sc.d;
import U1.b;
import V1.C1055f;
import V1.C1056g;
import V3.A0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1088p;
import V3.Y;
import V3.c1;
import V3.e1;
import Xb.u;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.fragment.app.FragmentManager;
import c1.l;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.DragLayout;
import com.android.camera.ui.j0;
import com.android.camera2.compat.theme.custom.cv.more.DragAnimationConfigCV;
import com.xiaomi.milive.data.EffectItem;
import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.milive.data.LiveVideoClip;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import com.xiaomi.milive.music.FragmentMusicPopup;
import d0.C2188a;
import d0.C2190c;
import f0.v0;
import g5.InterfaceC2632a;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import k3.g;
import k3.o;
import l5.C2882b;
import miuix.animation.Folme;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentLiveMasterProcess extends BaseFragment implements j0, DragLayout.c, f, View.OnTouchListener, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CameraSnapView f19265a;
    public ViewGroup b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19266c;
    public LiveMasterProcessing d;
    public v0 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f19267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FragmentMusicPopup f19268g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f19269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f19270i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f19271j;

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void E8(Z z4) {
        Log.d(this.TAG, "onPromptShrink", new Object[0]);
        this.b.setVisibility(0);
        AnimState animState = new AnimState("trans_start");
        ViewProperty viewProperty = ViewProperty.ALPHA;
        AnimState animStateAdd = animState.add(viewProperty, 0.0d);
        ViewProperty viewProperty2 = ViewProperty.TRANSLATION_Y;
        Folme.useAt(this.b).state().setTo(animStateAdd.add(viewProperty2, -100.0d)).to(j.k("trans_end", viewProperty, 1.0d).add(viewProperty2, 0.0d), DragLayout.getAnimationConfig().getPromptAnimConfig());
    }

    @Override // Rc.f
    public final boolean G4() {
        return this.f19266c;
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void L6(boolean z4) {
        e1 e1VarA = e1.a();
        if (e1VarA != null && e1VarA.isExtraMenuShowing()) {
            e1VarA.hideExtraMenu();
        }
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            DragAnimationConfigCV.onDragStart(viewGroup, z4, false);
        }
    }

    @Override // Rc.f
    public final boolean S8() {
        return (H2.l(W.h(new StringBuilder(), a.f6190k, "effect.json")) || Eh.a.d()) ? false : true;
    }

    @Override // com.android.camera.ui.DragLayout.c
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void T6(RunnableC0532a0 runnableC0532a0) {
        e1.impl().ifPresent(new C0727t(17));
        this.b.setVisibility(4);
        this.b.setAlpha(0.0f);
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void Z(int i10, boolean z4) {
        ViewGroup viewGroup;
        if (C3290b.V() || (viewGroup = this.b) == null) {
            return;
        }
        viewGroup.setTranslationY(i10);
        DragAnimationConfigCV.onDragProgress(this.b, i10, z4, false);
    }

    @Override // Rc.f
    public final void Zf() {
        if (S8()) {
            b4.c(getContext(), R.string.fqc, false);
        } else {
            InterfaceC1065d0.impl().ifPresent(new H(26));
        }
    }

    @Override // Rc.f
    public final void b() {
        this.f19266c = false;
        b bVarB = b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        bVarB.d((int) Long.parseLong(((C2188a) Z.a.g().v(C2188a.class)).getComponentValue(190)));
        bVarB.d = true;
        this.f19265a.t(bVarB);
    }

    @Override // Rc.f
    public final void b0(boolean z4) {
        Optional<U> map = Rc.j.impl().map(new C0665b0(1));
        Boolean bool = Boolean.FALSE;
        if (((Boolean) map.orElse(bool)).booleanValue()) {
            return;
        }
        FragmentMusicPopup fragmentMusicPopup = this.f19268g;
        if (fragmentMusicPopup == null || !fragmentMusicPopup.isShowing()) {
            int duration = 0;
            Log.d(this.TAG, "prepare recordUi: ", new Object[0]);
            if (this.f19265a.getVisibility() == 8) {
                this.f19265a.setVisibility(0);
                v0 v0VarB = v0.b(this.mCurrentMode);
                v0VarB.e = C0671c2.l(this.mCurrentMode, -1);
                v0VarB.d = C0671c2.o(this.mCurrentMode);
                C0671c2.q(this.mCurrentMode);
                this.e = v0VarB;
                this.f19265a.setParameters(v0VarB);
                this.f19265a.s();
                this.f19266c = false;
            }
            List<LiveVideoClip> clipList = this.d.getCurrentWorkspaceItem().getVideoSegment().getClipList();
            boolean zBooleanValue = ((Boolean) Rc.a.impl().map(new C0635v(7)).orElse(bool)).booleanValue();
            boolean zIsInWorkSpaceRecording = this.d.isInWorkSpaceRecording();
            if (z4 || (!clipList.isEmpty() && !zIsInWorkSpaceRecording && zBooleanValue)) {
                Z.a.f().Z(false);
                Rc.a.impl().ifPresent(new P.a(1));
                ArrayList arrayList = new ArrayList();
                Iterator<LiveVideoClip> it = clipList.iterator();
                while (it.hasNext()) {
                    duration = (int) (it.next().getDuration() + ((long) duration));
                    arrayList.add(Float.valueOf(((duration * 1.0f) / 1000.0f) * 6.0f));
                }
                this.f19265a.setSegmentRatios(arrayList);
            }
            c1.impl().ifPresent(new B(this, 9));
        }
    }

    @Override // com.android.camera.ui.j0
    public final boolean blockSnap() {
        return false;
    }

    @Override // Rc.f
    public final void c() {
        this.f19266c = false;
        b bVarB = b.b(this.mCurrentMode, false, false, false, false);
        bVarB.a();
        this.f19265a.t(bVarB);
        if (C0628t2.f402f.d) {
            this.f19265a.setContentDescription(getString(R.string.eu4));
        }
        this.f19265a.setParameters(this.e);
        if (this.d.getCurrentWorkspaceItem().isVideoAbandon()) {
            this.f19265a.s();
            return;
        }
        this.f19265a.setVisibility(8);
        C2882b cameraSnapAnimateDrawable = this.f19265a.getCameraSnapAnimateDrawable();
        cameraSnapAnimateDrawable.f23658f.e = 8;
        cameraSnapAnimateDrawable.invalidateSelf();
    }

    @Override // com.android.camera.ui.j0
    public final boolean canMultiCaptureByRunningCondition() {
        return false;
    }

    @Override // com.android.camera.ui.j0
    public final Boolean canMultiCaptureByStableCondition() {
        return Boolean.FALSE;
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.ui.j0
    public final boolean canSnap() {
        return false;
    }

    @Override // Rc.f
    public final void d() {
        b bVarB = b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        this.f19265a.l(bVarB);
    }

    @Override // Rc.f
    public final void doReverse() {
        CameraSnapView cameraSnapView = this.f19265a;
        if (cameraSnapView != null) {
            cameraSnapView.m();
        }
    }

    @Override // Rc.f
    public final void f() {
        b bVarB = b.b(this.mCurrentMode, false, false, false, false);
        bVarB.a();
        this.f19265a.k(bVarB);
        this.f19265a.a();
        if (C0628t2.f402f.d) {
            this.f19265a.setContentDescription(getString(R.string.eu4));
        }
        this.f19266c = true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 219;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eb_;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentLiveMasterProcess";
    }

    @Override // Rc.f
    public final void h() {
        this.f19266c = false;
        b bVarB = b.b(this.mCurrentMode, false, true, false, false);
        bVarB.a();
        this.f19265a.p(bVarB);
        if (C0628t2.f402f.d) {
            this.f19265a.setContentDescription(getString(R.string.eu_));
        }
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final void h7(boolean z4) {
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            if (z4) {
                viewGroup.setAlpha(0.0f);
                this.b.setVisibility(8);
                G4.a.e("attr_enter_more_mode_type", "value_enter_more_mode_by_pop", "slide", "none");
            } else {
                viewGroup.setAlpha(1.0f);
                this.b.setVisibility(0);
                this.b.setTranslationY(0.0f);
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.b = (ViewGroup) view.findViewById(R.id.live_preview_bottom_action);
        this.f19265a = (CameraSnapView) view.findViewById(R.id.live_preview_snap);
        this.f19269h = view.findViewById(R.id.music_list_container);
        this.f19270i = view.findViewById(R.id.music_cut_container);
        this.f19267f = (TextView) view.findViewById(R.id.remind_tv);
        this.f19265a.setSnapListener(this);
        view.setOnTouchListener(this);
        this.d = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);
        this.mCurrentMode = 190;
        if (C3290b.S() || C3290b.U()) {
            b0(false);
        }
        if (Z.a.f().g("live_master_remind_record", false)) {
            this.f19267f.setHighlightColor(getResources().getColor(android.R.color.transparent));
            this.f19267f.setTypeface(Typeface.create("mipro-medium", 0));
            String string = getResources().getString(R.string.fp1);
            Spanned spannedFromHtml = Html.fromHtml(string);
            URLSpan[] uRLSpanArr = (URLSpan[]) spannedFromHtml.getSpans(0, string.length(), URLSpan.class);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannedFromHtml);
            AtomicInteger atomicInteger = new AtomicInteger();
            AtomicInteger atomicInteger2 = new AtomicInteger();
            Arrays.stream(uRLSpanArr).forEach(new c(spannableStringBuilder, atomicInteger, spannedFromHtml, atomicInteger2));
            spannableStringBuilder.setSpan(new d(this), atomicInteger.get(), atomicInteger2.get(), 33);
            this.f19267f.setMovementMethod(LinkMovementMethod.getInstance());
            this.f19267f.setText(spannableStringBuilder);
            this.f19267f.setVisibility(0);
        }
        if (this.f19268g == null) {
            FragmentMusicPopup fragmentMusicPopup = new FragmentMusicPopup();
            this.f19268g = fragmentMusicPopup;
            fragmentMusicPopup.setContainerType(getContainerType());
        }
    }

    @Override // com.android.camera.ui.j0
    public final boolean isFeatureEnable() {
        return true;
    }

    @Override // Rc.f
    public final boolean m8() {
        FragmentMusicPopup fragmentMusicPopup = this.f19268g;
        if (fragmentMusicPopup == null || !fragmentMusicPopup.isShowing()) {
            return false;
        }
        u.c(getChildFragmentManager(), this.f19268g.getFragmentTag());
        this.f19268g.unRegisterProtocol();
        c1.impl().ifPresent(new P0(25));
        A0.impl().ifPresent(new C0680f(16));
        Rc.a.impl().ifPresent(new C0558f1(27));
        return true;
    }

    @Override // com.android.camera.ui.DragLayout.c
    public final boolean na() {
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyAfterFrameAvailable(int i10) {
        super.notifyAfterFrameAvailable(i10);
        b0(false);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (C3290b.S() || C3290b.U()) {
            b0(false);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, k3.j
    public final void notifyPreviewRectChange(final g gVar, final Rect rect, final float f10, final o oVar) {
        super.notifyPreviewRectChange(gVar, rect, f10, oVar);
        Rc.a.impl().ifPresent(new Consumer() { // from class: Sc.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((Rc.a) obj).notifyPreviewRectChange(gVar, rect, f10, oVar);
            }
        });
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        this.f19265a.h(this.e);
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        return m8();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        c1.impl().ifPresent(new C0617r1(24));
        LiveWorkspaceItem currentWorkspaceItem = this.d.getCurrentWorkspaceItem();
        currentWorkspaceItem.setVideoAbandon(false);
        c();
        currentWorkspaceItem.removeSelf(true);
        this.d.setCurrentWorkspaceItem(null);
        this.d.setWorkSpaceRecording(false);
        super.onDestroy();
        a.b.f8046a.f8044c.clear();
        w.f8082a = null;
        w.f8085g = null;
        w.b = 0;
        w.f8083c = null;
        ((C2190c) Z.a.g().v(C2190c.class)).b(null, getActivity().hashCode());
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapClick() {
        TextView textView = this.f19267f;
        if (textView != null && textView.getVisibility() == 0) {
            this.f19267f.setVisibility(8);
            Z.a.f().Z(false);
        }
        InterfaceC1088p.impl().ifPresent(new C(25));
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapDragging() {
        Log.d(this.TAG, "onSnapDragging: ", new Object[0]);
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapLongPress() {
        Log.d(this.TAG, "onSnapLongPress: ", new Object[0]);
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapLongPressCancelIn() {
        Log.d(this.TAG, "onSnapLongPressCancelIn: ", new Object[0]);
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapLongPressCancelOut() {
        Log.d(this.TAG, "onSnapLongPressCancelOut: ", new Object[0]);
    }

    @Override // com.android.camera.ui.j0
    public final void onSnapPrepare() {
        Log.d(this.TAG, "onSnapPrepare: ", new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        LiveMasterProcessing liveMasterProcessing;
        super.onStop();
        if (((Boolean) Rc.j.impl().map(new C0665b0(1)).orElse(Boolean.FALSE)).booleanValue() || (liveMasterProcessing = this.d) == null) {
            return;
        }
        liveMasterProcessing.updateState(1);
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        TextView textView = this.f19267f;
        if (textView != null && textView.getVisibility() == 0) {
            this.f19267f.setVisibility(8);
            Z.a.f().Z(false);
        }
        return false;
    }

    @Override // com.android.camera.ui.j0
    public final void onTrackSnapMissTaken(long j10) {
        Log.d(this.TAG, "onTrackSnapMissTaken: ", new Object[0]);
    }

    @Override // com.android.camera.ui.j0
    public final void onTrackSnapTaken(long j10) {
        Log.d(this.TAG, "onTrackSnapTaken: ", new Object[0]);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 4) {
            LiveMasterProcessing liveMasterProcessing = this.d;
            if (liveMasterProcessing != null) {
                liveMasterProcessing.getCurrentWorkspaceItem().removeSelf(true);
                this.d.setCurrentWorkspaceItem(null);
                this.d.setWorkSpaceRecording(false);
            }
            this.f19265a.setVisibility(8);
            C2882b cameraSnapAnimateDrawable = this.f19265a.getCameraSnapAnimateDrawable();
            cameraSnapAnimateDrawable.f23658f.e = 8;
            cameraSnapAnimateDrawable.invalidateSelf();
            c1.impl().ifPresent(new C0742y(18));
            n nVar = this.f19271j;
            if (nVar != null) {
                n.a aVar = nVar.d;
                if (aVar != null ? aVar.isShowing() : false) {
                    this.f19271j.d.dismiss();
                }
            }
        }
        InterfaceC1065d0.impl().ifPresent(new C0622s1(20));
        if (((Boolean) h.impl().map(new C0737w0(11)).orElse(Boolean.FALSE)).booleanValue()) {
            c1.impl().ifPresent(new C0680f(17));
            InterfaceC1086o.impl().ifPresent(new C0558f1(28));
            a4.d.impl().ifPresent(new F(29));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        list.add(this.f19265a);
    }

    @Override // Rc.f
    public final void qg() {
        InterfaceC1065d0.impl().ifPresent(new C0534a2(25));
        InterfaceC1086o.impl().ifPresent(new C(29));
        if (!this.f19268g.isAdded()) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            FragmentMusicPopup fragmentMusicPopup = this.f19268g;
            u.b(childFragmentManager, R.id.music_list_container, fragmentMusicPopup, fragmentMusicPopup.getFragmentTag());
            this.f19268g.registerProtocol();
        }
        A0.impl().ifPresent(new C0563g1(26));
        c1.impl().ifPresent(new P0(24));
        Rc.a.impl().ifPresent(new Qc.c(1));
        EffectItem currentEffect = this.d.getCurrentEffect();
        if (((Boolean) Rc.j.impl().map(new C0665b0(1)).orElse(Boolean.FALSE)).booleanValue()) {
            T4.a.c("mi_live_click_music", "preview_page");
        } else if (currentEffect == null) {
            T4.a.c("mi_live_click_music", "first_page");
        } else {
            T4.a.c("mi_live_click_music", "template_page");
        }
    }

    @Override // Rc.f
    public final void r8(View view) {
        if (getContext() == null) {
            return;
        }
        n nVar = new n(getContext(), view, R.style.h66);
        this.f19271j = nVar;
        new SupportMenuInflater(nVar.f2083a).inflate(R.menu.eoh, nVar.b);
        n nVar2 = this.f19271j;
        nVar2.e = new C0580j3(this, 2);
        nVar2.b(0, getResources().getDimensionPixelSize(R.dimen.c2k));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(f.class, this);
        registerBackStack(this);
        InterfaceC2632a.P3(this.TAG, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(f.class, this);
        unRegisterBackStack(this);
        InterfaceC2632a.cg(this.TAG, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f19269h.getLayoutParams();
        layoutParams.height = C3294f.f28100f / 2;
        layoutParams.gravity = 81;
        this.f19269h.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f19270i.getLayoutParams();
        layoutParams2.gravity = 80;
        this.f19270i.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.f19267f.getLayoutParams();
        if (!C3290b.U()) {
            if (C3290b.S()) {
                layoutParams3.gravity = 80;
                layoutParams3.height = Math.round(C3290b.h() * 0.7f);
                layoutParams3.bottomMargin = Math.round(C3290b.j() * 0.9f);
                layoutParams3.topMargin = Math.round(C3290b.h() * 0.3f);
                layoutParams4.gravity = 81;
                layoutParams4.bottomMargin = getResources().getDimensionPixelSize(R.dimen.c3d) + C3290b.j();
                return;
            }
            return;
        }
        Optional<l> optionalB = getCameraMainViewModel().b();
        if (optionalB.isPresent()) {
            C1055f c1055fC = optionalB.get().c();
            if (c1055fC != null) {
                FrameLayout.LayoutParams layoutParamsA = C1056g.a(getContext(), c1055fC.a(), C3294f.f28108n);
                layoutParams3.topMargin = layoutParamsA.topMargin;
                layoutParams3.bottomMargin = layoutParamsA.bottomMargin;
            }
            layoutParams3.gravity = 5;
            layoutParams3.width = C3290b.C();
            if (C3294f.f28108n) {
                layoutParams3.rightMargin = getResources().getDimensionPixelOffset(R.dimen.bdp) + j.b(4, C3294f.f28101g, 2);
            } else {
                layoutParams3.rightMargin = j.b(0, C3294f.f28101g, 2);
            }
            layoutParams3.leftMargin = C3294f.f28102h - layoutParams3.width;
            layoutParams4.gravity = 81;
            layoutParams4.bottomMargin = getResources().getDimensionPixelSize(R.dimen.c3d) + C3290b.j();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f19267f.getLayoutParams();
        layoutParams.gravity = 80;
        layoutParams.height = Math.round(C3290b.h() * (z4 ? 0.8f : 0.7f));
        layoutParams.bottomMargin = Math.round(C3290b.j() * 0.9f);
        layoutParams.topMargin = Math.round(C3290b.h() * 0.3f);
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.c3d) + C3290b.j();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f19265a.getLayoutParams();
        layoutParams.gravity = 17;
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.c3r);
    }
}
