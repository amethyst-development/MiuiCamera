package com.android.camera.ui;

import A.E3;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.google.android.material.color.utilities.Contrast;
import java.lang.reflect.Method;
import miuix.smooth.SmoothFrameLayout2;

/* JADX INFO: loaded from: classes2.dex */
public class BlurBackgroundView extends SmoothFrameLayout2 implements miuix.view.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Method f15959m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final miuix.view.i f15960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f15961k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f15962l;

    public BlurBackgroundView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        this.f15962l = 0;
        float dimension = 0.0f;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.BlurBackgroundView);
            dimension = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
            this.f15962l = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f15961k = getBackground();
        setCornerRadius(dimension);
        setClipToOutline(true);
        setOutlineProvider(new C1573d(this));
        this.f15960j = new miuix.view.i(context, this, true, true, new C1574e(this));
        addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1575f(this));
    }

    @Nullable
    public /* bridge */ /* synthetic */ Ih.f getCurrentMaterial() {
        return null;
    }

    @Nullable
    public /* bridge */ /* synthetic */ Ih.g getMaterial() {
        return null;
    }

    @Override // miuix.view.b
    public final void i(boolean z4) {
        this.f15960j.i(z4);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        miuix.view.i iVar = this.f15960j;
        if (iVar != null) {
            iVar.c();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (this.f15960j.f26629g) {
            this.f15961k = drawable;
        } else {
            super.setBackground(drawable);
        }
    }

    public void setBlurAlpha(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        setBlurRadius((int) (f10 * 52.0f));
    }

    public void setBlurRadius(int i10) {
        float f10;
        this.f15962l = i10;
        try {
            f10 = getResources().getDisplayMetrics().density;
        } catch (Exception unused) {
            f10 = 2.75f;
        }
        Ih.i.d((int) (i10 * f10), this, 1);
    }

    @Override // miuix.smooth.SmoothFrameLayout2
    public void setCornerRadius(float f10) {
        super.setCornerRadius(f10);
        invalidateOutline();
    }

    public void setEnableBlur(boolean z4) {
        boolean zBooleanValue;
        Ih.i.e(1, this);
        if (Ih.d.f3794a.booleanValue()) {
            try {
                if (f15959m == null) {
                    f15959m = View.class.getMethod("setPassWindowBlurEnabled", Boolean.TYPE);
                }
                zBooleanValue = ((Boolean) f15959m.invoke(this, Boolean.valueOf(z4))).booleanValue();
            } catch (Exception e) {
                f15959m = null;
                Log.d("BaseBlurView", A.S.h(e, new StringBuilder("setPassWindowBlurEnable error: ")), new Object[0]);
                zBooleanValue = false;
            }
        } else {
            zBooleanValue = false;
        }
        Log.d("BaseBlurView", A.M.f("setEnableBlur: ", " setPassWindowBlurEnable result: ", z4, zBooleanValue), new Object[0]);
        this.f15960j.e(z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable Ih.f fVar) {
    }

    public void setSupportBlur(boolean z4) {
        this.f15960j.d = z4;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        setEnableBlur(i10 == 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* bridge */ /* synthetic */ void setMaterial(@Nullable Ih.g gVar) {
    }
}
