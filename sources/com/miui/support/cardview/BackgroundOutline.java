package com.miui.support.cardview;

import J8.b;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.Keep;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@RequiresApi(21)
@TargetApi(21)
public class BackgroundOutline extends ViewOutlineProvider {
    private float mAlpha;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BackgroundOutline(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, b.BackgroundOutline);
        this.mAlpha = typedArrayObtainStyledAttributes.getFloat(b.BackgroundOutline_android_alpha, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        Drawable background;
        if (view.getWidth() == 0 || view.getHeight() == 0) {
            return;
        }
        if (view.isAttachedToWindow() && (background = view.getBackground()) != null) {
            background.getOutline(outline);
        }
        outline.setAlpha(this.mAlpha);
    }

    public BackgroundOutline of(float f10) {
        return new BackgroundOutline(f10);
    }

    private BackgroundOutline(float f10) {
        this.mAlpha = f10;
    }
}
