package com.android.camera.fragment.modeselector.menu;

import Y.a;
import Y.d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.MiThemeCompat;
import kotlin.jvm.internal.l;
import r5.C3226a;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentBottomMenu2 extends FragmentBottomMenuBase {

    @StringRes
    public int d;
    public TextView e;

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentBottomMenu2";
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        int i10 = this.d;
        if (i10 != 0) {
            this.b.removeAllViews();
            TextView textViewE = this.f14465c.e(this.b);
            this.e = textViewE;
            textViewE.setText(i10);
            boolean zH = a.f10219f.h();
            this.e.setTextColor(d.f10231c.a(R.color.mode_name_color, zH));
            this.e.setClickable(true);
            if (!C3290b.S() && !C3290b.e()) {
                this.e.setSingleLine(true);
                this.e.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                this.e.setMarqueeRepeatLimit(-1);
                this.e.setSelected(true);
                this.e.setHorizontalFadingEdgeEnabled(true);
            }
            if (zH) {
                d.e(this.e, R.style.h_z);
            } else {
                d.e(this.e, R.style.h_w);
            }
            if (this.mCurrentMode == 167 && MiThemeCompat.getImpl().getOperationManual().supportLCDetail()) {
                return;
            }
            this.b.addView(this.e);
            this.b.setVisibility(0);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14464a.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.leftMargin = 0;
        layoutParams.rightMargin = 0;
        layoutParams.topMargin = 0;
        this.f14464a.setLayoutParams(layoutParams);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setOrientation(0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        layoutParams2.gravity = 17;
        layoutParams2.height = -2;
        this.b.setLayoutParams(layoutParams2);
        this.e.setMaxWidth(C3290b.l());
        this.e.setPadding(0, 0, 0, 0);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14464a.getLayoutParams();
        layoutParams.width = C3290b.l();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = 0;
        layoutParams.bottomMargin = (C3294f.f28100f / 2) - (getResources().getDimensionPixelSize(R.dimen.c23) * 2);
        this.f14464a.setLayoutParams(layoutParams);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setOrientation(0);
        ((FrameLayout.LayoutParams) this.b.getLayoutParams()).gravity = 1;
        this.e.setMaxWidth(C3290b.l());
        this.e.setPadding(0, 0, 0, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0060  */
    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    @SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14464a.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        this.b.setPadding(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.bc5));
        this.b.setOrientation(1);
        layoutParams2.height = -2;
        if (C3290b.e()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3594c.f29859c) {
                layoutParams.height = -2;
                Context context = view.getContext();
                l.f(context, "context");
                layoutParams.bottomMargin = C3226a.c(context, R.dimen.bc4);
                Context context2 = view.getContext();
                l.f(context2, "context");
                layoutParams.leftMargin = C3226a.e(context2, R.dimen.bp5);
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
                if (C3294f.f28108n) {
                    layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.be7);
                    layoutParams.bottomMargin = C3290b.p(0).top;
                } else {
                    layoutParams.leftMargin = getResources().getDimensionPixelSize(R.dimen.be7);
                    layoutParams.bottomMargin = C3290b.p(4).top;
                }
                layoutParams2.gravity = 1;
            }
        }
        layoutParams.rightMargin = layoutParams.leftMargin;
        layoutParams.gravity = 83;
        layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.bbw);
        if (C3290b.e()) {
            return;
        }
        if (C3294f.f28108n) {
            this.e.setMaxWidth(C3290b.p(1).top - C3290b.p(0).top);
        } else {
            this.e.setMaxWidth(C3290b.p(1).left - C3290b.p(0).left);
        }
        this.e.setPadding(0, 0, 0, 0);
    }
}
