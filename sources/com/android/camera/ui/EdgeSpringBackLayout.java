package com.android.camera.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.android.camera.log.Log;
import miuix.springback.view.SpringBackLayout;

/* JADX INFO: loaded from: classes2.dex */
public class EdgeSpringBackLayout extends SpringBackLayout {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f16085l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int f16086m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Paint f16087n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final r f16088o0;

    public EdgeSpringBackLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16088o0 = new r();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Sb.i.EdgeSpringBackLayout);
        this.f16085l0 = typedArrayObtainStyledAttributes.getInt(Sb.i.EdgeSpringBackLayout_edge, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(Sb.i.EdgeSpringBackLayout_edge_size, 0);
        this.f16086m0 = dimensionPixelSize;
        typedArrayObtainStyledAttributes.recycle();
        Log.d("EdgeSpringBackLayout", A.O.c(new StringBuilder("EdgeSpringBackLayout, flags "), this.f16085l0, dimensionPixelSize, ", size "), new Object[0]);
        this.f16087n0 = r.c(dimensionPixelSize);
    }

    public final void E(float[] fArr, int[] iArr) {
        this.f16088o0.getClass();
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, this.f16086m0, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setShader(linearGradient);
        this.f16087n0 = paint;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        int width = getWidth();
        int height = getHeight();
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, Math.max(width, view.getWidth()), Math.max(height, view.getHeight()), null, 31);
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        Paint paint = this.f16087n0;
        int i10 = this.f16085l0;
        r rVar = this.f16088o0;
        int i11 = this.f16086m0;
        rVar.getClass();
        r.b(width, height, canvas, i11, i11, paint, i10);
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    public int getEdgeFlags() {
        return this.f16085l0;
    }

    public void setEdgeFlags(int i10) {
        this.f16085l0 = i10;
    }
}
