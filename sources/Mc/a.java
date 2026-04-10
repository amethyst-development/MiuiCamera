package Mc;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f5248a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RectF f5249c;
    public List<Long> d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Paint f5250f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Paint f5251g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Paint f5252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5253i;

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        RectF rectF = this.f5249c;
        float f10 = this.f5248a;
        canvas.drawRoundRect(rectF, f10 / 2.0f, f10 / 2.0f, this.f5250f);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.f5248a, this.b, null, 31);
        float f11 = this.f5248a;
        canvas.drawRoundRect(rectF, f11 / 2.0f, f11 / 2.0f, this.f5251g);
        List<Long> list = this.d;
        Paint paint = this.f5252h;
        int i10 = this.f5253i;
        if (list != null) {
            int size = list.size();
            int i11 = size - 1;
            float f12 = this.b - (i10 * i11);
            float f13 = 0.0f;
            for (int i12 = 0; i12 < size; i12++) {
                float fAbs = (Math.abs(this.d.get(i12).longValue()) / this.e) * f12;
                if (i12 < i11) {
                    float f14 = f13 + fAbs;
                    canvas.drawRect(new RectF(0.0f, f14, this.f5248a, i10 + f14), paint);
                }
                if (this.d.get(i12).longValue() < 0) {
                    canvas.drawRect(new RectF(0.0f, f13 - 1.0f, this.f5248a, f13 + fAbs + 1.0f), paint);
                }
                f13 = f13 + fAbs + i10;
            }
        }
        canvas.restoreToCount(iSaveLayer);
        List<Long> list2 = this.d;
        if (list2 != null) {
            int size2 = list2.size();
            int i13 = size2 - 1;
            float f15 = this.b - (i10 * i13);
            float f16 = 0.0f;
            for (int i14 = 0; i14 < size2; i14++) {
                float fAbs2 = (Math.abs(this.d.get(i14).longValue()) / this.e) * f15;
                if (i14 < i13) {
                    float f17 = f16 + fAbs2;
                    canvas.drawRect(new RectF(0.0f, f17, this.f5248a, i10 + f17), paint);
                }
                f16 = f16 + fAbs2 + i10;
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    @JacocoForceIgnore
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
