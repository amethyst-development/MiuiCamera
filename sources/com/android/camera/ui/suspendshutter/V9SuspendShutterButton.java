package com.android.camera.ui.suspendshutter;

import A.C0535a3;
import A.C0644w3;
import A.O;
import A3.H0;
import We.j;
import Xb.I;
import Xe.u;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.core.math.MathUtils;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.ui.CameraSnapView;
import com.android.camera.ui.j0;
import com.google.android.exoplayer2.C;
import f0.v0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import l5.C2882b;
import l5.E;
import l5.G;
import l5.p;
import l5.r;
import l5.w;
import lb.InterfaceC2898a;
import q5.C3180a;
import q5.C3183d;
import q5.InterfaceC3181b;
import q5.InterfaceC3182c;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class V9SuspendShutterButton extends View implements InterfaceC3182c {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final /* synthetic */ int f17038e0 = 0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public ValueAnimator f17039V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public ValueAnimator f17040W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17041a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final C3180a f17042a0;
    public boolean b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public b f17043b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17044c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f17045c0;
    public int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final a f17046d0;
    public j0 e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17050i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f17051j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f17052k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public InterfaceC3181b f17053l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f17054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17055n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f17056o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public G f17057p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f17058q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f17059r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f17060s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f17061t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f17062u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f17063w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f17064x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Point f17065y;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i10 = message.what;
            V9SuspendShutterButton v9SuspendShutterButton = V9SuspendShutterButton.this;
            if (i10 != 1) {
                if (i10 != 3) {
                    return;
                }
                Log.d("V9SuspendShutterButton", "msg move", new Object[0]);
                v9SuspendShutterButton.f17057p.A(false, true);
                return;
            }
            Log.d("V9SuspendShutterButton", "msg touch timeOut", new Object[0]);
            if (!v9SuspendShutterButton.f17057p.isRunning()) {
                G g2 = v9SuspendShutterButton.f17057p;
                if (!g2.d.f23787R) {
                    g2.A(true, false);
                    return;
                }
            }
            Log.d("V9SuspendShutterButton", "animate running, postpone touch timeOut", new Object[0]);
            sendEmptyMessageDelayed(1, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }

    public class b implements ViewTreeObserver.OnGlobalLayoutListener {
        public b() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v27, resolved type: A */
        /* JADX DEBUG: Multi-variable search result rejected for r5v26, resolved type: B */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            int iWidth;
            int iHeight;
            int iWidth2;
            int iHeight2;
            j jVar;
            V9SuspendShutterButton v9SuspendShutterButton = V9SuspendShutterButton.this;
            v9SuspendShutterButton.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            j<Integer, Integer> jVarA = v9SuspendShutterButton.f17042a0.a();
            if (C3290b.S() || C3290b.Z()) {
                v9SuspendShutterButton.n(jVarA.f9910a.intValue(), jVarA.b.intValue());
                Log.d("V9SuspendShutterButton", "init SmartShutterPosition: " + jVarA, new Object[0]);
            } else {
                C3180a c3180a = v9SuspendShutterButton.f17042a0;
                int width = v9SuspendShutterButton.getWidth();
                int iF = C3294f.f((Activity) v9SuspendShutterButton.getContext());
                if (width == 0) {
                    c3180a.getClass();
                    jVar = new j(0, 0);
                } else {
                    Rect rect = c3180a.f27618c;
                    if (iF != 0) {
                        if (iF == 90) {
                            int iHeight3 = (int) (c3180a.e * rect.height());
                            int iWidth3 = (int) (c3180a.f27619f * rect.width());
                            iHeight2 = (rect.height() - iHeight3) - c3180a.f27620g;
                            iWidth2 = iWidth3;
                        } else if (iF == 180) {
                            int iWidth4 = (int) (c3180a.e * rect.width());
                            int iHeight4 = (int) (c3180a.f27619f * rect.height());
                            iWidth = (rect.width() - iWidth4) - c3180a.f27620g;
                            iHeight = (rect.height() - iHeight4) - c3180a.f27620g;
                        } else if (iF != 270) {
                            iWidth2 = 0;
                            iHeight2 = 0;
                        } else {
                            iHeight2 = (int) (c3180a.e * rect.height());
                            iWidth2 = (rect.width() - ((int) (c3180a.f27619f * rect.width()))) - c3180a.f27620g;
                        }
                        jVar = new j(Integer.valueOf(iWidth2), Integer.valueOf(iHeight2));
                    } else {
                        iWidth = (int) (c3180a.e * rect.width());
                        iHeight = (int) (c3180a.f27619f * rect.height());
                    }
                    iWidth2 = iWidth;
                    iHeight2 = iHeight;
                    jVar = new j(Integer.valueOf(iWidth2), Integer.valueOf(iHeight2));
                }
                v9SuspendShutterButton.n(((Integer) jVar.f9910a).intValue(), ((Integer) jVar.b).intValue());
                Log.d("V9SuspendShutterButton", "init SmartShutterPosition: " + jVar, new Object[0]);
            }
            if (v9SuspendShutterButton.p(0, 0)) {
                if (C3294f.t()) {
                    v9SuspendShutterButton.f17042a0.d();
                    j<Integer, Integer> jVarA2 = v9SuspendShutterButton.f17042a0.a();
                    v9SuspendShutterButton.n(jVarA2.f9910a.intValue(), jVarA2.b.intValue());
                } else {
                    v9SuspendShutterButton.setIsBack(-1);
                    v9SuspendShutterButton.setVisibleState(2);
                    v9SuspendShutterButton.s();
                }
            }
        }
    }

    public class c extends Ui.j {
        public c() {
        }

        @Override // Ui.j, android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float interpolation = super.getInterpolation(f10);
            V9SuspendShutterButton.this.g((int) ((r3.f17049h - r3.f17051j.centerX()) * interpolation), (int) ((r3.f17050i - r3.f17051j.centerY()) * interpolation));
            return interpolation;
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        @JacocoForceIgnore
        public final void onAnimationCancel(Animator animator) {
            int i10 = V9SuspendShutterButton.f17038e0;
            V9SuspendShutterButton v9SuspendShutterButton = V9SuspendShutterButton.this;
            v9SuspendShutterButton.g(v9SuspendShutterButton.f17049h - v9SuspendShutterButton.f17051j.centerX(), v9SuspendShutterButton.f17050i - v9SuspendShutterButton.f17051j.centerY());
            v9SuspendShutterButton.l();
            v9SuspendShutterButton.s();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i10 = V9SuspendShutterButton.f17038e0;
            V9SuspendShutterButton v9SuspendShutterButton = V9SuspendShutterButton.this;
            v9SuspendShutterButton.l();
            v9SuspendShutterButton.s();
            v9SuspendShutterButton.m();
        }
    }

    public V9SuspendShutterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17041a = 2;
        this.b = true;
        this.f17044c = false;
        this.d = 0;
        this.f17047f = -1;
        this.f17048g = -1;
        this.f17058q = false;
        this.f17059r = false;
        this.f17062u = C3294f.b(70.0f);
        this.f17063w = 0;
        this.f17065y = new Point();
        this.f17046d0 = new a(Looper.getMainLooper());
        this.f17051j = new Rect();
        this.f17064x = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f17042a0 = new C3180a();
        i();
    }

    private int getBorderCompensate() {
        G g2 = this.f17057p;
        if (g2 == null) {
            return 0;
        }
        return ((int) ((1.0f - g2.f23647g0) * this.f17052k)) / 2;
    }

    public static boolean o(int i10) {
        return C3294f.t() && o.i0(i10);
    }

    private void setAlreadyUp(boolean z4) {
        this.b = z4;
    }

    private void setRelateVisible(int i10) {
        clearAnimation();
        setVisibility(i10);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVisibleState(int i10) {
        LogC.v("V9SuspendShutterButton", C0644w3.i("setVisibleState: ", i10), new Object[0]);
        this.f17041a = i10;
    }

    public final boolean b(MotionEvent motionEvent, boolean z4) {
        ValueAnimator valueAnimator;
        if (getVisibility() == 8 || ((z4 && this.f17041a != 2 && this.b) || !this.f17059r)) {
            Log.d("V9SuspendShutterButton", "handleTouchEventFromShutter, cannotHandleEvent or mEnableControls false", new Object[0]);
            return false;
        }
        int action = motionEvent.getAction();
        float f10 = z4 ? this.f17045c0 : 1.0f;
        int x2 = (int) (motionEvent.getX() * f10);
        int y10 = (int) (motionEvent.getY() * f10);
        Rect rectA = I.a(this);
        this.f17051j = rectA;
        int i10 = this.f17060s / 2;
        int iCenterX = x2 - i10;
        int iCenterY = y10 - i10;
        if (z4 && this.f17041a != 2) {
            iCenterX -= rectA.centerX() - this.f17049h;
            iCenterY -= this.f17051j.centerY() - this.f17050i;
        }
        if (action == 0) {
            Log.d("V9SuspendShutterButton", "handleTouchEventFromShutter: action_down", new Object[0]);
            j0 j0Var = this.e;
            if (j0Var != null) {
                boolean zBlockSnap = j0Var.blockSnap();
                boolean z7 = !zBlockSnap;
                if (!zBlockSnap) {
                    z7 = this.e.isFeatureEnable() || this.f17055n;
                }
                if (!z7) {
                    this.f17063w = 0;
                    return true;
                }
            }
            if (e()) {
                this.f17040W.cancel();
                return false;
            }
            this.f17063w = Integer.MAX_VALUE;
            this.f17054m = System.currentTimeMillis();
            G g2 = this.f17057p;
            if (g2 != null) {
                ValueAnimator valueAnimator2 = g2.f23645e0;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    g2.f23645e0.cancel();
                    g2.f23645e0 = null;
                }
                if (g2.f23650j0) {
                    w wVar = g2.d;
                    wVar.f23802g0 = false;
                    if (wVar.f23787R) {
                        wVar.m(0.1995f);
                    } else {
                        wVar.m(wVar.f22348g * 0.95f);
                    }
                    w wVar2 = g2.d;
                    wVar2.t(wVar2.f23794Y * 0.95f);
                } else {
                    r rVar = g2.f23657c;
                    rVar.m(rVar.f22348g * 0.95f);
                    p pVar = g2.f23658f;
                    if (pVar.f22356o != 0) {
                        pVar.m(pVar.f22348g * 0.95f);
                    }
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                g2.f23644d0 = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(g2.f23646f0 ? 50L : 200L);
                g2.f23644d0.setInterpolator(new E(g2));
                g2.f23644d0.setupEndValues();
                g2.f23644d0.start();
            }
            j0 j0Var2 = this.e;
            if (j0Var2 != null) {
                j0Var2.onSuspendShutterDown();
            }
            this.f17047f = x2;
            this.f17048g = y10;
            this.f17044c = false;
            return true;
        }
        a aVar = this.f17046d0;
        if (action != 1) {
            if (action == 2) {
                if (!f(x2, y10)) {
                    return false;
                }
                G g10 = this.f17057p;
                if (g10 != null && (valueAnimator = g10.f23644d0) != null && valueAnimator.isRunning()) {
                    this.f17057p.B(0L);
                }
                if (aVar.hasMessages(1)) {
                    aVar.removeMessages(1);
                }
                if (this.f17057p.f23658f.f22356o == 102) {
                    aVar.sendEmptyMessage(3);
                }
                if (!this.f17055n) {
                    if (this.d == -1) {
                        if (!C3290b.U() ? !C3290b.Z() ? y10 - this.f17048g > 0 : !(x2 - this.f17047f >= 0 || y10 - this.f17048g <= 0) : x2 - this.f17047f <= 0) {
                            return false;
                        }
                        if (this.f17041a == 2) {
                            this.f17056o.setX(this.f17049h - (this.f17060s / 2.0f));
                            this.f17056o.setY(this.f17050i - (this.f17061t / 2.0f));
                            setVisibleState(0);
                            s();
                            setAlreadyUp(false);
                            if (getAlpha() != 1.0f) {
                                Log.d("V9SuspendShutterButton", "reset Alpha init", new Object[0]);
                                setAlpha(1.0f);
                            }
                            this.f17057p.p();
                            this.f17051j = I.a(this);
                        }
                        g(iCenterX, iCenterY);
                        return true;
                    }
                    if (p(iCenterX, iCenterY)) {
                        g(iCenterX, iCenterY);
                        setVisibleState(1);
                        return true;
                    }
                    if (this.f17041a == 1) {
                        this.f17057p.h();
                        setVisibleState(0);
                        setIsBack(2);
                    }
                }
                q(iCenterX, iCenterY);
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        Log.d("V9SuspendShutterButton", O.b("handleTouchEventFromShutter: action_up. from snap view -> ", z4), new Object[0]);
        if (z4 && !this.f17044c) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f17054m;
        boolean z10 = C3593b.f29847h;
        long j10 = C3593b.C0436b.f29857a.e.Z6() ? 50L : 120L;
        long j11 = jCurrentTimeMillis > j10 ? 0L : j10 - jCurrentTimeMillis;
        if (d()) {
            this.f17039V.end();
        }
        G g11 = this.f17057p;
        if (g11 != null) {
            g11.B(j11);
        }
        aVar.removeMessages(1);
        this.f17057p.A(false, false);
        aVar.sendEmptyMessageDelayed(1, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        k(true);
        if (!p(0, 0) && this.f17041a == 1) {
            Log.i("V9SuspendShutterButton", "handleTouchEventFromShutter hideStickyPaint", new Object[0]);
            this.f17057p.h();
            setVisibleState(0);
            setIsBack(2);
        }
        j0 j0Var3 = this.e;
        if (j0Var3 != null) {
            j0Var3.onSnapCancelOut();
        }
        if (z4 && this.d == 2) {
            G4.a.e("attr_suspend_shutter_out", "show_out", "slide", "none");
        } else if (!z4 && (this.d == -1 || e())) {
            G4.a.e("attr_suspend_shutter_out", "show_in", "slide", "none");
        }
        setAlreadyUp(true);
        if (this.e != null && !((Boolean) InterfaceC2898a.impl().map(new H0(9)).orElse(Boolean.FALSE)).booleanValue()) {
            Rect rect = new Rect();
            getLocalVisibleRect(rect);
            if (!rect.contains(x2, y10) || this.f17044c) {
                this.e.onSnapCancelOut();
            } else {
                this.f17058q = true;
                j();
                C3180a c3180a = this.f17042a0;
                float f11 = 3;
                Math.ceil(c3180a.e * f11);
                Math.ceil((c3180a.f27619f * f11) - 1);
                Z.a.i().getClass();
                this.e.onSnapClick();
            }
        }
        j();
        s();
        return true;
    }

    public final void c(int i10, boolean z4) {
        List listQ;
        Collection collectionO0;
        this.f17055n = false;
        if (!z4) {
            setVisibleState(2);
            s();
            return;
        }
        this.f17055n = o(i10);
        this.f17056o = (View) getParent();
        this.f17052k = getResources().getDimensionPixelSize(R.dimen.bex);
        i();
        int iH = Z.a.f().f21565j.h();
        if (this.f17055n && iH == -1) {
            iH = 2;
        }
        if (this.d == 0) {
            setIsBack(iH);
        }
        if (iH == 1) {
            Z.a.f().f21565j.k(-1);
            setIsBack(-1);
        }
        Log.d("V9SuspendShutterButton", "init  isBACK = " + this.d, new Object[0]);
        int i11 = this.d;
        if (i11 == -1) {
            setVisibleState(2);
            s();
            return;
        }
        if (i11 == 2) {
            C3180a c3180a = this.f17042a0;
            String position = Z.a.f().f21565j.i();
            c3180a.getClass();
            l.f(position, "position");
            if (!c3180a.b()) {
                float[] fArr = {-0.1f, -0.1f};
                if (position.length() != 0) {
                    Pattern patternCompile = Pattern.compile("x");
                    l.e(patternCompile, "compile(...)");
                    Cg.p.e0(0);
                    Matcher matcher = patternCompile.matcher(position);
                    if (matcher.find()) {
                        ArrayList arrayList = new ArrayList(10);
                        int iEnd = 0;
                        do {
                            arrayList.add(position.subSequence(iEnd, matcher.start()).toString());
                            iEnd = matcher.end();
                        } while (matcher.find());
                        arrayList.add(position.subSequence(iEnd, position.length()).toString());
                        listQ = arrayList;
                    } else {
                        listQ = Bg.l.q(position.toString());
                    }
                    if (listQ.isEmpty()) {
                        collectionO0 = Xe.w.f10168a;
                        String[] strArr = (String[]) collectionO0.toArray(new String[0]);
                        fArr[0] = Float.parseFloat(strArr[0]);
                        fArr[1] = Float.parseFloat(strArr[1]);
                    } else {
                        ListIterator listIterator = listQ.listIterator(listQ.size());
                        while (listIterator.hasPrevious()) {
                            if (((String) listIterator.previous()).length() != 0) {
                                collectionO0 = u.o0(listQ, listIterator.nextIndex() + 1);
                                break;
                            }
                        }
                        collectionO0 = Xe.w.f10168a;
                        String[] strArr2 = (String[]) collectionO0.toArray(new String[0]);
                        fArr[0] = Float.parseFloat(strArr2[0]);
                        fArr[1] = Float.parseFloat(strArr2[1]);
                    }
                }
                c3180a.e = fArr[0];
                c3180a.f27619f = fArr[1];
                if (!c3180a.b() && !this.f17055n) {
                    setIsBack(-1);
                    setVisibleState(2);
                    s();
                    return;
                }
            }
            this.f17043b0 = new b();
            getViewTreeObserver().addOnGlobalLayoutListener(this.f17043b0);
            if (this.f17041a != 0) {
                setVisibleState(0);
                s();
                if (getAlpha() != 1.0f) {
                    Log.d("V9SuspendShutterButton", "reset Alpha visible", new Object[0]);
                    setAlpha(1.0f);
                }
            }
            if (this.f17057p.f23658f.f22356o == 102) {
                return;
            }
            a aVar = this.f17046d0;
            if (aVar.hasMessages(1)) {
                return;
            }
            aVar.sendEmptyMessageDelayed(1, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }

    public final boolean d() {
        ValueAnimator valueAnimator = this.f17039V;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public final boolean e() {
        ValueAnimator valueAnimator = this.f17040W;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    public final boolean f(int i10, int i11) {
        if (this.f17044c) {
            return true;
        }
        int iJ = (int) C0535a3.j(i10, i11, this.f17047f, this.f17048g);
        if (iJ < this.f17064x || iJ >= this.f17063w) {
            return false;
        }
        this.f17044c = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i10, int i11) {
        boolean z4;
        boolean z7;
        int i12;
        int i13;
        boolean zP = p(0, 0);
        boolean zP2 = p(i10, i11);
        if (zP && !zP2) {
            setIsBack(2);
            this.f17057p.h();
            CameraSnapView cameraSnapView = (CameraSnapView) this.f17053l;
            cameraSnapView.f15986k0 = true;
            cameraSnapView.f15978g0.removeMessages(2);
            cameraSnapView.d.r(C3290b.U(), cameraSnapView.b, 0.0f, cameraSnapView.f15967W, true, false, true);
            z7 = true;
            z4 = false;
        } else if (zP2) {
            z7 = !zP;
            if (getAlpha() != 1.0f) {
                Log.d("V9SuspendShutterButton", "reset Alpha showPaint", new Object[0]);
                setAlpha(1.0f);
            }
            this.f17057p.p();
            if (!zP && this.d == 2) {
                this.f17057p.h();
            }
            z4 = z7;
        } else {
            z4 = false;
            z7 = false;
        }
        if (this.d == 2) {
            i12 = i10;
            i13 = i11;
        } else if (C3290b.U()) {
            i12 = i10;
            i13 = 0;
        } else if (!C3290b.Z()) {
            i13 = i11;
            i12 = 0;
        }
        if (z7 && !d()) {
            float f10 = z4 ? 0.9f : 1.0f;
            ValueAnimator valueAnimator = this.f17039V;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.f17057p.C(f10, false);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f17039V = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setInterpolator(new C3183d(this));
            this.f17039V.setDuration(400L).start();
        }
        q(i12, i13);
        if (z7) {
            return;
        }
        if (!this.f17055n) {
            Rect rectA = I.a(this);
            this.f17051j = rectA;
            float fAbs = Math.abs(this.f17049h - rectA.centerX());
            float fAbs2 = Math.abs(this.f17050i - this.f17051j.centerY());
            float fSqrt = (float) (Math.sqrt((fAbs2 * fAbs2) + (fAbs * fAbs)) / ((double) this.f17062u));
            this.f17057p.C(this.d == -1 ? (fSqrt * 0.2f) + 0.8f : 0.9f - ((1.0f - fSqrt) * 0.1f), true ^ d());
        }
        r();
    }

    @Override // q5.InterfaceC3182c
    public int getIsBack() {
        return this.d;
    }

    @Override // q5.InterfaceC3182c
    public View getParentView() {
        if (this.f17056o == null) {
            this.f17056o = (View) getParent();
        }
        return this.f17056o;
    }

    @Override // q5.InterfaceC3182c
    public boolean getSnapFromSuspendShutter() {
        return this.f17058q;
    }

    @Override // q5.InterfaceC3182c
    public int getSuspendShutterVisibility() {
        return this.f17041a;
    }

    public final void h(int i10, int i11) {
        if (f(i10, i11)) {
            a aVar = this.f17046d0;
            if (aVar.hasMessages(1)) {
                aVar.removeMessages(1);
            }
            if (this.f17057p.f23658f.f22356o == 102) {
                aVar.sendEmptyMessage(3);
            }
            Rect rect = this.f17051j;
            n(i10 + rect.left, i11 + rect.top);
            this.f17051j = I.a(this);
        }
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void i() {
        int i10;
        Rect rect;
        int i11 = C3294f.i();
        if (C3294f.t()) {
            rect = C3294f.d(((Activity) getContext()).getDisplay());
            i10 = 0;
        } else {
            i10 = i11;
            rect = null;
        }
        if (rect == null) {
            rect = new Rect();
        }
        Rect rect2 = new Rect(0, ((Camera) getContext()).isInMultiWindowMode() ? C3294f.m() : 0, C3294f.f28101g, C3294f.f28100f);
        Rect rect3 = new Rect(rect2);
        rect3.inset(0, 0, 0, i10);
        C3180a c3180a = this.f17042a0;
        c3180a.getClass();
        Rect rect4 = c3180a.f27618c;
        rect4.set(rect2);
        Rect rect5 = c3180a.b;
        rect5.set(rect3);
        Rect rect6 = c3180a.f27617a;
        rect6.set(rect);
        Log.d("PositionTransformer", "reInitBonds: " + rect4 + " | " + rect5 + " | " + rect6, new Object[0]);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        invalidate();
    }

    public final void j() {
        if (this.f17041a == 1) {
            return;
        }
        int iF = (C3290b.S() || C3290b.Z()) ? 0 : C3294f.f((Activity) getContext());
        C3180a c3180a = this.f17042a0;
        float x2 = this.f17056o.getX();
        float y10 = this.f17056o.getY();
        Rect rect = c3180a.f27618c;
        if (iF == 0) {
            c3180a.f27621h = x2;
            c3180a.f27622i = y10;
        } else if (iF == 90) {
            c3180a.f27621h = (rect.height() - y10) - c3180a.f27620g;
            c3180a.f27622i = x2;
        } else if (iF == 180) {
            float fWidth = (rect.width() - x2) - c3180a.f27620g;
            c3180a.f27621h = fWidth;
            c3180a.f27622i = (rect.height() - y10) - c3180a.f27620g;
        } else if (iF == 270) {
            c3180a.f27621h = y10;
            c3180a.f27622i = (rect.width() - x2) - c3180a.f27620g;
        }
        c3180a.e = c3180a.f27621h / ((iF == 0 || iF == 180) ? rect.width() : rect.height());
        c3180a.f27619f = c3180a.f27622i / ((iF == 0 || iF == 180) ? rect.height() : rect.width());
        m();
    }

    public final void k(boolean z4) {
        boolean zP = p(0, 0);
        Log.d("V9SuspendShutterButton", "resetPositionToFixedShutter: nearShutter:" + zP + ", needAnim: " + z4 + ", moving: " + this.f17044c, new Object[0]);
        if (zP && this.f17044c) {
            if (e()) {
                this.f17040W.cancel();
            }
            if (!z4) {
                g(this.f17049h - this.f17051j.centerX(), this.f17050i - this.f17051j.centerY());
                l();
                s();
                m();
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f17040W = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setInterpolator(new c());
            this.f17040W.addListener(new d());
            this.f17040W.setDuration(100L).start();
        }
    }

    public final void l() {
        InterfaceC3181b interfaceC3181b = this.f17053l;
        if (interfaceC3181b == null || !((CameraSnapView) interfaceC3181b).isShown()) {
            if (this.f17055n) {
                this.f17042a0.d();
            }
            setVisibleState(0);
        } else {
            this.f17063w = 0;
            this.f17044c = false;
            setVisibleState(2);
            this.f17042a0.d();
            setIsBack(-1);
        }
    }

    public final void m() {
        if (Z.a.f().O() && this.d != 0 && this.f17042a0.b()) {
            Log.d("V9SuspendShutterButton", "write SuspendShutter isBack = " + this.d, new Object[0]);
            Z.a.f().f21565j.k(this.d);
            C3180a c3180a = this.f17042a0;
            Z.a.f().f21565j.l(c3180a.e + "x" + c3180a.f27619f);
        }
    }

    public final void n(int i10, int i11) {
        Point point = new Point(i10, i11);
        C3180a c3180a = this.f17042a0;
        int borderCompensate = getBorderCompensate();
        c3180a.getClass();
        int i12 = c3180a.f27620g - borderCompensate;
        int i13 = point.x;
        int i14 = point.y;
        Rect rect = new Rect(i13, i14, i13 + i12, i12 + i14);
        Rect rect2 = c3180a.b;
        if (!rect2.contains(rect)) {
            int i15 = rect.right;
            int i16 = rect2.right;
            if (i15 > i16) {
                rect.offset(i16 - i15, 0);
            }
            int i17 = rect.left;
            int i18 = rect2.left;
            if (i17 < i18) {
                rect.offset(i18 - i17, 0);
            }
            int i19 = rect.top;
            int i20 = rect2.top;
            if (i19 < i20) {
                rect.offset(0, i20 - i19);
            }
            int i21 = rect.bottom;
            int i22 = rect2.bottom;
            if (i21 > i22) {
                rect.offset(0, i22 - i21);
            }
            Log.d("PositionTransformer", "correctInitialPosition: viewBound " + rect + " || moveBound " + rect2, new Object[0]);
        }
        Rect rect3 = c3180a.f27617a;
        if (Rect.intersects(rect3, rect)) {
            char c6 = (rect3.centerX() >= rect2.centerX() || rect3.centerY() >= rect2.centerY()) ? (rect3.centerX() <= rect2.centerX() || rect3.centerY() >= rect2.centerY()) ? (rect3.centerX() >= rect2.centerX() || rect3.centerY() <= rect2.centerY()) ? (rect3.centerX() <= rect2.centerX() || rect3.centerY() <= rect2.centerY()) ? (char) 0 : 'U' : 'S' : '5' : '3';
            if (c6 == '3') {
                C3180a.c(rect, rect3, 85);
            } else if (c6 == '5') {
                C3180a.c(rect, rect3, 83);
            } else if (c6 == 'S') {
                C3180a.c(rect, rect3, 53);
            } else if (c6 == 'U') {
                C3180a.c(rect, rect3, 51);
            }
            Log.d("PositionTransformer", "correctInitialPosition: viewBound " + rect + " || excludeBound " + rect3, new Object[0]);
        }
        int i23 = rect.left;
        point.x = i23;
        point.y = rect.top;
        this.f17056o.setX(i23);
        this.f17056o.setY(point.y);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        G g2 = this.f17057p;
        if (g2 != null) {
            g2.b();
            this.f17057p.setCallback(null);
        }
        if (this.f17043b0 != null) {
            getViewTreeObserver().removeOnGlobalLayoutListener(this.f17043b0);
        }
        this.f17046d0.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        G g2 = this.f17057p;
        if (g2 != null) {
            g2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (View.MeasureSpec.getMode(i10) != 1073741824) {
            super.onMeasure(i10, i11);
            return;
        }
        this.f17060s = View.MeasureSpec.getSize(i10);
        this.f17061t = View.MeasureSpec.getSize(i11);
        this.f17062u = (int) (Math.min(this.f17060s, r4) * 0.8203f);
        setMeasuredDimension(this.f17060s, this.f17061t);
        C3180a c3180a = this.f17042a0;
        int i12 = this.f17060s;
        int i13 = this.f17061t;
        c3180a.f27620g = i12;
        G g2 = this.f17057p;
        if (g2 != null) {
            float f10 = i12;
            float f11 = i13;
            float f12 = f10 / 2.0f;
            float f13 = f11 / 2.0f;
            float fMin = Math.min(f10, f11) / 2.0f;
            g2.f23657c.g(f12, f13, fMin);
            g2.d.g(f12, f13, fMin);
            g2.e.g(f12, f13, fMin);
            g2.f23658f.g(f12, f13, fMin);
            g2.f23640Z.g(f12, f13, fMin);
            g2.f23641a0.g(f12, f13, fMin);
            g2.f23642b0.g(f12, f13, fMin);
            g2.f23643c0.g(f12, f13, fMin);
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return b(motionEvent, false);
    }

    public final boolean p(int i10, int i11) {
        Rect rectA = I.a(this);
        this.f17051j = rectA;
        int iAbs = Math.abs((this.f17049h - rectA.centerX()) - i10);
        int iAbs2 = Math.abs((this.f17050i - this.f17051j.centerY()) - i11);
        int i12 = this.f17062u;
        if (iAbs <= i12 && iAbs2 <= i12) {
            double d10 = iAbs;
            double d11 = iAbs2;
            if (Math.sqrt((d11 * d11) + (d10 * d10)) < this.f17062u) {
                return true;
            }
        }
        return false;
    }

    public final void q(int i10, int i11) {
        if (d()) {
            this.f17065y.set((int) (getX() + i10), (int) (getY() + i11));
        } else {
            h(i10, i11);
        }
    }

    public final void r() {
        int iCenterX = this.f17049h - this.f17051j.centerX();
        int iCenterY = this.f17050i - this.f17051j.centerY();
        float fClamp = (MathUtils.clamp(((CameraSnapView) this.f17053l).d.d.f22348g * 0.95f, 0.0f, 1.0f) * this.f17060s) / 2.0f;
        C2882b c2882b = ((CameraSnapView) this.f17053l).d;
        float f10 = (C3290b.U() ? c2882b.f23657c.f22366y : c2882b.f23657c.f22367z) - (r4.b / 2.0f);
        if (C3290b.U()) {
            iCenterX = (int) (iCenterX + f10);
        } else {
            iCenterY = (int) (iCenterY + f10);
        }
        this.f17057p.o(fClamp, iCenterX, iCenterY);
    }

    public final void s() {
        int i10 = this.f17041a;
        if (i10 == 0) {
            setRelateVisible(0);
        } else {
            if (i10 != 2) {
                return;
            }
            setRelateVisible(4);
        }
    }

    public void setEnableControls(boolean z4) {
        Log.d("V9SuspendShutterButton", O.b("setEnableControls=", z4), new Object[0]);
        this.f17059r = z4;
    }

    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public void setIsBack(int i10) {
        Log.d("V9SuspendShutterButton", C0644w3.i("setIsBack: ", i10), new Object[0]);
        this.d = i10;
    }

    @Override // q5.InterfaceC3182c
    public void setParameters(v0 v0Var) {
        boolean zO = o(v0Var.f21978a);
        this.f17055n = zO;
        G g2 = this.f17057p;
        if (g2 != null) {
            g2.f23650j0 = zO;
            g2.f23657c.d();
            g2.d.d();
            g2.f23658f.d();
            g2.f23640Z.d();
            g2.f23641a0.d();
            g2.f23642b0.d();
            this.f17057p.j(v0Var);
            invalidate();
            return;
        }
        Context context = getContext();
        G g10 = new G(context);
        g10.f23649i0 = 255;
        g10.f23657c = new r(context);
        g10.d = new w(context);
        g10.f23658f = new p(context);
        g10.f23640Z = new r(context);
        g10.f23641a0 = new r(context);
        g10.f23642b0 = new r(context);
        g10.f23643c0 = new l5.C(context);
        this.f17057p = g10;
        g10.setCallback(this);
        G g11 = this.f17057p;
        g11.f23650j0 = this.f17055n;
        boolean z4 = C3593b.f29847h;
        g11.f23646f0 = C3593b.C0436b.f29857a.e.Z6();
        this.f17057p.j(v0Var);
    }

    @Override // q5.InterfaceC3182c
    public void setSnapAnimateListener(InterfaceC3181b interfaceC3181b) {
        this.f17053l = interfaceC3181b;
    }

    @Override // q5.InterfaceC3182c
    public void setSuspendShutterSnapListener(j0 j0Var) {
        this.e = j0Var;
    }

    @Override // q5.InterfaceC3182c
    public void setSuspendShutterVisibility(int i10) {
        setVisibleState(i10);
        s();
        invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getSuspendShutterAnimateDrawable()Landroid/graphics/drawable/Drawable; */
    @Override // q5.InterfaceC3182c
    public G getSuspendShutterAnimateDrawable() {
        return this.f17057p;
    }
}
