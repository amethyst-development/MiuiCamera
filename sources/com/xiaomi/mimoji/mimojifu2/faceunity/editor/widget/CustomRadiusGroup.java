package com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget;

import Tc.x;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.android.camera.R;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;

/* JADX INFO: loaded from: classes6.dex */
public class CustomRadiusGroup extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CustomRadiusImageView f19506a;
    public final CustomRadiusImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RequestOptions f19507c;

    public CustomRadiusGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(R.layout.eft, this);
        this.f19506a = (CustomRadiusImageView) findViewById(R.id.iv_back);
        this.b = (CustomRadiusImageView) findViewById(R.id.iv_font);
        this.f19507c = RequestOptions.bitmapTransform(new x());
    }

    public final void a(Bitmap bitmap, String str) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
        CustomRadiusImageView customRadiusImageView = this.b;
        customRadiusImageView.setAlpha(1.0f);
        Glide.with(getContext()).load(str).dontAnimate().placeholder(bitmapDrawable).apply((BaseRequestOptions<?>) this.f19507c).into(customRadiusImageView);
        CustomRadiusImageView customRadiusImageView2 = this.f19506a;
        customRadiusImageView2.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(customRadiusImageView2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
    }

    public void setPlaceholderBitmap(Bitmap bitmap) {
        this.f19506a.setAlpha(1.0f);
        this.f19506a.setImageBitmap(bitmap);
        this.b.setImageBitmap(null);
        this.b.setAlpha(0.0f);
    }
}
