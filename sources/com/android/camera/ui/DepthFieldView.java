package com.android.camera.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Range;
import android.view.View;
import androidx.annotation.Nullable;
import b0.C1289b0;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class DepthFieldView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16036a;
    public final Paint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f16037c;
    public final com.android.camera.data.data.c d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Range<Integer> f16038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f16041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f16042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f16043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f16044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f16045m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f16046n;

    public DepthFieldView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = null;
        this.e = null;
        this.f16038f = null;
        this.f16039g = context.getResources().getDimensionPixelSize(R.dimen.ble);
        this.f16040h = context.getResources().getDimensionPixelSize(R.dimen.blg);
        this.f16041i = context.getResources().getDimensionPixelSize(R.dimen.blf);
        this.f16042j = context.getResources().getDimensionPixelSize(R.dimen.blx);
        this.f16043k = context.getResources().getDimensionPixelSize(R.dimen.blw);
        this.f16044l = context.getResources().getDimensionPixelSize(R.dimen.blv);
        this.f16045m = context.getResources().getDimensionPixelSize(R.dimen.blu);
        this.f16046n = context.getResources().getDimensionPixelSize(R.dimen.blt);
        Paint paint = new Paint();
        this.f16036a = paint;
        paint.setAntiAlias(true);
        this.f16036a.setStyle(Paint.Style.STROKE);
        this.f16036a.setStrokeWidth(this.f16041i * 2.0f);
        this.f16036a.setColor(context.getColor(R.color.white));
        Paint paint2 = new Paint();
        this.b = paint2;
        paint2.setAntiAlias(true);
        this.b.setColor(context.getColor(R.color.white));
        Paint paint3 = new Paint();
        this.f16037c = paint3;
        paint3.setAntiAlias(true);
        this.f16037c.setColor(context.getColor(R.color.depth_field_color));
        com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) Z.a.a().v(C1289b0.class);
        this.d = cVar;
        this.e = cVar.getComponentValue(225);
    }

    public final int a(int i10) {
        float f10 = i10;
        if (f10 <= 60.0f) {
            int i11 = this.f16042j;
            return (int) ((((60.0f - f10) * (this.f16039g - i11)) / 50.0f) + this.f16041i + i11);
        }
        if (f10 <= 100.0f) {
            int i12 = this.f16043k;
            return (int) ((((100.0f - f10) * (this.f16042j - i12)) / 40.0f) + this.f16041i + i12);
        }
        if (f10 <= 200.0f) {
            int i13 = this.f16044l;
            return (int) ((((200.0f - f10) * (this.f16043k - i13)) / 100.0f) + this.f16041i + i13);
        }
        if (f10 <= 300.0f) {
            int i14 = this.f16045m;
            return (int) ((((300.0f - f10) * (this.f16044l - i14)) / 100.0f) + this.f16041i + i14);
        }
        if (f10 <= 500.0f) {
            int i15 = this.f16046n;
            return (int) ((((500.0f - f10) * (this.f16045m - i15)) / 200.0f) + this.f16041i + i15);
        }
        if (f10 >= 3500.0f) {
            return this.f16041i;
        }
        return (int) ((((3500.0f - f10) * this.f16046n) / 3000.0f) + this.f16041i);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i10;
        i10 = 0;
        int i11 = this.f16040h;
        super.onDraw(canvas);
        String componentValue = this.d.getComponentValue(225);
        this.e = componentValue;
        Range<Float> rangeG = C1289b0.g(Float.valueOf(componentValue).floatValue());
        this.f16038f = new Range<>(Integer.valueOf(a((int) (((Float) rangeG.getUpper()).floatValue() * 100.0f))), Integer.valueOf(a((int) (((Float) rangeG.getLower()).floatValue() * 100.0f))));
        canvas.drawRect(0.0f, 0.0f, i11, this.f16039g, this.f16036a);
        int iIntValue = ((Integer) this.f16038f.getLower()).intValue();
        int iIntValue2 = ((Integer) this.f16038f.getUpper()).intValue();
        String str = this.e;
        str.getClass();
        switch (str) {
            case "1":
                i10 = this.f16043k;
                break;
            case "2":
                i10 = this.f16044l;
                break;
            case "3":
                i10 = this.f16045m;
                break;
            case "5":
                i10 = this.f16046n;
                break;
            case "0.6":
                i10 = this.f16042j;
                break;
        }
        float f10 = i10;
        int i12 = this.f16041i;
        int i13 = (int) ((i12 * 2.0f) + f10);
        if (iIntValue >= i10) {
            iIntValue = i10 - 10;
        }
        if (iIntValue2 <= i13) {
            iIntValue2 += 10;
        }
        canvas.drawRect(i12, iIntValue, i11 - i12, iIntValue2, this.f16037c);
        canvas.drawRect(0.0f, f10, i11, i13, this.b);
    }
}
