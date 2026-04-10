package com.android.camera.ui.zoom;

import A.C0628t2;
import A.J;
import Xb.I;
import a4.b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.android.camera.R;
import com.android.camera.fragment.dual.FragmentDualMenu;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class ZoomIndexButtonsLayout extends ViewGroup implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17105a;
    public FragmentDualMenu b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f17106c;
    public final boolean d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f17108g;

    public interface a {
    }

    public ZoomIndexButtonsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1, -1);
        this.f17105a = -1;
        this.f17106c = new ArrayList();
        this.d = I.b(context) && !C3294f.z();
        this.e = context.getResources().getDimensionPixelSize(R.dimen.e1h);
    }

    public final void a(int i10, boolean z4) {
        int i11 = this.f17105a;
        if (i11 == i10) {
            return;
        }
        if (i10 == -1) {
            if (i11 != -1) {
                ((ZoomTextImageView) getChildAt(i11)).e(false, false);
            }
            this.f17105a = -1;
        } else {
            if (i11 != -1) {
                ((ZoomTextImageView) getChildAt(i11)).e(false, false);
            }
            ZoomTextImageView zoomTextImageView = (ZoomTextImageView) getChildAt(i10);
            zoomTextImageView.clearAnimation();
            zoomTextImageView.e(true, z4);
            this.f17105a = i10;
        }
    }

    @Override // android.view.View.OnClickListener
    @JacocoForceIgnore
    public final void onClick(View view) {
        int iIndexOfChild;
        int i10;
        if (((Boolean) b.impl().map(new J(24)).orElse(Boolean.FALSE)).booleanValue() && (iIndexOfChild = indexOfChild(view)) != (i10 = this.f17105a)) {
            if (i10 != -1) {
                ((ZoomTextImageView) getChildAt(i10)).e(false, false);
            }
            ((ZoomTextImageView) view).e(true, false);
            this.f17105a = iIndexOfChild;
            this.b.Ac(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @JacocoForceIgnore
    @SuppressLint({"DrawAllocation"})
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        this.f17108g = getResources().getDimensionPixelSize(R.dimen.cc8);
        boolean z7 = C3294f.z();
        int i14 = this.e;
        if (z7) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                float f10 = i14;
                float fMin = (((Math.min(C3290b.p(1).height(), C3290b.p(1).width()) - (getResources().getDimensionPixelOffset(R.dimen.ccl) * 2)) - (this.f17108g * 2.0f)) - f10) / (getChildCount() - 1);
                int width = (getWidth() - i14) / 2;
                float fRound = Math.round((fMin - f10) / 2.0f);
                float f11 = this.f17108g - fRound;
                float f12 = (width * 2) + i14;
                float f13 = (2.0f * fRound) + f10;
                for (int i15 = 0; i15 < childCount; i15++) {
                    View childAt = getChildAt(i15);
                    childAt.setLayoutParams(new ViewGroup.LayoutParams(Math.round(f12), i14));
                    int i16 = (int) fRound;
                    childAt.setPadding(width, i16, width, i16);
                    f11 += f13;
                    childAt.layout(0, (int) f11, (int) f12, (int) f11);
                }
                return;
            }
        }
        float width2 = (getWidth() - (this.f17108g * 2.0f)) / getChildCount();
        float f14 = i14;
        int i17 = i14 / 2;
        int iMin = Math.min(i17, Math.round((width2 - f14) / 2.0f));
        float f15 = ((width2 / 2.0f) - iMin) - i17;
        float height = (getHeight() - i14) / 2;
        float f16 = this.f17108g;
        float f17 = (2.0f * height) + f14;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(this.d ? (getChildCount() - 1) - i18 : i18);
            float f18 = (iMin * 2) + i14;
            childAt2.setLayoutParams(new ViewGroup.LayoutParams(Math.round(f18), i14));
            int i19 = (int) height;
            childAt2.setPadding(iMin, i19, iMin, i19);
            float f19 = f16 + f15;
            childAt2.layout((int) f19, 0, (int) (f19 + f18), (int) f17);
            f16 += width2;
        }
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public void setBackgroundColor(int i10) {
    }

    public void setDegree(int i10) {
        this.f17107f = i10;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            ViewCompat.setRotation(getChildAt(i11), i10);
        }
    }

    @JacocoForceIgnore
    public void setSelect(float f10) {
        a(this.f17106c.indexOf(Float.valueOf(f10)), false);
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 0 && C0628t2.f402f.d) {
            ((ZoomTextImageView) getChildAt(0)).sendAccessibilityEvent(128);
        }
    }
}
