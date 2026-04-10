package com.android.camera.ui;

import A.RunnableC0567h0;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import com.android.camera.R;
import com.android.camera.panorama.MorphoPanoramaGP3;
import com.google.android.exoplayer2.DefaultLoadControl;
import com.xiaomi.camera.basic.Global;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class PanoMovingIndicatorView extends View {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f16477m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f16478n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f16479o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f16480p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h5.e f16481a;
    public final Point b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16482c;
    public final Paint d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Handler f16483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16484g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16485h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f16486i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16487j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16488k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final RunnableC0567h0 f16489l;

    static {
        int iB = C3294f.b(6.0f);
        f16477m = iB;
        f16478n = DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS / iB;
        f16479o = new int[]{C3294f.b(0.67f), C3294f.b(2.0f), C3294f.b(3.34f)};
        f16480p = new int[]{C3294f.b(2.67f), C3294f.b(2.0f), C3294f.b(1.34f)};
    }

    public PanoMovingIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Point();
        this.f16482c = Global.getApplication().getResources().getDimensionPixelOffset(R.dimen.d6o);
        this.f16483f = new Handler(Looper.getMainLooper());
        this.f16486i = -1.0f;
        this.f16489l = new RunnableC0567h0(this, 23);
        h5.e eVar = new h5.e();
        eVar.b = new Path();
        Paint paint = new Paint();
        eVar.f22383a = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        this.f16481a = eVar;
        eVar.f22384c = context.getResources().getDimensionPixelSize(R.dimen.d6p);
        eVar.d = context.getResources().getDimensionPixelSize(R.dimen.d6n);
        Paint paint2 = new Paint();
        this.d = paint2;
        paint2.setColor(-1);
        this.e = context.getResources().getDimensionPixelSize(R.dimen.d6t);
    }

    public static int a(int i10) {
        if (i10 > 4500) {
            return (((i10 - MorphoPanoramaGP3.FAST_SPEED_THRESHOLD) + f16478n) * f16477m) / DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS;
        }
        return -1;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16483f.removeCallbacks(this.f16489l);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int length;
        Paint paint;
        int i15;
        int i16;
        Point point = this.b;
        int i17 = point.x;
        if (i17 == Integer.MIN_VALUE || (i10 = point.y) == Integer.MIN_VALUE) {
            return;
        }
        int i18 = this.f16484g;
        int i19 = this.f16482c;
        if (i18 == 0) {
            i17 += i19;
        } else if (1 == i18) {
            i17 -= i19;
        } else if (2 == i18) {
            i10 -= i19;
        } else {
            if (3 != i18) {
                i11 = i17;
                i12 = 0;
                canvas.save();
                canvas.translate(i11, i12);
                i13 = this.f16484g;
                if (1 != i13) {
                    canvas.rotate(180.0f);
                } else if (i13 == 2) {
                    canvas.rotate(270.0f);
                } else if (i13 == 3) {
                    canvas.rotate(90.0f);
                }
                h5.e eVar = this.f16481a;
                int i20 = -eVar.f22384c;
                int i21 = eVar.d;
                eVar.setBounds(i20, (-i21) / 2, 0, i21 / 2);
                eVar.draw(canvas);
                canvas.translate(eVar.f22384c, 0.0f);
                float f10 = this.f16486i;
                int i22 = (int) (i20 - (22.0f + f10));
                int i23 = (int) f10;
                i14 = 0;
                while (true) {
                    int[] iArr = f16480p;
                    length = iArr.length;
                    paint = this.d;
                    i15 = this.e;
                    if (i14 >= length || i23 <= 0) {
                        break;
                    }
                    int[] iArr2 = f16479o;
                    int i24 = i14;
                    int i25 = i23;
                    canvas.drawRect(i22, -i15, i22 + iArr2[i14], i15, paint);
                    int i26 = i22 + iArr2[i24];
                    if (i25 >= iArr[i24]) {
                        i22 = i26 + 8;
                        i23 = i25 - 8;
                    } else {
                        i22 = i26 + i25;
                        i23 = 0;
                    }
                    i14 = i24 + 1;
                }
                canvas.drawRect(i22, -i15, -eVar.f22384c, i15, paint);
                i16 = this.f16484g;
                if (1 != i16) {
                    canvas.rotate(-180.0f);
                } else if (i16 == 2) {
                    canvas.rotate(-270.0f);
                } else if (i16 == 3) {
                    canvas.rotate(-90.0f);
                }
                canvas.translate(-i11, -i12);
                canvas.restore();
            }
            i10 += i19;
        }
        i12 = i10;
        i11 = i17;
        canvas.save();
        canvas.translate(i11, i12);
        i13 = this.f16484g;
        if (1 != i13) {
        }
        h5.e eVar2 = this.f16481a;
        int i202 = -eVar2.f22384c;
        int i212 = eVar2.d;
        eVar2.setBounds(i202, (-i212) / 2, 0, i212 / 2);
        eVar2.draw(canvas);
        canvas.translate(eVar2.f22384c, 0.0f);
        float f102 = this.f16486i;
        int i222 = (int) (i202 - (22.0f + f102));
        int i232 = (int) f102;
        i14 = 0;
        while (true) {
            int[] iArr3 = f16480p;
            length = iArr3.length;
            paint = this.d;
            i15 = this.e;
            if (i14 >= length) {
                break;
            }
            break;
            break;
            i14 = i24 + 1;
        }
        canvas.drawRect(i222, -i15, -eVar2.f22384c, i15, paint);
        i16 = this.f16484g;
        if (1 != i16) {
        }
        canvas.translate(-i11, -i12);
        canvas.restore();
    }
}
