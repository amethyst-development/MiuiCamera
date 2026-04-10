package com.xiaomi.camera.mode.doc.ui.widgets;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Size;
import android.view.View;
import androidx.annotation.Nullable;
import cb.c;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;

/* JADX INFO: loaded from: classes5.dex */
public class PrivacyWatermarkView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f18542a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Size f18543c;
    public ValueAnimator d;
    public int e;

    public PrivacyWatermarkView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18542a = new c();
        this.b = "";
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.drawColor(0);
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        this.f18542a.a(canvas, this.b, getWidth(), getHeight(), (360 - this.e) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        Size size = this.f18543c;
        if (size != null) {
            setMeasuredDimension(size.getWidth(), this.f18543c.getHeight());
        } else {
            super.onMeasure(i10, i11);
        }
    }

    public void setPrivacyWatermark(String str) {
        if (this.b.equals(str)) {
            return;
        }
        this.b = str;
        invalidate();
    }

    public void setRotation(int i10) {
        if (this.e == i10) {
            return;
        }
        this.e = i10;
        invalidate();
    }
}
