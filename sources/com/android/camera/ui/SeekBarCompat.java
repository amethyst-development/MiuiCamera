package com.android.camera.ui;

import A.E3;
import A.O1;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.math.MathUtils;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import miuix.animation.Folme;
import miuix.animation.IFolme;
import miuix.animation.property.ViewProperty;
import miuix.animation.utils.EaseManager;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public class SeekBarCompat extends AppCompatSeekBar implements SeekBar.OnSeekBarChangeListener, View.OnTouchListener {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final /* synthetic */ int f16518p0 = 0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f16519V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Rect f16520W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f16521a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public IFolme f16522a0;
    public final TextPaint b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f16523b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16524c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f16525c0;
    public final boolean d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public float f16526d0;
    public final float e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public String f16527e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f16528f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final float f16529f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f16530g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int f16531g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16532h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public ObjectAnimator f16533h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f16534i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public c f16535i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f16536j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final O1 f16537j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f16538k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f16539k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f16540l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f16541l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d f16542m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f16543m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f16544n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final a f16545n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f16546o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final b f16547o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Paint f16548p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Paint f16549q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float f16550r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f16551s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f16552t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f16553u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f16554w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f16555x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f16556y;

    public class a extends ViewProperty {
        public a() {
            super("scroll_progress");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(View view) {
            return SeekBarCompat.this.f16555x;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(View view, float f10) {
            SeekBarCompat.this.f16555x = f10;
            view.invalidate();
        }
    }

    public class b extends ViewProperty {
        public b() {
            super("radius");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(View view) {
            return SeekBarCompat.this.f16552t;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(View view, float f10) {
            SeekBarCompat.this.f16552t = f10;
            view.invalidate();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CharSequence f16559a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public c(CharSequence charSequence) {
            this.f16559a = charSequence;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SeekBarCompat.this.setAnnounceForAccessibility(this.f16559a);
        }
    }

    public interface d {
        void a();

        default void c() {
        }

        void i();

        default void n() {
        }

        @JacocoForceIgnore
        default String o(int i10) {
            return String.valueOf(i10);
        }

        void onProgressChanged(SeekBar seekBar, int i10, boolean z4);
    }

    public SeekBarCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        this.f16555x = 0.0f;
        this.f16520W = new Rect();
        this.f16545n0 = new a();
        this.f16547o0 = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.SliderBar);
        this.f16528f = typedArrayObtainStyledAttributes.getDimension(0, getResources().getDimensionPixelSize(R.dimen.dgi));
        this.f16530g = typedArrayObtainStyledAttributes.getDimension(3, getResources().getDimensionPixelSize(R.dimen.dgk));
        this.f16532h = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, getResources().getDimensionPixelSize(R.dimen.bcu));
        this.f16534i = typedArrayObtainStyledAttributes.getDimension(2, getResources().getDimensionPixelSize(R.dimen.di3));
        this.e = typedArrayObtainStyledAttributes.getDimension(4, this.f16532h);
        typedArrayObtainStyledAttributes.recycle();
        this.d = Xb.I.b(context);
        setThumb(null);
        setOnSeekBarChangeListener(this);
        setOnTouchListener(this);
        setLayerType(1, null);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.h_x, new int[]{android.R.attr.shadowColor, android.R.attr.shadowRadius});
        this.f16531g0 = typedArrayObtainStyledAttributes2.getColor(typedArrayObtainStyledAttributes2.getIndex(0), Integer.MIN_VALUE);
        this.f16529f0 = typedArrayObtainStyledAttributes2.getFloat(typedArrayObtainStyledAttributes2.getIndex(1), this.f16529f0);
        typedArrayObtainStyledAttributes2.recycle();
        this.f16553u = C3294f.b(1.818f);
        Paint paint = new Paint();
        this.f16544n = paint;
        paint.setAntiAlias(true);
        Paint paint2 = this.f16544n;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.f16544n.setStrokeWidth(2.0f);
        this.f16544n.setColor(637534208);
        Paint paint3 = new Paint();
        this.f16549q = paint3;
        paint3.setAntiAlias(true);
        Paint paint4 = this.f16549q;
        Paint.Style style2 = Paint.Style.FILL;
        paint4.setStyle(style2);
        this.f16549q.setColor(-1);
        this.f16549q.setAlpha(127);
        Paint paint5 = new Paint();
        this.f16521a = paint5;
        paint5.setAntiAlias(true);
        this.f16521a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        TextPaint textPaint = new TextPaint();
        this.b = textPaint;
        textPaint.setAntiAlias(true);
        this.b.setColor(-1);
        this.b.setShadowLayer(this.f16529f0, 0.0f, 0.0f, this.f16531g0);
        this.b.setTextSize(this.f16534i);
        this.b.setTextAlign(Paint.Align.CENTER);
        Paint paint6 = new Paint();
        this.f16548p = paint6;
        paint6.setStyle(style);
        this.f16548p.setColor(-1);
        this.f16548p.setAntiAlias(true);
        this.f16548p.setStrokeWidth(this.f16553u);
        this.f16550r = C3294f.b(11.27f);
        this.f16551s = C3294f.b(17.09f);
        this.f16552t = this.f16550r;
        this.f16548p.setShadowLayer(this.f16529f0, 0.0f, 0.0f, this.f16531g0);
        Paint paint7 = new Paint();
        this.f16536j = paint7;
        paint7.setStyle(style2);
        this.f16536j.setColor(Y.d.f10231c.a(R.color.white, true));
        this.f16536j.setAntiAlias(true);
        Paint paint8 = new Paint();
        this.f16546o = paint8;
        paint8.setStyle(style2);
        this.f16546o.setColor(-1);
        this.f16546o.setAntiAlias(true);
        this.f16546o.setShadowLayer(this.f16529f0, 0.0f, 0.0f, this.f16531g0);
        this.f16538k = new RectF();
        this.f16540l = this.f16553u + 1.0f;
        this.f16524c = C3294f.b(2.181f);
        this.f16537j0 = new O1(this, 22);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void setAnnounceForAccessibility(CharSequence charSequence) {
        super.announceForAccessibility(charSequence);
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public final void announceForAccessibility(CharSequence charSequence) {
        Runnable runnable = this.f16535i0;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        c cVar = new c(charSequence);
        this.f16535i0 = cVar;
        postDelayed(cVar, 500L);
    }

    public final void b() {
        if ((this.f16525c0 & 1) != 0) {
            this.f16525c0 = 1;
            this.f16527e0 = null;
            invalidate();
        }
    }

    public final void c(boolean z4) {
        float f10 = z4 ? this.f16551s : this.f16550r;
        ObjectAnimator objectAnimator = this.f16533h0;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.f16533h0.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, this.f16547o0, this.f16552t, f10);
        this.f16533h0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(new EaseManager.SpringInterpolator().setDamping(0.9f).setResponse(0.3f));
        this.f16533h0.setDuration(300L);
        this.f16533h0.start();
    }

    public final void d(int i10) {
        boolean zEquals = Folme.useAt(this).equals(this.f16522a0);
        a aVar = this.f16545n0;
        if (zEquals) {
            this.f16522a0.state().to(aVar, Float.valueOf(i10));
            return;
        }
        IFolme iFolmeUseAt = Folme.useAt(this);
        this.f16522a0 = iFolmeUseAt;
        iFolmeUseAt.state().setup("SeekBar").setTo(aVar, Float.valueOf(this.f16555x)).to(aVar, Float.valueOf(i10));
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || (this.f16525c0 & 1) == 0 || motionEvent.getY() >= getHeight() - this.f16532h) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public Rect getTouchRect() {
        return this.f16520W;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c cVar = this.f16535i0;
        if (cVar != null) {
            removeCallbacks(cVar);
        }
        O1 o12 = this.f16537j0;
        if (o12 != null) {
            removeCallbacks(o12);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onDraw(Canvas canvas) {
        if (3 == this.f16525c0 && this.f16527e0 != null) {
            Paint.FontMetricsInt fontMetricsInt = this.b.getFontMetricsInt();
            float width = this.f16526d0;
            if (width == 0.0f) {
                width = getWidth() / 2;
            } else if (this.d) {
                width = getWidth() - this.f16526d0;
            }
            canvas.save();
            int i10 = this.f16523b0;
            if (i10 == 0 || i10 == 180) {
                float height = ((getHeight() - this.f16532h) - this.f16530g) - (fontMetricsInt.descent - fontMetricsInt.ascent);
                canvas.rotate(this.f16523b0, width, (r4 / 2) + height);
                canvas.drawText(this.f16527e0, width, height - fontMetricsInt.ascent, this.b);
            } else {
                float height2 = ((getHeight() - this.f16532h) - this.f16528f) - this.b.measureText(this.f16527e0);
                canvas.rotate(this.f16523b0, width, (this.b.measureText(this.f16527e0) / 2.0f) + height2);
                String str = this.f16527e0;
                float fMeasureText = (this.b.measureText(str) / 2.0f) + height2;
                int i11 = fontMetricsInt.descent;
                canvas.drawText(str, width, (fMeasureText - ((i11 - r1) / 2)) - fontMetricsInt.ascent, this.b);
            }
            canvas.restore();
        }
        int height3 = getHeight() - (this.f16532h / 2);
        if (this.f16554w == 0.0f) {
            this.f16554w = getWidth() - (this.f16551s * 2.0f);
        }
        float f10 = this.f16519V ? this.f16555x + this.f16556y : this.f16555x;
        float max = (((this.d ? getMax() - this.f16556y : this.f16556y) / getMax()) * this.f16554w) + this.f16551s;
        int iSaveLayer = canvas.saveLayer(0.0f, getHeight() - this.f16532h, getWidth(), getHeight(), null, 31);
        float f11 = height3;
        canvas.drawRoundRect((this.f16551s - this.f16550r) - (this.f16544n.getStrokeWidth() / 2.0f), (f11 - (this.f16553u / 2.0f)) - (this.f16544n.getStrokeWidth() / 2.0f), getWidth() - ((this.f16551s - this.f16550r) - (this.f16544n.getStrokeWidth() / 2.0f)), (this.f16544n.getStrokeWidth() / 2.0f) + (this.f16553u / 2.0f) + f11, 1.0f, 1.0f, this.f16544n);
        canvas.drawRoundRect(this.f16551s - this.f16550r, f11 - (this.f16553u / 2.0f), this.f16550r + (getWidth() - this.f16551s), (this.f16553u / 2.0f) + f11, 1.0f, 1.0f, this.f16549q);
        if (this.d) {
            this.f16538k.left = (getWidth() - this.f16551s) + this.f16550r;
            if (this.f16519V) {
                float f12 = this.f16556y;
                if (f10 <= f12) {
                    this.f16538k.left = this.f16540l + max;
                } else if (f10 > f12) {
                    this.f16538k.left = max - this.f16540l;
                }
                this.f16546o.setColor(-1);
                Log.d("SeekBarCompat", "current progress:" + f10, new Object[0]);
            } else if (f10 <= this.f16556y) {
                this.f16546o.setColor(-1);
            } else {
                this.f16546o.setColor(Y.d.f10231c.a(R.color.white, true));
            }
            this.f16538k.right = (((getMax() - f10) * this.f16554w) / getMax()) + this.f16551s;
            RectF rectF = this.f16538k;
            float f13 = this.f16553u / 2.0f;
            rectF.top = f11 - f13;
            rectF.bottom = f13 + f11;
            canvas.drawRoundRect(rectF, 0.0f, 0.0f, this.f16536j);
            if (this.f16556y != 0) {
                canvas.drawCircle(max, f11, this.f16540l, this.f16546o);
            }
            this.f16520W.set((int) (Math.floor(((((getMax() - f10) * this.f16554w) / getMax()) - this.f16552t) - this.f16524c) + ((double) this.f16551s)), getHeight() - this.f16532h, (int) (Math.ceil((((getMax() - f10) * this.f16554w) / getMax()) + this.f16552t + this.f16524c) + ((double) this.f16551s)), this.f16532h);
            canvas.drawRect((int) (Math.floor(((((getMax() - f10) * this.f16554w) / getMax()) - this.f16552t) - this.f16524c) + ((double) this.f16551s)), f11 - this.f16552t, (int) (Math.ceil((((getMax() - f10) * this.f16554w) / getMax()) + this.f16552t + this.f16524c) + ((double) this.f16551s)), f11 + this.f16552t, this.f16521a);
            float max2 = (((getMax() - f10) * this.f16554w) / getMax()) + this.f16551s;
            if (f10 == getMin()) {
                max2 -= 1.0f;
            } else if (f10 == getMax()) {
                max2 += 1.0f;
            }
            canvas.drawCircle(max2, f11, this.f16552t - (this.f16548p.getStrokeWidth() / 2.0f), this.f16548p);
        } else {
            RectF rectF2 = this.f16538k;
            rectF2.left = this.f16551s - this.f16550r;
            if (this.f16519V) {
                float f14 = this.f16556y;
                if (f10 <= f14) {
                    rectF2.left = max - this.f16540l;
                } else if (f10 > f14) {
                    rectF2.left = this.f16540l + max;
                }
                this.f16546o.setColor(-1);
                Log.d("SeekBarCompat", "current progress:" + f10, new Object[0]);
            } else if (f10 <= this.f16556y) {
                this.f16546o.setColor(-1);
            } else {
                this.f16546o.setColor(Y.d.f10231c.a(R.color.white, true));
            }
            this.f16538k.right = ((this.f16554w * f10) / getMax()) + this.f16551s;
            RectF rectF3 = this.f16538k;
            float f15 = this.f16553u / 2.0f;
            rectF3.top = f11 - f15;
            rectF3.bottom = f15 + f11;
            canvas.drawRoundRect(rectF3, 0.0f, 0.0f, this.f16536j);
            if (this.f16556y != 0) {
                canvas.drawCircle(max, f11, this.f16540l, this.f16546o);
            }
            this.f16520W.set((int) (Math.floor((((this.f16554w * f10) / getMax()) - this.f16552t) - this.f16524c) + ((double) this.f16551s)), getHeight() - this.f16532h, (int) (Math.ceil(((this.f16554w * f10) / getMax()) + this.f16552t + this.f16524c) + ((double) this.f16551s)), this.f16532h);
            canvas.drawRect((int) (Math.floor((((this.f16554w * f10) / getMax()) - this.f16552t) - this.f16524c) + ((double) this.f16551s)), f11 - this.f16552t, (int) (Math.ceil(((this.f16554w * f10) / getMax()) + this.f16552t + this.f16524c) + ((double) this.f16551s)), f11 + this.f16552t, this.f16521a);
            float max3 = ((this.f16554w * f10) / getMax()) + this.f16551s;
            if (f10 == getMin()) {
                max3 += 1.0f;
            } else if (f10 == getMax()) {
                max3 -= 1.0f;
            }
            canvas.drawCircle(max3, f11, this.f16552t - (this.f16548p.getStrokeWidth() / 2.0f), this.f16548p);
        }
        canvas.restoreToCount(iSaveLayer);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i10), (int) this.e);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z4) {
        int i11 = this.f16556y;
        if (i11 != 0) {
            if (z4 && i10 == i11) {
                C1439d.f().a();
                this.f16541l0 = i10;
            } else if (this.f16539k0) {
                int i12 = this.f16541l0;
                if (i10 != i12 && i11 > Math.min(i10, i12) && i11 < Math.max(i10, i12)) {
                    C1439d.f().a();
                }
                this.f16541l0 = i10;
            }
        }
        d dVar = this.f16542m;
        if (dVar != null) {
            if (this.f16519V) {
                i10 -= this.f16556y;
            }
            if (z4) {
                dVar.onProgressChanged(seekBar, i10, z4);
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    @JacocoForceIgnore
    public final void onStartTrackingTouch(SeekBar seekBar) {
        d dVar = this.f16542m;
        if (dVar != null) {
            dVar.i();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    @JacocoForceIgnore
    public final void onStopTrackingTouch(SeekBar seekBar) {
        d dVar = this.f16542m;
        if (dVar != null) {
            dVar.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00aa  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int iRound;
        int iClamp;
        float x2 = motionEvent.getX();
        float width = this.f16554w;
        if (width == 0.0f) {
            width = getWidth();
        }
        float f10 = x2 - this.f16551s;
        if (f10 < 0.0f) {
            iRound = this.d ? getMax() : getMin();
        } else if (f10 > width) {
            iRound = this.d ? getMin() : getMax();
        } else {
            iRound = Math.round((f10 / width) * getMax());
            if (this.d) {
                iRound = getMax() - iRound;
            }
        }
        if (this.f16519V) {
            int i10 = this.f16556y;
            iClamp = MathUtils.clamp(iRound - i10, -i10, getMax() - this.f16556y);
        } else {
            iClamp = MathUtils.clamp(iRound, 0, getMax());
        }
        d dVar = this.f16542m;
        if (dVar != null && this.f16525c0 == 3) {
            this.f16527e0 = dVar.o(iClamp);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            O1 o12 = this.f16537j0;
            if (o12 != null) {
                removeCallbacks(o12);
            }
            int i11 = this.f16525c0;
            if ((i11 & 1) != 0) {
                this.f16525c0 = i11 | 2;
            }
            c(true);
            this.f16541l0 = getProgress();
            this.f16543m0 = motionEvent.getX();
            d(iClamp);
            d dVar2 = this.f16542m;
            if (dVar2 != null) {
                dVar2.c();
            }
        } else if (action == 1) {
            O1 o13 = this.f16537j0;
            if (o13 != null) {
                postDelayed(o13, 1000L);
            }
            this.f16539k0 = false;
            d(iClamp);
            c(false);
            d dVar3 = this.f16542m;
            if (dVar3 != null) {
                dVar3.n();
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        } else {
            if (this.f16543m0 == motionEvent.getX()) {
                return true;
            }
            if (!this.f16539k0 && this.f16541l0 != getProgress()) {
                this.f16541l0 = getProgress();
                this.f16539k0 = true;
            }
            d(iClamp);
        }
        int action2 = motionEvent.getAction();
        if (action2 == 0) {
            if (!getTouchRect().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return true;
            }
        } else if (action2 != 1 && action2 != 2) {
            return false;
        }
        setProgress(iClamp, true);
        return true;
    }

    public void setCenterTwoWayMode(boolean z4) {
        this.f16554w = 0.0f;
        this.f16519V = z4;
        if (z4) {
            invalidate();
        }
    }

    public void setDegree(int i10) {
        this.f16523b0 = i10;
    }

    public void setOnSeekBarChangeListener(d dVar) {
        this.f16542m = dVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ProgressBar
    public void setProgress(int i10) {
        setProgress(i10, false);
    }

    public void setSeekBarPinProgress(int i10) {
        int max = getMax();
        int min = getMin();
        if (i10 == max || i10 == min) {
            this.f16556y = 0;
        } else {
            this.f16556y = i10;
        }
    }

    public void setSupportShowValue(boolean z4) {
        this.f16525c0 = z4 ? 1 : 0;
    }

    public void setValuePaddingStart(float f10) {
        this.f16526d0 = f10;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 0) {
            b();
            Paint paint = this.f16536j;
            if (paint != null) {
                paint.setColor(Y.d.f10231c.a(R.color.white, true));
                return;
            }
            return;
        }
        c cVar = this.f16535i0;
        if (cVar != null) {
            removeCallbacks(cVar);
        }
        O1 o12 = this.f16537j0;
        if (o12 != null) {
            removeCallbacks(o12);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.widget.ProgressBar
    public final void setProgress(int i10, boolean z4) {
        if (!z4) {
            IFolme iFolme = this.f16522a0;
            if (iFolme != null) {
                iFolme.state().cancel();
            }
            this.f16555x = i10;
            b();
            c cVar = this.f16535i0;
            if (cVar != null) {
                removeCallbacks(cVar);
            }
            O1 o12 = this.f16537j0;
            if (o12 != null) {
                removeCallbacks(o12);
            }
            invalidate();
        }
        if (this.f16519V) {
            i10 += this.f16556y;
        }
        if (!z4) {
            super.setProgress(i10);
            return;
        }
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Method declaredMethod = ProgressBar.class.getDeclaredMethod("setProgressInternal", cls, cls2, cls2);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this, Integer.valueOf(i10), Boolean.TRUE, Boolean.FALSE);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            Log.w("SeekBarCompat", e);
        }
    }
}
