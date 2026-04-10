package V1;

import V1.C1051b;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.android.camera.R;
import com.android.camera.ui.CameraSnapView;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class F extends C1051b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8916c;

    public static class a extends C1051b.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8917c;

        public final F a() {
            F f10 = new F(this);
            f10.f8916c = this.f8917c;
            return f10;
        }
    }

    @Override // V1.C1051b
    public final RelativeLayout.LayoutParams a(Context context, int i10, boolean z4) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        switch (i10) {
            case 2:
            case 4:
            case 10:
            case 11:
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bex);
                layoutParams = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                if (z4) {
                    layoutParams.addRule(14);
                    layoutParams.addRule(2, R.id.thumbnail_container);
                } else {
                    layoutParams.addRule(14);
                    layoutParams.addRule(2, R.id.thumbnail_container);
                }
                return layoutParams;
            case 3:
            case 9:
            case 12:
            default:
                int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.bex);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2);
                layoutParams3.addRule(13);
                return layoutParams3;
            case 5:
                Resources resources = context.getResources();
                int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.bex);
                if (!z4) {
                    layoutParams2 = new RelativeLayout.LayoutParams(dimensionPixelSize3, dimensionPixelSize3);
                    layoutParams2.addRule(13);
                    return layoutParams2;
                }
                layoutParams = new RelativeLayout.LayoutParams(dimensionPixelSize3, dimensionPixelSize3);
                layoutParams.addRule(21);
                layoutParams.addRule(15);
                layoutParams.setMarginEnd(resources.getDimensionPixelSize(R.dimen.bh0));
                return layoutParams;
            case 6:
            case 7:
                Resources resources2 = context.getResources();
                int dimensionPixelSize4 = resources2.getDimensionPixelSize(R.dimen.bex);
                if (!z4) {
                    layoutParams2 = new RelativeLayout.LayoutParams(dimensionPixelSize4, dimensionPixelSize4);
                    layoutParams2.addRule(13);
                    return layoutParams2;
                }
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(dimensionPixelSize4, dimensionPixelSize4);
                layoutParams4.addRule(10);
                layoutParams4.addRule(14);
                layoutParams4.topMargin = resources2.getDimensionPixelSize(R.dimen.cfm);
                return layoutParams4;
            case 8:
                int dimensionPixelSize5 = context.getResources().getDimensionPixelSize(R.dimen.c1i);
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(dimensionPixelSize5, dimensionPixelSize5);
                layoutParams5.addRule(13);
                return layoutParams5;
            case 13:
                int dimensionPixelSize6 = context.getResources().getDimensionPixelSize(R.dimen.bex);
                layoutParams = new RelativeLayout.LayoutParams(dimensionPixelSize6, dimensionPixelSize6);
                if (C3290b.Y()) {
                    layoutParams.addRule(12);
                    layoutParams.addRule(11);
                    layoutParams.setLayoutDirection(0);
                    layoutParams.rightMargin = context.getResources().getDimensionPixelSize(R.dimen.dek);
                    layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.dej);
                } else {
                    layoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.bew);
                    layoutParams.addRule(12);
                    layoutParams.addRule(9);
                    if (C3290b.T()) {
                        layoutParams.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.bet);
                    } else {
                        layoutParams.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.bev);
                    }
                }
                return layoutParams;
        }
    }

    @Override // V1.C1051b
    public final void c(int i10, boolean z4, View view) {
        super.c(i10, z4, view);
        View childAt = ((ViewGroup) view).getChildAt(0);
        if (childAt instanceof CameraSnapView) {
            ((CameraSnapView) childAt).d(view.getContext());
        }
    }
}
