package com.android.camera.ui;

import A.E3;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class EdgeHorizonScrollView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16082a;
    public Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16083c;
    public final int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f16084f;

    public EdgeHorizonScrollView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = 1;
        this.f16084f = new r();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.EdgeHorizonScrollView);
            this.e = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f16082a = Xb.I.b(getContext());
        this.f16083c = r5.c.k(getContext());
        this.d = getResources().getDimensionPixelSize(R.dimen.bjf);
        this.b = a();
        setFocusable(false);
    }

    public final Paint a() {
        r rVar = this.f16084f;
        int i10 = this.e;
        rVar.getClass();
        if (!r.a(2, i10)) {
            r rVar2 = this.f16084f;
            int i11 = this.e;
            rVar2.getClass();
            if (!r.a(8, i11)) {
                r rVar3 = this.f16084f;
                int i12 = this.f16083c;
                rVar3.getClass();
                return r.c(i12);
            }
        }
        r rVar4 = this.f16084f;
        int i13 = this.d;
        rVar4.getClass();
        return r.c(i13);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        int width = getWidth();
        int height = getHeight();
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, Math.max(width, view.getWidth()), Math.max(height, view.getHeight()), null, 31);
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.translate(this.f16082a ? Math.max(0, view.getWidth() - width) : 0.0f, 0.0f);
        r rVar = this.f16084f;
        int i10 = this.f16083c;
        int i11 = this.d;
        Paint paint = this.b;
        int i12 = this.e;
        rVar.getClass();
        r.b(width, height, canvas, i10, i11, paint, i12);
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    public void setEdgeFlags(int i10) {
        this.e = i10;
        this.b = a();
        invalidate();
    }
}
