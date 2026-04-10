package V1;

import V1.C1051b;
import android.content.Context;
import android.content.res.Resources;
import android.widget.RelativeLayout;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public final class E extends C1051b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8915c;

    public static class a extends C1051b.a {
    }

    @Override // V1.C1051b
    public final RelativeLayout.LayoutParams a(Context context, int i10, boolean z4) {
        if (i10 != 2 && i10 != 3 && i10 != 4) {
            if (i10 == 8) {
                Resources resources = context.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bed);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                layoutParams.addRule(14);
                layoutParams.addRule(3, R.id.thumbnail_container);
                layoutParams.topMargin = resources.getDimensionPixelSize(R.dimen.bef);
                return layoutParams;
            }
            if (i10 != 10 && i10 != 11) {
                int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.bed);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2);
                layoutParams2.addRule(15);
                layoutParams2.addRule(16, R.id.snap_layout);
                layoutParams2.setMarginEnd(r5.c.n(context, dimensionPixelSize2));
                return layoutParams2;
            }
        }
        Resources resources2 = context.getResources();
        int dimensionPixelSize3 = resources2.getDimensionPixelSize(R.dimen.bed);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(dimensionPixelSize3, dimensionPixelSize3);
        layoutParams3.addRule(3, R.id.snap_layout);
        layoutParams3.addRule(18, R.id.snap_layout);
        layoutParams3.topMargin = resources2.getDimensionPixelSize(R.dimen.bef);
        layoutParams3.setMarginStart((resources2.getDimensionPixelSize(R.dimen.bex) - dimensionPixelSize3) / 2);
        return layoutParams3;
    }

    @Override // V1.C1051b
    public final float b(Context context) {
        return -context.getResources().getDimensionPixelSize(R.dimen.dsh);
    }
}
