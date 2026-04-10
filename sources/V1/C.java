package V1;

import V1.C1051b;
import android.content.Context;
import android.content.res.Resources;
import android.widget.RelativeLayout;
import com.android.camera.R;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends C1051b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8908c;

    public static class a extends C1051b.a {
        public a() {
            this.b = 193;
        }

        public final C a() {
            C c6 = new C(this);
            c6.f8908c = this.b;
            return c6;
        }

        public final void b(int i10) {
            this.b = i10;
            if (i10 == 192) {
                this.f8923a = -1;
            }
        }
    }

    @Override // V1.C1051b
    public final RelativeLayout.LayoutParams a(Context context, int i10, boolean z4) {
        int i11 = R.dimen.bed;
        if (i10 == 0) {
            Resources resources = context.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bed);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            layoutParams.addRule(15);
            layoutParams.addRule(17, R.id.snap_layout);
            layoutParams.setMarginStart(resources.getDimensionPixelSize(R.dimen.bec) / 2);
            return layoutParams;
        }
        if (i10 == 13) {
            Resources resources2 = context.getResources();
            int dimensionPixelSize2 = resources2.getDimensionPixelSize(C3290b.Y() ? R.dimen.deh : R.dimen.bed);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2);
            layoutParams2.addRule(2, R.id.snap_layout);
            layoutParams2.addRule(18, R.id.snap_layout);
            if (C3290b.Y()) {
                i11 = R.dimen.deh;
            }
            layoutParams2.bottomMargin = ((resources2.getDimensionPixelSize(R.dimen.dgx) * 2) + resources2.getDimensionPixelSize(i11)) - resources2.getDimensionPixelSize(R.dimen.bet);
            layoutParams2.setMarginStart((resources2.getDimensionPixelSize(R.dimen.bex) - dimensionPixelSize2) / 2);
            return layoutParams2;
        }
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 6 && i10 != 7) {
            if (i10 == 8) {
                Resources resources3 = context.getResources();
                int dimensionPixelSize3 = resources3.getDimensionPixelSize(R.dimen.bed);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(dimensionPixelSize3, dimensionPixelSize3);
                layoutParams3.addRule(15);
                layoutParams3.addRule(17, R.id.snap_layout);
                layoutParams3.setMarginStart(resources3.getDimensionPixelSize(R.dimen.c1h));
                return layoutParams3;
            }
            if (i10 != 10 && i10 != 11) {
                int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.bed);
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(dimensionPixelSize4, dimensionPixelSize4);
                layoutParams4.addRule(15);
                layoutParams4.addRule(17, R.id.snap_layout);
                layoutParams4.setMarginStart(r5.c.m(context, dimensionPixelSize4));
                return layoutParams4;
            }
        }
        Resources resources4 = context.getResources();
        int dimensionPixelSize5 = resources4.getDimensionPixelSize(R.dimen.bed);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(dimensionPixelSize5, dimensionPixelSize5);
        layoutParams5.addRule(14);
        layoutParams5.addRule(2, R.id.snap_layout);
        layoutParams5.bottomMargin = resources4.getDimensionPixelSize(R.dimen.bef);
        return layoutParams5;
    }

    @Override // V1.C1051b
    public final float b(Context context) {
        return -context.getResources().getDimensionPixelSize(R.dimen.d82);
    }
}
