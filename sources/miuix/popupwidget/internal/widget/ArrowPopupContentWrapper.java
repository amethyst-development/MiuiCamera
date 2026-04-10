package miuix.popupwidget.internal.widget;

import A.C0542c0;
import A.X;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import qi.c;
import qi.d;

/* JADX INFO: loaded from: classes6.dex */
public class ArrowPopupContentWrapper extends LinearLayout {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final PointF f26088V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final PointF f26089W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f26090a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final PointF f26091a0;
    public final Path b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final PointF f26092b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26093c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final PointF f26094c0;
    public float d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final PointF f26095d0;
    public float e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final PointF f26096e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f26097f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final PointF f26098f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bitmap f26099g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final PointF f26100g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bitmap f26101h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final PointF f26102h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bitmap f26103i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final float f26104i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bitmap f26105j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final float f26106j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f26107k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final float f26108k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26109l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final float f26110l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final PointF f26111m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final float f26112m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final PointF f26113n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final float f26114n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final PointF f26115o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final PointF f26116p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final PointF f26117q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final PointF f26118r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final PointF f26119s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final PointF f26120t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final PointF f26121u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final PointF f26122w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final PointF f26123x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final PointF f26124y;

    public ArrowPopupContentWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f26093c = 0;
        Paint paint = new Paint();
        this.f26097f = paint;
        this.f26107k = false;
        this.f26109l = 2;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setAntiAlias(true);
        Resources resources = getResources();
        this.f26099g = BitmapFactory.decodeResource(resources, d.miuix_appcompat_popup_mask_1);
        this.f26101h = BitmapFactory.decodeResource(resources, d.miuix_appcompat_popup_mask_2);
        this.f26103i = BitmapFactory.decodeResource(resources, d.miuix_appcompat_popup_mask_3);
        this.f26105j = BitmapFactory.decodeResource(resources, d.miuix_appcompat_popup_mask_4);
        Paint paint2 = new Paint();
        this.f26090a = paint2;
        paint2.setAntiAlias(true);
        this.b = new Path();
        setWillNotDraw(false);
        this.f26090a.setStyle(Paint.Style.FILL);
        this.f26090a.setAntiAlias(true);
        this.b = new Path();
        this.f26111m = new PointF();
        this.f26113n = new PointF();
        this.f26115o = new PointF();
        this.f26116p = new PointF();
        this.f26117q = new PointF();
        this.f26118r = new PointF();
        this.f26119s = new PointF();
        this.f26120t = new PointF();
        this.f26121u = new PointF();
        this.f26122w = new PointF();
        this.f26123x = new PointF();
        this.f26124y = new PointF();
        this.f26088V = new PointF();
        this.f26089W = new PointF();
        this.f26091a0 = new PointF();
        this.f26092b0 = new PointF();
        this.f26094c0 = new PointF();
        this.f26095d0 = new PointF();
        this.f26096e0 = new PointF();
        this.f26098f0 = new PointF();
        this.f26100g0 = new PointF();
        this.f26102h0 = new PointF();
        this.f26104i0 = getContext().getResources().getDimensionPixelSize(c.miuix_appcompat_arrow_popup_view_paddingStart);
        this.f26106j0 = getContext().getResources().getDimensionPixelSize(c.miuix_appcompat_arrow_popup_view_paddingEnd);
        this.f26108k0 = getContext().getResources().getDimensionPixelSize(c.miuix_appcompat_arrow_popup_view_paddingTop);
        this.f26110l0 = getContext().getResources().getDimensionPixelSize(c.miuix_appcompat_arrow_popup_view_paddingBottom);
        this.f26112m0 = getContext().getResources().getDimensionPixelSize(c.miuix_appcompat_arrow_popup_view_round_corners);
        this.f26114n0 = getResources().getDisplayMetrics().density;
    }

    public final void a(float f10, float f11, float f12, float f13, float f14, float f15, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5) {
        float f16 = 28.0f * f11;
        this.f26121u.set(f12 + f10 + f16, f15);
        C0542c0.m(f11, 2.2988f, this.f26121u.x, this.f26122w, f15);
        float f17 = (0.8772f * f11) + f15;
        this.f26123x.set(this.f26121u.x - (4.5169f * f11), f17);
        float f18 = (2.4636f * f11) + f15;
        this.f26124y.set(this.f26121u.x - (6.2295f * f11), f18);
        float f19 = (8.5073f * f11) + f15;
        this.f26088V.set(this.f26121u.x - (12.7541f * f11), f19);
        float f20 = (9.1642f * f11) + f15;
        this.f26089W.set(this.f26121u.x - (13.4633f * f11), f20);
        C0542c0.m(f11, 14.5367f, this.f26121u.x, this.f26091a0, f20);
        C0542c0.m(f11, 15.2459f, this.f26121u.x, this.f26092b0, f19);
        C0542c0.m(f11, 21.7705f, this.f26121u.x, this.f26094c0, f18);
        C0542c0.m(f11, 23.4831f, this.f26121u.x, this.f26095d0, f17);
        C0542c0.m(f11, 25.7012f, this.f26121u.x, this.f26096e0, f15);
        this.f26098f0.set(this.f26121u.x - f16, f15);
        Path path = this.b;
        if (path != null) {
            path.moveTo(pointF.x, pointF.y);
            this.b.lineTo(f13 - f10, f14);
            this.b.quadTo(f13, f14, pointF2.x, pointF2.y);
            this.b.lineTo(pointF3.x, pointF3.y);
            this.b.quadTo(f13, f15, pointF4.x, pointF4.y);
            Path path2 = this.b;
            PointF pointF6 = this.f26121u;
            path2.lineTo(pointF6.x, pointF6.y);
            Path path3 = this.b;
            PointF pointF7 = this.f26122w;
            float f21 = pointF7.x;
            float f22 = pointF7.y;
            PointF pointF8 = this.f26123x;
            float f23 = pointF8.x;
            float f24 = pointF8.y;
            PointF pointF9 = this.f26124y;
            path3.cubicTo(f21, f22, f23, f24, pointF9.x, pointF9.y);
            Path path4 = this.b;
            PointF pointF10 = this.f26088V;
            path4.lineTo(pointF10.x, pointF10.y);
            Path path5 = this.b;
            PointF pointF11 = this.f26089W;
            float f25 = pointF11.x;
            float f26 = pointF11.y;
            PointF pointF12 = this.f26091a0;
            float f27 = pointF12.x;
            float f28 = pointF12.y;
            PointF pointF13 = this.f26092b0;
            path5.cubicTo(f25, f26, f27, f28, pointF13.x, pointF13.y);
            Path path6 = this.b;
            PointF pointF14 = this.f26094c0;
            path6.lineTo(pointF14.x, pointF14.y);
            Path path7 = this.b;
            PointF pointF15 = this.f26095d0;
            float f29 = pointF15.x;
            float f30 = pointF15.y;
            PointF pointF16 = this.f26096e0;
            float f31 = pointF16.x;
            float f32 = pointF16.y;
            PointF pointF17 = this.f26098f0;
            path7.cubicTo(f29, f30, f31, f32, pointF17.x, pointF17.y);
            this.b.quadTo(f12, f15, f12, f15 - f10);
            this.b.lineTo(pointF5.x, pointF5.y);
            this.b.quadTo(f12, f14, pointF.x, pointF.y);
            this.b.close();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.dispatchDraw(canvas);
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        Paint paint = this.f26097f;
        canvas.drawBitmap(this.f26099g, paddingLeft, paddingTop, paint);
        int width = getWidth();
        canvas.drawBitmap(this.f26101h, (width - r1.getWidth()) - getPaddingRight(), getPaddingTop(), paint);
        float paddingLeft2 = getPaddingLeft();
        int height = getHeight();
        canvas.drawBitmap(this.f26103i, paddingLeft2, (height - r3.getHeight()) - getPaddingBottom(), paint);
        int width2 = getWidth();
        canvas.drawBitmap(this.f26105j, (width2 - r1.getWidth()) - getPaddingRight(), (getHeight() - r1.getHeight()) - getPaddingBottom(), paint);
        canvas.restore();
    }

    @Override // android.widget.LinearLayout, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final void onDraw(Canvas canvas) {
        Path path;
        super.onDraw(canvas);
        this.f26107k = ViewCompat.getLayoutDirection(this) == 1;
        Path path2 = this.b;
        if (path2 != null) {
            path2.reset();
        }
        float width = getWidth();
        float height = getHeight();
        float f10 = this.f26108k0;
        float f11 = height - this.f26110l0;
        float f12 = this.f26104i0;
        float f13 = width - this.f26106j0;
        int i10 = this.f26093c;
        if (i10 == 8 || i10 == 16) {
            float f14 = this.d;
            float f15 = this.f26112m0;
            float f16 = this.f26114n0 * 14.0f;
            float f17 = width / 2.0f;
            float f18 = (f16 + (f12 + f15)) - f17;
            if (f14 < f18) {
                this.d = f18;
            } else {
                float f19 = ((f13 - f15) - f16) - f17;
                if (f14 > f19) {
                    this.d = f19;
                }
            }
        }
        if (i10 == 32 || i10 == 64) {
            float f20 = this.e;
            float f21 = this.f26112m0;
            float f22 = this.f26114n0 * 8.0f;
            float f23 = height / 2.0f;
            float f24 = (f22 + (f10 + f21)) - f23;
            if (f20 < f24) {
                this.e = f24;
            } else {
                float f25 = ((f11 - f21) - f22) - f23;
                if (f20 > f25) {
                    this.e = f25;
                }
            }
        }
        this.f26111m.set(this.f26112m0 + f12, f10);
        this.f26113n.set(f13, this.f26112m0 + f10);
        this.f26115o.set(f13, f11 - this.f26112m0);
        this.f26116p.set(f13 - this.f26112m0, f11);
        this.f26117q.set(this.f26112m0 + f12, f11);
        this.f26118r.set(f12, f11 - this.f26112m0);
        this.f26119s.set(f12, this.f26112m0 + f10);
        this.f26120t.set(f13 - this.f26112m0, f10);
        int i11 = this.f26109l;
        boolean z4 = i11 != 2 ? i11 == 1 : this.f26107k;
        if ((z4 || this.f26093c != 10) && !(z4 && this.f26093c == 9)) {
            int i12 = this.f26093c;
            if (i12 == 8) {
                float f26 = this.f26114n0;
                PointF pointF = this.f26111m;
                PointF pointF2 = this.f26113n;
                PointF pointF3 = this.f26115o;
                PointF pointF4 = this.f26116p;
                PointF pointF5 = this.f26117q;
                PointF pointF6 = this.f26118r;
                PointF pointF7 = this.f26119s;
                PointF pointF8 = this.f26120t;
                this.f26102h0.set(width / 2.0f, f10);
                PointF pointF9 = this.f26121u;
                PointF pointF10 = this.f26102h0;
                pointF9.set((pointF10.x - (14.0f * f26)) + this.d, pointF10.y);
                this.f26122w.set((2.2988f * f26) + this.f26121u.x, f10);
                float f27 = f10 - (f26 * 0.8772f);
                this.f26123x.set((4.5169f * f26) + this.f26121u.x, f27);
                float f28 = f10 - (2.4636f * f26);
                this.f26124y.set((6.2295f * f26) + this.f26121u.x, f28);
                float f29 = f10 - (8.5073f * f26);
                this.f26089W.set((12.7541f * f26) + this.f26121u.x, f29);
                float f30 = f10 - (9.1642f * f26);
                this.f26091a0.set((13.4633f * f26) + this.f26121u.x, f30);
                this.f26092b0.set((14.5367f * f26) + this.f26121u.x, f30);
                this.f26094c0.set((15.2459f * f26) + this.f26121u.x, f29);
                this.f26095d0.set((21.7705f * f26) + this.f26121u.x, f28);
                this.f26096e0.set((23.4831f * f26) + this.f26121u.x, f27);
                this.f26098f0.set((f26 * 25.7012f) + this.f26121u.x, f10);
                this.f26100g0.set((f26 * 28.0f) + this.f26121u.x, f10);
                Path path3 = this.b;
                if (path3 != null) {
                    path3.moveTo(pointF.x, pointF.y);
                    Path path4 = this.b;
                    PointF pointF11 = this.f26121u;
                    path4.lineTo(pointF11.x, pointF11.y);
                    Path path5 = this.b;
                    PointF pointF12 = this.f26122w;
                    float f31 = pointF12.x;
                    float f32 = pointF12.y;
                    PointF pointF13 = this.f26123x;
                    float f33 = pointF13.x;
                    float f34 = pointF13.y;
                    PointF pointF14 = this.f26124y;
                    path5.cubicTo(f31, f32, f33, f34, pointF14.x, pointF14.y);
                    Path path6 = this.b;
                    PointF pointF15 = this.f26089W;
                    path6.lineTo(pointF15.x, pointF15.y);
                    Path path7 = this.b;
                    PointF pointF16 = this.f26091a0;
                    float f35 = pointF16.x;
                    float f36 = pointF16.y;
                    PointF pointF17 = this.f26092b0;
                    float f37 = pointF17.x;
                    float f38 = pointF17.y;
                    PointF pointF18 = this.f26094c0;
                    path7.cubicTo(f35, f36, f37, f38, pointF18.x, pointF18.y);
                    Path path8 = this.b;
                    PointF pointF19 = this.f26095d0;
                    path8.lineTo(pointF19.x, pointF19.y);
                    Path path9 = this.b;
                    PointF pointF20 = this.f26096e0;
                    float f39 = pointF20.x;
                    float f40 = pointF20.y;
                    PointF pointF21 = this.f26098f0;
                    float f41 = pointF21.x;
                    float f42 = pointF21.y;
                    PointF pointF22 = this.f26100g0;
                    path9.cubicTo(f39, f40, f41, f42, pointF22.x, pointF22.y);
                    this.b.lineTo(pointF8.x, pointF8.y);
                    this.b.quadTo(f13, f10, pointF2.x, pointF2.y);
                    this.b.lineTo(pointF3.x, pointF3.y);
                    this.b.quadTo(f13, f11, pointF4.x, pointF4.y);
                    this.b.lineTo(pointF5.x, pointF5.y);
                    this.b.quadTo(f12, f11, pointF6.x, pointF6.y);
                    this.b.lineTo(pointF7.x, pointF7.y);
                    this.b.quadTo(f12, f10, pointF.x, pointF.y);
                    this.b.close();
                }
            } else if ((!z4 && i12 == 9) || (z4 && i12 == 10)) {
                float f43 = this.f26112m0;
                float f44 = this.f26114n0;
                PointF pointF23 = this.f26113n;
                PointF pointF24 = this.f26115o;
                PointF pointF25 = this.f26116p;
                PointF pointF26 = this.f26117q;
                PointF pointF27 = this.f26118r;
                PointF pointF28 = this.f26119s;
                PointF pointF29 = this.f26120t;
                this.f26121u.set(f12 + f43, f10);
                this.f26122w.set((2.2988f * f44) + this.f26121u.x, f10);
                float f45 = f10 - (0.8772f * f44);
                this.f26123x.set((4.5169f * f44) + this.f26121u.x, f45);
                float f46 = f10 - (2.4636f * f44);
                this.f26124y.set((6.2295f * f44) + this.f26121u.x, f46);
                float f47 = f10 - (8.5073f * f44);
                this.f26089W.set((12.7541f * f44) + this.f26121u.x, f47);
                float f48 = f10 - (9.1642f * f44);
                this.f26091a0.set((13.4633f * f44) + this.f26121u.x, f48);
                this.f26092b0.set((14.5367f * f44) + this.f26121u.x, f48);
                this.f26094c0.set((15.2459f * f44) + this.f26121u.x, f47);
                this.f26095d0.set((21.7705f * f44) + this.f26121u.x, f46);
                this.f26096e0.set((23.4831f * f44) + this.f26121u.x, f45);
                this.f26098f0.set((25.7012f * f44) + this.f26121u.x, f10);
                this.f26100g0.set((f44 * 28.0f) + this.f26121u.x, f10);
                pointF28.set(f12, f43 + f10);
                Path path10 = this.b;
                if (path10 != null) {
                    PointF pointF30 = this.f26121u;
                    path10.moveTo(pointF30.x, pointF30.y);
                    Path path11 = this.b;
                    PointF pointF31 = this.f26122w;
                    float f49 = pointF31.x;
                    float f50 = pointF31.y;
                    PointF pointF32 = this.f26123x;
                    float f51 = pointF32.x;
                    float f52 = pointF32.y;
                    PointF pointF33 = this.f26124y;
                    path11.cubicTo(f49, f50, f51, f52, pointF33.x, pointF33.y);
                    Path path12 = this.b;
                    PointF pointF34 = this.f26089W;
                    path12.lineTo(pointF34.x, pointF34.y);
                    Path path13 = this.b;
                    PointF pointF35 = this.f26091a0;
                    float f53 = pointF35.x;
                    float f54 = pointF35.y;
                    PointF pointF36 = this.f26092b0;
                    float f55 = pointF36.x;
                    float f56 = pointF36.y;
                    PointF pointF37 = this.f26094c0;
                    path13.cubicTo(f53, f54, f55, f56, pointF37.x, pointF37.y);
                    Path path14 = this.b;
                    PointF pointF38 = this.f26095d0;
                    path14.lineTo(pointF38.x, pointF38.y);
                    Path path15 = this.b;
                    PointF pointF39 = this.f26096e0;
                    float f57 = pointF39.x;
                    float f58 = pointF39.y;
                    PointF pointF40 = this.f26098f0;
                    float f59 = pointF40.x;
                    float f60 = pointF40.y;
                    PointF pointF41 = this.f26100g0;
                    path15.cubicTo(f57, f58, f59, f60, pointF41.x, pointF41.y);
                    this.b.lineTo(pointF29.x, pointF29.y);
                    this.b.quadTo(f13, f10, pointF23.x, pointF23.y);
                    this.b.lineTo(pointF24.x, pointF24.y);
                    this.b.quadTo(f13, f11, pointF25.x, pointF25.y);
                    this.b.lineTo(pointF26.x, pointF26.y);
                    this.b.quadTo(f12, f11, pointF27.x, pointF27.y);
                    this.b.lineTo(pointF28.x, pointF28.y);
                    Path path16 = this.b;
                    PointF pointF42 = this.f26121u;
                    path16.quadTo(f12, f10, pointF42.x, pointF42.y);
                    this.b.close();
                }
            } else if ((!z4 && i12 == 32) || (z4 && i12 == 64)) {
                float f61 = this.f26112m0;
                float f62 = this.f26114n0;
                PointF pointF43 = this.f26111m;
                PointF pointF44 = this.f26113n;
                PointF pointF45 = this.f26115o;
                PointF pointF46 = this.f26116p;
                PointF pointF47 = this.f26117q;
                PointF pointF48 = this.f26118r;
                PointF pointF49 = this.f26119s;
                this.f26121u.set(f12, X.e(f11, f10, 2.0f, f10) + this.e);
                PointF pointF50 = this.f26122w;
                PointF pointF51 = this.f26121u;
                float f63 = 8.0f * f62;
                pointF50.set(pointF51.x, pointF51.y + f63);
                PointF pointF52 = this.f26123x;
                PointF pointF53 = this.f26121u;
                float f64 = 1.7716f * f62;
                pointF52.set(pointF53.x - (7.1326f * f62), pointF53.y + f64);
                PointF pointF54 = this.f26124y;
                PointF pointF55 = this.f26121u;
                float f65 = 8.2892f * f62;
                float f66 = 0.7613f * f62;
                pointF54.set(pointF55.x - f65, pointF55.y + f66);
                PointF pointF56 = this.f26088V;
                PointF pointF57 = this.f26121u;
                pointF56.set(pointF57.x - f65, pointF57.y - f66);
                PointF pointF58 = this.f26089W;
                PointF pointF59 = this.f26121u;
                pointF58.set(pointF59.x - (f62 * 7.1323f), pointF59.y - f64);
                PointF pointF60 = this.f26091a0;
                PointF pointF61 = this.f26121u;
                pointF60.set(pointF61.x, pointF61.y - f63);
                Path path17 = this.b;
                if (path17 != null) {
                    path17.moveTo(pointF43.x, pointF43.y);
                    this.b.lineTo(f13 - f61, f10);
                    this.b.quadTo(f13, f10, pointF44.x, pointF44.y);
                    this.b.lineTo(pointF45.x, pointF45.y);
                    this.b.quadTo(f13, f11, pointF46.x, pointF46.y);
                    this.b.lineTo(pointF47.x, pointF47.y);
                    this.b.quadTo(f12, f11, pointF48.x, pointF48.y);
                    Path path18 = this.b;
                    PointF pointF62 = this.f26122w;
                    path18.lineTo(pointF62.x, pointF62.y);
                    Path path19 = this.b;
                    PointF pointF63 = this.f26123x;
                    path19.lineTo(pointF63.x, pointF63.y);
                    Path path20 = this.b;
                    PointF pointF64 = this.f26124y;
                    float f67 = pointF64.x;
                    float f68 = pointF64.y;
                    PointF pointF65 = this.f26088V;
                    float f69 = pointF65.x;
                    float f70 = pointF65.y;
                    PointF pointF66 = this.f26089W;
                    path20.cubicTo(f67, f68, f69, f70, pointF66.x, pointF66.y);
                    Path path21 = this.b;
                    PointF pointF67 = this.f26091a0;
                    path21.lineTo(pointF67.x, pointF67.y);
                    this.b.lineTo(pointF49.x, pointF49.y);
                    this.b.quadTo(f12, f10, pointF43.x, pointF43.y);
                    this.b.close();
                }
            } else if ((!z4 && i12 == 64) || (z4 && i12 == 32)) {
                float f71 = this.f26112m0;
                float f72 = this.f26114n0;
                PointF pointF68 = this.f26111m;
                PointF pointF69 = this.f26113n;
                PointF pointF70 = this.f26115o;
                PointF pointF71 = this.f26116p;
                PointF pointF72 = this.f26117q;
                PointF pointF73 = this.f26118r;
                PointF pointF74 = this.f26119s;
                this.f26121u.set(f13, X.e(f11, f10, 2.0f, f10) + this.e);
                PointF pointF75 = this.f26122w;
                PointF pointF76 = this.f26121u;
                float f73 = 8.0f * f72;
                pointF75.set(pointF76.x, pointF76.y - f73);
                PointF pointF77 = this.f26123x;
                PointF pointF78 = this.f26121u;
                float f74 = 1.7716f * f72;
                pointF77.set((7.1323f * f72) + pointF78.x, pointF78.y - f74);
                PointF pointF79 = this.f26124y;
                PointF pointF80 = this.f26121u;
                float f75 = 8.2892f * f72;
                float f76 = 0.7613f * f72;
                pointF79.set(pointF80.x + f75, pointF80.y - f76);
                PointF pointF81 = this.f26088V;
                PointF pointF82 = this.f26121u;
                pointF81.set(pointF82.x + f75, pointF82.y + f76);
                PointF pointF83 = this.f26089W;
                PointF pointF84 = this.f26121u;
                pointF83.set((f72 * 7.1326f) + pointF84.x, pointF84.y + f74);
                PointF pointF85 = this.f26091a0;
                PointF pointF86 = this.f26121u;
                pointF85.set(pointF86.x, pointF86.y + f73);
                Path path22 = this.b;
                if (path22 != null) {
                    path22.moveTo(pointF68.x, pointF68.y);
                    this.b.lineTo(f13 - f71, f10);
                    this.b.quadTo(f13, f10, pointF69.x, pointF69.y);
                    Path path23 = this.b;
                    PointF pointF87 = this.f26122w;
                    path23.lineTo(pointF87.x, pointF87.y);
                    Path path24 = this.b;
                    PointF pointF88 = this.f26123x;
                    path24.lineTo(pointF88.x, pointF88.y);
                    Path path25 = this.b;
                    PointF pointF89 = this.f26124y;
                    float f77 = pointF89.x;
                    float f78 = pointF89.y;
                    PointF pointF90 = this.f26088V;
                    float f79 = pointF90.x;
                    float f80 = pointF90.y;
                    PointF pointF91 = this.f26089W;
                    path25.cubicTo(f77, f78, f79, f80, pointF91.x, pointF91.y);
                    Path path26 = this.b;
                    PointF pointF92 = this.f26091a0;
                    path26.lineTo(pointF92.x, pointF92.y);
                    this.b.lineTo(pointF70.x, pointF70.y);
                    this.b.quadTo(f13, f11, pointF71.x, pointF71.y);
                    this.b.lineTo(pointF72.x, pointF72.y);
                    this.b.quadTo(f12, f11, pointF73.x, pointF73.y);
                    this.b.lineTo(pointF74.x, pointF74.y);
                    this.b.quadTo(f12, f10, pointF68.x, pointF68.y);
                    this.b.close();
                }
            } else if ((!z4 && i12 == 17) || (z4 && i12 == 18)) {
                float f81 = this.f26112m0;
                float f82 = this.f26114n0;
                PointF pointF93 = this.f26111m;
                PointF pointF94 = this.f26113n;
                PointF pointF95 = this.f26115o;
                PointF pointF96 = this.f26117q;
                PointF pointF97 = this.f26118r;
                PointF pointF98 = this.f26119s;
                float f83 = f13 - f81;
                this.f26121u.set(f83, f11);
                C0542c0.m(f82, 2.2988f, this.f26121u.x, this.f26122w, f11);
                float f84 = (0.8772f * f82) + f11;
                this.f26123x.set(this.f26121u.x - (4.5169f * f82), f84);
                float f85 = (2.4636f * f82) + f11;
                this.f26124y.set(this.f26121u.x - (6.2295f * f82), f85);
                float f86 = (8.5073f * f82) + f11;
                this.f26088V.set(this.f26121u.x - (12.7541f * f82), f86);
                float f87 = (9.1642f * f82) + f11;
                this.f26089W.set(this.f26121u.x - (13.4633f * f82), f87);
                C0542c0.m(f82, 14.5367f, this.f26121u.x, this.f26091a0, f87);
                C0542c0.m(f82, 15.2459f, this.f26121u.x, this.f26092b0, f86);
                C0542c0.m(f82, 21.7705f, this.f26121u.x, this.f26094c0, f85);
                C0542c0.m(f82, 23.4831f, this.f26121u.x, this.f26095d0, f84);
                C0542c0.m(f82, 25.7012f, this.f26121u.x, this.f26096e0, f11);
                C0542c0.m(f82, 28.0f, this.f26121u.x, this.f26098f0, f11);
                Path path27 = this.b;
                if (path27 != null) {
                    path27.moveTo(pointF93.x, pointF93.y);
                    this.b.lineTo(f83, f10);
                    this.b.quadTo(f13, f10, pointF94.x, pointF94.y);
                    this.b.lineTo(pointF95.x, f11 - f81);
                    Path path28 = this.b;
                    PointF pointF99 = this.f26121u;
                    path28.quadTo(f13, f11, pointF99.x, pointF99.y);
                    Path path29 = this.b;
                    PointF pointF100 = this.f26122w;
                    float f88 = pointF100.x;
                    float f89 = pointF100.y;
                    PointF pointF101 = this.f26123x;
                    float f90 = pointF101.x;
                    float f91 = pointF101.y;
                    PointF pointF102 = this.f26124y;
                    path29.cubicTo(f88, f89, f90, f91, pointF102.x, pointF102.y);
                    Path path30 = this.b;
                    PointF pointF103 = this.f26088V;
                    path30.lineTo(pointF103.x, pointF103.y);
                    Path path31 = this.b;
                    PointF pointF104 = this.f26089W;
                    float f92 = pointF104.x;
                    float f93 = pointF104.y;
                    PointF pointF105 = this.f26091a0;
                    float f94 = pointF105.x;
                    float f95 = pointF105.y;
                    PointF pointF106 = this.f26092b0;
                    path31.cubicTo(f92, f93, f94, f95, pointF106.x, pointF106.y);
                    Path path32 = this.b;
                    PointF pointF107 = this.f26094c0;
                    path32.lineTo(pointF107.x, pointF107.y);
                    Path path33 = this.b;
                    PointF pointF108 = this.f26095d0;
                    float f96 = pointF108.x;
                    float f97 = pointF108.y;
                    PointF pointF109 = this.f26096e0;
                    float f98 = pointF109.x;
                    float f99 = pointF109.y;
                    PointF pointF110 = this.f26098f0;
                    path33.cubicTo(f96, f97, f98, f99, pointF110.x, pointF110.y);
                    this.b.lineTo(pointF96.x, pointF96.y);
                    this.b.quadTo(f12, f11, pointF97.x, pointF97.y);
                    this.b.lineTo(pointF98.x, pointF98.y);
                    this.b.quadTo(f12, f10, pointF93.x, pointF93.y);
                    this.b.close();
                }
            } else if (i12 == 16) {
                float f100 = this.f26112m0;
                float f101 = this.f26114n0;
                PointF pointF111 = this.f26111m;
                PointF pointF112 = this.f26113n;
                PointF pointF113 = this.f26115o;
                PointF pointF114 = this.f26116p;
                PointF pointF115 = this.f26117q;
                PointF pointF116 = this.f26118r;
                PointF pointF117 = this.f26119s;
                this.f26102h0.set(width / 2.0f, f11);
                PointF pointF118 = this.f26121u;
                PointF pointF119 = this.f26102h0;
                pointF118.set((14.0f * f101) + pointF119.x + this.d, pointF119.y);
                C0542c0.m(f101, 2.2988f, this.f26121u.x, this.f26122w, f11);
                float f102 = (0.8772f * f101) + f11;
                this.f26123x.set(this.f26121u.x - (4.5169f * f101), f102);
                float f103 = (2.4636f * f101) + f11;
                this.f26124y.set(this.f26121u.x - (6.2295f * f101), f103);
                float f104 = (8.5073f * f101) + f11;
                this.f26088V.set(this.f26121u.x - (12.7541f * f101), f104);
                float f105 = (9.1642f * f101) + f11;
                this.f26089W.set(this.f26121u.x - (13.4633f * f101), f105);
                C0542c0.m(f101, 14.5367f, this.f26121u.x, this.f26091a0, f105);
                C0542c0.m(f101, 15.2459f, this.f26121u.x, this.f26092b0, f104);
                C0542c0.m(f101, 21.7705f, this.f26121u.x, this.f26094c0, f103);
                C0542c0.m(f101, 23.4831f, this.f26121u.x, this.f26095d0, f102);
                C0542c0.m(f101, 25.7012f, this.f26121u.x, this.f26096e0, f11);
                C0542c0.m(f101, 28.0f, this.f26121u.x, this.f26098f0, f11);
                Path path34 = this.b;
                if (path34 != null) {
                    path34.moveTo(pointF111.x, pointF111.y);
                    this.b.lineTo(f13 - f100, f10);
                    this.b.quadTo(f13, f10, pointF112.x, pointF112.y);
                    this.b.lineTo(pointF113.x, pointF113.y);
                    this.b.quadTo(f13, f11, pointF114.x, pointF114.y);
                    Path path35 = this.b;
                    PointF pointF120 = this.f26121u;
                    path35.lineTo(pointF120.x, pointF120.y);
                    Path path36 = this.b;
                    PointF pointF121 = this.f26122w;
                    float f106 = pointF121.x;
                    float f107 = pointF121.y;
                    PointF pointF122 = this.f26123x;
                    float f108 = pointF122.x;
                    float f109 = pointF122.y;
                    PointF pointF123 = this.f26124y;
                    path36.cubicTo(f106, f107, f108, f109, pointF123.x, pointF123.y);
                    Path path37 = this.b;
                    PointF pointF124 = this.f26088V;
                    path37.lineTo(pointF124.x, pointF124.y);
                    Path path38 = this.b;
                    PointF pointF125 = this.f26089W;
                    float f110 = pointF125.x;
                    float f111 = pointF125.y;
                    PointF pointF126 = this.f26091a0;
                    float f112 = pointF126.x;
                    float f113 = pointF126.y;
                    PointF pointF127 = this.f26092b0;
                    path38.cubicTo(f110, f111, f112, f113, pointF127.x, pointF127.y);
                    Path path39 = this.b;
                    PointF pointF128 = this.f26094c0;
                    path39.lineTo(pointF128.x, pointF128.y);
                    Path path40 = this.b;
                    PointF pointF129 = this.f26095d0;
                    float f114 = pointF129.x;
                    float f115 = pointF129.y;
                    PointF pointF130 = this.f26096e0;
                    float f116 = pointF130.x;
                    float f117 = pointF130.y;
                    PointF pointF131 = this.f26098f0;
                    path40.cubicTo(f114, f115, f116, f117, pointF131.x, pointF131.y);
                    this.b.lineTo(pointF115.x, pointF115.y);
                    this.b.quadTo(f12, f11, pointF116.x, pointF116.y);
                    this.b.lineTo(pointF117.x, pointF117.y);
                    this.b.quadTo(f12, f10, pointF111.x, pointF111.y);
                    this.b.close();
                }
            } else if ((!z4 && i12 == 18) || (z4 && i12 == 17)) {
                a(this.f26112m0, this.f26114n0, f12, f13, f10, f11, this.f26111m, this.f26113n, this.f26115o, this.f26116p, this.f26119s);
            }
        } else {
            float f118 = this.f26114n0;
            PointF pointF132 = this.f26111m;
            PointF pointF133 = this.f26115o;
            PointF pointF134 = this.f26116p;
            PointF pointF135 = this.f26117q;
            PointF pointF136 = this.f26118r;
            PointF pointF137 = this.f26119s;
            float f119 = 28.0f * f118;
            this.f26121u.set((f13 - this.f26112m0) - f119, f10);
            this.f26122w.set((2.2988f * f118) + this.f26121u.x, f10);
            float f120 = f10 - (0.8772f * f118);
            this.f26123x.set((4.5169f * f118) + this.f26121u.x, f120);
            float f121 = f10 - (2.4636f * f118);
            this.f26124y.set((6.2295f * f118) + this.f26121u.x, f121);
            float f122 = f10 - (8.5073f * f118);
            this.f26089W.set((12.7541f * f118) + this.f26121u.x, f122);
            float f123 = f10 - (9.1642f * f118);
            this.f26091a0.set((13.4633f * f118) + this.f26121u.x, f123);
            this.f26092b0.set((14.5367f * f118) + this.f26121u.x, f123);
            this.f26094c0.set((15.2459f * f118) + this.f26121u.x, f122);
            this.f26095d0.set((21.7705f * f118) + this.f26121u.x, f121);
            this.f26096e0.set((23.4831f * f118) + this.f26121u.x, f120);
            this.f26098f0.set((f118 * 25.7012f) + this.f26121u.x, f10);
            this.f26100g0.set(this.f26121u.x + f119, f10);
            Path path41 = this.b;
            if (path41 != null) {
                path41.moveTo(pointF132.x, pointF132.y);
                Path path42 = this.b;
                PointF pointF138 = this.f26121u;
                path42.lineTo(pointF138.x, pointF138.y);
                Path path43 = this.b;
                PointF pointF139 = this.f26122w;
                float f124 = pointF139.x;
                float f125 = pointF139.y;
                PointF pointF140 = this.f26123x;
                float f126 = pointF140.x;
                float f127 = pointF140.y;
                PointF pointF141 = this.f26124y;
                path43.cubicTo(f124, f125, f126, f127, pointF141.x, pointF141.y);
                Path path44 = this.b;
                PointF pointF142 = this.f26089W;
                path44.lineTo(pointF142.x, pointF142.y);
                Path path45 = this.b;
                PointF pointF143 = this.f26091a0;
                float f128 = pointF143.x;
                float f129 = pointF143.y;
                PointF pointF144 = this.f26092b0;
                float f130 = pointF144.x;
                float f131 = pointF144.y;
                PointF pointF145 = this.f26094c0;
                path45.cubicTo(f128, f129, f130, f131, pointF145.x, pointF145.y);
                Path path46 = this.b;
                PointF pointF146 = this.f26095d0;
                path46.lineTo(pointF146.x, pointF146.y);
                Path path47 = this.b;
                PointF pointF147 = this.f26096e0;
                float f132 = pointF147.x;
                float f133 = pointF147.y;
                PointF pointF148 = this.f26098f0;
                float f134 = pointF148.x;
                float f135 = pointF148.y;
                PointF pointF149 = this.f26100g0;
                path47.cubicTo(f132, f133, f134, f135, pointF149.x, pointF149.y);
                this.b.quadTo(f13, f10, f13, this.f26112m0 + f10);
                this.b.lineTo(pointF133.x, pointF133.y);
                this.b.quadTo(f13, f11, pointF134.x, pointF134.y);
                this.b.lineTo(pointF135.x, pointF135.y);
                this.b.quadTo(f12, f11, pointF136.x, pointF136.y);
                this.b.lineTo(pointF137.x, pointF137.y);
                this.b.quadTo(f12, f10, pointF132.x, pointF132.y);
                this.b.close();
            }
        }
        Paint paint = this.f26090a;
        if (paint == null || (path = this.b) == null) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    public void setArrowBackgroundPaintColor(int i10) {
        Paint paint = this.f26090a;
        if (paint != null) {
            paint.setColor(i10);
        }
    }

    public void setArrowHorizonOffset(float f10) {
        this.d = f10;
    }

    public void setArrowMode(int i10) {
        this.f26093c = i10;
    }

    public void setArrowVerticalOffset(float f10) {
        this.e = f10;
    }

    public void setRtlMode(int i10) {
        this.f26109l = i10;
    }
}
