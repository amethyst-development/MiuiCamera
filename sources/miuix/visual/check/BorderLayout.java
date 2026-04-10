package miuix.visual.check;

import Xi.b;
import Yi.a;
import Yi.c;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import miuix.animation.Folme;
import miuix.animation.IFolme;
import miuix.animation.IHoverStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.utils.EaseManager;
import miuix.smooth.SmoothContainerDrawable2;

/* JADX INFO: loaded from: classes7.dex */
public class BorderLayout extends LinearLayout implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFolme f26640a;
    public final Drawable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f26641c;
    public float d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26642f;

    @Keep
    private DrawableTarget mDrawableTarget;

    @Keep
    public static class DrawableTarget {
        private float alpha = 1.0f;
        private Drawable mImg;

        public DrawableTarget(Drawable drawable) {
            this.mImg = drawable;
        }

        public float getAlpha() {
            return this.alpha;
        }

        public void setAlpha(float f10) {
            this.alpha = f10;
            this.mImg.setAlpha((int) (f10 * 255.0f));
        }
    }

    public BorderLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        IFolme iFolmeUseAt = Folme.useAt(this);
        this.f26640a = iFolmeUseAt;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.BorderLayout);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(c.BorderLayout_checkedBackGround);
        this.b = drawable;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(Yi.b.borderlayout_bg_stroke_width);
        int color = context.getResources().getColor(a.visual_check_borderlayout_bg_stroke_color);
        this.d = typedArrayObtainStyledAttributes.getFloat(c.BorderLayout_android_strokeWidth, dimensionPixelSize);
        this.f26642f = typedArrayObtainStyledAttributes.getColor(c.BorderLayout_android_strokeColor, color);
        this.e = typedArrayObtainStyledAttributes.getInt(c.BorderLayout_android_shape, 0);
        this.f26641c = typedArrayObtainStyledAttributes.getDimension(c.BorderLayout_android_radius, Float.MAX_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        if (drawable == null) {
            this.b = new SmoothContainerDrawable2();
            setStrokeWidth((int) this.d);
            setStrokeColor(this.f26642f);
            setCornerRadius(this.f26641c);
            setStrokeShape(this.e);
        }
        this.mDrawableTarget = new DrawableTarget(this.b);
        iFolmeUseAt.hover().setEffect(IHoverStyle.HoverEffect.FLOATED).handleHoverOf(this, new AnimConfig[0]);
        if (getPaddingStart() == 0 && getPaddingTop() == 0 && getPaddingEnd() == 0 && getPaddingBottom() == 0) {
            int i10 = ((int) this.d) + dimensionPixelSize;
            setPadding(i10, i10, i10, i10);
        }
    }

    @Override // Xi.b
    public final void a(boolean z4) {
        if (getBackground() == null) {
            Drawable drawable = this.b;
            setBackground(drawable);
            drawable.setAlpha(z4 ? 255 : 0);
        } else if (z4) {
            Folme.useValue(this.mDrawableTarget).setFlags(1L).to("alpha", Float.valueOf(1.0f), EaseManager.getStyle(-2, 1.0f, 0.25f));
        } else {
            Folme.useValue(this.mDrawableTarget).setFlags(1L).to("alpha", Float.valueOf(0.0f), EaseManager.getStyle(-2, 1.0f, 0.25f));
        }
    }

    @Override // Xi.b
    public final void b(MotionEvent motionEvent) {
        DrawableTarget drawableTarget;
        IFolme iFolme = this.f26640a;
        if (iFolme != null) {
            iFolme.touch().onMotionEvent(motionEvent);
        }
        if (motionEvent.getAction() != 1 || this.b.getAlpha() == 255 || (drawableTarget = this.mDrawableTarget) == null) {
            return;
        }
        Folme.useValue(drawableTarget).setFlags(1L).to("alpha", Float.valueOf(1.0f), EaseManager.getStyle(-2, 1.0f, 0.25f));
    }

    public float getCornerRadius() {
        return this.f26641c;
    }

    public int getStrokeColor() {
        return this.f26642f;
    }

    public int getStrokeShape() {
        return this.e;
    }

    public float getStrokeWidth() {
        return this.d;
    }

    public void setCornerRadius(float f10) {
        this.f26641c = f10;
        Drawable drawable = this.b;
        if (drawable != null) {
            if (drawable instanceof SmoothContainerDrawable2) {
                ((SmoothContainerDrawable2) drawable).d(f10);
            } else if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setCornerRadius(f10);
            }
        }
    }

    public void setStrokeColor(int i10) {
        this.f26642f = i10;
        Drawable drawable = this.b;
        if (drawable != null) {
            if (drawable instanceof SmoothContainerDrawable2) {
                ((SmoothContainerDrawable2) drawable).g(i10);
            } else if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setStroke((int) this.d, i10);
            }
        }
    }

    public void setStrokeShape(int i10) {
        if (i10 == 0 || i10 == 3) {
            this.e = i10;
            if (i10 == 3) {
                setCornerRadius(2.14748365E9f);
            }
        }
    }

    public void setStrokeWidth(int i10) {
        this.d = i10;
        Drawable drawable = this.b;
        if (drawable != null) {
            if (drawable instanceof SmoothContainerDrawable2) {
                ((SmoothContainerDrawable2) drawable).h(i10);
            } else if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setStroke(i10, this.f26642f);
            }
        }
    }
}
