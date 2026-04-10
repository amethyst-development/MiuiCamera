package com.xiaomi.camera.hand.signature;

import A3.s2;
import Da.c;
import Da.d;
import Da.e;
import Ea.a;
import Fa.b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class SignatureView extends View {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f18453q = Color.parseColor("#66000000");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f18454a;
    public Canvas b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Matrix f18455c;
    public final b d;
    public Bitmap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f18459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f18460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f18461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f18462l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f18463m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f18464n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f18465o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e f18466p;

    public SignatureView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f18459i = true;
        this.f18460j = true;
        int i10 = f18453q;
        this.f18462l = i10;
        this.f18463m = 42.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.SignatureView);
        this.f18463m = typedArrayObtainStyledAttributes.getDimension(c.SignatureView_sv_hint_text_size, 42.0f);
        this.f18462l = typedArrayObtainStyledAttributes.getColor(c.SignatureView_sv_hint_text_color, i10);
        this.f18464n = typedArrayObtainStyledAttributes.getString(c.SignatureView_sv_hint_text);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f18461k = paint;
        paint.setTextSize(this.f18463m);
        this.f18461k.setColor(this.f18462l);
        this.f18461k.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f18454a = new Paint(1);
        if (s2.n(getContext())) {
            this.f18454a.setColor(-1);
        } else {
            this.f18454a.setColor(ViewCompat.MEASURED_STATE_MASK);
        }
        this.f18454a.setStyle(Paint.Style.FILL);
        this.f18454a.setStrokeCap(Paint.Cap.ROUND);
        this.f18454a.setStrokeJoin(Paint.Join.ROUND);
        this.f18454a.setStrokeMiter(1.0f);
        this.f18454a.setStrokeWidth(s2.g(getContext(), 7));
        this.f18455c = new Matrix();
        Paint paint2 = this.f18454a;
        b bVar = new b();
        bVar.f2835a = new ArrayList();
        bVar.b = new ArrayList();
        bVar.f2837f = new a(0.0f, 0.0f);
        Fa.a aVar = new Fa.a();
        aVar.f2833a = new a();
        aVar.b = new a();
        aVar.f2834c = new a();
        aVar.d = new a();
        bVar.f2838g = aVar;
        bVar.f2841j = 0;
        paint2 = paint2 == null ? new Paint() : paint2;
        bVar.f2836c = paint2;
        bVar.d = paint2.getStrokeWidth();
        bVar.f2842k = new RectF();
        this.d = bVar;
        bVar.f2839h = getContext();
        this.f18465o = getResources().getDimensionPixelSize(Da.b.signature_dialog_signature_view_height);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    public Bitmap getBitmap() {
        return this.e;
    }

    public String getOriginPath() {
        return null;
    }

    public int getPenColor() {
        Paint paint = this.f18454a;
        return paint == null ? getResources().getColor(d.SIGNATURE_COLOR_DEFAULT.f1913a) : paint.getColor();
    }

    public float getPenSize() {
        Paint paint = this.f18454a;
        if (paint == null) {
            return 0.0f;
        }
        return paint.getStrokeWidth();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i10 = 0;
        if (this.f18459i) {
            if (TextUtils.isEmpty(this.f18464n)) {
                return;
            }
            float f10 = this.f18456f / 2.0f;
            Paint paint = this.f18461k;
            String str = this.f18464n;
            if (str != null && str.length() > 0) {
                int length = str.length();
                paint.getTextWidths(str, new float[length]);
                int iCeil = 0;
                while (i10 < length) {
                    iCeil += (int) Math.ceil(r6[i10]);
                    i10++;
                }
                i10 = iCeil;
            }
            canvas.drawText(this.f18464n, f10 - (i10 / 2.0f), (this.f18457g / 2.0f) - ((this.f18461k.ascent() + this.f18461k.descent()) / 2.0f), this.f18461k);
            return;
        }
        if (this.f18460j) {
            e eVar = this.f18466p;
            if (eVar != null) {
                eVar.b();
            }
            this.f18460j = false;
        }
        canvas.drawBitmap(this.e, 0.0f, 0.0f, this.f18454a);
        if (!this.f18458h) {
            this.d.a(this.b);
            return;
        }
        this.f18454a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.b.drawPaint(this.f18454a);
        this.f18454a.setXfermode(null);
        this.d.b.clear();
        this.f18459i = true;
        this.f18458h = false;
        this.f18460j = true;
        e eVar2 = this.f18466p;
        if (eVar2 != null) {
            eVar2.a();
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i11), this.f18465o), 1073741824));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f18456f = i10;
        this.f18457g = i11;
        Bitmap bitmap = this.e;
        if (bitmap == null) {
            this.e = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.e);
            this.b = canvas;
            canvas.drawColor(0);
            return;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCopy = bitmap.copy(config, true);
        this.e = Bitmap.createBitmap(this.f18456f, this.f18457g, config);
        this.b = new Canvas(this.e);
        this.f18455c.reset();
        this.f18455c.setRectToRect(new RectF(0.0f, 0.0f, bitmapCopy.getWidth(), bitmapCopy.getHeight()), new RectF(0.0f, 0.0f, this.e.getWidth(), this.e.getHeight()), Matrix.ScaleToFit.CENTER);
        this.b.drawColor(0);
        this.b.drawBitmap(bitmapCopy, this.f18455c, this.f18454a);
        bitmapCopy.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x023e A[LOOP:2: B:66:0x023a->B:68:0x023e, LOOP_END] */
    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float f10;
        double d;
        b bVar = this.d;
        Canvas canvas = this.b;
        bVar.getClass();
        int action = motionEvent.getAction() & motionEvent.getActionMasked();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        float x2 = motionEventObtain.getX(0);
        float y10 = motionEventObtain.getY(0);
        long eventTime = motionEventObtain.getEventTime();
        Ea.b bVar2 = new Ea.b();
        bVar2.f2218a = x2;
        bVar2.b = y10;
        bVar2.f2219c = eventTime;
        ArrayList arrayList = bVar.f2835a;
        arrayList.add(bVar2);
        ArrayList arrayList2 = bVar.b;
        Fa.a aVar = bVar.f2838g;
        if (action == 0) {
            bVar.f2841j = motionEventObtain.getPointerId(0);
            arrayList2.clear();
            a aVar2 = new a(x2, y10, bVar.d);
            aVar2.d = eventTime;
            bVar.e = aVar2;
            bVar.f2837f = aVar2;
            aVar.getClass();
            float f11 = aVar2.f2216a;
            float f12 = aVar2.b;
            float f13 = aVar2.f2217c;
            aVar.f2833a.a(f11, f12, f13);
            float fA = Fa.a.a(f11, f11);
            float fA2 = Fa.a.a(f12, f12);
            float fA3 = Fa.a.a(f13, f13);
            aVar.f2834c.a(fA, fA2, fA3);
            aVar.b.a(Fa.a.a(f11, fA), Fa.a.a(f12, fA2), Fa.a.a(f13, fA3));
            aVar.d.a(f11, f12, f13);
            bVar.f2840i = 0.0d;
        } else if (action == 1) {
            if (bVar.f2841j == motionEventObtain.getPointerId(motionEventObtain.getActionIndex()) && arrayList.size() > 3 && arrayList2.size() > 3) {
                Ea.b bVar3 = new Ea.b();
                Ea.b bVar4 = new Ea.b();
                int size = arrayList.size() - 1;
                for (int i10 = 1; size >= i10; i10 = 1) {
                    bVar3 = (Ea.b) arrayList.get(size);
                    bVar4 = (Ea.b) arrayList.get(size - 1);
                    if (bVar3.f2218a != bVar4.f2218a || bVar3.b != bVar4.b) {
                        break;
                    }
                    size--;
                }
                float f14 = bVar3.f2218a;
                float f15 = bVar4.f2218a;
                float fAbs = Math.abs(f14 - f15);
                float f16 = bVar3.b;
                float f17 = bVar4.b;
                float fAbs2 = Math.abs(f16 - f17);
                float fG = s2.g(bVar.f2839h, 7);
                if (bVar.f2837f.f2217c > bVar.d * 0.5f) {
                    fG *= 0.5f;
                }
                double dHypot = Math.hypot(fAbs, fAbs2);
                float f18 = (float) (((double) (fAbs * fG)) / dHypot);
                float f19 = (float) (((double) (fAbs2 * fG)) / dHypot);
                float f20 = bVar2.b;
                if (f16 == f17) {
                    f10 = f14 > f15 ? x2 + f18 : f14 < f15 ? x2 - f18 : x2;
                    float fMax = Math.max(bVar.f2837f.f2217c * 0.2f, 2.0f);
                    aVar.getClass();
                    a aVar3 = aVar.f2833a;
                    a aVar4 = aVar.f2834c;
                    aVar3.getClass();
                    aVar3.a(aVar4.f2216a, aVar4.b, aVar4.f2217c);
                    a aVar5 = aVar.b;
                    a aVar6 = aVar.d;
                    aVar5.getClass();
                    aVar5.a(aVar6.f2216a, aVar6.b, aVar6.f2217c);
                    aVar4.a(Fa.a.a(aVar6.f2216a, f10), Fa.a.a(aVar6.b, f20), fMax);
                    aVar6.a(f10, f20, fMax);
                    double dCeil = 1.0d / ((double) ((int) Math.ceil(((double) fG) / ((double) 5))));
                    for (d = 0.0d; d < 1.0d; d += dCeil) {
                        arrayList2.add(aVar.b(d));
                    }
                } else {
                    if (f14 != f15) {
                        if (f14 > f15) {
                            if (f16 < f17) {
                                f10 = x2 + f18;
                                f20 -= f19;
                            } else {
                                f10 = x2 + f18;
                                f20 += f19;
                            }
                        } else if (f14 < f15 && f16 < f17) {
                            if (f16 > f17) {
                                f10 = x2 - f18;
                                f20 += f19;
                            } else {
                                f10 = x2 - f18;
                                f20 -= f19;
                            }
                        }
                        float fMax2 = Math.max(bVar.f2837f.f2217c * 0.2f, 2.0f);
                        aVar.getClass();
                        a aVar32 = aVar.f2833a;
                        a aVar42 = aVar.f2834c;
                        aVar32.getClass();
                        aVar32.a(aVar42.f2216a, aVar42.b, aVar42.f2217c);
                        a aVar52 = aVar.b;
                        a aVar62 = aVar.d;
                        aVar52.getClass();
                        aVar52.a(aVar62.f2216a, aVar62.b, aVar62.f2217c);
                        aVar42.a(Fa.a.a(aVar62.f2216a, f10), Fa.a.a(aVar62.b, f20), fMax2);
                        aVar62.a(f10, f20, fMax2);
                        double dCeil2 = 1.0d / ((double) ((int) Math.ceil(((double) fG) / ((double) 5))));
                        while (d < 1.0d) {
                        }
                    } else if (f16 > f17) {
                        f20 += f18;
                    } else if (f14 < f15) {
                        f20 -= f18;
                    }
                    float fMax22 = Math.max(bVar.f2837f.f2217c * 0.2f, 2.0f);
                    aVar.getClass();
                    a aVar322 = aVar.f2833a;
                    a aVar422 = aVar.f2834c;
                    aVar322.getClass();
                    aVar322.a(aVar422.f2216a, aVar422.b, aVar422.f2217c);
                    a aVar522 = aVar.b;
                    a aVar622 = aVar.d;
                    aVar522.getClass();
                    aVar522.a(aVar622.f2216a, aVar622.b, aVar622.f2217c);
                    aVar422.a(Fa.a.a(aVar622.f2216a, f10), Fa.a.a(aVar622.b, f20), fMax22);
                    aVar622.a(f10, f20, fMax22);
                    double dCeil22 = 1.0d / ((double) ((int) Math.ceil(((double) fG) / ((double) 5))));
                    while (d < 1.0d) {
                    }
                }
            }
            bVar.a(canvas);
            bVar.b.clear();
        } else if (action == 2 && bVar.f2841j == motionEventObtain.getPointerId(motionEventObtain.getActionIndex())) {
            if (eventTime - bVar.f2837f.d >= 15) {
                a aVar7 = new a(x2, y10);
                aVar7.d = eventTime;
                double dHypot2 = Math.hypot(x2 - r2.f2216a, y10 - r2.b);
                double d10 = (bVar.f2840i * 0.12000000476837158d) + ((dHypot2 / (eventTime - bVar.f2837f.d)) * 0.8799999952316284d);
                Log.d("BasePen", "getCurrentVel: " + d10);
                bVar.f2840i = d10;
                aVar7.f2217c = (float) Math.max(Math.exp((-d10) * 0.1d) * ((double) bVar.d), 4.0d);
                aVar.getClass();
                float f21 = aVar7.f2216a;
                float f22 = aVar7.b;
                float f23 = aVar7.f2217c;
                a aVar8 = aVar.f2833a;
                a aVar9 = aVar.f2834c;
                aVar8.getClass();
                aVar8.a(aVar9.f2216a, aVar9.b, aVar9.f2217c);
                a aVar10 = aVar.b;
                a aVar11 = aVar.d;
                aVar10.getClass();
                aVar10.a(aVar11.f2216a, aVar11.b, aVar11.f2217c);
                aVar9.a(Fa.a.a(aVar11.f2216a, f21), Fa.a.a(aVar11.b, f22), Fa.a.a(aVar11.f2217c, f23));
                aVar11.a(f21, f22, f23);
                double dCeil3 = 1.0d / ((double) ((int) Math.ceil(dHypot2 / 8.0d)));
                for (double d11 = 0.0d; d11 < 1.0d; d11 += dCeil3) {
                    arrayList2.add(aVar.b(d11));
                }
                bVar.f2837f = aVar7;
            }
        }
        if (motionEvent.getAction() == 2) {
            this.f18459i = false;
        }
        invalidate();
        return true;
    }

    public void setPenColor(int i10) {
        Paint paint = this.f18454a;
        if (paint == null) {
            return;
        }
        paint.setColor(i10);
    }

    public void setPenSize(float f10) {
        Paint paint = this.f18454a;
        if (paint == null) {
            return;
        }
        paint.setStrokeWidth(f10);
        b bVar = this.d;
        Paint paint2 = this.f18454a;
        if (paint2 == null) {
            bVar.getClass();
            paint2 = new Paint();
        }
        bVar.f2836c = paint2;
        bVar.d = paint2.getStrokeWidth();
    }

    public void setSignatureStateListener(e eVar) {
        this.f18466p = eVar;
    }
}
