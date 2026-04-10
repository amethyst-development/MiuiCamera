package V1;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: renamed from: V1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1056g {
    public static FrameLayout.LayoutParams a(Context context, int i10, boolean z4) {
        switch (i10) {
            case 2:
            case 10:
                if (!z4) {
                    int iB = K2.j.b(5, C3290b.p(1).width(), 2);
                    int iB2 = K2.j.b(1, C3294f.f28101g, 2);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iB, -1);
                    layoutParams.gravity = 85;
                    layoutParams.rightMargin = iB2;
                    return layoutParams;
                }
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bex);
                if (C3290b.a0(1.0f, 0, dimensionPixelSize, false)) {
                    layoutParams2.rightMargin = dimensionPixelSize;
                } else {
                    dimensionPixelSize = K2.j.b(0, C3294f.f28101g, 2);
                }
                layoutParams2.width = dimensionPixelSize;
                layoutParams2.gravity = 5;
                layoutParams2.topMargin = 0;
                return layoutParams2;
            case 3:
                int iB3 = K2.j.b(0, C3294f.f28101g, 2);
                if (z4) {
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(K2.j.b(4, C3290b.p(0).width(), 2), -1);
                    layoutParams3.gravity = 5;
                    layoutParams3.rightMargin = iB3;
                    layoutParams3.topMargin = 0;
                    return layoutParams3;
                }
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(K2.j.b(1, C3290b.p(0).width(), 2), -1);
                layoutParams4.gravity = 5;
                layoutParams4.rightMargin = iB3;
                layoutParams4.topMargin = context.getResources().getDimensionPixelOffset(R.dimen.bdq);
                return layoutParams4;
            case 4:
            case 11:
                if (!z4) {
                    FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(K2.j.b(1, C3290b.p(0).width(), 2), -1);
                    int iB4 = K2.j.b(0, C3294f.f28101g, 2);
                    layoutParams5.gravity = 85;
                    layoutParams5.rightMargin = iB4;
                    return layoutParams5;
                }
                FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(androidx.constraintlayout.core.a.d(1, C3290b.p(0).height(), 2), -1);
                int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.bdp) + K2.j.b(4, C3294f.f28101g, 2);
                layoutParams6.gravity = 85;
                layoutParams6.rightMargin = dimensionPixelOffset;
                layoutParams6.bottomMargin = 0;
                return layoutParams6;
            case 5:
                FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, Math.round(C3290b.h() * 0.7f));
                layoutParams7.gravity = 80;
                layoutParams7.bottomMargin = (C3290b.j() * 3) / 4;
                return layoutParams7;
            case 6:
                if (z4) {
                    int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.bex);
                    FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(dimensionPixelOffset2, -1);
                    layoutParams8.gravity = 5;
                    layoutParams8.rightMargin = dimensionPixelOffset2 / 2;
                    return layoutParams8;
                }
                int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(R.dimen.bex);
                FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, dimensionPixelOffset3);
                layoutParams9.gravity = 80;
                layoutParams9.bottomMargin = dimensionPixelOffset3;
                return layoutParams9;
            case 7:
                if (z4) {
                    FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(context.getResources().getDimensionPixelSize(R.dimen.cfu), -1);
                    layoutParams10.gravity = 5;
                    layoutParams10.rightMargin = 0;
                    return layoutParams10;
                }
                FrameLayout.LayoutParams layoutParams11 = new FrameLayout.LayoutParams(-1, C3290b.i());
                layoutParams11.gravity = 80;
                layoutParams11.bottomMargin = C3290b.i() / 3;
                return layoutParams11;
            case 8:
                FrameLayout.LayoutParams layoutParams12 = new FrameLayout.LayoutParams(-1, Math.round(C3290b.h() * 0.7f));
                layoutParams12.gravity = 80;
                layoutParams12.bottomMargin = context.getResources().getDimensionPixelOffset(R.dimen.bdt);
                layoutParams12.height = -2;
                layoutParams12.width = androidx.appcompat.widget.a.c(R.dimen.bdo, context, C3294f.f28100f / 2);
                layoutParams12.leftMargin = ((C3290b.F(context) - context.getResources().getDimensionPixelSize(R.dimen.c1g)) - layoutParams12.width) / 2;
                return layoutParams12;
            case 9:
            default:
                FrameLayout.LayoutParams layoutParams13 = new FrameLayout.LayoutParams(-1, context.getResources().getDimensionPixelSize(R.dimen.bp7));
                layoutParams13.gravity = 80;
                layoutParams13.bottomMargin = C3290b.j();
                return layoutParams13;
            case 12:
                FrameLayout.LayoutParams layoutParams14 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams14.gravity = 80;
                layoutParams14.bottomMargin = C3290b.j();
                return layoutParams14;
            case 13:
                return new FrameLayout.LayoutParams(-1, -1);
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public static void b(C1055f c1055f, ViewGroup viewGroup, float f10) {
        C1051b c1051b;
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(i10);
            Object tag = viewGroup2.getTag(R.id.bottom_type);
            if (tag != null && (c1051b = c1055f.f8925c.get((Integer) tag)) != null && c1051b.f8922a == 1) {
                int i11 = c1055f.d;
                if (i11 == 1) {
                    viewGroup2.setTranslationX(c1051b.b(viewGroup2.getContext()) * (1.0f - f10));
                } else if (i11 == 2) {
                    viewGroup2.setTranslationX((1.0f - f10) * (-c1051b.b(viewGroup2.getContext())));
                } else {
                    viewGroup2.setTranslationX(0.0f);
                }
            }
        }
    }

    public static void c(C1055f c1055f, ViewGroup viewGroup, boolean z4, boolean z7) {
        int i10;
        int iA = c1055f.a();
        StringBuilder sb2 = new StringBuilder("updateBottomLocation: mBottomLayoutType = ");
        androidx.concurrent.futures.a.h(sb2, c1055f.f8924a, ", type = ", iA, ", isLandscape = ");
        sb2.append(z4);
        Log.d("BottomLayoutFactory", sb2.toString(), new Object[0]);
        if (z7 || (i10 = c1055f.f8924a) == -1 || iA != i10 || z4 != c1055f.b) {
            c1055f.f8924a = iA;
            c1055f.b = z4;
            viewGroup.setLayoutParams(a(viewGroup.getContext(), iA, z4));
        }
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(i11);
            Object tag = viewGroup2.getTag(R.id.bottom_type);
            if (tag != null) {
                C1051b c1051b = c1055f.f8925c.get((Integer) tag);
                if (c1051b != null && (c1051b.f8922a == 1 || z7)) {
                    c1051b.c(iA, z4, viewGroup2);
                } else if (c1051b == null || c1051b.f8922a != 2) {
                    O.b.d(viewGroup2);
                    viewGroup2.setTag(-1);
                } else {
                    O.b.e(viewGroup2);
                    viewGroup2.setTag(2);
                }
            }
        }
    }
}
