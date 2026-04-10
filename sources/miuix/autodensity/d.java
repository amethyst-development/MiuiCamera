package miuix.autodensity;

import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends miuix.view.d {
    public d(DisplayMetrics displayMetrics) {
        int i10 = displayMetrics.densityDpi;
        this.f26594c = i10;
        this.d = i10;
        float f10 = displayMetrics.density;
        this.e = f10;
        float f11 = displayMetrics.scaledDensity;
        this.f26595f = f11;
        this.f26596g = f11 / f10;
        this.f26593a = (int) ((displayMetrics.widthPixels / f10) + 0.5f);
        this.b = (int) ((displayMetrics.heightPixels / f10) + 0.5f);
    }
}
