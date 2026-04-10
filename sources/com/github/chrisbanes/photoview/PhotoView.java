package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import d7.InterfaceC2221c;
import d7.InterfaceC2222d;
import d7.InterfaceC2223e;
import d7.InterfaceC2224f;
import d7.InterfaceC2225g;
import d7.InterfaceC2226h;
import d7.InterfaceC2227i;
import d7.j;
import d7.m;

/* JADX INFO: loaded from: classes2.dex */
public class PhotoView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f17512a;
    public ImageView.ScaleType b;

    public PhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f17512a = new j(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.b;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.b = null;
        }
    }

    public j getAttacher() {
        return this.f17512a;
    }

    public RectF getDisplayRect() {
        j jVar = this.f17512a;
        jVar.b();
        Matrix matrixC = jVar.c();
        if (jVar.f21480h.getDrawable() == null) {
            return null;
        }
        RectF rectF = jVar.f21486n;
        rectF.set(0.0f, 0.0f, r1.getIntrinsicWidth(), r1.getIntrinsicHeight());
        matrixC.mapRect(rectF);
        return rectF;
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.f17512a.f21484l;
    }

    public float getMaximumScale() {
        return this.f17512a.e;
    }

    public float getMediumScale() {
        return this.f17512a.d;
    }

    public float getMinimumScale() {
        return this.f17512a.f21477c;
    }

    public float getScale() {
        return this.f17512a.d();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f17512a.f21494w;
    }

    public void setAllowParentInterceptOnEdge(boolean z4) {
        this.f17512a.f21478f = z4;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i10, int i11, int i12, int i13) {
        boolean frame = super.setFrame(i10, i11, i12, i13);
        if (frame) {
            this.f17512a.f();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        j jVar = this.f17512a;
        if (jVar != null) {
            jVar.f();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        super.setImageResource(i10);
        j jVar = this.f17512a;
        if (jVar != null) {
            jVar.f();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        j jVar = this.f17512a;
        if (jVar != null) {
            jVar.f();
        }
    }

    public void setMaximumScale(float f10) {
        j jVar = this.f17512a;
        m.a(jVar.f21477c, jVar.d, f10);
        jVar.e = f10;
    }

    public void setMediumScale(float f10) {
        j jVar = this.f17512a;
        m.a(jVar.f21477c, f10, jVar.e);
        jVar.d = f10;
    }

    public void setMinimumScale(float f10) {
        j jVar = this.f17512a;
        m.a(f10, jVar.d, jVar.e);
        jVar.f21477c = f10;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f17512a.f21488p = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.f17512a.f21481i.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17512a.f21489q = onLongClickListener;
    }

    public void setOnMatrixChangeListener(InterfaceC2221c interfaceC2221c) {
        this.f17512a.getClass();
    }

    public void setOnOutsidePhotoTapListener(InterfaceC2222d interfaceC2222d) {
        this.f17512a.getClass();
    }

    public void setOnPhotoTapListener(InterfaceC2223e interfaceC2223e) {
        this.f17512a.getClass();
    }

    public void setOnScaleChangeListener(InterfaceC2224f interfaceC2224f) {
        this.f17512a.getClass();
    }

    public void setOnSingleFlingListener(InterfaceC2225g interfaceC2225g) {
        this.f17512a.getClass();
    }

    public void setOnViewDragListener(InterfaceC2226h interfaceC2226h) {
        this.f17512a.getClass();
    }

    public void setOnViewTapListener(InterfaceC2227i interfaceC2227i) {
        this.f17512a.getClass();
    }

    public void setRotationBy(float f10) {
        j jVar = this.f17512a;
        jVar.f21485m.postRotate(f10 % 360.0f);
        jVar.a();
    }

    public void setRotationTo(float f10) {
        j jVar = this.f17512a;
        jVar.f21485m.setRotate(f10 % 360.0f);
        jVar.a();
    }

    public void setScale(float f10) {
        j jVar = this.f17512a;
        PhotoView photoView = jVar.f21480h;
        jVar.e(f10, photoView.getRight() / 2, photoView.getBottom() / 2, false);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        j jVar = this.f17512a;
        if (jVar == null) {
            this.b = scaleType;
            return;
        }
        jVar.getClass();
        if (scaleType == null) {
            return;
        }
        if (m.a.f21505a[scaleType.ordinal()] == 1) {
            throw new IllegalStateException("Matrix scale type is not supported");
        }
        if (scaleType != jVar.f21494w) {
            jVar.f21494w = scaleType;
            jVar.f();
        }
    }

    public void setZoomTransitionDuration(int i10) {
        this.f17512a.b = i10;
    }

    public void setZoomable(boolean z4) {
        j jVar = this.f17512a;
        jVar.f21493u = z4;
        jVar.f();
    }
}
