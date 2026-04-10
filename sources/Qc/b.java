package Qc;

import A.C0644w3;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import com.android.camera.R;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.Iterator;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8047a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f8048c;
    public int d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f8051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f8052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8053j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8054k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8055l;

    public b(Context context) {
        super(context);
        this.f8050g = 1;
        this.f8051h = new ArrayList();
        this.f8047a = context.getResources().getDimensionPixelOffset(R.dimen.c39);
        this.b = context.getResources().getDimensionPixelOffset(R.dimen.c38);
        this.f8049f = getResources().getDimensionPixelSize(R.dimen.c37);
        this.f8052i = new Paint();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f10;
        this.f8052i.setAntiAlias(false);
        this.f8052i.setStyle(Paint.Style.FILL);
        canvas.save();
        int i10 = this.f8047a + this.b;
        ArrayList arrayList = this.f8051h;
        arrayList.clear();
        float f11 = 0.0f;
        float f12 = 0.0f;
        loop0: for (int i11 = 0; i11 < this.f8050g; i11++) {
            for (int i12 = 0; i12 < this.d; i12++) {
                float f13 = (i10 * i12) + f11;
                int i13 = this.f8054k;
                if (f13 >= i13 - this.f8053j) {
                    if (f13 > C3294f.f28101g + i13) {
                        break loop0;
                    }
                    float f14 = i10;
                    if ((Math.abs(f13 - i13) < f14 || f13 == this.d * i10) && (f12 == 0.0f || Math.abs(f13 - f12) > f14)) {
                        this.f8052i.setColor(getContext().getColor(R.color.live_music_divide_line));
                        float dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.c2v);
                        this.f8052i.setStrokeWidth(dimensionPixelOffset);
                        float f15 = f13 == 0.0f ? ((dimensionPixelOffset * 1.0f) / 2.0f) + f13 : f13;
                        canvas.drawLine(f15, 0.0f, f15, this.f8049f, this.f8052i);
                        f13 = f15;
                        f12 = f13;
                    } else {
                        int i14 = this.f8054k;
                        boolean z4 = f13 > ((float) i14) && f13 <= ((float) (this.f8053j + i14));
                        this.f8052i.setStrokeWidth(this.f8047a);
                        this.f8052i.setColor(getContext().getColor(z4 ? R.color.white_alpha_70 : R.color.white_alpha_30));
                        if (this.f8050g == 1 || z4) {
                            f10 = f14;
                            canvas.drawLine(f13, (r11 - this.f8048c[i12]) - 1, f13, this.f8049f, this.f8052i);
                        } else {
                            f10 = f14;
                        }
                        if (z4 && arrayList.size() < this.f8055l) {
                            arrayList.add(Integer.valueOf((int) (f13 / f10)));
                        }
                    }
                    if (i12 == this.d - 1) {
                        f11 = f13;
                    }
                }
            }
        }
        canvas.restore();
        canvas.save();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            int[] iArr = this.f8048c;
            int length = iIntValue % (iArr.length - 1);
            if (iIntValue != 0 && length == 0) {
                length = iIntValue % iArr.length;
            }
            int i15 = this.f8047a;
            float f16 = (this.b + i15) * iIntValue;
            this.f8052i.setStrokeWidth(i15);
            this.f8052i.setColor(getContext().getColor(R.color.live_track_audio_image_red_color));
            canvas.drawLine(f16, (r2 - this.f8048c[length]) - 1, f16, this.f8049f, this.f8052i);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(this.f8050g == 1 ? (int) this.e : C3294f.f28101g, this.f8049f);
    }

    public void setAudioFrameData(double[] dArr) {
        int length = dArr.length;
        int iMin = Integer.min(((int) (this.e / (this.f8047a + this.b))) + 1, length);
        this.d = iMin;
        this.f8048c = new int[iMin];
        int i10 = 0;
        if (length < iMin) {
            while (i10 < this.d) {
                int i11 = (int) (dArr[i10] * ((double) this.f8049f));
                if (i11 == 0) {
                    i11 = 1;
                }
                this.f8048c[i10] = i11;
                i10++;
            }
            return;
        }
        double d = ((double) length) / ((double) iMin);
        while (i10 < this.d) {
            int i12 = (int) (((double) i10) * d);
            int i13 = length - 1;
            if (i12 > i13) {
                i12 = i13;
            }
            int i14 = (int) (dArr[i12] * ((double) this.f8049f));
            if (i14 == 0) {
                i14 = 1;
            }
            this.f8048c[i10] = i14;
            i10++;
        }
    }

    public void setLoopNum(int i10) {
        this.f8050g = i10;
    }

    public void setScrollStateXChanged(int i10) {
        Log.d("AudioWaveView", C0644w3.i("setScrollStateXChanged: ", i10), new Object[0]);
        this.f8054k += i10;
        invalidate();
    }
}
