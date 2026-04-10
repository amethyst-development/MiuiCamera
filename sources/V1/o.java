package V1;

import V1.C1051b;
import android.content.Context;
import android.content.res.Resources;
import android.widget.RelativeLayout;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends C1051b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8935c;
    public int d;

    public static class a extends C1051b.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f8936c;

        public a() {
            this.b = 206;
        }

        public final o a() {
            o oVar = new o(this);
            oVar.f8935c = this.b;
            oVar.d = this.f8936c;
            return oVar;
        }
    }

    @Override // V1.C1051b
    public final RelativeLayout.LayoutParams a(Context context, int i10, boolean z4) {
        if (i10 != 2 && i10 != 3 && i10 != 4 && i10 != 10 && i10 != 11) {
            return C1054e.a(context, false);
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bed);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
        layoutParams.addRule(14);
        layoutParams.addRule(2, this.d);
        layoutParams.bottomMargin = resources.getDimensionPixelSize(R.dimen.be1);
        return layoutParams;
    }
}
