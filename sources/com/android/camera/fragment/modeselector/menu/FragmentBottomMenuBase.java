package com.android.camera.fragment.modeselector.menu;

import A.C0576j;
import A3.C0729t1;
import O.b;
import O1.C0969c;
import S3.f;
import S3.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1074i;
import V3.InterfaceC1076j;
import V3.InterfaceC1084n;
import Y.d;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.C1505i;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.custom.cv.ui.BottomMenuTextView;
import hd.C2701c;
import io.reactivex.Completable;
import java.util.List;
import m2.C2944b;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class FragmentBottomMenuBase extends BaseFragment implements InterfaceC1084n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f14464a;
    public LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f14465c;

    public interface a {
        TextView e(ViewGroup viewGroup);
    }

    public FragmentBottomMenuBase(a aVar) {
        this.f14465c = aVar;
    }

    @Override // V3.InterfaceC1084n
    public final void He() {
        animateViews(1, (List<Completable>) null, this.b);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 245;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return C3290b.Y() ? R.layout.e_7 : R.layout.e_6;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final int getPADLayoutResourceId() {
        return R.layout.e_7;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public void initView(@NonNull View view) {
        super.initView(view);
        this.f14464a = (ViewGroup) view.findViewById(R.id.beauty_operate_menu_p);
        this.b = (LinearLayout) view.findViewById(R.id.beauty_operate_menu);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 == 4 && Y.a.f10219f.b) {
            wc();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isFoldable", type = 0)
    public void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (Y.a.f10219f.b) {
            wc();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public void notifyThemeChanged(int i10, int i11) {
        wc();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 4) {
            InterfaceC1065d0.impl().ifPresent(new C2701c(6));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment
    public Animation provideEnterAnimation(int i10) {
        Completable.create(new O.a(this.b)).subscribe();
        return super.provideEnterAnimation(i10);
    }

    @Override // com.android.camera.fragment.BaseFragment
    public Animation provideExitAnimation(int i10) {
        b.d(this.b);
        return super.provideExitAnimation(i10);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(InterfaceC1084n.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(InterfaceC1084n.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14464a.getLayoutParams();
        layoutParams.height = this.b.getResources().getDimensionPixelSize(R.dimen.be6);
        layoutParams.bottomMargin = (C3290b.z() - (C3290b.P() ? 0 : C3290b.w())) + (((Boolean) InterfaceC1065d0.impl().map(new C2944b(0)).orElse(Boolean.FALSE)).booleanValue() ? ((Integer) InterfaceC1076j.impl().map(new C1505i(this, 2)).orElse(Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.bp_)))).intValue() : ((Integer) g.a.f8386a.d(InterfaceC1074i.class).map(new C0729t1(this, 3)).orElse(Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.bp_)))).intValue());
        layoutParams.gravity = 81;
        this.f14464a.setLayoutParams(layoutParams);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams2.height = -1;
        this.b.setLayoutParams(layoutParams2);
        wc();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14464a.getLayoutParams();
        if (z4) {
            layoutParams.bottomMargin = C3290b.w() + layoutParams.bottomMargin;
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Simple(View view, @Nullable Bundle bundle, boolean z4) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14464a.getLayoutParams();
        layoutParams.height = this.b.getResources().getDimensionPixelSize(R.dimen.be6);
        layoutParams.bottomMargin = C3290b.j() + (((Boolean) InterfaceC1065d0.impl().map(new C0576j(24)).orElse(Boolean.FALSE)).booleanValue() ? ((Integer) InterfaceC1076j.impl().map(new C0969c(this, 4)).orElse(Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.bp_)))).intValue() : ((Integer) g.a.f8386a.d(InterfaceC1074i.class).map(new D7.f(this, 6)).orElse(Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.bp_)))).intValue());
    }

    public final void wc() {
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            int childCount = linearLayout.getChildCount();
            boolean zH = Y.a.f10219f.h();
            for (int i10 = 0; i10 < childCount; i10++) {
                TextView textView = (TextView) this.b.getChildAt(i10);
                if (textView.isActivated()) {
                    textView.setTextColor(o.x());
                } else {
                    textView.setTextColor(d.f10231c.a(R.color.mode_name_color, zH));
                }
                if (textView instanceof BottomMenuTextView) {
                    ((BottomMenuTextView) this.b.getChildAt(i10)).setEnableStroke(!zH);
                }
            }
        }
    }

    @Override // V3.InterfaceC1084n
    public final void yc() {
        animateViews(-1, (List<Completable>) null, this.b);
    }

    @Override // V3.InterfaceC1084n
    @JacocoForceIgnore
    public final void yd(boolean z4) {
        int childCount = this.b.getChildCount();
        boolean z7 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            TextView textView = (TextView) this.b.getChildAt(i10);
            com.android.camera.data.data.d dVar = (com.android.camera.data.data.d) textView.getTag();
            if (dVar == null) {
                return;
            }
            String str = dVar.f12804p;
            str.getClass();
            switch (str) {
                case "FrontPortrait":
                case "FrontCapture":
                case "FrontTextureCapture":
                case "FrontClassicalCapture":
                case "3":
                case "4":
                case "5":
                case "6":
                case "9":
                case "12":
                case "FrontShortVideo":
                case "FrontRecordVideo":
                case "FrontSuperNight":
                case "FrontAIWatermark":
                case "FrontPolaroid":
                    textView.setVisibility(z4 ? 8 : 0);
                    z7 = true;
                    break;
            }
        }
        if (z7) {
            for (int i11 = 0; i11 < childCount; i11++) {
                TextView textView2 = (TextView) this.b.getChildAt(i11);
                if (textView2.getVisibility() == 0) {
                    Completable.create(new O.a(textView2)).subscribe();
                }
            }
        }
    }
}
