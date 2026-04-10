package L0;

import A.C0542c0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.opengl.Matrix;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.core.math.MathUtils;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import f6.AbstractC2337b;
import f6.C2336a;
import f6.C2341f;
import f6.InterfaceC2342g;
import java.util.EnumMap;
import o5.C3093i;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: L0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0914f implements InterfaceC0915g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public A f4580a;
    public A b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f4581c;
    public final EnumC0933z d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4582f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f4584h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C3093i f4587k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4588l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f4589m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f4590n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f4591o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C3093i f4592p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f4593q;
    public final EnumMap e = new EnumMap(EnumC0930w.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4583g = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4585i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public M0.h f4586j = M0.h.f5077a;

    /* JADX INFO: renamed from: L0.f$a */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final RectF f4594a;
        public final Rect b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f4595c;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(H h10) {
            Q0.e eVar = (Q0.e) C0914f.this.t();
            Rect rectA = eVar.f7959i.isEmpty() ? h10.f4509a.a() : eVar.f7959i;
            this.f4594a = d0.h(new Rect(eVar.b), rectA.width(), rectA.height());
            this.b = h10.f4509a.a();
            this.f4595c = d0.h(h10.a(C0914f.this.b), r0.width(), r0.height());
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            RectF rectF = this.f4594a;
            RectF rectF2 = this.f4595c;
            float f10 = fFloatValue / 1000.0f;
            int i10 = d0.f4576a;
            float f11 = 1.0f - f10;
            RectF rectF3 = new RectF((rectF2.left * f10) + (rectF.left * f11), (rectF2.top * f10) + (rectF.top * f11), (rectF2.right * f10) + (rectF.right * f11), (rectF2.bottom * f10) + (rectF.bottom * f11));
            C0914f c0914f = C0914f.this;
            Q0.e eVar = (Q0.e) c0914f.t();
            Rect rect = this.b;
            float fWidth = rect.width();
            float fHeight = rect.height();
            Rect rect2 = new Rect((int) (rectF3.left * fWidth), (int) (rectF3.top * fHeight), (int) (rectF3.right * fWidth), (int) (rectF3.bottom * fHeight));
            Q0.e eVar2 = new Q0.e(eVar.d, d0.c(c0914f.d, c0914f.b, eVar.d, rect2), rect2);
            eVar2.f7959i.set(rect);
            c0914f.w(eVar2);
        }
    }

    /* JADX INFO: renamed from: L0.f$b */
    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ValueAnimator f4596a;

        public b(ValueAnimator valueAnimator) {
            this.f4596a = valueAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            Log.d("CameraItem", "updateRenderAttri onAnimationEnd: " + this.f4596a.hashCode(), new Object[0]);
            C0914f.this.f4582f = false;
            animator.removeAllListeners();
            animator.cancel();
        }
    }

    /* JADX INFO: renamed from: L0.f$c */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            C0914f.this.f4585i = MathUtils.clamp(((Float) valueAnimator.getAnimatedValue()).floatValue() / 1000.0f, 0.0f, 1.0f);
        }
    }

    /* JADX INFO: renamed from: L0.f$d */
    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f4598a;

        public d(boolean z4) {
            this.f4598a = z4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            Log.d("CameraItem", "onAnimationEnd: " + animator.hashCode(), new Object[0]);
            C0914f.this.f4583g = this.f4598a;
            animator.removeAllListeners();
            animator.cancel();
        }
    }

    /* JADX INFO: renamed from: L0.f$e */
    public class e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f4599a;

        public e() {
            this.f4599a = new Rect(((Q0.e) C0914f.this.t()).b);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            float fFloatValue = 1.0f - ((((Float) valueAnimator.getAnimatedValue()).floatValue() / 1000.0f) * 0.05f);
            int i10 = d0.f4576a;
            Rect rect = this.f4599a;
            float fWidth = (rect.width() * fFloatValue) / 2.0f;
            float fHeight = (rect.height() * fFloatValue) / 2.0f;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            Rect rect2 = new Rect((int) (fExactCenterX - fWidth), (int) (fExactCenterY - fHeight), (int) (fExactCenterX + fWidth), (int) (fExactCenterY + fHeight));
            C0914f c0914f = C0914f.this;
            Q0.e eVar = (Q0.e) c0914f.t();
            Q0.e eVar2 = new Q0.e(eVar.d, eVar.f7955c, rect2);
            eVar2.f7959i.set(eVar.f7959i);
            c0914f.w(eVar2);
        }
    }

    public C0914f(A a10, A a11, EnumC0933z enumC0933z) {
        this.f4581c = a10;
        this.b = a11;
        this.f4580a = a11;
        this.d = enumC0933z;
    }

    @Override // L0.InterfaceC0915g
    public final void a() {
        if (this.f4582f) {
            return;
        }
        this.f4584h = new e();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1000.0f);
        this.f4593q = valueAnimatorOfFloat;
        C0542c0.p(valueAnimatorOfFloat);
        this.f4593q.setDuration(200L);
        this.f4593q.addUpdateListener(this.f4584h);
        this.f4593q.addListener(new C0913e(this));
        this.f4593q.start();
        Log.d("CameraItem", "onKeyDown: ", new Object[0]);
    }

    @Override // L0.InterfaceC0915g
    public final void b() {
        ValueAnimator valueAnimator = this.f4593q;
        if (valueAnimator != null) {
            valueAnimator.reverse();
            this.f4593q = null;
        }
    }

    @Override // L0.InterfaceC0915g
    public final EnumC0933z c() {
        return this.d;
    }

    @Override // L0.InterfaceC0915g
    public final void d(M0.h hVar, boolean z4) {
        Log.d("CameraItem", "setSelectedTypeWithAnim: " + hVar, new Object[0]);
        M0.h hVar2 = this.f4586j;
        if (hVar2 == hVar) {
            return;
        }
        M0.h hVar3 = M0.h.f5077a;
        if (hVar2 != hVar3 && hVar != hVar3) {
            this.f4586j = hVar;
            return;
        }
        this.f4586j = hVar;
        if (z4) {
            n(hVar != hVar3);
        } else if (hVar == hVar3) {
            this.f4588l = 0.0f;
        } else {
            this.f4588l = 1.0f;
        }
    }

    @Override // L0.InterfaceC0915g
    public final void e(A a10, H h10, boolean z4) {
        A a11;
        if (this.f4582f || a10 == (a11 = this.b)) {
            return;
        }
        this.f4580a = a11;
        this.b = a10;
        Log.d("CameraItem", "setComposeTypeWithAnimation: from: " + this.f4580a + " to: " + this.b, new Object[0]);
        m(h10, z4);
    }

    @Override // L0.InterfaceC0915g
    public final void f(InterfaceC2342g interfaceC2342g, EnumC0930w enumC0930w, F f10) {
        j(interfaceC2342g, enumC0930w, f10, 0, null);
    }

    @Override // L0.InterfaceC0915g
    public final void g(boolean z4) {
        this.f4592p = new C3093i(z4 ? 200 : 100);
        if (z4) {
            this.f4590n = 1.0f;
        } else {
            this.f4590n = 0.0f;
        }
    }

    @Override // L0.InterfaceC0915g
    public final M0.h getSelectedIndex() {
        return this.f4586j;
    }

    @Override // L0.InterfaceC0915g
    public final boolean h() {
        return this.f4593q != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    @Override // L0.InterfaceC0915g
    @SuppressLint({"SwitchIntDef"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Rect i(F f10) {
        Rect rectA;
        int i10;
        boolean z4 = C3294f.f28108n;
        if (f10 == null) {
            return null;
        }
        int iOrdinal = this.b.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            rectA = !C3594c.f29859c ? e0.a(this, f10) : e0.b(this, f10);
        } else if (iOrdinal == 4 || iOrdinal == 5) {
            synchronized (f10) {
                i10 = f10.f4503c;
            }
            if (i10 % 180 != 0 || z4) {
                Q0.n nVarT = t();
                AbstractC2337b abstractC2337bC = f10.c("exp");
                if (abstractC2337bC == null) {
                    return null;
                }
                Rect rect = new Rect(0, 0, abstractC2337bC.d(), abstractC2337bC.a());
                Rect rect2 = nVarT.b;
                rect.offsetTo(rect2.left + 10, rect2.centerY() - (abstractC2337bC.a() / 2));
                rect.offset(24, 24);
                return rect;
            }
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            rectA = C3594c.f29859c ? e0.a(this, f10) : e0.b(this, f10);
        } else {
            if (iOrdinal != 6) {
                return null;
            }
            boolean z72 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (!C3594c.f29859c) {
            }
        }
        return rectA;
    }

    @Override // L0.InterfaceC0915g
    public final boolean isVisible() {
        return this.f4583g;
    }

    @Override // L0.InterfaceC0915g
    public final void j(InterfaceC2342g interfaceC2342g, EnumC0930w enumC0930w, F f10, int i10, Size size) {
        AbstractC2337b abstractC2337bC;
        float[] fArr;
        Rect rectI;
        AbstractC2337b abstractC2337bC2;
        MIGL.checkGlError("draw: start: " + enumC0930w.name());
        int iOrdinal = enumC0930w.ordinal();
        if (iOrdinal == 0) {
            interfaceC2342g.b((Q0.e) t());
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                boolean zA = this.b.a();
                A a10 = this.f4581c;
                if (zA) {
                    M0.f.f().b(a10).ifPresent(new C0912d(this, f10, interfaceC2342g, i));
                } else if (this.d == EnumC0933z.f4626c) {
                    M0.f.f().b(a10).ifPresent(new C0911c(this, f10, i10, interfaceC2342g));
                }
            } else if (iOrdinal != 3) {
                if (iOrdinal == 4) {
                    Q0.e eVar = (Q0.e) t();
                    int iOrdinal2 = this.d.ordinal();
                    if (iOrdinal2 == 0) {
                        abstractC2337bC2 = f10.c("f_b");
                    } else if (iOrdinal2 == 1) {
                        abstractC2337bC2 = f10.c("b_b");
                    } else if (iOrdinal2 != 2) {
                        Log.e("CameraItem", "drawBlurCover: face type error!!", new Object[0]);
                    } else {
                        abstractC2337bC2 = f10.c("r_b");
                        if (abstractC2337bC2 == null) {
                            abstractC2337bC2 = f10.c("b_b");
                        }
                    }
                    if (abstractC2337bC2 != null) {
                        A a11 = this.b;
                        Rect rect = new Rect(((Q0.e) t()).b);
                        int i11 = d0.f4576a;
                        float[] fArr2 = new float[16];
                        Matrix.setIdentityM(fArr2, 0);
                        d0.a(fArr2, a11);
                        float fE = d0.e(abstractC2337bC2, rect);
                        Matrix.translateM(fArr2, 0, 0.0f, (1.0f - fE) / 2.0f, 0.0f);
                        Matrix.scaleM(fArr2, 0, 1.0f, fE, 1.0f);
                        Rect rect2 = new Rect(eVar.b);
                        if (!eVar.f7959i.isEmpty()) {
                            RectF rectFH = d0.h(rect2, r14.width(), r14.height());
                            if (size == null) {
                                EGLSurface eGLSurfaceEglGetCurrentSurface = EGL14.eglGetCurrentSurface(12377);
                                int[] iArr = new int[2];
                                EGL14.eglQuerySurface(EGL14.eglGetCurrentDisplay(), eGLSurfaceEglGetCurrentSurface, 12375, iArr, 0);
                                EGL14.eglQuerySurface(EGL14.eglGetCurrentDisplay(), eGLSurfaceEglGetCurrentSurface, 12374, iArr, 1);
                                size = new Size(iArr[0], iArr[1]);
                            }
                            float width = size.getWidth();
                            float height = size.getHeight();
                            rect2 = new Rect((int) (rectFH.left * width), (int) (rectFH.top * height), (int) (rectFH.right * width), (int) (rectFH.bottom * height));
                        }
                        Q0.c cVar = new Q0.c(abstractC2337bC2, rect2);
                        cVar.e = fArr2;
                        interfaceC2342g.b(cVar);
                    }
                } else if (iOrdinal == 5 && this.b.a()) {
                    Q0.n nVarT = t();
                    Rect rect3 = new Rect(nVarT.b);
                    i = ((float) rect3.width()) / ((float) rect3.height()) > 1.8f ? 1 : 0;
                    AbstractC2337b abstractC2337bC3 = f10.c(i != 0 ? "d_c_t_f" : "d_c_t");
                    AbstractC2337b abstractC2337bC4 = f10.c(i != 0 ? "d_c_b_f" : "d_c_b");
                    rect3.bottom = abstractC2337bC3.a() + rect3.top;
                    interfaceC2342g.b(new Q0.c(abstractC2337bC3, rect3));
                    rect3.set(nVarT.b);
                    rect3.top = rect3.bottom - abstractC2337bC4.a();
                    interfaceC2342g.b(new Q0.c(abstractC2337bC4, rect3));
                }
            } else if (!u()) {
                com.android.camera.data.data.v.g().getClass();
                int iOrdinal3 = this.b.ordinal();
                if (iOrdinal3 == 2 || iOrdinal3 == 3 || iOrdinal3 == 4 || iOrdinal3 == 5) {
                    Rect rectI2 = i(f10);
                    if (rectI2 != null) {
                        interfaceC2342g.b(new Q0.c(f10.c("exp"), rectI2));
                    }
                } else if (iOrdinal3 == 6 && (rectI = i(f10)) != null) {
                    interfaceC2342g.b(new Q0.c(f10.c("shr"), rectI));
                }
            }
        } else if (v() >= 0.01f) {
            C2336a c2336a = (C2336a) interfaceC2342g;
            P0.g gVar = c2336a.f21996c;
            float f11 = gVar.f6492g;
            gVar.f6492g = v() * f11;
            Q0.n nVarT2 = t();
            Rect rect4 = new Rect(nVarT2.b);
            Rect rect5 = new Rect(t().b);
            interfaceC2342g.b(new Q0.c(f10.c(((float) rect5.width()) / ((float) rect5.height()) > 1.8f ? "s_frame_f" : "s_frame_s"), rect5));
            rect4.set(nVarT2.b);
            AbstractC2337b abstractC2337bC5 = f10.c("s_bg");
            rect4.left = rect4.right - abstractC2337bC5.d();
            rect4.top = rect4.bottom - abstractC2337bC5.a();
            interfaceC2342g.b(new Q0.c(abstractC2337bC5, rect4));
            int iOrdinal4 = this.f4586j.ordinal();
            if (iOrdinal4 == 1) {
                abstractC2337bC = f10.c("s_1");
            } else if (iOrdinal4 == 2) {
                abstractC2337bC = f10.c("s_2");
            }
            c2336a.f21996c.d();
            P0.g gVar2 = c2336a.f21996c;
            synchronized (f10) {
                fArr = f10.b;
            }
            System.arraycopy(fArr, 0, gVar2.e, 0, 16);
            rect4.set(nVarT2.b);
            rect4.left = rect4.right - abstractC2337bC.d();
            rect4.top = rect4.bottom - abstractC2337bC.a();
            interfaceC2342g.b(new Q0.c(abstractC2337bC, rect4));
            c2336a.f21996c.c();
            c2336a.f21996c.f6492g = f11;
        }
        MIGL.checkGlError("draw: end: " + enumC0930w.name());
    }

    @Override // L0.InterfaceC0915g
    public final A k() {
        return this.f4580a;
    }

    @Override // L0.InterfaceC0915g
    public final void l(A a10) {
        this.f4580a = a10;
    }

    @Override // L0.InterfaceC0915g
    public final void m(H h10, boolean z4) {
        if (!z4 || new Rect(((Q0.e) t()).b).equals(h10.a(this.b))) {
            Rect rectA = h10.a(this.b);
            C2341f c2341f = ((Q0.e) t()).d;
            Q0.e eVar = new Q0.e(c2341f, d0.c(this.d, this.b, c2341f, rectA), rectA);
            eVar.f7959i.set(h10.f4509a.a());
            w(eVar);
            return;
        }
        this.f4582f = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1000.0f);
        valueAnimatorOfFloat.setInterpolator(new Ui.g());
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new a(h10));
        valueAnimatorOfFloat.addListener(new b(valueAnimatorOfFloat));
        valueAnimatorOfFloat.start();
    }

    @Override // L0.InterfaceC0915g
    public final void n(boolean z4) {
        if (this.f4586j == M0.h.f5077a && z4) {
            return;
        }
        this.f4587k = new C3093i(z4 ? 200 : 100);
        if (z4) {
            this.f4589m = 1.0f;
        } else {
            this.f4589m = 0.0f;
        }
    }

    @Override // L0.InterfaceC0915g
    public final A o() {
        return this.f4581c;
    }

    @Override // L0.InterfaceC0915g
    public final void p(boolean z4, boolean z7) {
        if (this.f4583g == z4) {
            return;
        }
        if (!z7) {
            this.f4583g = z4;
            this.f4585i = z4 ? 1.0f : 0.0f;
            return;
        }
        this.f4583g = true;
        int i10 = z4 ? 200 : 100;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z4 ? 0 : 1000, z4 ? 1000 : 0);
        C0542c0.p(valueAnimatorOfFloat);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new c());
        valueAnimatorOfFloat.addListener(new d(z4));
        valueAnimatorOfFloat.start();
    }

    @Override // L0.InterfaceC0915g
    public final A q() {
        return this.b;
    }

    @Override // L0.InterfaceC0915g
    public final float r() {
        return this.f4585i;
    }

    @Override // L0.InterfaceC0915g
    public final void s(InterfaceC2342g interfaceC2342g, F f10, Size size) {
        j(interfaceC2342g, EnumC0930w.d, f10, 0, size);
    }

    @Override // L0.InterfaceC0915g
    public final Q0.n t() {
        return (Q0.n) this.e.get(EnumC0930w.f4620a);
    }

    public final String toString() {
        return "RenderItem{mLastPreviewComposeType=" + this.f4580a + ", mRenderComposeType=" + this.b + ", mGridWindowLayoutType=" + this.f4581c + ", mFacing=" + this.d + ", mIsAnimating=" + this.f4582f + ", mIsVisible=" + this.f4583g + ", mSelectedType=" + this.f4586j + ", rect=" + ((Q0.n) this.e.get(EnumC0930w.f4620a)).b.toShortString() + '}';
    }

    @Override // L0.InterfaceC0915g
    public final boolean u() {
        return this.f4582f || h();
    }

    public final float v() {
        C3093i c3093i = this.f4587k;
        if (c3093i == null) {
            return this.f4588l;
        }
        if (c3093i.b()) {
            float f10 = this.f4589m;
            this.f4588l = f10;
            this.f4587k = null;
            return f10;
        }
        float fA = this.f4587k.a();
        return (this.f4589m * fA) + ((1.0f - fA) * this.f4588l);
    }

    public final void w(Q0.e eVar) {
        EnumC0930w enumC0930w = EnumC0930w.f4620a;
        Log.d("CameraItem", "setRenderAttri: " + eVar.b + " type: " + this.b + "==>" + DumpTrace.getCallers(4), new Object[0]);
        this.e.put(enumC0930w, eVar);
    }
}
