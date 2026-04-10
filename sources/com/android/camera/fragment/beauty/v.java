package com.android.camera.fragment.beauty;

import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.android.camera.fragment.beauty.LevelBeautyAdapter;
import com.android.camera.ui.ColorImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends LinearInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ColorImageView f13745a;
    public final /* synthetic */ TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f13746c;
    public final /* synthetic */ LevelBeautyAdapter.b d;

    public v(LevelBeautyAdapter.b bVar, ColorImageView colorImageView, TextView textView, ImageView imageView) {
        this.d = bVar;
        this.f13745a = colorImageView;
        this.b = textView;
        this.f13746c = imageView;
    }

    @Override // android.view.animation.LinearInterpolator, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        this.f13745a.setColorAndRefresh(((Integer) LevelBeautyAdapter.this.f13647g.evaluate(interpolation, Integer.valueOf(LevelBeautyAdapter.e()), Integer.valueOf(com.android.camera.data.data.o.x()))).intValue());
        this.b.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        ((ColorImageView) this.f13746c).setColorAndRefresh(ViewCompat.MEASURED_STATE_MASK);
        return interpolation;
    }
}
