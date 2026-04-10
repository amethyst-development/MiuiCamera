package com.android.camera.fragment.modeselector.menu;

import K2.j;
import U1.a;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import kotlin.jvm.internal.l;
import r5.C3226a;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentBottomMenu3 extends FragmentBottomMenuBase {
    public a d;

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentBottomMenu2";
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        a aVar = this.d;
        if (aVar != null) {
            aVar.c(getContext(), this.b, this.f14465c);
            this.d = aVar;
            aVar.e();
            this.b.setVisibility(0);
        }
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase, com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        SparseArray<TextView> sparseArrayB;
        wc();
        a aVar = this.d;
        if (aVar == null || aVar.b == null || (sparseArrayB = aVar.b()) == null || sparseArrayB.size() <= 1) {
            return;
        }
        this.d.b.setActivated(true);
    }

    @Override // V3.InterfaceC1084n
    public final void u9(int i10) {
        this.d.d(i10);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        int dimensionPixelSize;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14464a.getLayoutParams();
        this.b.setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.bc5));
        this.b.setOrientation(1);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams2.height = -2;
        if (C3290b.e()) {
            if (C3294f.f28108n) {
                layoutParams.height = -2;
                layoutParams.width = j.b(0, C3294f.f28101g, 2) - ((C3294f.f28101g - C3290b.p(1).width()) / 2);
                dimensionPixelSize = C3290b.p(0).left;
            } else {
                layoutParams.height = -2;
                layoutParams.width = getResources().getDimensionPixelSize(R.dimen.d42);
                dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d42);
            }
            Context context = view.getContext();
            l.f(context, "context");
            layoutParams.bottomMargin = C3226a.c(context, R.dimen.bc4);
            Context context2 = view.getContext();
            l.f(context2, "context");
            layoutParams.leftMargin = C3226a.e(context2, R.dimen.bp5);
            layoutParams2.gravity = 1;
            layoutParams2.leftMargin = getResources().getDimensionPixelSize(R.dimen.bot);
        } else if (C3290b.d()) {
            if (C3294f.f28108n) {
                layoutParams.height = C3290b.p(1).height();
            } else {
                layoutParams.height = C3290b.p(1).width();
            }
            layoutParams.leftMargin = C3290b.p(0).left;
            dimensionPixelSize = 0;
        } else {
            layoutParams.height = -2;
            if (C3294f.f28108n) {
                layoutParams.width = getResources().getDimensionPixelSize(R.dimen.d46);
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d67) - (layoutParams.width / 2);
                layoutParams.bottomMargin = androidx.constraintlayout.core.a.d(0, C3294f.f28100f, 2);
            } else {
                layoutParams.width = getResources().getDimensionPixelSize(R.dimen.d46);
                layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.d68) - (layoutParams.width / 2);
                layoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.bc4) + androidx.constraintlayout.core.a.d(4, C3294f.f28100f, 2);
            }
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d45);
            layoutParams2.gravity = 1;
        }
        for (int i10 = 0; i10 < this.b.getChildCount(); i10++) {
            ((LinearLayout.LayoutParams) ((TextView) this.b.getChildAt(i10)).getLayoutParams()).topMargin = getResources().getDimensionPixelSize(R.dimen.d66);
        }
        TextView textView = (TextView) this.b.getChildAt(0);
        textView.setSelected(true);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setMarqueeRepeatLimit(-1);
        textView.setHorizontalFadingEdgeEnabled(true);
        ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
        layoutParams3.width = dimensionPixelSize;
        textView.setLayoutParams(layoutParams3);
        layoutParams.rightMargin = layoutParams.leftMargin;
        layoutParams.gravity = 80;
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bbw);
    }
}
