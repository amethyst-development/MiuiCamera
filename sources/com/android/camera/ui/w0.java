package com.android.camera.ui;

import A.C0586l;
import A.C0598n1;
import A.C0611q;
import A3.Q1;
import V3.D0;
import V3.InterfaceC1064d;
import V3.InterfaceC1087o0;
import V3.InterfaceC1108z0;
import V3.j1;
import android.app.Activity;
import android.graphics.Point;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.C1505i;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Optional;
import s0.C3290b;
import s0.C3294f;
import s5.c;
import s5.i;

/* JADX INFO: loaded from: classes2.dex */
public final class w0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final HashMap f17081q = new HashMap();
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17083c;
    public final int d;
    public final e e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f17084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s5.i f17085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f17086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.android.camera.module.J f17087i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f17090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f17091m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public VelocityTracker f17093o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17082a = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17088j = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f17092n = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f17094p = -1;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Point f17095a = new Point();

        public a() {
        }
    }

    public class b extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f17096a;

        public b() {
        }

        public final boolean a() {
            com.android.camera.module.J j10;
            if (!com.android.camera.data.data.h.B0() || (j10 = w0.this.f17087i) == null) {
                return true;
            }
            if (j10.getModuleIndex() == 253) {
                return false;
            }
            return !((Boolean) Z.a.f().t(e0.p.class).map(new Za.a(r4, 3)).orElse(Boolean.FALSE)).booleanValue();
        }

        public final boolean b() {
            w0 w0Var = w0.this;
            if (w0.a(w0Var)) {
                if (w0Var.f17087i.getUserEventMgr().isReceiveDoubleTap()) {
                    Log.d("CameraGestureRecognizer", "isReceiveDoubleTap true", new Object[0]);
                    return true;
                }
                if (((Boolean) InterfaceC1087o0.impl().map(new C0586l(13)).orElse(Boolean.FALSE)).booleanValue()) {
                    Log.d("CameraGestureRecognizer", "isEffectViewVisible true", new Object[0]);
                    return true;
                }
            }
            Log.d("CameraGestureRecognizer", "needWaitSingleTapConfirmed = false", new Object[0]);
            return false;
        }

        public final boolean c(MotionEvent motionEvent) {
            if (a()) {
                Log.d("CameraGestureRecognizer", "slideMoreModePopup: gesture ignored because disabled!", new Object[0]);
                return false;
            }
            Optional<U> map = j1.impl().map(new C0598n1(0));
            Boolean bool = Boolean.FALSE;
            if (!((Boolean) map.orElse(bool)).booleanValue()) {
                return ((Boolean) V3.B.impl().map(new x0(motionEvent, 0)).orElse(bool)).booleanValue();
            }
            Log.d("CameraGestureRecognizer", "slideMoreModePopup: gesture ignored because top menu is showing!", new Object[0]);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onDoubleTap(@NonNull MotionEvent motionEvent) {
            w0 w0Var = w0.this;
            com.android.camera.module.J j10 = w0Var.f17087i;
            if (j10 == null) {
                return false;
            }
            if (!this.f17096a || j10.isDoingAction() || !((Boolean) InterfaceC1087o0.impl().map(new C0586l(13)).orElse(Boolean.FALSE)).booleanValue() || !C3290b.p(((f0.u0) Z.a.i().v(f0.u0.class)).b()).contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                w0Var.f17087i.getUserEventMgr().onDoubleTap(motionEvent);
                return false;
            }
            EffectController.q().O(EffectController.q().f12956y.d == 0 ? 1 : 0);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(@NonNull MotionEvent motionEvent) {
            Log.d("CameraGestureRecognizer", "onDown: x = " + motionEvent.getRawX() + " y = " + motionEvent.getRawY(), new Object[0]);
            c(motionEvent);
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final void onLongPress(@NonNull MotionEvent motionEvent) {
            Log.v("CameraGestureRecognizer", "onLongPress");
            w0 w0Var = w0.this;
            if (w0.a(w0Var) && w0Var.f17087i.getCameraManager().i0()) {
                w0Var.f17087i.getUserEventMgr().onLongPress(motionEvent.getX(), motionEvent.getY());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x014f  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0152  */
        /* JADX WARN: Removed duplicated region for block: B:89:0x022a  */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean onScroll(MotionEvent motionEvent, @NonNull MotionEvent motionEvent2, float f10, float f11) {
            boolean zBooleanValue;
            boolean z4;
            w0 w0Var = w0.this;
            if (w0Var.f17089k || w0Var.f17083c || com.android.camera.data.data.v.e0() || w0Var.f17082a % 100 == 7 || motionEvent.getY() <= C3294f.m()) {
                return false;
            }
            if (C3290b.S() && motionEvent.getY() <= C3290b.p(0).top) {
                return false;
            }
            if (C3290b.S() || C3290b.L()) {
                if (motionEvent.getX() >= Eg.V.e() && motionEvent.getX() <= C3294f.f28101g - r1) {
                    Log.d("CameraGestureRecognizer", "onScroll: " + motionEvent.getX() + "|" + motionEvent.getY() + "|" + motionEvent2.getX() + "|" + motionEvent2.getY() + "|distanceX:" + f10 + "|distanceY:" + f11, new Object[0]);
                    w0Var.f17090l = motionEvent2.getRawX() - motionEvent.getRawX();
                    w0Var.f17091m = motionEvent2.getRawY() - motionEvent.getRawY();
                    VelocityTracker velocityTracker = w0Var.f17093o;
                    if (velocityTracker != null) {
                        velocityTracker.computeCurrentVelocity(1);
                    }
                    int iB = C3294f.b(18.181818f);
                    float fB = C3294f.b(18.181818f);
                    if (Math.abs(w0Var.f17091m) < fB && Math.abs(w0Var.f17090l) < iB) {
                        return false;
                    }
                    if (c(motionEvent2)) {
                        return true;
                    }
                    float f12 = w0Var.f17091m;
                    if (f12 == 0.0f || Math.abs(f12) <= fB || C3290b.Y()) {
                        zBooleanValue = false;
                        if (zBooleanValue) {
                            w0Var.f17083c = true;
                            return true;
                        }
                        float f13 = w0Var.f17091m;
                        if ((f13 == 0.0f || Math.abs(f13) <= fB || a()) ? false : ((Boolean) V3.B.impl().map(new Q1(this, motionEvent)).orElse(Boolean.FALSE)).booleanValue()) {
                            w0Var.f17083c = true;
                            return true;
                        }
                        float f14 = w0Var.f17090l;
                        if (f14 == 0.0f || Math.abs(f14) <= iB || motionEvent.getRawY() > C3294f.f28100f - C3290b.j() || Math.abs(w0Var.f17091m) > Math.abs(w0Var.f17090l)) {
                            z4 = false;
                            if (z4) {
                                w0Var.f17083c = true;
                                return true;
                            }
                        } else {
                            Optional<U> map = D0.impl().map(new C0598n1(19));
                            Boolean bool = Boolean.FALSE;
                            if (((Boolean) map.orElse(bool)).booleanValue()) {
                                Log.w("CameraGestureRecognizer", "changeMode: gesture ignored because more mode popup isn't shrunken!", new Object[0]);
                            } else {
                                VelocityTracker velocityTracker2 = w0Var.f17093o;
                                if (velocityTracker2 == null || Math.abs(velocityTracker2.getXVelocity()) >= 1.0f) {
                                    if (((Boolean) InterfaceC1108z0.impl().map(new C1505i(this, 1)).orElse(bool)).booleanValue()) {
                                        LogU.i("CameraGestureRecognizer", "changeMode from scroll, mDistanceX = " + w0Var.f17090l);
                                        z4 = true;
                                    }
                                    if (z4) {
                                    }
                                } else {
                                    Log.w("CameraGestureRecognizer", "changeMode: gesture ignored because scroll velocity is slow!", new Object[0]);
                                }
                            }
                            z4 = false;
                            if (z4) {
                            }
                        }
                    } else {
                        Optional<U> map2 = D0.impl().map(new C0611q(20));
                        Boolean bool2 = Boolean.FALSE;
                        if (((Boolean) map2.orElse(bool2)).booleanValue()) {
                            Log.w("CameraGestureRecognizer", "showOrHideTopMenu: gesture ignored because more mode popup isn't shrunken!", new Object[0]);
                            zBooleanValue = false;
                            if (zBooleanValue) {
                            }
                        } else {
                            zBooleanValue = ((Boolean) V3.B.impl().map(new y0(0, this, motionEvent)).orElse(bool2)).booleanValue();
                            if (zBooleanValue) {
                            }
                        }
                    }
                }
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(@NonNull MotionEvent motionEvent) {
            if (!this.f17096a || !b()) {
                return false;
            }
            w0 w0Var = w0.this;
            if (!w0.a(w0Var)) {
                return false;
            }
            w0Var.f17087i.getUserEventMgr().onSingleTapUp((int) motionEvent.getX(), (int) motionEvent.getY(), false);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(@NonNull MotionEvent motionEvent) {
            LogU.i("CameraGestureRecognizer", "onSingleTapUp");
            this.f17096a = false;
            j1 j1VarA = j1.a();
            if (j1VarA != null && j1VarA.isShowing()) {
                LogU.i("CameraGestureRecognizer", "onSingleTapUp hide TopMenu");
                j1VarA.dismiss(2, 6);
                return true;
            }
            if (b()) {
                this.f17096a = true;
                return false;
            }
            w0 w0Var = w0.this;
            if (!w0.a(w0Var)) {
                return false;
            }
            w0Var.f17087i.getUserEventMgr().onSingleTapUp((int) motionEvent.getX(), (int) motionEvent.getY(), false);
            return true;
        }
    }

    public static class c extends s5.c {
    }

    public static class d extends c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<w0> f17097a;
        public boolean b;

        public d(w0 w0Var) {
            this.f17097a = new WeakReference<>(w0Var);
        }

        public final void a() {
            w0 w0Var = this.f17097a.get();
            if (w0Var == null) {
                Log.w("MyScaleListener", "onScaleEnd: recognizer released, returning.", new Object[0]);
                return;
            }
            if (this.b) {
                this.b = false;
                Optional.ofNullable(w0Var.f17087i).ifPresent(new C1527n(10));
            }
            if (w0Var.c()) {
                w0Var.f17087i.getUserEventMgr().onScaleEnd();
            }
        }
    }

    public static class e extends GestureDetector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f17098a;

        @Override // android.view.GestureDetector
        public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
            b bVar;
            if (motionEvent.getAction() == 1 && (bVar = this.f17098a) != null) {
                Log.d("CameraGestureRecognizer", "onUp: x = " + motionEvent.getRawX() + " y = " + motionEvent.getRawY(), new Object[0]);
                bVar.c(motionEvent);
            }
            return super.onTouchEvent(motionEvent);
        }
    }

    public w0(Activity activity) {
        WeakReference weakReference = new WeakReference(activity);
        this.d = ViewConfiguration.get(activity).getScaledTouchSlop() * ViewConfiguration.get(activity).getScaledTouchSlop();
        b bVar = new b();
        e eVar = new e(activity, bVar, null, true);
        eVar.f17098a = bVar;
        this.e = eVar;
        this.f17084f = new c((Activity) weakReference.get(), new d(this));
        this.f17085g = new s5.i((Activity) weakReference.get(), new i.a());
        this.f17086h = new a();
    }

    public static boolean a(w0 w0Var) {
        w0Var.getClass();
        boolean z4 = w0Var.f17082a % 100 == 0;
        boolean zC = w0Var.c();
        Log.d("CameraGestureRecognizer", A.M.f("couldNotifyGesture isGestureDetect=", ", isModuleAlive=", z4, zC), new Object[0]);
        return z4 && zC;
    }

    @NonNull
    public static synchronized w0 b(@NonNull Activity activity) {
        int iHashCode;
        HashMap map;
        try {
            iHashCode = activity.hashCode();
            map = f17081q;
            if (!map.containsKey(Integer.valueOf(iHashCode))) {
                w0 w0Var = new w0(activity);
                Log.d("V6GestureRecognizer", "put " + iHashCode, new Object[0]);
                map.put(Integer.valueOf(iHashCode), w0Var);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (w0) map.get(Integer.valueOf(iHashCode));
    }

    public final boolean c() {
        com.android.camera.module.J j10 = this.f17087i;
        return (j10 == null || !j10.getModuleState().isCreated() || this.f17087i.getModuleState().isDeparted()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(@NonNull MotionEvent motionEvent) {
        InterfaceC1064d interfaceC1064dA;
        boolean z4;
        int i10;
        float x2;
        float x6;
        float y10;
        float y11;
        w0 w0Var;
        w0 w0Var2;
        boolean zOnScale;
        int i11;
        boolean zOnScaleBegin;
        if (this.f17093o == null) {
            this.f17093o = VelocityTracker.obtain();
        }
        this.f17093o.addMovement(motionEvent);
        Log.v("CameraGestureRecognizer", "onTouchEvent mGesture=" + this.f17082a + " action=" + motionEvent.getAction());
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            this.f17082a = 0;
        }
        if (this.f17085g.onTouchEvent(motionEvent)) {
            return true;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.b = true;
            this.f17089k = false;
            this.f17092n = true;
            Log.d("CameraGestureRecognizer", "setGestureDetectorEnable: true", new Object[0]);
        } else {
            if (!this.b) {
                return false;
            }
            if (motionEvent.getActionMasked() == 3 || motionEvent.getActionMasked() == 1) {
                this.b = false;
            } else if (!this.f17089k && motionEvent.getPointerCount() > 1) {
                this.f17089k = true;
            }
        }
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            this.f17083c = false;
            this.f17090l = 0.0f;
            this.f17091m = 0.0f;
        }
        Log.v("CameraGestureRecognizer", "set to detector");
        if (this.f17088j) {
            c cVar = this.f17084f;
            cVar.getClass();
            motionEvent.getEventTime();
            int actionMasked = motionEvent.getActionMasked();
            int pointerCount = motionEvent.getPointerCount();
            boolean z7 = actionMasked == 1 || actionMasked == 3;
            d dVar = cVar.f28262a;
            if (actionMasked == 0 || z7) {
                if (cVar.f28265g) {
                    dVar.a();
                    cVar.f28265g = false;
                    cVar.f28264f = 0.0f;
                }
                if (!z7) {
                    boolean z10 = actionMasked == 0 || actionMasked == 6 || actionMasked == 5;
                    boolean z11 = actionMasked == 6;
                    int actionIndex = z11 ? motionEvent.getActionIndex() : -1;
                    int i12 = z11 ? pointerCount - 1 : pointerCount;
                    float x10 = 0.0f;
                    float y12 = 0.0f;
                    for (int i13 = 0; i13 < pointerCount; i13++) {
                        if (actionIndex != i13) {
                            x10 = motionEvent.getX(i13) + x10;
                            y12 = motionEvent.getY(i13) + y12;
                        }
                    }
                    float f10 = i12;
                    float f11 = x10 / f10;
                    float f12 = y12 / f10;
                    float fAbs = 0.0f;
                    float fAbs2 = 0.0f;
                    for (int i14 = 0; i14 < pointerCount; i14++) {
                        if (actionIndex != i14) {
                            fAbs = Math.abs(motionEvent.getX(i14) - f11) + fAbs;
                            fAbs2 = Math.abs(motionEvent.getY(i14) - f12) + fAbs2;
                        }
                    }
                    float f13 = fAbs2 / f10;
                    float f14 = (fAbs / f10) * 2.0f;
                    boolean z12 = z10;
                    float fHypot = (float) Math.hypot(f14, 2.0f * f13);
                    boolean z13 = cVar.f28265g;
                    cVar.b = f11;
                    cVar.f28263c = f12;
                    if (z13 && z12) {
                        dVar.a();
                        cVar.f28265g = false;
                        cVar.f28264f = fHypot;
                    }
                    if (z12) {
                        cVar.d = fHypot;
                        cVar.e = fHypot;
                        cVar.f28264f = fHypot;
                    }
                    boolean z14 = cVar.f28265g;
                    WeakReference<w0> weakReference = dVar.f17097a;
                    if (!z14 && fHypot >= 0 && (z13 || Math.abs(fHypot - cVar.f28264f) > cVar.f28266h)) {
                        cVar.d = fHypot;
                        cVar.e = fHypot;
                        w0 w0Var3 = weakReference.get();
                        if (w0Var3 == null || !w0Var3.c() || w0Var3.f17087i.getUserEventMgr().isIgnoreTouchEvent()) {
                            zOnScaleBegin = false;
                        } else {
                            dVar.b = false;
                            zOnScaleBegin = w0Var3.f17087i.getUserEventMgr().onScaleBegin(cVar.b, cVar.f28263c);
                        }
                        cVar.f28265g = zOnScaleBegin;
                    }
                    if (actionMasked == 2) {
                        cVar.d = fHypot;
                        if (cVar.f28265g) {
                            w0 w0Var4 = weakReference.get();
                            if (w0Var4 == null || !w0Var4.c()) {
                                zOnScale = false;
                            } else {
                                if (a(w0Var4)) {
                                    i11 = 100;
                                } else {
                                    i11 = 100;
                                    if (w0Var4.f17082a % 100 == 9) {
                                    }
                                }
                                w0Var4.f17082a = androidx.constraintlayout.core.a.e(w0Var4.f17082a, i11, i11, 9);
                                zOnScale = w0Var4.f17087i.getUserEventMgr().onScale(cVar);
                                if (!dVar.b) {
                                    dVar.b = zOnScale;
                                }
                            }
                        } else {
                            zOnScale = true;
                        }
                        if (zOnScale) {
                            cVar.e = cVar.d;
                        }
                    }
                    if (pointerCount == 2 && actionMasked == 5 && (w0Var2 = weakReference.get()) != null && w0Var2.c()) {
                        w0Var2.f17087i.getUserEventMgr().onDoublePointDown();
                    }
                    if (pointerCount == 2 && actionMasked == 6 && (w0Var = weakReference.get()) != null && w0Var.c()) {
                        w0Var.f17087i.getUserEventMgr().onDoublePointUp();
                    }
                }
            }
        }
        a aVar = this.f17086h;
        aVar.getClass();
        int action = motionEvent.getAction() & 255;
        Point point = aVar.f17095a;
        if (action != 0) {
            w0 w0Var5 = w0.this;
            if (action == 2) {
                Log.v("GESTURE_", "CameraGestureDetector ACTION_MOVE mGesture=" + w0Var5.f17082a);
                if (w0Var5.f17082a / 100 == 0) {
                    int i15 = point.x;
                    int i16 = point.y;
                    int x11 = (int) motionEvent.getX();
                    int y13 = (int) motionEvent.getY();
                    Point point2 = new Point();
                    point2.x = i15 - x11;
                    point2.y = i16 - y13;
                    StringBuilder sb2 = new StringBuilder("mGesture=");
                    sb2.append(w0Var5.f17082a);
                    sb2.append(" orientation=");
                    sb2.append(Math.abs(point2.x) > Math.abs(point2.y) ? "h" : "v");
                    sb2.append(" dx=");
                    sb2.append(point2.x);
                    sb2.append(" dy=");
                    sb2.append(point2.y);
                    Log.v("CameraGestureRecognizer", sb2.toString());
                    int i17 = point2.x;
                    int i18 = point2.y;
                    if (w0Var5.d <= (i18 * i18) + (i17 * i17)) {
                        w0Var5.f17082a += Math.abs(i17) > Math.abs(point2.y) ? 100 : 200;
                    }
                }
                Log.v("GESTURE_", "CameraGestureDetector ACTION_MOVE end mGesture=" + w0Var5.f17082a);
            } else if (action == 6 && motionEvent.getPointerCount() == 2 && a(w0Var5)) {
                if (motionEvent.getX(0) < motionEvent.getX(1)) {
                    x2 = motionEvent.getX(0);
                    x6 = motionEvent.getX(1);
                } else {
                    x2 = motionEvent.getX(1);
                    x6 = motionEvent.getX(0);
                }
                if (motionEvent.getY(0) < motionEvent.getY(1)) {
                    y10 = motionEvent.getY(0);
                    y11 = motionEvent.getY(1);
                } else {
                    y10 = motionEvent.getY(1);
                    y11 = motionEvent.getY(0);
                }
                if (a(w0Var5)) {
                    w0Var5.f17082a += 10;
                    w0Var5.f17087i.getUserEventMgr().onGestureTrack(new RectF(x2, y10, x6, y11), true);
                }
            }
        } else {
            point.set((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        InterfaceC1087o0 interfaceC1087o0A = InterfaceC1087o0.a();
        if (interfaceC1087o0A != null) {
            if (interfaceC1087o0A.E7()) {
                interfaceC1087o0A.ff(motionEvent, R.id.v6_effect_crop_view);
                if (interfaceC1087o0A.ec()) {
                    int i19 = this.f17082a;
                    if (i19 % 100 == 0) {
                        this.f17082a = i19 + 6;
                    }
                } else {
                    if (!interfaceC1087o0A.ec()) {
                        int i20 = this.f17082a;
                        if (i20 % 100 == 6) {
                            this.f17082a = (i20 / 100) * 100;
                        }
                    }
                    if (interfaceC1087o0A.g3(2)) {
                        boolean zIf = interfaceC1087o0A.If(false);
                        interfaceC1087o0A.ff(motionEvent, R.id.v6_focus_view);
                        if (interfaceC1087o0A.If(false)) {
                            int i21 = this.f17082a;
                            if (i21 % 100 == 0) {
                                this.f17082a = i21 + 7;
                            }
                        } else if (!zIf) {
                            int i22 = this.f17082a;
                            if (i22 % 100 == 7) {
                                this.f17082a = (i22 / 100) * 100;
                            }
                        }
                    }
                }
            } else if (interfaceC1087o0A.g3(2)) {
            }
        }
        if ((motionEvent.getPointerCount() > 1 || this.f17094p > 0) && (interfaceC1064dA = InterfaceC1064d.a()) != null) {
            int actionIndex2 = motionEvent.getActionIndex();
            int pointerId = motionEvent.getPointerId(actionIndex2);
            int actionMasked2 = motionEvent.getActionMasked();
            if (actionMasked2 == 1) {
                int i23 = this.f17094p;
                actionIndex2 = pointerId != i23 ? -1 : motionEvent.findPointerIndex(i23);
                if (actionIndex2 != -1) {
                    this.f17094p = interfaceC1064dA.Y9(motionEvent.getActionMasked(), pointerId, (int) motionEvent.getX(actionIndex2), (int) motionEvent.getY(actionIndex2));
                }
            } else {
                if (actionMasked2 == 2) {
                    int i24 = this.f17094p;
                    if (i24 > 0) {
                        actionIndex2 = motionEvent.findPointerIndex(i24);
                        pointerId = this.f17094p;
                    }
                } else if (actionMasked2 != 5) {
                    if (actionMasked2 == 6) {
                    }
                } else if (this.f17094p > 0) {
                }
                if (actionIndex2 != -1) {
                }
            }
        }
        if (this.f17092n) {
            this.e.onTouchEvent(motionEvent);
        }
        if (this.f17082a % 100 == 0) {
            i10 = 1;
            z4 = true;
        } else {
            z4 = false;
            i10 = 1;
        }
        boolean z15 = !z4;
        if (motionEvent.getAction() == i10 || motionEvent.getAction() == 3) {
            this.f17082a = 0;
            this.f17089k = false;
            this.f17083c = false;
            this.f17090l = 0.0f;
            this.f17091m = 0.0f;
        }
        return z15;
    }
}
