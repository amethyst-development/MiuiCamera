package com.android.camera.fragment.dialog;

import G1.d;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import m.C2932d;
import m.C2933e;
import m.C2938j;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006J\u0012\u0010\u0016\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J&\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0017J\b\u0010\u001e\u001a\u00020\u0014H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002J\b\u0010 \u001a\u00020\u0014H\u0016J\b\u0010!\u001a\u00020\u0014H\u0016J\u0012\u0010\"\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\bH\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/android/camera/fragment/dialog/FragmentSecondScreenAuthorize;", "Lcom/android/camera/fragment/dialog/BaseDialogFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "mAuthorizeListener", "Lcom/android/camera/guide/DualScreenManager$AuthorizeListener;", "mAgreeButton", "Landroid/view/View;", "mExitButton", "mAuthorizeParentLayout", "mAuthorizeLayout", "mExitInnerScreenLayout", "mWaitingAuthorizeLayout", "mWaitingAuthorizeExitView", "mExitLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "mLottieDrawable", "Lcom/airbnb/lottie/LottieDrawable;", "setAuthorizeListener", "", "authorizeListener", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "updateView4SecondScreen", "updateView4Normal", "onDestroyView", "onStop", "onClick", "v", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FragmentSecondScreenAuthorize extends BaseDialogFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DualScreenManager.a f14015a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f14016c;
    public View d;
    public View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f14017f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f14018g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f14019h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LottieAnimationView f14020i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2938j f14021j = new C2938j();

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v2) {
        FragmentActivity activity;
        Integer numValueOf = v2 != null ? Integer.valueOf(v2.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.authorize_agree) {
            DualScreenManager.a aVar = this.f14015a;
            if (aVar != null) {
                aVar.b();
            }
            View view = this.f14018g;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.e;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.authorize_exit) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
                return;
            }
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != R.id.waiting_authorize_exit_view || (activity = getActivity()) == null) {
            return;
        }
        activity.finish();
    }

    @Override // androidx.fragment.app.Fragment
    @JacocoForceIgnore
    @SuppressLint({"ClickableViewAccessibility"})
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ViewGroup.LayoutParams layoutParams;
        l.f(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.e8n, container, false);
        View viewFindViewById = viewInflate.findViewById(R.id.authorize_parent_layout);
        this.d = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setOnTouchListener(new d());
        }
        this.e = viewInflate.findViewById(R.id.goto_authorize_layout);
        this.f14018g = viewInflate.findViewById(R.id.waiting_authorize_layout);
        this.f14017f = viewInflate.findViewById(R.id.exit_main_screen_layout);
        this.b = viewInflate.findViewById(R.id.authorize_agree);
        this.f14016c = viewInflate.findViewById(R.id.authorize_exit);
        this.f14019h = viewInflate.findViewById(R.id.waiting_authorize_exit_view);
        this.f14020i = (LottieAnimationView) viewInflate.findViewById(R.id.exit_main_screen_lottie_view);
        View view = this.f14019h;
        if (view != null) {
            view.setOnClickListener(this);
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
        View view3 = this.f14016c;
        if (view3 != null) {
            view3.setOnClickListener(this);
        }
        if (C3290b.Y()) {
            View view4 = this.d;
            ViewGroup.LayoutParams layoutParams2 = view4 != null ? view4.getLayoutParams() : null;
            if (layoutParams2 != null) {
                layoutParams2.width = C3294f.f28101g;
            }
            if (layoutParams2 != null) {
                layoutParams2.height = C3294f.f28100f;
            }
            View view5 = this.e;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            View view6 = this.f14018g;
            if (view6 != null) {
                view6.setVisibility(8);
            }
            View view7 = this.f14017f;
            if (view7 != null) {
                view7.setVisibility(8);
            }
            View view8 = this.e;
            ViewGroup.LayoutParams layoutParams3 = view8 != null ? view8.getLayoutParams() : null;
            l.d(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            View view9 = this.f14018g;
            layoutParams = view9 != null ? view9.getLayoutParams() : null;
            l.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            Rect rectY = C3290b.y();
            if (rectY == null) {
                marginLayoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.dfb);
                marginLayoutParams2.leftMargin = getResources().getDimensionPixelSize(R.dimen.dfb);
            } else {
                int i10 = rectY.right;
                marginLayoutParams.leftMargin = i10;
                marginLayoutParams2.leftMargin = i10;
            }
            int i11 = C3294f.f28101g;
            marginLayoutParams.width = i11 - marginLayoutParams.leftMargin;
            marginLayoutParams2.width = i11 - marginLayoutParams2.leftMargin;
        } else {
            View view10 = this.f14017f;
            layoutParams = view10 != null ? view10.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.width = C3294f.f28101g;
            }
            if (layoutParams != null) {
                layoutParams.height = C3294f.f28100f;
            }
            View view11 = this.f14017f;
            if (view11 != null) {
                view11.setVisibility(0);
            }
            View view12 = this.e;
            if (view12 != null) {
                view12.setVisibility(8);
            }
            View view13 = this.f14018g;
            if (view13 != null) {
                view13.setVisibility(8);
            }
            C2932d c2932d = C2933e.d(Global.getApplication().getApplicationContext(), R.raw.go_second_screen).f23988a;
            C2938j c2938j = this.f14021j;
            c2938j.i(c2932d);
            c2938j.u(0.38f);
            c2938j.t(-1);
            LottieAnimationView lottieAnimationView = this.f14020i;
            if (lottieAnimationView != null) {
                lottieAnimationView.setImageDrawable(c2938j);
            }
            c2938j.f();
        }
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C2938j c2938j = this.f14021j;
        c2938j.f23930g.clear();
        c2938j.f23928c.cancel();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        DualScreenManager.a aVar;
        super.onStop();
        View view = this.f14017f;
        if (view == null || view.getVisibility() != 0 || (aVar = this.f14015a) == null) {
            return;
        }
        aVar.b();
    }
}
