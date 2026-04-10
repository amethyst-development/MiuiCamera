package com.android.camera.features.mode.cosmeticmirror.ui;

import A.E3;
import Fc.k;
import Y.d;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.math.MathUtils;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.ui.SeekBarCompat;
import i1.f;
import java.lang.ref.WeakReference;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.IFolme;
import miuix.animation.IStateStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ViewProperty;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class ZoomSeekBarCompat extends AppCompatSeekBar implements SeekBar.OnSeekBarChangeListener, View.OnTouchListener {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ int f13120g0 = 0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final int f13121V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f13122W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f13123a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f13124a0;
    public final int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f13125b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f13126c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Path f13127c0;
    public final int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final WeakReference<SeekBar> f13128d0;
    public final Paint e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final a f13129e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SeekBarCompat.d f13130f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f13131f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f13132g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f13133h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13134i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f13135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Paint f13136k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f13137l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f13138m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f13139n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f13140o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f13141p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f13142q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Rect f13143r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public IFolme f13144s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f13145t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f13146u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f13147w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public k f13148x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final f f13149y;

    public class a extends ViewProperty {
        public a() {
            super("scroll_progress");
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(View view) {
            return ZoomSeekBarCompat.this.f13142q;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(View view, float f10) {
            ZoomSeekBarCompat zoomSeekBarCompat = ZoomSeekBarCompat.this;
            zoomSeekBarCompat.f13142q = f10;
            zoomSeekBarCompat.setProgress((int) f10, true);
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
            return ZoomSeekBarCompat.this.f13139n;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(View view, float f10) {
            ZoomSeekBarCompat.this.f13139n = f10;
            view.invalidate();
        }
    }

    public class c extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f13152a;

        public c(boolean z4) {
            this.f13152a = z4;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: android.widget.SeekBar */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            super.onBegin(obj);
            if (this.f13152a) {
                SeekBar seekBar = ZoomSeekBarCompat.this.f13128d0.get();
                if (seekBar instanceof SeekBar.OnSeekBarChangeListener) {
                    ((SeekBar.OnSeekBarChangeListener) seekBar).onStartTrackingTouch(seekBar);
                }
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: android.widget.SeekBar */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            if (this.f13152a) {
                return;
            }
            SeekBar seekBar = ZoomSeekBarCompat.this.f13128d0.get();
            if (seekBar instanceof SeekBar.OnSeekBarChangeListener) {
                ((SeekBar.OnSeekBarChangeListener) seekBar).onStopTrackingTouch(seekBar);
            }
        }
    }

    public ZoomSeekBarCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, -1);
        this.f13142q = 0.0f;
        this.f13143r = new Rect();
        this.f13129e0 = new a();
        this.f13131f0 = new b();
        this.f13128d0 = new WeakReference<>(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, E3.SliderBar);
        try {
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, getResources().getDimensionPixelSize(R.dimen.bcu));
            this.d = dimensionPixelSize;
            this.f13126c = dimensionPixelSize;
            typedArrayObtainStyledAttributes.recycle();
            setThumb(null);
            setOnSeekBarChangeListener(this);
            setOnTouchListener(this);
            setLayerType(2, null);
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(R.style.h_x, new int[]{android.R.attr.shadowColor, android.R.attr.shadowRadius});
            this.f13147w = typedArrayObtainStyledAttributes2.getColor(typedArrayObtainStyledAttributes2.getIndex(0), Integer.MIN_VALUE);
            this.f13146u = typedArrayObtainStyledAttributes2.getFloat(typedArrayObtainStyledAttributes2.getIndex(1), this.f13146u);
            typedArrayObtainStyledAttributes2.recycle();
            this.f13121V = C3294f.b(14.52f);
            this.f13140o = C3294f.b(1.818f);
            this.f13137l = C3294f.b(11.27f);
            this.f13138m = C3294f.b(17.09f);
            this.b = C3294f.b(2.181f);
            Paint paint = new Paint();
            this.f13132g = paint;
            paint.setAntiAlias(true);
            Paint paint2 = this.f13132g;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            this.f13132g.setStrokeWidth((this.f13146u * 2.0f) + this.f13140o);
            this.f13132g.setColor(637534208);
            Paint paint3 = new Paint();
            this.f13136k = paint3;
            paint3.setAntiAlias(true);
            this.f13136k.setStyle(style);
            this.f13136k.setColor(this.f13134i ? -16777216 : -1);
            this.f13136k.setAlpha(127);
            this.f13136k.setStrokeWidth(this.f13140o);
            this.f13136k.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            Paint paint4 = new Paint();
            this.f13123a = paint4;
            paint4.setAntiAlias(true);
            this.f13123a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            Paint paint5 = new Paint();
            this.f13135j = paint5;
            paint5.setStyle(style);
            this.f13135j.setColor(this.f13134i ? -16777216 : -1);
            this.f13135j.setAntiAlias(true);
            this.f13135j.setStrokeWidth(this.f13140o);
            this.f13139n = this.f13137l;
            if (this.f13133h) {
                this.f13135j.setShadowLayer(this.f13146u, 0.0f, 0.0f, this.f13147w);
            }
            Paint paint6 = new Paint();
            this.e = paint6;
            paint6.setStyle(Paint.Style.FILL);
            this.e.setColor(d.f10231c.a(this.f13134i ? R.color.black : R.color.white, true));
            this.e.setAntiAlias(true);
            this.f13149y = new f(this, 0);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    public void setAnnounceForAccessibility(CharSequence charSequence) {
        super.announceForAccessibility(charSequence);
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public final void announceForAccessibility(CharSequence charSequence) {
        Runnable runnable = this.f13148x;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        k kVar = new k(8, this, charSequence);
        this.f13148x = kVar;
        postDelayed(kVar, 500L);
    }

    public final void b(boolean z4) {
        float f10 = z4 ? this.f13138m : this.f13137l;
        IStateStyle upVar = Folme.useAt(this).state().setup("SeekBar");
        b bVar = this.f13131f0;
        upVar.setTo(bVar, Float.valueOf(this.f13139n)).to(bVar, Float.valueOf(f10), new AnimConfig().setEase(FolmeEase.spring(0.9f, 0.3f)).addListeners(new c(z4)).setFromSpeed(0.0f));
    }

    public final void c(int i10) {
        boolean zEquals = Folme.useAt(this).equals(this.f13144s);
        a aVar = this.f13129e0;
        if (zEquals) {
            this.f13144s.state().to(aVar, Float.valueOf(i10));
            return;
        }
        IFolme iFolmeUseAt = Folme.useAt(this);
        this.f13144s = iFolmeUseAt;
        iFolmeUseAt.state().setup("SeekBar").setTo(aVar, Float.valueOf(this.f13142q)).to(aVar, Float.valueOf(i10));
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || (this.f13145t & 1) == 0 || motionEvent.getY() >= getHeight() - this.d) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public Rect getTouchRect() {
        return this.f13143r;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k kVar = this.f13148x;
        if (kVar != null) {
            removeCallbacks(kVar);
        }
        f fVar = this.f13149y;
        if (fVar != null) {
            removeCallbacks(fVar);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int width = getWidth();
            int height = getHeight();
            int i10 = height / 2;
            int i11 = this.f13121V;
            float f10 = this.f13146u;
            int i12 = (int) (((width - (i11 * 2)) - 40) - (f10 * 4.0f));
            int i13 = ((width / 2) - (i12 / 2)) + i12;
            int i14 = i10 - (i11 / 2);
            int i15 = i14 + i11;
            float f11 = ((r5 - 20) - (i11 / 2.0f)) - f10;
            if (this.f13133h) {
                canvas.drawLine(f11, i14 - f10, f11, i15 + f10, this.f13132g);
            }
            float f12 = i14;
            float f13 = i15;
            canvas.drawLine(f11, f12, f11, f13, this.f13136k);
            float f14 = width;
            float f15 = this.f13138m;
            int i16 = this.f13121V;
            float f16 = this.f13146u;
            this.f13141p = ((f14 - (f15 * 2.0f)) - (i16 * 2.0f)) - (4.0f * f16);
            float f17 = this.f13142q;
            float f18 = this.f13137l;
            float f19 = (((f16 * 2.0f) + i16) + f15) - f18;
            float f20 = ((f14 - (f15 - f18)) - i16) - (f16 * 2.0f);
            if (this.f13133h) {
                float f21 = i10;
                canvas.drawLine(f19 - f16, f21, f20 + f16, f21, this.f13132g);
            }
            float f22 = i10;
            canvas.drawLine(f19, f22, f20, f22, this.f13136k);
            if (this.f13143r == null) {
                this.f13143r = new Rect();
            }
            float max = (f17 / getMax()) * this.f13141p;
            this.f13143r.set((int) (((double) this.f13138m) + Math.floor((max - this.f13139n) - this.b)), 0, (int) (((double) this.f13138m) + Math.ceil(this.f13139n + max + this.b)), height);
            int i17 = this.f13143r.left;
            int i18 = this.f13121V;
            canvas.drawRect(i17 + i18, 0.0f, r2.right + i18, height, this.f13123a);
            float f23 = this.f13138m + max + this.f13121V;
            if (f17 == getMin()) {
                f23 += 1.0f;
            } else if (f17 == getMax()) {
                f23 -= 1.0f;
            }
            canvas.drawCircle(f23, f22, this.f13139n - (this.f13135j.getStrokeWidth() / 2.0f), this.f13135j);
            float f24 = i13 + 20;
            float f25 = this.f13146u;
            float f26 = f24 + f25;
            int i19 = this.f13121V;
            float f27 = f26 + i19;
            float f28 = (i19 / 2.0f) + f24 + f25;
            Path path = this.f13127c0;
            if (path == null) {
                this.f13127c0 = new Path();
            } else {
                path.reset();
            }
            if (this.f13133h) {
                float f29 = this.f13146u;
                canvas.drawLine(f28, f12 - f29, f28, f13 + f29, this.f13132g);
                float f30 = this.f13146u;
                canvas.drawLine(f26 - f30, f22, (f28 - (this.f13140o / 2.0f)) + f30, f22, this.f13132g);
                float f31 = (this.f13140o / 2.0f) + f28;
                float f32 = this.f13146u;
                canvas.drawLine(f31 + f32, f22, f27 + f32, f22, this.f13132g);
            }
            this.f13127c0.moveTo(f28, f22 - (this.f13121V / 2.0f));
            this.f13127c0.lineTo(f28, (this.f13121V / 2.0f) + f22);
            this.f13127c0.moveTo(f28 - (this.f13121V / 2.0f), f22);
            this.f13127c0.lineTo((this.f13121V / 2.0f) + f28, f22);
            canvas.drawPath(this.f13127c0, this.f13136k);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i10, int i11) {
        setMeasuredDimension(View.getDefaultSize(getSuggestedMinimumWidth(), i10), (int) this.f13126c);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i10, boolean z4) {
        SeekBarCompat.d dVar = this.f13130f;
        if (dVar == null || !z4) {
            return;
        }
        dVar.onProgressChanged(seekBar, i10, true);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        SeekBarCompat.d dVar = this.f13130f;
        if (dVar != null) {
            dVar.i();
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        SeekBarCompat.d dVar = this.f13130f;
        if (dVar != null) {
            dVar.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float width = this.f13141p;
        if (width == 0.0f) {
            width = getWidth();
        }
        float f10 = x2 - this.f13138m;
        int iClamp = MathUtils.clamp(f10 < 0.0f ? getMin() : f10 > width ? getMax() : Math.round((f10 / width) * getMax()), 0, getMax());
        int action = motionEvent.getAction();
        if (action == 0) {
            f fVar = this.f13149y;
            if (fVar != null) {
                removeCallbacks(fVar);
            }
            int i10 = this.f13145t;
            if ((i10 & 1) != 0) {
                this.f13145t = i10 | 2;
            }
            SeekBarCompat.d dVar = this.f13130f;
            if (dVar != null) {
                dVar.c();
            }
            b(true);
            this.f13124a0 = getProgress();
            this.f13125b0 = motionEvent.getX();
            c(iClamp);
        } else if (action == 1) {
            f fVar2 = this.f13149y;
            if (fVar2 != null) {
                postDelayed(fVar2, 1000L);
            }
            this.f13122W = false;
            c(iClamp);
            b(false);
            SeekBarCompat.d dVar2 = this.f13130f;
            if (dVar2 != null) {
                dVar2.n();
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        } else {
            if (this.f13125b0 == motionEvent.getX()) {
                return true;
            }
            if (!this.f13122W && this.f13124a0 != getProgress()) {
                this.f13124a0 = getProgress();
                this.f13122W = true;
            }
            c(iClamp);
        }
        return true;
    }

    public void setChangeColor(boolean z4) {
        this.f13134i = z4;
        this.f13136k.setColor(z4 ? -16777216 : -1);
        this.f13136k.setAlpha(127);
        this.f13135j.setColor(this.f13134i ? -16777216 : -1);
        this.e.setColor(d.f10231c.a(this.f13134i ? R.color.black : R.color.white, true));
        invalidate();
    }

    public void setNeedShadow(boolean z4) {
        this.f13133h = z4;
        Paint paint = this.f13135j;
        if (paint != null) {
            paint.setShadowLayer(z4 ? this.f13146u : 0.0f, 0.0f, 0.0f, this.f13147w);
        }
        invalidate();
    }

    public void setOnSeekBarChangeListener(SeekBarCompat.d dVar) {
        this.f13130f = dVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i10) {
        setProgress(i10, false);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 0) {
            if ((this.f13145t & 1) != 0) {
                this.f13145t = 1;
                invalidate();
            }
            Paint paint = this.e;
            if (paint != null) {
                paint.setColor(d.f10231c.a(R.color.white, true));
                return;
            }
            return;
        }
        k kVar = this.f13148x;
        if (kVar != null) {
            removeCallbacks(kVar);
        }
        f fVar = this.f13149y;
        if (fVar != null) {
            removeCallbacks(fVar);
        }
    }

    @Override // android.widget.ProgressBar
    public final void setProgress(int i10, boolean z4) {
        Log.d("ZoomSeekBarCompat", "setProgress: progress " + i10 + ", from user " + z4, new Object[0]);
        if (!z4) {
            IFolme iFolme = this.f13144s;
            if (iFolme != null) {
                iFolme.state().cancel();
            }
            this.f13142q = i10;
            if ((this.f13145t & 1) != 0) {
                this.f13145t = 1;
                invalidate();
            }
            k kVar = this.f13148x;
            if (kVar != null) {
                removeCallbacks(kVar);
            }
            f fVar = this.f13149y;
            if (fVar != null) {
                removeCallbacks(fVar);
            }
            invalidate();
        }
        super.setProgress(i10);
        if (z4) {
            this.f13130f.onProgressChanged(this, i10, true);
        }
    }
}
