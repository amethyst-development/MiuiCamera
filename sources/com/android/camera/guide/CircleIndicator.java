package com.android.camera.guide;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import d3.l;

/* JADX INFO: loaded from: classes2.dex */
public class CircleIndicator extends BaseIndicator {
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
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i10 = this.f15406a.f20658c;
        if (i10 <= 1) {
            return;
        }
        float f10 = 0.0f;
        int i11 = 0;
        while (i11 < i10) {
            Paint paint = this.b;
            l lVar = this.f15406a;
            paint.setColor(lVar.d == i11 ? lVar.f20660g : lVar.f20659f);
            int i12 = this.f15406a.f20657a;
            canvas.drawCircle((i12 / 2.0f) + f10, i12 / 2.0f, i12 / 2.0f, this.b);
            l lVar2 = this.f15406a;
            f10 += (lVar2.f20657a / 2.0f) + lVar2.e;
            i11++;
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
        int i13 = (i12 - 1) * lVar.e;
        int i14 = lVar.f20657a;
        setMeasuredDimension((i12 * i14) + i13, i14);
    }
}
