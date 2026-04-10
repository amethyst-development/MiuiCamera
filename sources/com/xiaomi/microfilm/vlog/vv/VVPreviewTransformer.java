package com.xiaomi.microfilm.vlog.vv;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes6.dex */
public class VVPreviewTransformer implements ViewPager.PageTransformer {
    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public final void transformPage(View view, float f10) {
        if (f10 < -1.0f) {
            f10 = -1.0f;
        } else if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        ViewCompat.setAlpha(view, ((f10 < 0.0f ? f10 + 1.0f : 1.0f - f10) * 0.0f) + 1.0f);
    }
}
