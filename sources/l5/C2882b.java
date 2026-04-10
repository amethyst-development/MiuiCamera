package l5;

import A.C0597n0;
import A3.C0671c2;
import S3.g;
import V3.InterfaceC1066e;
import V3.InterfaceC1083m0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Choreographer;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.mlkit.common.MlKitException;
import f0.v0;
import h5.AbstractC2686c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import s0.C3290b;
import s0.C3294f;
import w6.C3586a;
import w6.C3587b;
import w6.C3588c;
import w6.C3590e;
import w6.InterfaceC3589d;
import w7.C3593b;

/* JADX INFO: renamed from: l5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C2882b extends Drawable implements Animatable {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public ValueAnimator f23653V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ValueAnimator f23654W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public C3590e f23655Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f23656a;
    public ValueAnimator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r f23657c;
    public w d;
    public final y e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f23658f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f23659g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f23660h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C f23661i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f23662j = 0.625f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f23663k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f23664l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ValueAnimator f23665m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f23666n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f23667o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ValueAnimator f23668p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f23669q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f23670r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ValueAnimator f23671s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ValueAnimator f23672t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f23673u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f23674w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f23675x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f23676y;

    /* JADX INFO: renamed from: l5.b$a */
    public class a extends Ui.g {
        public a() {
        }

        @Override // Ui.g, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            C2882b c2882b = C2882b.this;
            Iterator it = c2882b.f23663k.iterator();
            while (it.hasNext()) {
                ((AbstractC2686c) it.next()).n(interpolation);
            }
            c2882b.d.n(interpolation);
            c2882b.invalidateSelf();
            return interpolation;
        }
    }

    /* JADX INFO: renamed from: l5.b$b, reason: collision with other inner class name */
    public class C0333b extends AnimatorListenerAdapter {
        public C0333b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            C2882b.this.getClass();
        }
    }

    /* JADX INFO: renamed from: l5.b$c */
    public class c extends LinearInterpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f23679a;
        public final /* synthetic */ U1.b b;

        public c(boolean z4, U1.b bVar) {
            this.f23679a = z4;
            this.b = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x002a A[PHI: r1
          0x002a: PHI (r1v1 float) = (r1v0 float), (r1v7 float) binds: [B:3:0x000a, B:5:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.view.animation.LinearInterpolator, android.animation.TimeInterpolator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final float getInterpolation(float f10) {
            float f11;
            float fCurrentTimeMillis = f10 * 360.0f;
            U1.b bVar = this.b;
            boolean z4 = this.f23679a;
            C2882b c2882b = C2882b.this;
            if (z4) {
                fCurrentTimeMillis = ((((long) (((System.currentTimeMillis() - c2882b.f23674w) * 1.0d) / ((double) c2882b.f23675x))) + c2882b.f23676y) * 360.0f) / bVar.f8736g;
                f11 = fCurrentTimeMillis <= 360.0f ? fCurrentTimeMillis : 360.0f;
            }
            Iterator it = c2882b.f23663k.iterator();
            while (it.hasNext()) {
                ((AbstractC2686c) it.next()).f22345a = f11;
                int i10 = bVar.f8733a;
                if (i10 == 169 || i10 == 187 || i10 == 191) {
                    Z.a.i().n(f11, "camera_snap_paint_second_time_angle");
                }
            }
            float interpolation = super.getInterpolation(f10);
            c2882b.invalidateSelf();
            return interpolation;
        }
    }

    /* JADX INFO: renamed from: l5.b$d */
    public class d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U1.b f23681a;
        public final /* synthetic */ C2882b b;

        public d(U1.b bVar, C2882b c2882b) {
            this.b = c2882b;
            this.f23681a = bVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            InterfaceC1066e.impl().ifPresent(new C2883c(0));
            if (this.f23681a.f8741l) {
                C2882b c2882b = this.b;
                r rVar = c2882b.f23657c;
                rVar.i(rVar.f22350i);
                c2882b.f23657c.h();
                c2882b.f23657c.p(false);
                c2882b.f23657c.o();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            U1.b bVar = this.f23681a;
            int i10 = bVar.f8733a;
            if (i10 == 183 || i10 == 190) {
                return;
            }
            for (AbstractC2686c abstractC2686c : this.b.f23663k) {
                boolean z4 = abstractC2686c.f22346c;
                abstractC2686c.f22346c = !z4;
                if (z4) {
                    abstractC2686c.f22356o = 255;
                } else {
                    abstractC2686c.f22356o = 102;
                }
                int i11 = bVar.f8733a;
                if (i11 == 169 || i11 == 187 || i11 == 191) {
                    Z.a.i().m("camera_snap_paint_second_clockwise", abstractC2686c.f22346c);
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            C2882b c2882b = this.b;
            Iterator it = c2882b.f23663k.iterator();
            while (it.hasNext()) {
                ((AbstractC2686c) it.next()).b = true;
            }
            w wVar = c2882b.d;
            U1.b bVar = this.f23681a;
            wVar.f23785P = bVar.f8737h;
            if (bVar.f8741l) {
                r rVar = c2882b.f23657c;
                if (rVar.b) {
                    rVar.i(102);
                    c2882b.f23657c.p(true);
                    c2882b.f23657c.o();
                }
            }
        }
    }

    /* JADX INFO: renamed from: l5.b$e */
    public class e extends DecelerateInterpolator {
        public e() {
        }

        @Override // android.view.animation.DecelerateInterpolator, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            C2882b c2882b = C2882b.this;
            c2882b.f23657c.n(interpolation);
            c2882b.d.n(interpolation);
            c2882b.e.n(interpolation);
            c2882b.f23658f.n(interpolation);
            c2882b.f23659g.n(interpolation);
            c2882b.f23660h.n(interpolation);
            c2882b.invalidateSelf();
            return interpolation;
        }
    }

    /* JADX INFO: renamed from: l5.b$f */
    public class f extends Ui.g {
        public f() {
        }

        @Override // Ui.g, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            C2882b c2882b = C2882b.this;
            c2882b.d.n(interpolation);
            c2882b.invalidateSelf();
            return interpolation;
        }
    }

    /* JADX INFO: renamed from: l5.b$g */
    public class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U1.b f23684a;
        public final /* synthetic */ C2882b b;

        public g(U1.b bVar, C2882b c2882b) {
            this.b = c2882b;
            this.f23684a = bVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            C2882b c2882b = this.b;
            c2882b.f23653V = null;
            c2882b.x(this.f23684a);
        }
    }

    /* JADX INFO: renamed from: l5.b$h */
    public class h extends Ui.g {
        public h() {
        }

        @Override // Ui.g, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            C2882b c2882b = C2882b.this;
            c2882b.d.n(interpolation);
            Iterator it = c2882b.f23663k.iterator();
            while (it.hasNext()) {
                ((AbstractC2686c) it.next()).n(interpolation);
            }
            c2882b.invalidateSelf();
            return interpolation;
        }
    }

    /* JADX INFO: renamed from: l5.b$i */
    public class i implements Animator.AnimatorListener {
        public i() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            C2882b c2882b = C2882b.this;
            Iterator it = c2882b.f23663k.iterator();
            while (it.hasNext()) {
                ((AbstractC2686c) it.next()).d = false;
            }
            w wVar = c2882b.d;
            wVar.f23790U = true;
            wVar.r(wVar.f23794Y, wVar.f23793X);
            c2882b.d.d();
            w wVar2 = c2882b.d;
            wVar2.m(wVar2.f22348g);
            wVar2.j(c2882b.d.f22351j);
            wVar2.i(c2882b.d.f22350i);
            wVar2.h();
            r rVar = c2882b.f23657c;
            rVar.i(rVar.f22350i);
            c2882b.f23657c.h();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            for (AbstractC2686c abstractC2686c : C2882b.this.f23663k) {
                abstractC2686c.d();
                abstractC2686c.d = false;
            }
        }
    }

    /* JADX INFO: renamed from: l5.b$j */
    public class j extends Ui.g {
        public j() {
        }

        @Override // Ui.g, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            C2882b c2882b = C2882b.this;
            c2882b.d.n(interpolation);
            c2882b.f23657c.n(interpolation);
            c2882b.f23658f.n(interpolation);
            if (c2882b.f23659g.r()) {
                c2882b.f23659g.n(interpolation);
            }
            c2882b.f23660h.n(interpolation);
            c2882b.invalidateSelf();
            return interpolation;
        }
    }

    static {
        C3588c c3588c = C3588c.f29841c;
    }

    public C2882b(Context context) {
        this.f23664l = context;
        this.f23657c = new r(context);
        this.d = new w(context);
        y yVar = new y(context);
        yVar.f23826W = true;
        yVar.f23827X = 0.0f;
        yVar.f23829Z = 0.0f;
        yVar.f23830a0 = 0.0f;
        this.e = yVar;
        this.f23658f = new p(context);
        q qVar = new q(context);
        qVar.f23731I = 1.0f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.h_v, new int[]{android.R.attr.textSize, android.R.attr.textColor});
        int color = typedArrayObtainStyledAttributes.getColor(typedArrayObtainStyledAttributes.getIndex(1), -1);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(typedArrayObtainStyledAttributes.getIndex(0), 0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        qVar.f23733K = paint;
        paint.setColor(color);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(context.getResources().getDimensionPixelSize(R.dimen.dwk));
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setAntiAlias(true);
        paint.setAlpha(255);
        paint.setShadowLayer(1.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        qVar.f23734M = new Rect();
        this.f23659g = qVar;
        this.f23660h = new v(context);
        this.f23661i = new C(context);
        this.f23663k = new ArrayList();
    }

    public final void a(float f10, float f11, float f12, boolean z4, boolean z7, float f13, float f14, float f15) {
        float f16 = (Math.abs(f12) < f14 ? 0.67f : 1.0f) * f12;
        v vVar = this.f23660h;
        if (vVar.e == 0 || Math.abs(f16) < 1.0f || Math.abs(f16) >= 0.67f * f15) {
            h();
        } else {
            p();
        }
        C c6 = this.f23661i;
        if (z4) {
            w wVar = this.d;
            float f17 = (f10 / 2.0f) + f16;
            wVar.f22341E = wVar.f22366y;
            wVar.f22338B = f17;
            vVar.f22341E = vVar.f22366y;
            vVar.f22338B = f17;
            if (vVar.q()) {
                String str = vVar.L;
                str.getClass();
                switch (str) {
                    case "custom_shutter_white":
                        vVar.p(1).k(vVar.f22352k + f16);
                        vVar.p(2).k(vVar.f22352k + f16);
                        vVar.p(3).k(vVar.f22352k + f16);
                        break;
                    case "custom_shutter_red":
                        vVar.p(1).k(vVar.f22352k + f16);
                        vVar.p(2).k(vVar.f22352k + f16);
                        vVar.p(3).k(vVar.f22352k + f16);
                        break;
                    case "custom_shutter_dark":
                        vVar.p(1).k(vVar.f22352k + f16);
                        vVar.p(2).k(vVar.f22352k + f16);
                        vVar.p(3).k(vVar.f22352k + f16);
                        vVar.p(0).j((int) MathUtils.clamp(Math.abs(f16), 0.0f, 255.0f));
                        break;
                    case "custom_shutter_gold":
                        vVar.p(1).k(vVar.f22352k + f16);
                        vVar.p(2).k(vVar.f22352k + f16);
                        vVar.p(3).k(vVar.f22352k + f16);
                        break;
                    case "custom_shutter_grey":
                        vVar.p(1).k(vVar.f22352k + f16);
                        vVar.p(2).k(vVar.f22352k + f16);
                        vVar.p(3).k(vVar.f22352k + f16);
                        break;
                }
            } else {
                s sVar = vVar.f23776I;
                if (sVar != null) {
                    sVar.k(vVar.f22352k + f16);
                }
                s sVar2 = vVar.f23777J;
                if (sVar2 != null) {
                    sVar2.j((int) MathUtils.clamp(Math.abs(f16), 0.0f, 255.0f));
                }
            }
            if (c6.e == 0) {
                z((int) f16, 0, z4, z7);
            }
            this.d.m(c6.f22354m + 0.01f);
            this.d.h();
            vVar.h();
        } else {
            w wVar2 = this.d;
            float f18 = (f10 / 2.0f) + f16;
            wVar2.f22342F = wVar2.f22367z;
            wVar2.f22339C = f18;
            vVar.f22342F = vVar.f22367z;
            vVar.f22339C = f18;
            ArrayList<s> arrayList = vVar.f23778K;
            if (arrayList != null) {
                for (s sVar3 : arrayList) {
                    sVar3.e = sVar3.f23745g;
                    sVar3.f23743c = f18;
                }
            } else {
                s sVar4 = vVar.f23776I;
                if (sVar4 != null) {
                    sVar4.e = sVar4.f23745g;
                    sVar4.f23743c = f18;
                }
                s sVar5 = vVar.f23777J;
                if (sVar5 != null) {
                    sVar5.e = sVar5.f23745g;
                    sVar5.f23743c = f18;
                }
            }
            if (!vVar.q()) {
                s sVar6 = vVar.f23776I;
                if (sVar6 != null) {
                    float f19 = vVar.f22352k + f16;
                    sVar6.e = sVar6.f23745g;
                    sVar6.f23743c = f19;
                }
                s sVar7 = vVar.f23777J;
                if (sVar7 != null) {
                    sVar7.j((int) MathUtils.clamp(Math.abs(f16), 0.0f, 255.0f));
                }
            }
            if (c6.e == 0) {
                z(0, (int) f16, z4, z7);
            }
            this.d.m(c6.f22354m + 0.01f);
            this.d.h();
            vVar.h();
        }
        float fMax = Math.max(1.0f, 1.3f - ((Math.abs(f11) / f13) / 1.5f));
        p pVar = this.f23658f;
        pVar.f23726a0 = pVar.f23727b0;
        pVar.f23728c0 = fMax;
        if (vVar.q()) {
            this.f23658f.h();
        }
        if (k()) {
            this.f23658f.i(Math.min(51, (int) (((Math.abs(f11) / f13) * 51.0f * 3.0f) + 0.0f)));
        }
    }

    public final void b() {
        c();
        ValueAnimator valueAnimator = this.f23653V;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f23653V = null;
        }
        ValueAnimator valueAnimator2 = this.f23672t;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f23672t = null;
        }
        ValueAnimator valueAnimator3 = this.f23665m;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
            this.f23665m = null;
        }
        d();
    }

    public final void c() {
        ValueAnimator valueAnimator = this.f23654W;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f23654W.cancel();
        this.f23654W = null;
    }

    public final void d() {
        ValueAnimator valueAnimator = this.f23671s;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f23671s.cancel();
        this.f23671s = null;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        canvas.save();
        float f10 = this.f23656a;
        p pVar = this.f23658f;
        canvas.rotate(f10, pVar.f22366y, pVar.f22367z);
        p pVar2 = this.f23658f;
        pVar2.f23712M.setRotate(-this.f23656a);
        pVar2.f23712M.mapRect(pVar2.L, pVar2.f23711K);
        RectF rectF = pVar2.L;
        rectF.set(Math.abs(rectF.left), Math.abs(rectF.top), Math.abs(rectF.right), Math.abs(rectF.bottom));
        this.f23658f.b(canvas);
        canvas.restore();
        canvas.save();
        float f11 = this.f23656a;
        v vVar = this.f23660h;
        vVar.f22344H = f11;
        vVar.b(canvas);
        canvas.restore();
        canvas.save();
        float f12 = this.f23656a;
        y yVar = this.e;
        canvas.rotate(f12, yVar.f22366y, yVar.f22367z);
        yVar.b(canvas);
        canvas.restore();
        canvas.save();
        float f13 = this.f23656a;
        r rVar = this.f23657c;
        canvas.rotate(f13, rVar.f22366y, rVar.f22367z);
        this.f23657c.b(canvas);
        canvas.restore();
        canvas.save();
        float f14 = this.f23656a;
        w wVar = this.d;
        canvas.rotate(f14, wVar.f22366y, wVar.f22367z);
        this.d.b(canvas);
        canvas.restore();
        canvas.save();
        float f15 = this.f23656a;
        q qVar = this.f23659g;
        canvas.rotate(f15, qVar.f22366y, qVar.f22367z);
        qVar.b(canvas);
        canvas.restore();
        canvas.save();
        this.f23661i.b(canvas);
        canvas.restore();
    }

    public final void e() {
        ValueAnimator valueAnimator = this.f23668p;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f23668p.cancel();
        this.f23668p = null;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.f23669q;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.f23669q.cancel();
        this.f23669q = null;
    }

    public final void g() {
        this.f23658f.f23711K.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    public void h() {
        Log.d("CameraSnapAnimateDrawable", "hideStickyPaint", new Object[0]);
        C c6 = this.f23661i;
        if (c6.e != 8) {
            c6.e = 8;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:149:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void i(v0 v0Var) {
        String strU;
        boolean z4;
        String strF;
        int i10;
        if (MiThemeCompat.getImpl().getOperationBottom().handleIntoPattern(v0Var, this)) {
            return;
        }
        boolean zL = Y.a.f10219f.l();
        b();
        q qVar = this.f23659g;
        qVar.i(0);
        qVar.e = 8;
        v vVar = this.f23660h;
        vVar.i(0);
        s sVar = vVar.f23776I;
        if (sVar != null) {
            sVar.h();
            vVar.f23776I = null;
        }
        s sVar2 = vVar.f23777J;
        if (sVar2 != null) {
            sVar2.h();
            vVar.f23777J = null;
        }
        ArrayList arrayList = vVar.f23778K;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((s) it.next()).h();
            }
            vVar.f23778K = null;
        }
        vVar.L = null;
        vVar.e = 8;
        this.f23658f.getClass();
        p pVar = this.f23658f;
        pVar.f23716Q = null;
        pVar.f23730e0 = zL;
        this.f23661i.e = 8;
        this.f23662j = 0.625f;
        w wVar = this.d;
        wVar.r(wVar.f22348g, 0);
        this.f23658f.o(0);
        if (this.f23666n == 0) {
            if (v0Var.f21980f) {
                this.f23666n = C3294f.b(2.2f);
            } else {
                this.f23666n = C3294f.b(3.4f);
            }
        }
        int i11 = zL ? -13421773 : -1;
        int i12 = zL ? 1296319556 : -1;
        int i13 = zL ? 3355443 : -1;
        int i14 = v0Var.f21978a;
        y yVar = this.e;
        if (i14 != 166) {
            if (i14 != 167 && i14 != 175) {
                if (i14 != 176) {
                    if (i14 != 179 && i14 != 180 && i14 != 219) {
                        Context context = this.f23664l;
                        if (i14 != 220) {
                            switch (i14) {
                                case 161:
                                case 162:
                                case 164:
                                    break;
                                case 163:
                                    break;
                                default:
                                    if (i14 == 169) {
                                        this.f23657c.l(0.71f, this.f23666n, i12, 0);
                                        this.f23662j = 0.625f;
                                        this.d.r(0.735f, 0);
                                        this.d.l(this.f23662j, 15.0f, -2024677, 255);
                                        this.d.w(this.f23662j);
                                        yVar.l(0.735f, C3294f.b(1.0f), -1, 255);
                                        yVar.f23828Y = new z(yVar);
                                        p pVar2 = this.f23658f;
                                        pVar2.e = 0;
                                        pVar2.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                                    } else {
                                        if (i14 != 217) {
                                            if (i14 != 252) {
                                                if (i14 != 254) {
                                                    switch (i14) {
                                                        case 182:
                                                        case 186:
                                                        case 187:
                                                        case 188:
                                                        case 191:
                                                            break;
                                                        case 183:
                                                        case 190:
                                                            break;
                                                        case 184:
                                                            if (!v0Var.d) {
                                                                this.f23657c.l(0.71f, this.f23666n, i12, 255);
                                                                this.d.r(0.735f, 0);
                                                                this.d.l(this.f23662j, 15.0f, i11, 255);
                                                                this.d.w(this.f23662j);
                                                                yVar.l(0.735f, C3294f.b(1.0f), -1, 0);
                                                                yVar.p();
                                                                p pVar3 = this.f23658f;
                                                                pVar3.e = 0;
                                                                pVar3.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                                                            } else {
                                                                this.f23657c.l(0.71f, this.f23666n, i12, 255);
                                                                this.f23662j = 0.625f;
                                                                this.d.r(0.735f, 0);
                                                                this.d.l(this.f23662j, 15.0f, -2024677, 255);
                                                                this.d.w(this.f23662j);
                                                                yVar.l(0.735f, C3294f.b(1.0f), -1, 0);
                                                                yVar.o();
                                                                this.f23658f.e = 0;
                                                                if (!C0671c2.C(v0Var.e, false)) {
                                                                    this.f23658f.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                                                                } else {
                                                                    this.f23658f.l(0.75f, 3.0f, 788529151, 46);
                                                                }
                                                            }
                                                            break;
                                                        case 185:
                                                        case 189:
                                                            break;
                                                        default:
                                                            switch (i14) {
                                                                case 171:
                                                                case 173:
                                                                    break;
                                                                case 172:
                                                                    this.f23657c.l(0.71f, this.f23666n, i12, 0);
                                                                    this.f23662j = 0.625f;
                                                                    this.d.r(0.735f, 0);
                                                                    this.d.l(this.f23662j, 15.0f, -2024677, 255);
                                                                    this.d.w(this.f23662j);
                                                                    yVar.l(0.735f, C3294f.b(1.0f), -1, 255);
                                                                    if (v0Var.f21979c) {
                                                                        yVar.f23828Y = new C2880B(yVar);
                                                                    } else {
                                                                        yVar.p();
                                                                    }
                                                                    p pVar4 = this.f23658f;
                                                                    pVar4.e = 0;
                                                                    pVar4.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                                                                    break;
                                                                default:
                                                                    switch (i14) {
                                                                        case 203:
                                                                            break;
                                                                        case 204:
                                                                            boolean z7 = C3593b.f29847h;
                                                                            C3593b.C0436b.f29857a.n0();
                                                                            this.f23657c.l(0.71f, this.f23666n, i12, 255);
                                                                            this.f23662j = 0.625f;
                                                                            this.d.r(0.735f, 0);
                                                                            this.d.l(this.f23662j, 15.0f, -2024677, 255);
                                                                            this.d.w(this.f23662j);
                                                                            yVar.l(0.735f, C3294f.b(1.0f), -1, 0);
                                                                            yVar.o();
                                                                            p pVar5 = this.f23658f;
                                                                            pVar5.e = 0;
                                                                            pVar5.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                                                                            break;
                                                                        default:
                                                                            switch (i14) {
                                                                                case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                                                                                case 208:
                                                                                case 212:
                                                                                case 213:
                                                                                    break;
                                                                                case 209:
                                                                                case 210:
                                                                                case 211:
                                                                                    break;
                                                                                default:
                                                                                    switch (i14) {
                                                                                        case 225:
                                                                                            strU = com.android.camera.data.data.o.u();
                                                                                            strU.getClass();
                                                                                            switch (strU) {
                                                                                                case "custom_shutter_custom1":
                                                                                                case "custom_shutter_custom2":
                                                                                                case "custom_shutter_custom3":
                                                                                                case "custom_shutter_custom4":
                                                                                                    strF = com.android.camera.data.data.o.f(strU);
                                                                                                    if (TextUtils.isEmpty(strF) || !Xb.t.i(Uri.parse(strF).getPath())) {
                                                                                                        i10 = -1;
                                                                                                        z4 = true;
                                                                                                        break;
                                                                                                    } else {
                                                                                                        i10 = R.drawable.custom_shutter_gold_1;
                                                                                                        z4 = false;
                                                                                                        break;
                                                                                                    }
                                                                                                    break;
                                                                                                case "custom_shutter_white":
                                                                                                case "custom_shutter_red":
                                                                                                case "custom_shutter_dark":
                                                                                                case "custom_shutter_gold":
                                                                                                case "custom_shutter_grey":
                                                                                                    i4.c.c(context, strU, vVar);
                                                                                                    z4 = false;
                                                                                                    strF = null;
                                                                                                    i10 = -1;
                                                                                                    break;
                                                                                                case "custom_shutter_default":
                                                                                                    strF = null;
                                                                                                    i10 = -1;
                                                                                                    z4 = true;
                                                                                                    break;
                                                                                                default:
                                                                                                    z4 = false;
                                                                                                    strF = null;
                                                                                                    i10 = -1;
                                                                                                    break;
                                                                                            }
                                                                                            if (!z4) {
                                                                                                vVar.L = strU;
                                                                                                this.f23657c.l(0.71f, this.f23666n, i12, 0);
                                                                                                this.d.r(0.735f, 0);
                                                                                                this.d.l(0.735f, 15.0f, 0, 0);
                                                                                                yVar.l(0.735f, 3.0f, -1, 0);
                                                                                                yVar.o();
                                                                                                this.f23658f.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                                                                                                this.f23658f.o(zL ? 0 : 620756992);
                                                                                                vVar.l(0.775f, 3.0f, i13, 0);
                                                                                                vVar.e(255);
                                                                                                s sVar3 = new s(vVar);
                                                                                                vVar.f23776I = sVar3;
                                                                                                sVar3.i(vVar.f22366y, vVar.f22367z);
                                                                                                vVar.f23776I.g(context, -1, strF);
                                                                                                if (i10 != -1) {
                                                                                                    s sVar4 = new s(vVar);
                                                                                                    vVar.f23777J = sVar4;
                                                                                                    sVar4.i(vVar.f22366y, vVar.f22367z);
                                                                                                    vVar.f23777J.g(context, i10, null);
                                                                                                    vVar.f23777J.f23759u = false;
                                                                                                }
                                                                                                s sVar5 = vVar.f23777J;
                                                                                                if (sVar5 != null) {
                                                                                                    sVar5.j(0);
                                                                                                }
                                                                                                vVar.e = 0;
                                                                                                vVar.r();
                                                                                            } else {
                                                                                                this.f23657c.l(0.71f, this.f23666n, i12, 255);
                                                                                                this.d.r(0.735f, 0);
                                                                                                this.d.l(this.f23662j, 15.0f, i11, 255);
                                                                                                this.d.w(this.f23662j);
                                                                                                yVar.l(0.735f, C3294f.b(1.0f), -1, 0);
                                                                                                yVar.p();
                                                                                                p pVar6 = this.f23658f;
                                                                                                pVar6.e = 0;
                                                                                                pVar6.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                                                                                            }
                                                                                            break;
                                                                                        case 226:
                                                                                        case 228:
                                                                                            break;
                                                                                        case 227:
                                                                                            break;
                                                                                        case 229:
                                                                                            this.f23657c.l(0.71f, this.f23666n, i12, 0);
                                                                                            this.d.r(0.735f, 0);
                                                                                            this.d.l(0.735f, 15.0f, 0, 0);
                                                                                            yVar.l(0.735f, 3.0f, -1, 0);
                                                                                            yVar.o();
                                                                                            if (C0671c2.C(v0Var.e, false)) {
                                                                                                this.f23658f.l(0.735f, 3.0f, 788529151, 0);
                                                                                            } else {
                                                                                                this.f23658f.l(0.735f, 3.0f, i13, 0);
                                                                                            }
                                                                                            this.f23658f.o(zL ? 0 : 620756992);
                                                                                            vVar.l(0.775f, 3.0f, i13, 0);
                                                                                            vVar.e(255);
                                                                                            i4.c.c(context, "custom_shutter_equip", vVar);
                                                                                            vVar.L = "custom_shutter_equip";
                                                                                            vVar.e = 0;
                                                                                            vVar.r();
                                                                                            break;
                                                                                        default:
                                                                                            this.d.q();
                                                                                            break;
                                                                                    }
                                                                                case 214:
                                                                                    this.f23657c.l(0.71f, this.f23666n, i12, 255);
                                                                                    this.f23662j = 0.625f;
                                                                                    this.d.r(0.735f, 0);
                                                                                    this.d.l(this.f23662j, 15.0f, -2024677, 255);
                                                                                    this.d.w(this.f23662j);
                                                                                    yVar.l(0.735f, C3294f.b(1.0f), -1, 0);
                                                                                    yVar.o();
                                                                                    p pVar7 = this.f23658f;
                                                                                    pVar7.e = 0;
                                                                                    pVar7.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                                                                                    break;
                                                                            }
                                                                        case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                                                                            this.f23657c.l(0.71f, this.f23666n, i12, 255);
                                                                            this.d.r(0.735f, 0);
                                                                            this.d.l(this.f23662j, 15.0f, i11, 255);
                                                                            this.d.w(this.f23662j);
                                                                            yVar.l(0.735f, C3294f.b(1.0f), -1, 0);
                                                                            yVar.p();
                                                                            p pVar8 = this.f23658f;
                                                                            pVar8.e = 0;
                                                                            pVar8.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            } else {
                                                this.f23657c.l(0.69f, this.f23666n, i12, 255);
                                                this.d.r(0.735f, 0);
                                                this.d.l(0.75f, 15.0f, i11, 255);
                                                this.d.w(0.75f);
                                                yVar.l(0.735f, C3294f.b(1.0f), -1, 0);
                                                yVar.p();
                                                p pVar9 = this.f23658f;
                                                pVar9.e = 0;
                                                pVar9.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 0);
                                                break;
                                            }
                                        }
                                        this.f23657c.l(0.71f, this.f23666n, i12, 255);
                                        this.d.r(0.735f, 0);
                                        this.d.l(0.19f, 15.0f, -2024677, 255);
                                        this.d.w(0.19f);
                                        yVar.l(0.735f, C3294f.b(1.0f), -1, 0);
                                        yVar.o();
                                        p pVar10 = this.f23658f;
                                        pVar10.e = 0;
                                        pVar10.l(0.75f, 3.0f, -1, 255);
                                    }
                                    break;
                            }
                            return;
                        }
                        this.f23657c.l(0.71f, this.f23666n, -1, 0);
                        this.d.r(0.735f, -1);
                        this.d.l(this.f23662j * 0.7f, 15.0f, -1, 0);
                        yVar.l(0.735f, 3.0f, -1, 0);
                        yVar.o();
                        if (C0671c2.C(v0Var.e, false)) {
                            this.f23658f.l(0.735f, 3.0f, 788529151, 46);
                        } else {
                            this.f23658f.l(0.735f, 3.0f, -1, 33);
                        }
                        this.f23658f.o(zL ? 0 : 620756992);
                        qVar.i(255);
                        qVar.e = 0;
                        qVar.p(context, R.drawable.ic_vv_start_cv);
                        return;
                    }
                    this.f23657c.l(0.71f, this.f23666n, i12, 255);
                    this.f23662j = 0.625f;
                    this.d.r(0.735f, 0);
                    this.d.l(this.f23662j, 15.0f, -2024677, 255);
                    this.d.w(this.f23662j);
                    yVar.l(0.735f, C3294f.b(1.0f), -1, 0);
                    yVar.o();
                    p pVar72 = this.f23658f;
                    pVar72.e = 0;
                    pVar72.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                    return;
                }
            }
            this.f23657c.l(0.71f, this.f23666n, i12, 255);
            this.d.r(0.735f, 0);
            this.d.l(this.f23662j, 15.0f, i11, 255);
            this.d.w(this.f23662j);
            yVar.l(0.735f, C3294f.b(1.0f), -1, 0);
            yVar.p();
            p pVar82 = this.f23658f;
            pVar82.e = 0;
            pVar82.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
            return;
        }
        this.f23657c.l(0.71f, this.f23666n, i12, 255);
        this.f23662j = 0.625f;
        this.d.r(0.735f, 0);
        this.d.l(this.f23662j, 15.0f, i12, 255);
        this.d.w(this.f23662j);
        yVar.l(0.735f, 3.0f, -1, 0);
        yVar.o();
        p pVar11 = this.f23658f;
        pVar11.e = 0;
        pVar11.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.b;
        return (valueAnimator2 != null && valueAnimator2.isRunning()) || ((valueAnimator = this.f23653V) != null && valueAnimator.isRunning());
    }

    public void j(v0 v0Var) {
        i(v0Var);
        this.f23657c.h();
        this.d.h();
        this.e.h();
        this.f23658f.h();
        this.f23659g.h();
        this.f23660h.h();
        this.f23661i.h();
    }

    public final boolean k() {
        w wVar = this.d;
        return wVar.f22350i == 0 && wVar.f23798c0 == 0;
    }

    public final void l(U1.b bVar) {
        if (bVar.f8734c) {
            this.d.i(0);
        }
        w wVar = this.d;
        wVar.m(wVar.f22348g);
        w wVar2 = this.d;
        wVar2.j(wVar2.f22351j);
        w wVar3 = this.d;
        wVar3.w(wVar3.f22348g);
        w wVar4 = this.d;
        wVar4.t(wVar4.f23794Y);
        w wVar5 = this.d;
        wVar5.s(wVar5.f23798c0);
        y yVar = this.e;
        yVar.i(yVar.f22350i);
        yVar.h();
    }

    public final void m(U1.b bVar) {
        r rVar = this.f23657c;
        rVar.f23736I = 0.0f;
        rVar.o();
        this.f23663k.add(this.f23657c);
        w wVar = this.d;
        wVar.b = false;
        wVar.f23787R = false;
        this.f23662j = 0.625f;
        wVar.m(0.625f);
        this.d.i(102);
        y yVar = this.e;
        yVar.i(204);
        yVar.h();
        yVar.f23830a0 = 0.1f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:97:0x045a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x045b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(U1.b bVar) {
        ArrayList arrayList = this.f23663k;
        arrayList.clear();
        b();
        e();
        f();
        this.d.p(this.f23662j, true);
        w wVar = this.d;
        wVar.b = true;
        wVar.i(255);
        if ((bVar.f8740k || Z.a.i().f21957x) && !bVar.f8741l) {
            bVar.f8733a = k() ? 166 : 176;
        }
        int i10 = bVar.f8733a;
        y yVar = this.e;
        q qVar = this.f23659g;
        switch (i10) {
            case 161:
            case 183:
                this.f23662j = 0.21f;
                this.d.w(0.21f);
                w wVar2 = this.d;
                wVar2.t(wVar2.f23794Y * 1.0f);
                this.d.s(0);
                this.f23658f.h();
                r rVar = this.f23657c;
                rVar.f23736I = 0.0f;
                rVar.p(true);
                this.f23657c.o();
                arrayList.add(this.f23657c);
                if (bVar.f8744o) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(bVar.f8739j ? 1.0f : 0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.setInterpolator(new a());
                    valueAnimatorOfFloat.addListener(new C0333b());
                    valueAnimatorOfFloat.start();
                    return;
                }
                return;
            case 162:
            case 164:
            case 169:
            case 180:
            case 204:
            case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
            case 208:
            case 214:
            case 227:
                this.f23662j = 0.21f;
                this.d.w(0.21f);
                this.d.s(0);
                this.f23657c.p(false);
                arrayList.add(this.f23657c);
                if (bVar.f8744o) {
                }
                break;
            case 163:
            case 171:
            case 173:
            case 175:
            case 225:
            case 226:
            case 228:
                if (bVar.f8741l) {
                    m(bVar);
                    this.f23657c.f23740N.setStrokeWidth(this.f23666n);
                    this.f23657c.getClass();
                } else if (bVar.f8745p) {
                    w wVar3 = this.d;
                    wVar3.f23787R = false;
                    wVar3.b = false;
                    wVar3.i(0);
                    this.d.h();
                    v vVar = this.f23660h;
                    if (vVar.q()) {
                        String str = vVar.L;
                        str.getClass();
                        switch (str) {
                            case "custom_shutter_white":
                                vVar.p(1).j(0);
                                vVar.p(2).j(0);
                                vVar.p(3).j(0);
                                break;
                            case "custom_shutter_red":
                                vVar.p(1).j(0);
                                vVar.p(2).j(0);
                                vVar.p(3).j(0);
                                break;
                            case "custom_shutter_dark":
                                vVar.p(1).j(0);
                                vVar.p(2).j(0);
                                vVar.p(3).j(0);
                                vVar.p(0).j(255);
                                break;
                            case "custom_shutter_gold":
                                vVar.p(1).j(0);
                                vVar.p(2).j(0);
                                vVar.p(3).j(0);
                                break;
                            case "custom_shutter_grey":
                                vVar.p(1).j(0);
                                vVar.p(2).j(0);
                                vVar.p(3).j(0);
                                break;
                        }
                        vVar.h();
                    }
                    p pVar = this.f23658f;
                    pVar.f23716Q = null;
                    pVar.f23718S = pVar.f23719T;
                    pVar.f23720U = 255;
                    pVar.f23726a0 = pVar.f23727b0;
                    pVar.f23728c0 = 1.0f;
                    pVar.h();
                } else {
                    this.f23657c.p(true);
                    r rVar2 = this.f23657c;
                    rVar2.f23736I = 0.0f;
                    rVar2.o();
                    r rVar3 = this.f23657c;
                    rVar3.m(rVar3.f22348g);
                    arrayList.add(this.f23657c);
                    w wVar4 = this.d;
                    wVar4.b = false;
                    wVar4.f23787R = false;
                    wVar4.j(-2024677);
                    yVar.i(204);
                    yVar.h();
                    yVar.f23830a0 = 0.1f;
                    if (this.f23655Y == null) {
                        this.f23655Y = new C3590e(new C3586a(Choreographer.getInstance()));
                    }
                    C3590e c3590e = this.f23655Y;
                    c3590e.getClass();
                    C3587b c3587b = new C3587b(c3590e);
                    CopyOnWriteArraySet<InterfaceC3589d> copyOnWriteArraySet = c3587b.f29837h;
                    HashMap map = c3590e.f29843a;
                    String str2 = c3587b.b;
                    if (map.containsKey(str2)) {
                        throw new IllegalArgumentException("spring is already registered");
                    }
                    map.put(str2, c3587b);
                    c3587b.f29833a = C3588c.a(170.0d, 15.0d);
                    float f10 = this.d.f22354m;
                    C3587b.a aVar = c3587b.f29834c;
                    aVar.f29840a = f10;
                    c3587b.f29839j.a(str2);
                    Iterator<InterfaceC3589d> it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        it.next().b(c3587b);
                    }
                    double d10 = aVar.f29840a;
                    c3587b.f29835f = d10;
                    c3587b.e.f29840a = d10;
                    aVar.b = 0.0d;
                    copyOnWriteArraySet.add(new C2881a(this, f10));
                    this.f23673u = true;
                    c3587b.b(f10 * 1.3f);
                }
                if (bVar.f8744o) {
                }
                break;
            case 165:
            case 168:
            case 170:
            case 174:
            case 177:
            case 178:
            case 181:
            case 182:
            case 184:
            case 186:
            case 188:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            case 198:
            case 199:
            case 200:
            case 201:
            case 202:
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
            case 206:
            case 210:
            case 211:
            case 215:
            case 216:
            case 218:
            case 221:
            case 222:
            case 223:
            case 224:
            default:
                if (bVar.f8744o) {
                }
                break;
            case 166:
                r rVar4 = this.f23657c;
                rVar4.m(rVar4.f22348g);
                arrayList.add(this.f23657c);
                p pVar2 = this.f23658f;
                pVar2.m(pVar2.f22348g);
                this.f23662j = 0.21f;
                this.d.w(0.21f);
                this.d.s(0);
                if (bVar.f8744o) {
                }
                break;
            case 167:
                if (bVar.f8741l) {
                    m(bVar);
                    if (bVar.f8740k || Z.a.i().f21957x) {
                        this.f23662j = 0.21f;
                        yVar.i(0);
                        yVar.h();
                        w wVar5 = this.d;
                        wVar5.b = true;
                        wVar5.f23787R = true;
                        wVar5.m(wVar5.f22348g);
                        w wVar6 = this.d;
                        wVar6.i(wVar6.f22350i);
                        this.d.w(this.f23662j);
                        this.d.s(0);
                    }
                } else {
                    p pVar3 = this.f23658f;
                    pVar3.f23716Q = null;
                    pVar3.m(pVar3.f22348g * 1.0f);
                    this.f23658f.q(this.f23666n);
                    this.f23657c.p(false);
                    r rVar5 = this.f23657c;
                    rVar5.m(rVar5.f22348g * 1.0f);
                    this.f23657c.i(0);
                    w wVar7 = this.d;
                    wVar7.t(wVar7.f23794Y * 1.0f);
                    this.d.s(0);
                    this.d.f23786Q = true;
                    arrayList.add(this.f23657c);
                }
                if (bVar.f8744o) {
                }
                break;
            case 172:
                this.f23662j = 0.21f;
                if (bVar.e) {
                    w wVar8 = this.d;
                    wVar8.t(wVar8.f23794Y * 1.0f);
                    this.d.w(this.f23662j);
                    this.d.s(0);
                    this.f23657c.p(true);
                    r rVar6 = this.f23657c;
                    rVar6.f23736I = 0.0f;
                    rVar6.o();
                    arrayList.add(this.f23657c);
                } else {
                    w wVar9 = this.d;
                    wVar9.t(wVar9.f23794Y * 1.0f);
                    this.d.w(this.f23662j);
                    this.d.s(0);
                }
                if (bVar.f8744o) {
                }
                break;
            case 176:
                this.f23662j = 0.21f;
                this.d.w(0.21f);
                this.d.s(0);
                if (bVar.f8744o) {
                }
                break;
            case 179:
                this.f23662j = 0.21f;
                this.d.w(0.21f);
                this.d.s(0);
                this.f23658f.q(this.f23666n);
                p pVar4 = this.f23658f;
                pVar4.b = true;
                pVar4.s(100);
                this.f23658f.i(0);
                this.f23657c.f23740N.setStrokeWidth(this.f23666n);
                this.f23657c.getClass();
                qVar.i(0);
                qVar.b = true;
                qVar.f23733K.setFakeBoldText(true);
                arrayList.add(qVar);
                if (bVar.f8744o) {
                }
                break;
            case 185:
            case 189:
            case 212:
            case 213:
            case 217:
                this.f23662j = 0.21f;
                this.d.w(0.21f);
                w wVar10 = this.d;
                wVar10.t(wVar10.f23794Y * 1.0f);
                this.d.s(0);
                this.f23658f.l(0.75f, 3.0f, ViewCompat.MEASURED_STATE_MASK, 25);
                this.f23658f.h();
                r rVar7 = this.f23657c;
                rVar7.f23736I = 0.0f;
                rVar7.i(102);
                this.f23657c.p(true);
                this.f23657c.o();
                arrayList.add(this.f23657c);
                if (bVar.f8744o) {
                }
                break;
            case 187:
            case 191:
                if (bVar.d) {
                    this.f23662j = 0.21f;
                    this.d.w(0.21f);
                    this.d.s(0);
                } else if (bVar.f8736g >= 400) {
                    m(bVar);
                    this.f23657c.f23740N.setStrokeWidth(this.f23666n);
                    this.f23657c.getClass();
                } else {
                    bVar.f8744o = true;
                }
                if (bVar.f8744o) {
                }
                break;
            case 190:
            case 219:
                this.f23662j = 0.21f;
                this.d.w(0.21f);
                this.d.s(0);
                this.d.i(0);
                this.d.h();
                this.f23658f.i(31);
                this.f23658f.h();
                this.f23657c.i(102);
                this.f23657c.p(true);
                r rVar8 = this.f23657c;
                rVar8.f23736I = 0.0f;
                rVar8.o();
                arrayList.add(this.f23657c);
                qVar.q(0.2f);
                qVar.i(0);
                qVar.b = true;
                arrayList.add(qVar);
                if (bVar.f8744o) {
                }
                break;
            case 203:
                this.f23657c.i(102);
                this.f23662j = 0.21f;
                this.d.w(0.21f);
                w wVar22 = this.d;
                wVar22.t(wVar22.f23794Y * 1.0f);
                this.d.s(0);
                this.f23658f.h();
                r rVar9 = this.f23657c;
                rVar9.f23736I = 0.0f;
                rVar9.p(true);
                this.f23657c.o();
                arrayList.add(this.f23657c);
                if (bVar.f8744o) {
                }
                break;
            case 209:
            case 220:
                this.f23657c.p(true);
                r rVar10 = this.f23657c;
                rVar10.f23736I = 0.0f;
                rVar10.o();
                this.f23657c.i(102);
                w wVar11 = this.d;
                wVar11.b = false;
                wVar11.i(0);
                arrayList.add(this.f23657c);
                if (bVar.f8744o) {
                }
                break;
        }
    }

    public void o(float f10, int i10, int i11) {
        C c6 = this.f23661i;
        c6.f23628M = i10;
        c6.f23629N = i11;
        c6.f23630O = f10;
        c6.h();
        c6.p();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
    }

    public void p() {
        Log.d("CameraSnapAnimateDrawable", "showStickyPaint", new Object[0]);
        C c6 = this.f23661i;
        if (c6.e != 0) {
            c6.l(this.d.f22348g * 0.95f, 3.0f, Y.a.f10219f.l() ? 3355443 : -1, 255);
            c6.f23625I = null;
            c6.f23626J = null;
            c6.f23636U = false;
            c6.e = 0;
        }
    }

    public final void q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(300L);
        this.b.setInterpolator(new e());
        this.b.setupEndValues();
        this.b.start();
    }

    public final void r(boolean z4, float f10, float f11, float f12, boolean z7, boolean z10, boolean z11) {
        float f13;
        float f14;
        e();
        d();
        float f15 = z10 ? 1.0f : Float.MAX_VALUE;
        v vVar = this.f23660h;
        if (!z7) {
            a(f10, f11, f11, z4, z7, f15, 0.0f, f12);
            this.f23657c.h();
            this.d.h();
            vVar.h();
            invalidateSelf();
            return;
        }
        if (z4) {
            w wVar = this.d;
            f13 = wVar.f22366y;
            f14 = wVar.f22352k;
        } else {
            w wVar2 = this.d;
            f13 = wVar2.f22367z;
            f14 = wVar2.f22353l;
        }
        float f16 = f13 - f14;
        if (0.0f == f16) {
            return;
        }
        f();
        g();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f23671s = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        if (vVar.q()) {
            i4.c.b(vVar.L, vVar);
        } else {
            s sVar = vVar.f23776I;
            if (sVar != null) {
                sVar.l(1.0f);
            }
            s sVar2 = vVar.f23777J;
            if (sVar2 != null) {
                sVar2.l(1.0f);
            }
        }
        if (z10) {
            this.f23671s.setInterpolator(new m(this, f16, z4, f10, f15, f12, z7, z11));
        } else {
            this.f23671s.setInterpolator(new n(this, f16, z4, f10, f15, f12, z7, z11));
        }
        this.f23671s.addListener(new o(this, z4, f10, f15, f12, z7, z11));
        this.f23671s.start();
    }

    public final void s(U1.b bVar) {
        InterfaceC1083m0 interfaceC1083m0;
        if (this.f23663k == null) {
            return;
        }
        if (bVar.f8735f) {
            this.f23657c.b = true;
            return;
        }
        b();
        this.f23653V = ValueAnimator.ofFloat(0.0f, 1.0f);
        int i10 = bVar.f8733a;
        if ((i10 == 183 || i10 == 190 || i10 == 212 || i10 == 217) && (interfaceC1083m0 = (InterfaceC1083m0) g.a.f8386a.c(InterfaceC1083m0.class)) != null) {
            this.f23675x = interfaceC1083m0.getRecordSpeed();
            this.f23676y = interfaceC1083m0.getTotalRecordingTime();
            this.f23674w = interfaceC1083m0.getStartRecordingTime();
        }
        int i11 = bVar.f8733a;
        if (i11 == 162 || i11 == 164 || i11 == 169) {
            return;
        }
        if (i11 != 172) {
            if (i11 == 180) {
                return;
            }
            if (i11 == 187 || i11 == 191) {
                if (bVar.f8736g < 400) {
                    return;
                }
            } else if (i11 == 204 || i11 == 214 || i11 == 227 || i11 == 207 || i11 == 208) {
                return;
            }
        } else if (!bVar.e) {
            return;
        }
        boolean z4 = i11 == 183 || i11 == 190 || i11 == 212 || i11 == 217;
        if (z4) {
            bVar.f8736g = ((Integer) Rc.a.impl().map(new C0597n0(27)).orElse(Integer.valueOf(bVar.f8736g))).intValue();
        }
        this.f23653V.setDuration(bVar.f8736g);
        this.f23653V.setInterpolator(new c(z4, bVar));
        this.f23653V.removeAllListeners();
        this.f23653V.addListener(new d(bVar, this));
        if (bVar.d) {
            this.f23653V.setRepeatMode(1);
            this.f23653V.setRepeatCount(-1);
        }
        this.f23653V.start();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
    }

    public final void t(U1.b bVar) {
        if (bVar.b) {
            s(bVar);
            return;
        }
        ArrayList<AbstractC2686c> arrayList = this.f23663k;
        if (arrayList == null || bVar.f8739j) {
            invalidateSelf();
            return;
        }
        if (!bVar.f8738i) {
            x(bVar);
            return;
        }
        b();
        for (AbstractC2686c abstractC2686c : arrayList) {
            abstractC2686c.d();
            abstractC2686c.i(abstractC2686c.f22350i);
        }
        this.d.i(255);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f23653V = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setStartDelay(200L);
        this.f23653V.setDuration(260L);
        this.f23653V.setInterpolator(new C2885e(this));
        this.f23653V.removeAllListeners();
        this.f23653V.addListener(new C2886f(this));
        this.f23653V.start();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(int i10) {
        long j10;
        v vVar;
        d();
        f();
        if (this.f23660h.q()) {
            this.f23660h.L.getClass();
            j10 = 100;
            vVar = this.f23660h;
            String str = vVar.L;
            str.getClass();
            switch (str) {
                case "custom_shutter_equip":
                    vVar.p(1).l(0.96f);
                    vVar.p(2).l(0.96f);
                    vVar.p(2).j(204);
                    break;
                case "custom_shutter_white":
                    vVar.p(1).l(0.96f);
                    vVar.p(2).l(0.96f);
                    vVar.p(3).l(0.96f);
                    vVar.p(3).j(178);
                    vVar.p(2).j(224);
                    vVar.p(0).j(178);
                    break;
                case "custom_shutter_red":
                    vVar.p(1).l(0.96f);
                    vVar.p(2).l(0.96f);
                    vVar.p(3).l(0.96f);
                    vVar.p(2).j(0);
                    vVar.p(0).j(178);
                    break;
                case "custom_shutter_dark":
                    vVar.p(3).j(102);
                    vVar.p(2).l(0.94f);
                    vVar.p(1).j(224);
                    break;
                case "custom_shutter_gold":
                    vVar.p(1).l(0.96f);
                    vVar.p(2).l(0.96f);
                    vVar.p(3).l(0.96f);
                    vVar.p(3).j(127);
                    vVar.p(2).j(51);
                    s sVarP = vVar.p(1);
                    sVarP.f23758t = 8;
                    sVarP.f23757s = sVarP.f23756r;
                    vVar.p(0).j(178);
                    break;
                case "custom_shutter_grey":
                    vVar.p(1).l(0.96f);
                    vVar.p(2).l(0.96f);
                    vVar.p(3).l(0.96f);
                    vVar.p(2).j(229);
                    vVar.p(0).j(178);
                    break;
            }
        } else if (MiThemeCompat.getImpl().getOperationBottom().handleScaleDown(i10, this)) {
            j10 = 200;
        } else {
            w wVar = this.d;
            wVar.f23802g0 = false;
            if (wVar.f23787R) {
                wVar.m(0.1995f);
            } else {
                wVar.m(wVar.f22348g * 0.95f);
            }
            w wVar2 = this.d;
            wVar2.t(wVar2.f23794Y * 0.95f);
            if (this.f23659g.r()) {
                t tVar = (t) this.f23659g.f23735N;
                tVar.f23766f = tVar.f23767g;
                tVar.f23768h = 0.9f;
            }
            v vVar2 = this.f23660h;
            s sVar = vVar2.f23776I;
            if (sVar != null) {
                sVar.l(0.96f);
            }
            s sVar2 = vVar2.f23777J;
            if (sVar2 != null) {
                sVar2.l(0.96f);
            }
            x xVar = this.d.f23789T;
            if (xVar != null) {
                xVar.e = xVar.f23804f;
                xVar.f23805g = 0.96f;
            }
            this.f23658f.getClass();
            j10 = 50;
        }
        this.f23670r = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f23668p = valueAnimatorOfFloat;
        if (i10 == 163 || i10 == 167 || i10 == 171 || i10 == 175 || i10 == 186 || i10 == 225) {
            valueAnimatorOfFloat.setDuration(j10);
        } else {
            valueAnimatorOfFloat.setDuration(200L);
        }
        this.f23668p.setInterpolator(new j());
        this.f23668p.setupEndValues();
        this.f23668p.start();
    }

    public final void v(int i10, long j10) {
        long j11;
        e();
        if (this.f23660h.q()) {
            String str = this.f23660h.L;
            str.getClass();
            j11 = !str.equals("custom_shutter_dark") ? !str.equals("custom_shutter_gold") ? 100 : 200 : 150;
            v vVar = this.f23660h;
            i4.c.b(vVar.L, vVar);
        } else if (MiThemeCompat.getImpl().getOperationBottom().handleScaleUp(i10, this)) {
            j11 = 200;
        } else {
            r rVar = this.f23657c;
            rVar.k(rVar.f22349h);
            w wVar = this.d;
            if (wVar.f23787R) {
                wVar.m(0.21f);
            } else {
                wVar.m(wVar.f22348g);
            }
            w wVar2 = this.d;
            wVar2.t(wVar2.f23794Y);
            if (this.f23659g.r()) {
                t tVar = (t) this.f23659g.f23735N;
                tVar.f23766f = tVar.f23767g;
                tVar.f23768h = 1.0f;
            }
            v vVar2 = this.f23660h;
            s sVar = vVar2.f23776I;
            if (sVar != null) {
                sVar.l(1.0f);
            }
            s sVar2 = vVar2.f23777J;
            if (sVar2 != null) {
                sVar2.l(1.0f);
            }
            x xVar = this.d.f23789T;
            if (xVar != null) {
                xVar.e = xVar.f23804f;
                xVar.f23805g = 1.0f;
            }
            this.f23658f.getClass();
            j11 = 50;
        }
        if (this.f23670r) {
            this.f23670r = false;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f23669q = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setStartDelay(j10);
            if (i10 == 163 || i10 == 167 || i10 == 171 || i10 == 175 || i10 == 186 || i10 == 225) {
                this.f23669q.setDuration(j11);
            } else {
                this.f23669q.setDuration(200L);
            }
            this.f23669q.setInterpolator(new k(this));
            this.f23669q.addListener(new l(this));
            this.f23669q.setupEndValues();
            this.f23669q.start();
        }
    }

    public final void w(boolean z4, float f10, float f11, float f12, float f13, float f14, boolean z7) {
        e();
        d();
        g();
        a(f10, f11, f12, z4, false, f13, f13, f14);
        if (z7) {
            if (z4) {
                p pVar = this.f23658f;
                pVar.f22341E = pVar.f22366y;
                pVar.f22338B = f10 / 2.0f;
                return;
            } else {
                p pVar2 = this.f23658f;
                pVar2.f22342F = pVar2.f22367z;
                pVar2.f22339C = f10 / 2.0f;
                return;
            }
        }
        ValueAnimator valueAnimator = this.f23669q;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            this.f23657c.h();
            this.d.h();
            this.f23660h.h();
            this.f23658f.h();
            invalidateSelf();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0304 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x023c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(U1.b bVar) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        ArrayList<AbstractC2686c> arrayList = this.f23663k;
        if (arrayList == null) {
            return;
        }
        if (bVar.f8741l && bVar.f8740k && (valueAnimator = this.f23653V) != null && valueAnimator.isRunning() && (valueAnimator2 = this.f23653V) != null && valueAnimator2.isRunning()) {
            this.d.p(this.f23662j, false);
            w wVar = this.d;
            wVar.m(wVar.f22348g);
            w wVar2 = this.d;
            wVar2.w(wVar2.f22348g);
            w wVar3 = this.d;
            wVar3.t(wVar3.f23794Y);
            w wVar4 = this.d;
            wVar4.s(wVar4.f23798c0);
            this.d.i(102);
            e();
            f();
            c();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f23654W = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(300L);
            this.f23654W.setInterpolator(new f());
            this.f23654W.start();
            this.f23653V.addListener(new g(bVar, this));
            return;
        }
        b();
        e();
        f();
        c();
        this.d.p(this.f23662j, false);
        if ((bVar.f8740k || Z.a.i().f21957x) && !bVar.f8741l) {
            bVar.f8733a = k() ? 166 : 176;
        }
        int i10 = bVar.f8733a;
        if (i10 == 161) {
            r rVar = this.f23657c;
            rVar.k(rVar.f22349h);
            w wVar5 = this.d;
            wVar5.s(wVar5.f23798c0);
            w wVar6 = this.d;
            wVar6.u(wVar6.f22348g);
            this.d.v(1.0f);
        } else if (i10 != 162) {
            if (i10 == 163) {
                l(bVar);
                this.f23658f.f23716Q = null;
                v vVar = this.f23660h;
                if (vVar.q()) {
                    String str = vVar.L;
                    str.getClass();
                    switch (str) {
                        case "custom_shutter_white":
                            vVar.p(0).j(255);
                            vVar.p(1).j(255);
                            vVar.p(2).j(255);
                            break;
                        case "custom_shutter_red":
                            vVar.p(0).j(255);
                            vVar.p(1).j(255);
                            vVar.p(2).j(255);
                            vVar.p(3).j(255);
                            break;
                        case "custom_shutter_dark":
                            vVar.p(1).j(255);
                            vVar.p(2).j(255);
                            vVar.p(0).j(0);
                            break;
                        case "custom_shutter_gold":
                            vVar.p(0).j(255);
                            vVar.p(1).j(255);
                            break;
                        case "custom_shutter_grey":
                            vVar.p(0).j(255);
                            vVar.p(1).j(255);
                            vVar.p(2).j(255);
                            break;
                    }
                    vVar.h();
                }
            } else if (i10 == 164 || i10 == 169) {
                w wVar7 = this.d;
                wVar7.m(wVar7.f22348g);
                w wVar8 = this.d;
                wVar8.w(wVar8.f22348g);
                w wVar9 = this.d;
                wVar9.t(wVar9.f23794Y);
                w wVar10 = this.d;
                wVar10.s(wVar10.f23798c0);
                for (AbstractC2686c abstractC2686c : arrayList) {
                    abstractC2686c.m(abstractC2686c.f22348g);
                    abstractC2686c.i(abstractC2686c.f22350i);
                }
            } else if (i10 != 183) {
                if (i10 == 185) {
                    r rVar2 = this.f23657c;
                    rVar2.k(rVar2.f22349h);
                    w wVar11 = this.d;
                    wVar11.s(wVar11.f23798c0);
                    w wVar12 = this.d;
                    wVar12.u(wVar12.f22348g);
                    this.d.v(1.0f);
                    this.f23658f.l(0.75f, 3.0f, -1, 255);
                    this.f23658f.h();
                } else if (i10 != 187) {
                    if (i10 != 217) {
                        if (i10 != 219) {
                            boolean z4 = bVar.f8734c;
                            if (i10 == 166) {
                                if (z4) {
                                    this.d.i(0);
                                }
                                w wVar13 = this.d;
                                wVar13.m(wVar13.f22348g);
                                w wVar14 = this.d;
                                wVar14.w(wVar14.f22348g);
                                w wVar15 = this.d;
                                wVar15.t(wVar15.f23794Y);
                                w wVar16 = this.d;
                                wVar16.s(wVar16.f23798c0);
                            } else if (i10 == 167) {
                                l(bVar);
                                if (bVar.f8740k) {
                                    w wVar17 = this.d;
                                    wVar17.m(wVar17.f22348g);
                                    w wVar18 = this.d;
                                    wVar18.w(wVar18.f22348g);
                                    w wVar19 = this.d;
                                    wVar19.t(wVar19.f23794Y);
                                    w wVar20 = this.d;
                                    wVar20.s(wVar20.f23798c0);
                                }
                            } else if (i10 != 175) {
                                if (i10 != 176) {
                                    if (i10 == 179) {
                                        for (AbstractC2686c abstractC2686c2 : arrayList) {
                                            abstractC2686c2.k(abstractC2686c2.f22349h);
                                            abstractC2686c2.m(abstractC2686c2.f22348g).i(abstractC2686c2.f22350i);
                                        }
                                        this.f23658f.q(this.f23666n);
                                        p pVar = this.f23658f;
                                        pVar.b = true;
                                        pVar.s(100);
                                        this.f23658f.i(0);
                                        w wVar21 = this.d;
                                        wVar21.s(wVar21.f23798c0);
                                    } else if (i10 != 180) {
                                        if (i10 != 203) {
                                            if (i10 != 204 && i10 != 207 && i10 != 208) {
                                                switch (i10) {
                                                    case 171:
                                                    case 173:
                                                        break;
                                                    case 172:
                                                        break;
                                                    default:
                                                        switch (i10) {
                                                            case 189:
                                                                break;
                                                            case 190:
                                                                for (AbstractC2686c abstractC2686c3 : arrayList) {
                                                                    abstractC2686c3.k(abstractC2686c3.f22349h);
                                                                    abstractC2686c3.m(abstractC2686c3.f22348g).i(abstractC2686c3.f22350i);
                                                                }
                                                                this.f23658f.q(this.f23666n);
                                                                this.f23658f.s(100);
                                                                this.f23658f.i(0);
                                                                w wVar22 = this.d;
                                                                wVar22.s(wVar22.f23798c0);
                                                                r rVar3 = this.f23657c;
                                                                rVar3.k(rVar3.f22349h);
                                                                break;
                                                            case 191:
                                                                l(bVar);
                                                                int i11 = z4 ? 102 : 255;
                                                                this.d.i(i11);
                                                                this.d.f22350i = i11;
                                                                break;
                                                            default:
                                                                switch (i10) {
                                                                    case 212:
                                                                    case 213:
                                                                        break;
                                                                    default:
                                                                        switch (i10) {
                                                                            case 225:
                                                                            case 226:
                                                                            case 228:
                                                                                break;
                                                                            case 227:
                                                                                break;
                                                                            default:
                                                                                for (AbstractC2686c abstractC2686c4 : arrayList) {
                                                                                    abstractC2686c4.l(abstractC2686c4.f22354m, abstractC2686c4.f22357p, abstractC2686c4.f22355n, 255);
                                                                                }
                                                                                break;
                                                                        }
                                                                    case 214:
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                        break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f23653V = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(300L);
        this.f23653V.setInterpolator(new h());
        this.f23653V.removeAllListeners();
        this.f23653V.addListener(new i());
        this.f23653V.start();
    }

    public final void y(U1.b bVar) {
        switch (bVar.f8733a) {
            case 161:
            case 163:
            case 167:
            case 169:
            case 171:
            case 172:
            case 173:
            case 179:
            case 183:
            case 184:
            case 185:
            case 187:
            case 189:
            case 190:
            case 191:
            case 203:
            case 208:
            case 212:
            case 213:
            case 217:
            case 219:
            case 225:
            case 226:
            case 228:
                t(bVar);
                break;
            case 162:
            case 164:
            case 166:
            case 176:
            case 180:
            case 204:
            case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
            case 214:
            case 227:
                if (!bVar.b) {
                    t(bVar);
                }
                break;
            case 175:
                t(bVar);
                break;
            case 188:
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                if (Z.a.i().f21957x) {
                    t(bVar);
                }
                break;
        }
    }

    public final void z(int i10, int i11, boolean z4, boolean z7) {
        float fClamp;
        float fClamp2;
        float f10 = z7 ? this.d.f22348g : this.d.f22348g * 0.95f;
        if (z4) {
            fClamp = (MathUtils.clamp(f10 - (Math.abs(i10) / 350.0f), 0.4f * f10, f10) * this.f23667o) / 2.0f;
            fClamp2 = MathUtils.clamp(f10 - (Math.abs(i10) / 500.0f), 0.5f * f10, f10);
        } else {
            fClamp = (MathUtils.clamp(f10 - (Math.abs(i11) / 350.0f), 0.4f * f10, f10) * this.f23667o) / 2.0f;
            fClamp2 = MathUtils.clamp(f10 - (Math.abs(i11) / 500.0f), 0.5f * f10, f10);
        }
        C c6 = this.f23661i;
        c6.m(fClamp2);
        c6.h();
        float f11 = (C3290b.U() ? this.f23657c.f22366y : this.f23657c.f22367z) - (this.f23667o / 2.0f);
        if (C3290b.U()) {
            i10 = (int) (i10 + f11);
        } else {
            i11 = (int) (i11 + f11);
        }
        o(fClamp, i10, i11);
    }
}
