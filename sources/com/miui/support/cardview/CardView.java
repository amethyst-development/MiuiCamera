package com.miui.support.cardview;

import J8.a;
import J8.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes4.dex */
public class CardView extends androidx.cardview.widget.CardView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18098a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f18099c;
    public final Path d;

    /* JADX WARN: Illegal instructions before constructor call */
    public CardView(Context context, AttributeSet attributeSet) {
        int i10 = a.cardViewStyle;
        super(context, attributeSet, i10);
        this.f18099c = new RectF();
        this.d = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.CardView, i10, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(b.CardView_outlineStyle, -1);
        if (resourceId != -1) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, b.OutlineProvider);
            String string = typedArrayObtainStyledAttributes2.getString(b.OutlineProvider_android_name);
            if (!TextUtils.isEmpty(string)) {
                try {
                    Class<? extends U> clsAsSubclass = Class.forName(string).asSubclass(ViewOutlineProvider.class);
                    try {
                        setOutlineProvider((ViewOutlineProvider) clsAsSubclass.getConstructor(Context.class, Integer.TYPE).newInstance(context, Integer.valueOf(resourceId)));
                    } catch (IllegalAccessException | NoSuchMethodException unused) {
                        try {
                            setOutlineProvider((ViewOutlineProvider) clsAsSubclass.getConstructor(null).newInstance(null));
                        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                            throw new RuntimeException(e);
                        }
                    } catch (InstantiationException | InvocationTargetException e2) {
                        throw new RuntimeException(e2);
                    }
                } catch (ClassNotFoundException unused2) {
                    throw new NoClassDefFoundError(string);
                }
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(b.CardView_miuix_useSmooth, true);
        if (!Lh.a.k() && !Lh.a.i() && z4) {
            setSmoothCornerEnable(true);
        }
        setStrokeWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(b.CardView_miuix_strokeWidth, 0));
        setStrokeColor(typedArrayObtainStyledAttributes.getColor(b.CardView_miuix_strokeColor, 0));
        typedArrayObtainStyledAttributes.recycle();
        a();
    }

    private Drawable getOriginalBackground() {
        Drawable background = getBackground();
        return background instanceof miuix.smooth.b ? ((miuix.smooth.b) background).a() : background;
    }

    private void setSmoothCornerEnable(boolean z4) {
        try {
            Ci.a.e(View.class, this, "setSmoothCornerEnabled", new Class[]{Boolean.TYPE}, Boolean.valueOf(z4));
        } catch (Exception e) {
            Log.e("MiuiX.CardView", "setSmoothCornerEnabled failed:" + e.getMessage());
        }
    }

    public final void a() {
        Drawable originalBackground = getOriginalBackground();
        miuix.smooth.b bVar = new miuix.smooth.b();
        bVar.c(originalBackground);
        bVar.d(getRadius());
        bVar.h(getStrokeWidth());
        bVar.g(getStrokeColor());
        setBackground(bVar);
    }

    public int getStrokeColor() {
        return this.b;
    }

    public int getStrokeWidth() {
        return this.f18098a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Path path = this.d;
        path.reset();
        RectF rectF = this.f18099c;
        rectF.left = getPaddingLeft();
        rectF.top = getPaddingTop();
        rectF.right = getWidth() - getPaddingRight();
        rectF.bottom = getHeight() - getPaddingBottom();
        path.addRoundRect(rectF, getRadius(), getRadius(), Path.Direction.CW);
        canvas.clipPath(path);
        super.onDraw(canvas);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f10) {
        super.setRadius(f10);
        a();
    }

    public void setStrokeColor(int i10) {
        if (this.b != i10) {
            this.b = i10;
            a();
        }
    }

    public void setStrokeWidth(int i10) {
        if (this.f18098a != i10) {
            this.f18098a = i10;
            a();
        }
    }
}
