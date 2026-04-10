package V1;

import android.content.Context;
import android.content.res.Resources;
import android.widget.RelativeLayout;
import com.android.camera.R;
import s0.C3290b;

/* JADX INFO: renamed from: V1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1054e {
    public static RelativeLayout.LayoutParams a(Context context, boolean z4) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bed);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.addRule(15);
        layoutParams.addRule(17, R.id.snap_layout);
        if (z4) {
            layoutParams.setMarginStart(r5.c.n(context, dimensionPixelSize));
        } else {
            layoutParams.setMarginStart(r5.c.m(context, dimensionPixelSize));
        }
        return layoutParams;
    }

    public static RelativeLayout.LayoutParams b(Context context, int i10, boolean z4) {
        int i11 = R.dimen.bed;
        if (i10 == 2 || i10 == 3 || i10 == 4) {
            Resources resources = context.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bed);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            layoutParams.addRule(14);
            if (z4) {
                layoutParams.addRule(2, R.id.v9_capture_picker_layout);
            } else {
                layoutParams.addRule(2, R.id.snap_layout);
            }
            layoutParams.bottomMargin = resources.getDimensionPixelSize(R.dimen.be1);
            return layoutParams;
        }
        if (i10 == 8) {
            Resources resources2 = context.getResources();
            int dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.bed);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2);
            layoutParams2.addRule(15);
            if (z4) {
                layoutParams2.addRule(17, R.id.snap_layout);
                layoutParams2.setMarginStart(resources2.getDimensionPixelSize(R.dimen.c1k));
            } else {
                layoutParams2.addRule(17, R.id.snap_layout);
                layoutParams2.setMarginStart(resources2.getDimensionPixelSize(R.dimen.c1h));
            }
            return layoutParams2;
        }
        if (i10 != 13) {
            if (i10 != 10 && i10 != 11) {
                return a(context, z4);
            }
            Resources resources3 = context.getResources();
            int dimensionPixelSize3 = resources3.getDimensionPixelSize(R.dimen.bed);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(dimensionPixelSize3, dimensionPixelSize3);
            layoutParams3.addRule(14);
            layoutParams3.addRule(2, R.id.v9_capture_picker_layout);
            layoutParams3.bottomMargin = resources3.getDimensionPixelSize(R.dimen.bef);
            return layoutParams3;
        }
        Resources resources4 = context.getResources();
        if (C3290b.Y()) {
            i11 = R.dimen.deh;
        }
        int dimensionPixelSize4 = resources4.getDimensionPixelSize(i11);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(dimensionPixelSize4, dimensionPixelSize4);
        layoutParams4.addRule(2, R.id.snap_layout);
        layoutParams4.addRule(18, R.id.snap_layout);
        layoutParams4.bottomMargin = resources4.getDimensionPixelSize(R.dimen.dgx) - resources4.getDimensionPixelSize(R.dimen.bet);
        layoutParams4.setMarginStart((resources4.getDimensionPixelSize(R.dimen.bex) - dimensionPixelSize4) / 2);
        return layoutParams4;
    }
}
