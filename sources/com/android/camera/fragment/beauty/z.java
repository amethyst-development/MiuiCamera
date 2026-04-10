package com.android.camera.fragment.beauty;

import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13754a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f13755c;
    public final Integer d;

    public z() {
        Integer numValueOf = Integer.valueOf(R.drawable.makeup_item_bg_white);
        Integer numValueOf2 = Integer.valueOf(R.drawable.makeup_item_bg_mm);
        this.f13754a = R.dimen.ddk;
        this.b = R.drawable.effect_filter_item_selector_cv;
        this.f13755c = numValueOf;
        this.d = numValueOf2;
    }

    public static void a(TextView textView) {
        if (textView == null) {
            return;
        }
        textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.white));
        textView.setShadowLayer(textView.getResources().getFloat(R.dimen.ddx), 0.0f, 0.0f, ContextCompat.getColor(textView.getContext(), R.color.alpha70_black));
    }
}
