package com.android.camera.fragment.modeselector.menu;

import A.C0542c0;
import A.C0636v0;
import A3.C0738w1;
import M5.b;
import S3.a;
import S3.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1074i;
import V3.InterfaceC1076j;
import V3.InterfaceC1102w0;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import b0.C1329w;
import com.android.camera.R;
import com.android.camera.data.data.d;
import com.android.camera.data.data.j;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.LogU;
import i2.C2748d;
import java.util.List;
import kotlin.jvm.internal.l;
import m2.C2943a;
import r5.C3226a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentBottomMenu1 extends FragmentBottomMenuBase implements View.OnClickListener {
    public List<d> d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f14457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Class<? extends a> f14458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f14459h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f14460i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f14461j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ValueAnimator f14462k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14463l;

    public final void Ac(List list, String str, Class cls) {
        this.d = list;
        this.e = str;
        this.f14458g = cls;
        this.f14459h = true;
    }

    @Override // V3.InterfaceC1084n
    public final void Cd(String str) {
        List<d> list;
        if (this.b == null || (list = this.d) == null || list.isEmpty() || this.d.size() == 1) {
            return;
        }
        for (int i10 = 0; i10 < this.d.size(); i10++) {
            if (str.equals(this.d.get(i10).f12804p)) {
                onClick((TextView) this.b.getChildAt(i10));
                return;
            }
        }
    }

    public final void Zc() {
        if (this.f14457f != null) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.c3() || ((C1329w) Z.a.a().v(C1329w.class)).isEmpty()) {
                return;
            }
            this.f14457f.setActivated(true);
            this.f14457f.setContentDescription(((Object) this.f14457f.getText()) + ", " + this.f14457f.getResources().getString(R.string.eu1));
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentBottomMenu1";
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14461j = getResources().getConfiguration().fontScale;
        List<d> list = this.d;
        if (list != null) {
            String str = this.e;
            int size = list.size();
            boolean z4 = size > 1;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            boolean zH = Y.a.f10219f.h();
            for (int i10 = 0; i10 < size; i10++) {
                d dVar = list.get(i10);
                TextView textViewE = this.f14465c.e(this.b);
                this.f14460i = textViewE;
                textViewE.setTextColor(Y.d.f10231c.a(R.color.mode_name_color, zH));
                if (zH) {
                    Y.d.e(this.f14460i, R.style.h_z);
                } else {
                    Y.d.e(this.f14460i, R.style.h_w);
                }
                if (C3290b.Y()) {
                    this.f14460i.setCompoundDrawablesWithIntrinsicBounds(ResourcesCompat.getDrawable(getResources(), dVar.f12793c, null), (Drawable) null, (Drawable) null, (Drawable) null);
                    this.f14460i.setPadding(0, 0, 0, 0);
                    this.f14460i.setGravity(17);
                    this.f14460i.setWidth(getResources().getDimensionPixelSize(R.dimen.def));
                    this.f14460i.setHeight(getResources().getDimensionPixelSize(R.dimen.def));
                } else {
                    this.f14460i.setText(getString(dVar.f12799k));
                }
                this.f14460i.setTag(dVar);
                this.f14460i.setClickable(true);
                if (C0636v0.d(str) && C0636v0.d(dVar.f12804p)) {
                    dVar.f12804p = str;
                }
                if (z4) {
                    this.f14460i.setOnClickListener(this);
                    if (str == null || !str.equals(dVar.f12804p)) {
                        this.f14460i.setActivated(false);
                    } else {
                        TextView textView = this.f14460i;
                        this.f14457f = textView;
                        textView.setContentDescription(((Object) this.f14460i.getText()) + ", " + this.f14460i.getResources().getString(R.string.eu1));
                        this.f14460i.setActivated(true);
                    }
                }
                this.f14460i.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                this.b.addView(this.f14460i);
            }
            this.b.setVisibility(0);
        }
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase, com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void notifyDataChanged(int i10, int i11) {
        super.notifyDataChanged(i10, i11);
        if (i10 == 4 && Y.a.f10219f.b) {
            Zc();
        }
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isFoldable", type = 0)
    public final void notifyLayoutChange() {
        super.notifyLayoutChange();
        if (Y.a.f10219f.b) {
            Zc();
        }
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        wc();
        Zc();
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int iZ;
        int iZ2;
        int i10;
        ValueAnimator valueAnimator;
        int i11;
        TextView textView = this.f14457f;
        int iW = 0;
        if (textView != null) {
            if (textView == view) {
                return;
            }
            textView.setActivated(false);
            TextView textView2 = this.f14457f;
            textView2.setContentDescription(textView2.getText());
            TextView textView3 = (TextView) view;
            this.f14457f = textView3;
            textView3.setActivated(true);
            this.f14457f.setContentDescription(((Object) this.f14457f.getText()) + ", " + this.f14457f.getResources().getString(R.string.eu1));
        }
        d dVar = (d) view.getTag();
        if (dVar == null) {
            return;
        }
        String strN = dVar.f12804p;
        String string = dVar.f12799k != -1 ? view.getContext().getString(dVar.f12799k) : "";
        if (C0636v0.d(dVar.f12804p)) {
            strN = j.n();
        }
        LogU.i(this.TAG, "onClick: shineType=" + strN + ", name=" + string);
        g gVar = g.a.f8386a;
        a aVarC = gVar.c(this.f14458g);
        if (aVarC instanceof InterfaceC1102w0) {
            ((InterfaceC1102w0) aVarC).h8(strN);
        }
        if (this.mCurrentMode == 229 || this.f14464a == null || !isAdded() || isDetached() || C3290b.P()) {
            return;
        }
        int iIntValue = ((Boolean) InterfaceC1065d0.impl().map(new C2748d(3)).orElse(Boolean.FALSE)).booleanValue() ? ((Integer) InterfaceC1076j.impl().map(new C0738w1(this, 3)).orElse(Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.bp_)))).intValue() : ((Integer) gVar.d(InterfaceC1074i.class).map(new b(this, 4)).orElse(Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.bp_)))).intValue();
        if (!C3290b.S() && !C3290b.N()) {
            if (C3290b.Z() && !C3290b.Y()) {
                iZ2 = C3290b.j();
            } else if (C3290b.L()) {
                iZ = C3290b.z();
                if (!C3290b.V()) {
                    iW = C3290b.w();
                }
            } else if (!C3290b.P()) {
                return;
            } else {
                iZ2 = C3290b.z();
            }
            i10 = iZ2 + iIntValue;
            valueAnimator = this.f14462k;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f14462k.cancel();
            }
            i11 = this.f14463l;
            if (i10 == i11) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i11, i10);
                this.f14462k = valueAnimatorOfInt;
                valueAnimatorOfInt.setDuration(300L);
                C0542c0.p(this.f14462k);
                this.f14462k.addUpdateListener(new i5.g(this, 1));
                this.f14462k.addListener(new C2943a(this));
                this.f14462k.start();
                return;
            }
            return;
        }
        iZ = C3290b.z();
        iW = C3290b.w();
        iZ2 = iZ - iW;
        i10 = iZ2 + iIntValue;
        valueAnimator = this.f14462k;
        if (valueAnimator != null) {
            this.f14462k.cancel();
        }
        i11 = this.f14463l;
        if (i10 == i11) {
        }
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase, com.android.camera.fragment.BaseFragment
    public final Animation provideEnterAnimation(int i10) {
        if (this.f14459h) {
            return super.provideEnterAnimation(i10);
        }
        return null;
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase, com.android.camera.fragment.BaseFragment
    public final Animation provideExitAnimation(int i10) {
        if (this.f14459h) {
            return super.provideExitAnimation(i10);
        }
        return null;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14464a.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.topMargin = 0;
        this.f14464a.setLayoutParams(layoutParams);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setOrientation(0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        if (this.f14461j > 1.0f) {
            layoutParams2.height = -2;
        } else {
            layoutParams2.height = Math.round(C3290b.h() * 0.3f);
        }
        this.b.setLayoutParams(layoutParams2);
        int size = this.d.size();
        boolean z4 = size > 1;
        for (int i10 = 0; i10 < size; i10++) {
            this.f14460i = (TextView) this.b.getChildAt(i10);
            Context context = view.getContext();
            l.f(context, "context");
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cf9);
            this.f14460i.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f14460i.getLayoutParams();
            if (this.f14461j > 1.0f) {
                layoutParams3.height = -2;
            }
            layoutParams3.gravity = 16;
            layoutParams3.topMargin = 0;
            this.f14460i.setMaxWidth(C3290b.l());
            if (z4) {
                TextView textView = this.f14457f;
                TextView textView2 = this.f14460i;
                if (textView == textView2) {
                    textView2.setActivated(true);
                }
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14464a.getLayoutParams();
        layoutParams.bottomMargin = C3290b.z() + (getResources().getDimensionPixelSize(R.dimen.bwt) - getResources().getDimensionPixelSize(R.dimen.dhw));
        layoutParams.width = C3290b.l();
        layoutParams.leftMargin = 0;
        this.b.setPadding(0, 0, 0, 0);
        this.b.setOrientation(0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        if (this.f14461j > 1.0f) {
            layoutParams2.height = -2;
        }
        layoutParams2.gravity = 1;
        int size = this.d.size();
        boolean z4 = size > 1;
        for (int i10 = 0; i10 < size; i10++) {
            this.f14460i = (TextView) this.b.getChildAt(i10);
            Context context = view.getContext();
            l.f(context, "context");
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cf9);
            this.f14460i.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f14460i.getLayoutParams();
            if (this.f14461j > 1.0f) {
                layoutParams3.height = -2;
            }
            layoutParams3.gravity = 16;
            layoutParams3.topMargin = 0;
            this.f14460i.setMaxWidth(C3290b.l());
            if (z4) {
                TextView textView = this.f14457f;
                TextView textView2 = this.f14460i;
                if (textView == textView2) {
                    textView2.setActivated(true);
                }
            }
        }
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase, com.android.camera.fragment.AbstractFragment
    public final void updateView(View view, @Nullable Bundle bundle) {
        super.updateView(view, bundle);
        this.f14463l = ((FrameLayout.LayoutParams) this.f14464a.getLayoutParams()).bottomMargin;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        if (this.mCurrentMode == 229) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.gravity = 17;
            layoutParams.bottomMargin = Math.round(C3294f.f28100f * 0.06f);
            layoutParams.rightMargin = getResources().getDimensionPixelSize(R.dimen.bp_);
            view.setLayoutParams(layoutParams);
            view.setRotation(90.0f);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    @SuppressLint({"RtlHardcoded"})
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        WindowInsetsCompat rootWindowInsets;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14464a.getLayoutParams();
        this.b.setPadding(0, 0, 0, 0);
        if (C3290b.e()) {
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.gravity = 83;
            Context context = view.getContext();
            l.f(context, "context");
            layoutParams.leftMargin = C3226a.e(context, R.dimen.bp5);
            if (C3294f.f28108n && ViewCompat.isAttachedToWindow(this.f14464a) && (rootWindowInsets = ViewCompat.getRootWindowInsets(this.f14464a)) != null) {
                layoutParams.bottomMargin = rootWindowInsets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom;
            }
            if (!C3294f.f28108n || layoutParams.bottomMargin == 0) {
                Context context2 = view.getContext();
                l.f(context2, "context");
                layoutParams.bottomMargin = C3226a.c(context2, R.dimen.bc4);
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams2.gravity = 3;
            layoutParams2.height = -2;
        } else if (C3290b.d()) {
            if (C3294f.f28108n) {
                layoutParams.height = C3290b.p(1).height();
            } else {
                layoutParams.height = C3290b.p(1).width();
            }
            layoutParams.leftMargin = C3290b.p(0).left;
        } else {
            layoutParams.width = getResources().getDimensionPixelSize(R.dimen.d47);
            layoutParams.height = -2;
            layoutParams.gravity = 83;
            if (C3294f.f28108n) {
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.be7);
                layoutParams.bottomMargin = C3290b.p(0).top;
            } else {
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.be7);
                layoutParams.bottomMargin = C3290b.p(4).top;
            }
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams3.gravity = 1;
            layoutParams3.height = -2;
        }
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bbw);
        this.b.setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.bc5));
        this.b.setOrientation(1);
        int size = this.d.size();
        boolean z4 = size > 1;
        for (int i10 = 0; i10 < size; i10++) {
            TextView textView = (TextView) this.b.getChildAt(i10);
            this.f14460i = textView;
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) textView.getLayoutParams();
            layoutParams4.topMargin = getResources().getDimensionPixelSize(R.dimen.d66);
            layoutParams4.gravity = (C3290b.e() || C3290b.d()) ? 3 : 5;
            this.f14460i.setMaxWidth(layoutParams.width);
            this.f14460i.setSelected(true);
            this.f14460i.setMaxLines(1);
            this.f14460i.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            this.f14460i.setMarqueeRepeatLimit(-1);
            this.f14460i.setHorizontalFadingEdgeEnabled(true);
            if (z4) {
                TextView textView2 = this.f14457f;
                TextView textView3 = this.f14460i;
                if (textView2 == textView3) {
                    textView3.setActivated(true);
                }
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @SuppressLint({"RtlHardcoded"})
    public final void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        view.setLayoutDirection(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14464a.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.gravity = 21;
        layoutParams.rightMargin = getResources().getDimensionPixelSize(R.dimen.ded);
        layoutParams.bottomMargin = 0;
        layoutParams.topMargin = 0;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams2.gravity = 5;
        layoutParams2.height = -2;
        this.b.setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.dee));
        this.b.setOrientation(1);
        int size = this.d.size();
        boolean z4 = size > 1;
        for (int i10 = 0; i10 < size; i10++) {
            TextView textView = (TextView) this.b.getChildAt(i10);
            this.f14460i = textView;
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) textView.getLayoutParams();
            layoutParams3.topMargin = getResources().getDimensionPixelSize(R.dimen.dee);
            layoutParams3.gravity = 17;
            this.f14460i.setMaxWidth(layoutParams.width);
            this.f14460i.setSelected(true);
            this.f14460i.setMaxLines(1);
            this.f14460i.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            this.f14460i.setMarqueeRepeatLimit(-1);
            this.f14460i.setHorizontalFadingEdgeEnabled(true);
            if (z4) {
                TextView textView2 = this.f14457f;
                TextView textView3 = this.f14460i;
                if (textView2 == textView3) {
                    textView3.setActivated(true);
                }
            }
        }
    }
}
