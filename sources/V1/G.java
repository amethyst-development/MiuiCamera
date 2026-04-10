package V1;

import V1.C1051b;
import android.content.Context;
import android.content.res.Resources;
import android.widget.RelativeLayout;
import com.android.camera.R;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class G extends C1051b {

    public static class a extends C1051b.a {
        public final G a() {
            G g2 = new G(this);
            if (!Z.a.f().T()) {
                Z.a.f().M();
            }
            return g2;
        }
    }

    @Override // V1.C1051b
    public final RelativeLayout.LayoutParams a(Context context, int i10, boolean z4) {
        int i11 = R.dimen.bf5;
        switch (i10) {
            case 0:
                Resources resources = context.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bf5);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                layoutParams.addRule(15);
                layoutParams.addRule(16, R.id.snap_layout);
                layoutParams.setMarginEnd(resources.getDimensionPixelSize(R.dimen.bec) / 2);
                return layoutParams;
            case 1:
            case 9:
            case 12:
            default:
                int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.bf5);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dimensionPixelSize2, dimensionPixelSize2);
                layoutParams2.addRule(15);
                layoutParams2.addRule(16, R.id.snap_layout);
                layoutParams2.setMarginEnd(r5.c.l(context, dimensionPixelSize2));
                return layoutParams2;
            case 2:
            case 3:
            case 4:
            case 10:
            case 11:
                Resources resources2 = context.getResources();
                int dimensionPixelSize3 = resources2.getDimensionPixelSize(R.dimen.bf5);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(dimensionPixelSize3, dimensionPixelSize3);
                layoutParams3.addRule(14);
                if (z4) {
                    layoutParams3.addRule(12);
                    layoutParams3.bottomMargin = context.getResources().getDimensionPixelOffset(R.dimen.bos);
                } else {
                    layoutParams3.addRule(12);
                    layoutParams3.bottomMargin = context.getResources().getDimensionPixelOffset(R.dimen.bos);
                }
                layoutParams3.topMargin = resources2.getDimensionPixelSize(R.dimen.bef);
                return layoutParams3;
            case 5:
                int dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.bf5);
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(dimensionPixelSize4, dimensionPixelSize4);
                layoutParams4.addRule(15);
                layoutParams4.setMarginStart((C3290b.g(5).width() / 2) - ((context.getResources().getDimensionPixelSize(R.dimen.bex) / 2) + (r5.c.l(context, dimensionPixelSize4) + dimensionPixelSize4)));
                return layoutParams4;
            case 6:
            case 7:
                Resources resources3 = context.getResources();
                int dimensionPixelSize5 = resources3.getDimensionPixelSize(R.dimen.bf5);
                if (z4) {
                    RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(dimensionPixelSize5, dimensionPixelSize5);
                    layoutParams5.addRule(14);
                    layoutParams5.addRule(12);
                    layoutParams5.bottomMargin = resources3.getDimensionPixelSize(R.dimen.cfn);
                    return layoutParams5;
                }
                RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(dimensionPixelSize5, dimensionPixelSize5);
                layoutParams6.addRule(15);
                layoutParams6.addRule(16, R.id.snap_layout);
                layoutParams6.setMarginEnd(resources3.getDimensionPixelSize(R.dimen.cfo));
                return layoutParams6;
            case 8:
                Resources resources4 = context.getResources();
                int dimensionPixelSize6 = resources4.getDimensionPixelSize(R.dimen.bf5);
                RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(dimensionPixelSize6, dimensionPixelSize6);
                layoutParams7.addRule(15);
                layoutParams7.addRule(16, R.id.snap_layout);
                layoutParams7.setMarginEnd(resources4.getDimensionPixelSize(R.dimen.c1j));
                return layoutParams7;
            case 13:
                Resources resources5 = context.getResources();
                if (C3290b.Y()) {
                    i11 = R.dimen.del;
                }
                int dimensionPixelSize7 = resources5.getDimensionPixelSize(i11);
                RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(dimensionPixelSize7, dimensionPixelSize7);
                if (C3290b.Y()) {
                    layoutParams8.addRule(10);
                    layoutParams8.addRule(11);
                    layoutParams8.topMargin = resources5.getDimensionPixelSize(R.dimen.bf3);
                    layoutParams8.rightMargin = resources5.getDimensionPixelSize(R.dimen.bf2);
                    return layoutParams8;
                }
                if (C3290b.T()) {
                    layoutParams8.addRule(12);
                    layoutParams8.addRule(11);
                    layoutParams8.bottomMargin = resources5.getDimensionPixelSize(R.dimen.bf4);
                    layoutParams8.rightMargin = resources5.getDimensionPixelSize(R.dimen.bf0);
                    return layoutParams8;
                }
                layoutParams8.addRule(10);
                layoutParams8.addRule(9);
                layoutParams8.topMargin = resources5.getDimensionPixelSize(R.dimen.bf4);
                layoutParams8.leftMargin = resources5.getDimensionPixelSize(R.dimen.bf1);
                return layoutParams8;
        }
    }

    @Override // V1.C1051b
    public final float b(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.dis);
    }
}
