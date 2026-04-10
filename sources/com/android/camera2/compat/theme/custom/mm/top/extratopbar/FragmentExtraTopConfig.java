package com.android.camera2.compat.theme.custom.mm.top.extratopbar;

import A.B2;
import A.C0591m;
import A.H2;
import A.T0;
import A3.P0;
import L0.L;
import Q1.d;
import Q1.e;
import S3.f;
import S3.g;
import V3.B;
import V3.K;
import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c1.l;
import com.android.camera.R;
import com.android.camera.data.data.j;
import com.android.camera.features.mode.capture.p;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughImageView;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.IntPredicate;
import miuix.appcompat.app.AlertDialog;
import r2.g;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentExtraTopConfig extends BaseFragment implements View.OnClickListener, K, d.InterfaceC0089d {
    private AlertDialog mAlertDialog;
    private ExtraTopBarLayout mExtraTopBarLayout;

    private void handleExtraTopBarNeedHideViews(Consumer<View> consumer) {
        ExtraTopBarLayout extraTopBarLayout = this.mExtraTopBarLayout;
        List<StrikethroughImageView> views = extraTopBarLayout != null ? extraTopBarLayout.getViews() : null;
        if (views == null || views.size() <= 0) {
            return;
        }
        views.stream().filter(new L(3)).forEach(consumer);
    }

    private boolean isExtraTopBarNeedHideItem(int i10) {
        return (i10 == 234 || i10 == 238 || i10 == 233) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$handleExtraTopBarNeedHideViews$2(StrikethroughImageView strikethroughImageView) {
        g gVar = (g) strikethroughImageView.getTag();
        if (gVar == null) {
            return true;
        }
        int i10 = gVar.f27820c;
        return (i10 == 238 || i10 == 233) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$hideConfigItem$5(g gVar, int i10) {
        return i10 == gVar.f27820c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hideConfigItem$6(int[] iArr, StrikethroughImageView strikethroughImageView) {
        final g gVar = (g) strikethroughImageView.getTag();
        if (Arrays.stream(iArr).anyMatch(new IntPredicate() { // from class: com.android.camera2.compat.theme.custom.mm.top.extratopbar.b
            @Override // java.util.function.IntPredicate
            public final boolean test(int i10) {
                return FragmentExtraTopConfig.lambda$hideConfigItem$5(gVar, i10);
            }
        })) {
            strikethroughImageView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFoldStateChange$9(l lVar) {
        if (lVar.f().b()) {
            notifyLayoutChange();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$showConfigItem$7(g gVar, int i10) {
        return i10 == gVar.f27820c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showConfigItem$8(int[] iArr, StrikethroughImageView strikethroughImageView) {
        final g gVar = (g) strikethroughImageView.getTag();
        if (Arrays.stream(iArr).anyMatch(new IntPredicate() { // from class: com.android.camera2.compat.theme.custom.mm.top.extratopbar.c
            @Override // java.util.function.IntPredicate
            public final boolean test(int i10) {
                return FragmentExtraTopConfig.lambda$showConfigItem$7(gVar, i10);
            }
        })) {
            strikethroughImageView.setVisibility(gVar.f27822g.updateResource(this.mCurrentMode).f27839j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showExtraTopConfig$1(View view) {
        Object tag = view.getTag();
        if (tag == null || !(tag instanceof g)) {
            view.setVisibility(0);
        } else {
            view.setVisibility(((g) tag).f27822g.updateResource(getCameraMainViewModel().f18266i.getModuleIndex()).f27839j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showManualParameterResetDialog$3(DialogInterface dialogInterface) {
        this.mAlertDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showManualParameterResetDialog$4(B b) {
        AlertDialog alertDialogO7 = b.O7(getContext());
        this.mAlertDialog = alertDialogO7;
        alertDialogO7.setOnDismissListener(new G1.c(this, 3));
    }

    private void updateExtraTopBarData(int i10, Optional<l> optional) {
        IExtraTopBarUIConfig flipTopBarUIConfig;
        ArrayList arrayListK = optional.get().k();
        if (C3290b.P()) {
            flipTopBarUIConfig = new LaptopUIConfig();
        } else if (C3290b.N()) {
            flipTopBarUIConfig = new GalleryUIConfig();
        } else if (C3290b.U()) {
            flipTopBarUIConfig = new PadUIConfig();
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            flipTopBarUIConfig = (C3594c.c() || C3299k.c()) ? new FlipTopBarUIConfig() : new CommonUIConfig();
        }
        this.mExtraTopBarLayout.updateDatas(i10, arrayListK, this, flipTopBarUIConfig);
    }

    private void updateExtraTopBarLayout(View view) {
        if (C3294f.s() || C3290b.Y()) {
            view.setVisibility(8);
            return;
        }
        view.setVisibility(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = C3294f.f28105k / 2;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bvw);
        } else if (C3299k.c()) {
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bvw);
            layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.bvw);
        }
        view.setLayoutParams(layoutParams);
    }

    private void updateExtraTopBarTintColor() {
        this.mExtraTopBarLayout.notifyThemeChanged();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public int getB() {
        return 199;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public int getLayoutResourceId() {
        return R.layout.e9_;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public String getLogTag() {
        return "FragmentExtraTopConfig";
    }

    @Override // V3.K
    public void hideConfigItem(int... iArr) {
        if (isAdded()) {
            ExtraTopBarLayout extraTopBarLayout = this.mExtraTopBarLayout;
            List<StrikethroughImageView> views = extraTopBarLayout != null ? extraTopBarLayout.getViews() : null;
            if (views == null || views.size() <= 0) {
                return;
            }
            views.stream().forEach(new H2(iArr, 29));
        }
    }

    @Override // V3.K
    public void hideExtraTopConfig(boolean z4) {
        if (isAdded()) {
            handleExtraTopBarNeedHideViews(new p(20));
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        ExtraTopBarLayout extraTopBarLayout = (ExtraTopBarLayout) view;
        this.mExtraTopBarLayout = extraTopBarLayout;
        extraTopBarLayout.initView();
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        int resetType = getResetType();
        if (resetType == 4) {
            provideAnimateElement(i11, null, resetType);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    public void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (this.mExtraTopBarLayout != null) {
            if (C3290b.P() && j.I()) {
                j.o0(false);
            }
            Optional<l> optionalB = getCameraMainViewModel().b();
            if (optionalB.isPresent()) {
                updateExtraTopBarData(this.mCurrentMode, optionalB);
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public void notifyThemeChanged(int i10, int i11) {
        super.notifyThemeChanged(i10, i11);
        updateExtraTopBarTintColor();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g gVar = (g) view.getTag();
        boolean z4 = gVar == null || isExtraTopBarNeedHideItem(gVar.f27820c);
        if (Z3.a.b() && z4) {
            Log.d(this.TAG, "TopBar onClick: doing action", new Object[0]);
            return;
        }
        if (!isEnableClick()) {
            Log.d(this.TAG, "TopBar onClick: disable click", new Object[0]);
            return;
        }
        View.OnClickListener onClickListener = gVar.f27824i;
        if (onClickListener != null) {
            gVar.e = true;
            onClickListener.onClick(view);
        }
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerAnimationEnd(int i10, int i11, boolean z4, boolean z7) {
    }

    @Override // V3.InterfaceC1061b0
    public /* bridge */ /* synthetic */ void onContainerVisibilityChange(int i10, int i11, boolean z4) {
    }

    @Override // Q1.d.InterfaceC0089d
    public void onFoldStateChange(int i10, int i11, boolean z4) {
        Optional<l> optionalB = getCameraMainViewModel().b();
        if (optionalB.isPresent()) {
            optionalB.ifPresent(new T0(this, 26));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        e.c().f7980a.c(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        e.c().f7980a.d(this);
        AlertDialog alertDialog = this.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.mAlertDialog = null;
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        Log.d(this.TAG, B2.e(i10, i11, "provideAnimateElement mode = ", " resetType = "), new Object[0]);
        Optional<l> optionalB = getCameraMainViewModel().b();
        if (optionalB.isPresent()) {
            updateExtraTopBarData(i10, optionalB);
            updateExtraTopBarTintColor();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void register(f fVar) {
        super.register(fVar);
        g.a.f8386a.a(K.class, this);
    }

    @SuppressLint({"WrongConstant"})
    public void showConfigItem(int... iArr) {
        if (isAdded()) {
            ExtraTopBarLayout extraTopBarLayout = this.mExtraTopBarLayout;
            List<StrikethroughImageView> views = extraTopBarLayout != null ? extraTopBarLayout.getViews() : null;
            if (views == null || views.size() <= 0) {
                return;
            }
            views.stream().forEach(new P0(3, this, iArr));
        }
    }

    @Override // V3.K
    @SuppressLint({"WrongConstant"})
    public void showExtraTopConfig() {
        if (isAdded()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if ((!C3593b.G() || C3294f.t() || C3294f.u()) && !C3299k.c()) {
                handleExtraTopBarNeedHideViews(new C0591m(this, 23));
                return;
            }
            Optional<l> optionalB = getCameraMainViewModel().b();
            if (optionalB.isPresent()) {
                updateExtraTopBarData(this.mCurrentMode, optionalB);
            }
        }
    }

    @Override // V3.K
    @JacocoForceIgnore
    public void showManualParameterResetDialog() {
        if (this.mAlertDialog != null) {
            return;
        }
        B.impl().ifPresent(new A3.B(this, 28));
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void unRegister(f fVar) {
        super.unRegister(fVar);
        g.a.f8386a.b(K.class, this);
    }

    @Override // V3.K
    public void updateExtraConfigItem(int... iArr) {
        if (isAdded()) {
            for (int i10 : iArr) {
                this.mExtraTopBarLayout.notifyExtraTopBarItemChanged(i10);
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        updateExtraTopBarLayout(view);
        ExtraTopBarLayout extraTopBarLayout = this.mExtraTopBarLayout;
        if (extraTopBarLayout != null) {
            extraTopBarLayout.updateLayout();
        }
    }
}
