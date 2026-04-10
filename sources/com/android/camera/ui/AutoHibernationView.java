package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import h5.C2684a;

/* JADX INFO: loaded from: classes2.dex */
public class AutoHibernationView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2684a f15934a;

    public AutoHibernationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C2684a c2684a = new C2684a(getContext().getApplicationContext());
        this.f15934a = c2684a;
        c2684a.setCallback(this);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        invalidate();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C2684a c2684a = this.f15934a;
        if (c2684a != null) {
            c2684a.a();
            this.f15934a.setCallback(null);
        }
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        C2684a c2684a = this.f15934a;
        if (c2684a != null) {
            c2684a.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        setMeasuredDimension(size, size2);
        C2684a c2684a = this.f15934a;
        if (c2684a != null) {
            float f10 = size;
            float f11 = size2;
            c2684a.f22323a = f10 / 2.0f;
            c2684a.b = f11 / 2.0f;
            c2684a.f22324c = Math.min(f10, f11) / 2.0f;
        }
    }
}
