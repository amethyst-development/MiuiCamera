package com.android.camera.fragment.beauty;

import android.animation.ArgbEvaluator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.camera.fragment.beauty.LevelBeautyAdapter;
import com.android.camera.ui.ColorImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends LinearInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ColorImageView f13743a;
    public final /* synthetic */ TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f13744c;
    public final /* synthetic */ LevelBeautyAdapter.b d;

    public u(LevelBeautyAdapter.b bVar, ColorImageView colorImageView, TextView textView, ImageView imageView) {
        this.d = bVar;
        this.f13743a = colorImageView;
        this.b = textView;
        this.f13744c = imageView;
    }

    @Override // android.view.animation.LinearInterpolator, android.animation.TimeInterpolator
    public final float getInterpolation(float f10) {
        float interpolation = super.getInterpolation(f10);
        LevelBeautyAdapter.b bVar = this.d;
        ArgbEvaluator argbEvaluator = LevelBeautyAdapter.this.f13647g;
        Integer numValueOf = Integer.valueOf(com.android.camera.data.data.o.x());
        LevelBeautyAdapter.this.getClass();
        this.f13743a.setColorAndRefresh(((Integer) argbEvaluator.evaluate(interpolation, numValueOf, Integer.valueOf(LevelBeautyAdapter.e()))).intValue());
        this.b.setTextColor(-1);
        ((ColorImageView) this.f13744c).setColorAndRefresh(-1);
        return interpolation;
    }
}
