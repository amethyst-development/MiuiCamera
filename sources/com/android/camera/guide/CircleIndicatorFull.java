package com.android.camera.guide;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.annotation.NonNull;
import d3.l;

/* JADX INFO: loaded from: classes2.dex */
public class CircleIndicatorFull extends BaseIndicator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f15407h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArgbEvaluator f15408c;
    public ValueAnimator d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f15409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15410g;

    @Override // com.android.camera.guide.BaseIndicator, com.android.camera.guide.PageChangeListener
    public final void H9(int i10, int i11) {
        l lVar = this.f15406a;
        lVar.f20658c = i10;
        lVar.a(i11);
        this.f15410g = this.f15406a.d;
        requestLayout();
    }

    @Override // com.android.camera.guide.BaseIndicator
    public int getType() {
        return 1;
    }

    @Override // com.android.camera.guide.BaseIndicator, com.android.camera.guide.Indicator
    public View getView() {
        setLayoutParams(this.f15406a.f20662i);
        return this;
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        int i10;
        int i11;
        super.onDraw(canvas);
        l lVar = this.f15406a;
        int i12 = lVar.f20658c;
        if (i12 <= 1) {
            return;
        }
        int i13 = lVar.d;
        int i14 = 0;
        if (this.f15410g == i13) {
            float f10 = 0.0f;
            while (i14 < i12) {
                Paint paint = this.b;
                l lVar2 = this.f15406a;
                paint.setColor(i13 == i14 ? lVar2.f20660g : lVar2.f20659f);
                if (i13 == i14) {
                    this.b.setColor(this.f15406a.f20660g);
                    float f11 = this.f15406a.f20657a;
                    float f12 = f11 / 2.0f;
                    canvas.drawRoundRect(f10, 0.0f, f10 + r5.b, f11, f12, f12, this.b);
                    l lVar3 = this.f15406a;
                    i10 = lVar3.b;
                    i11 = lVar3.e;
                } else {
                    float f13 = this.f15406a.f20657a / 2.0f;
                    canvas.drawCircle(f13 + f10, f13, f13, this.b);
                    l lVar4 = this.f15406a;
                    i10 = lVar4.f20657a;
                    i11 = lVar4.e;
                }
                f10 += i10 + i11;
                i14++;
            }
            return;
        }
        float f14 = 0.0f;
        while (i14 < i12) {
            if (i14 == this.f15410g) {
                this.b.setColor(((Integer) this.f15408c.evaluate(this.f15409f, Integer.valueOf(this.f15406a.f20660g), Integer.valueOf(this.f15406a.f20659f))).intValue());
                float f15 = f14 + this.e;
                float f16 = this.f15406a.f20657a;
                float f17 = f16 / 2.0f;
                canvas.drawRoundRect(f14, 0.0f, f15, f16, f17, f17, this.b);
                f14 = this.e + this.f15406a.e + f14;
            } else if (i14 == i13) {
                this.b.setColor(((Integer) this.f15408c.evaluate(this.f15409f, Integer.valueOf(this.f15406a.f20659f), Integer.valueOf(this.f15406a.f20660g))).intValue());
                float f18 = this.f15406a.f20657a;
                float f19 = f18 / 2.0f;
                canvas.drawRoundRect(f14, 0.0f, ((f14 + f18) + r5.b) - this.e, f18, f19, f19, this.b);
                l lVar5 = this.f15406a;
                f14 = ((lVar5.f20657a + lVar5.b) - this.e) + lVar5.e + f14;
            } else {
                this.b.setColor(this.f15406a.f20659f);
                float f20 = this.f15406a.f20657a / 2.0f;
                canvas.drawCircle(f20 + f14, f20, f20, this.b);
                l lVar6 = this.f15406a;
                f14 += lVar6.f20657a + lVar6.e;
            }
            i14++;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        l lVar = this.f15406a;
        int i12 = lVar.f20658c;
        if (i12 <= 1) {
            return;
        }
        int i13 = lVar.e;
        int i14 = lVar.f20657a;
        setMeasuredDimension(((i13 + i14) * (i12 - 1)) + lVar.b, i14);
    }

    @Override // com.android.camera.guide.BaseIndicator, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i10) {
        l lVar = this.f15406a;
        this.f15410g = lVar.d;
        lVar.a(i10);
        this.d.setFloatValues(lVar.b, lVar.f20657a);
        this.d.start();
    }
}
