package com.android.camera.ui;

import A.E3;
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
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class EdgeGradientView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16080a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16081c;
    public int d;
    public final int e;

    public EdgeGradientView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = 15;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.EdgeSpringBackLayout);
            this.d = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f16080a = Xb.I.b(getContext());
        this.f16081c = getResources().getDimensionPixelSize(R.dimen.bjf);
        this.e = r5.c.k(getContext());
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        this.b.setStyle(Paint.Style.FILL);
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f16081c, new int[]{ViewCompat.MEASURED_STATE_MASK, -1728053248, 0}, new float[]{0.0f, 0.3f, 2.0f}, Shader.TileMode.CLAMP));
        setFocusable(false);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        int width = getWidth();
        float height = getHeight();
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, Math.max(width, view.getWidth()), height, null, 31);
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.translate(this.f16080a ? Math.max(0, view.getWidth() - width) : 0.0f, 0.0f);
        float f10 = width;
        float f11 = f10 / 2.0f;
        float f12 = height / 2.0f;
        float f13 = (r10 - width) / 2.0f;
        if ((this.d & 1) == 1) {
            int iSave = canvas.save();
            canvas.rotate(90.0f, f11, f12);
            canvas.translate(0.0f, f13);
            canvas.drawRect(0.0f - f13, 0.0f, f10 + f13, this.e, this.b);
            canvas.restoreToCount(iSave);
        }
        if ((this.d & 4) == 4) {
            int iSave2 = canvas.save();
            canvas.rotate(-90.0f, f11, f12);
            canvas.translate(0.0f, f13);
            canvas.drawRect(0.0f - f13, 0.0f, f10 + f13, this.e, this.b);
            canvas.restoreToCount(iSave2);
        }
        if ((this.d & 2) == 2) {
            int iSave3 = canvas.save();
            canvas.drawRect(0.0f, 0.0f, f10, this.f16081c, this.b);
            canvas.restoreToCount(iSave3);
        }
        if ((this.d & 8) == 8) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f, f11, f12);
            canvas.drawRect(0.0f, 0.0f, f10, this.f16081c, this.b);
            canvas.restoreToCount(iSave4);
        }
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    public int getEdgeFlags() {
        return this.d;
    }

    public void setEdgeFlags(int i10) {
        this.d = i10;
    }

    public void setEdgeHeight(int i10) {
        this.f16081c = i10;
        this.b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.f16081c, new int[]{ViewCompat.MEASURED_STATE_MASK, -1728053248, 0}, new float[]{0.0f, 0.3f, 2.0f}, Shader.TileMode.CLAMP));
    }
}
