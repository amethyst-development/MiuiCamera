package com.android.camera.ui;

import A.C0592m0;
import A.C0644w3;
import A.J0;
import A3.C0737w0;
import A3.D0;
import P5.C0998h;
import S3.g;
import V3.InterfaceC1073h0;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.R0;
import a4.InterfaceC1160a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.Range;
import android.util.Rational;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.internal.view.SupportMenu;
import androidx.core.math.MathUtils;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2290C;
import i5.C2756a;
import i5.C2758c;
import io.reactivex.Scheduler;
import j6.C2797b;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Optional;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FocusView extends View implements InterfaceC1593y {

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public static final int f16219M0 = C3294f.b(3.0f);

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f16220A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f16221B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public boolean f16222C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public boolean f16223D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public ValueAnimator f16224E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final boolean f16225F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public float f16226G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public final Paint f16227H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public final int f16228I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public final int f16229J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final a f16230K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public boolean f16231L0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public float f16232V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f16233W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16234a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f16235a0;
    public int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f16236b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16237c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f16238c0;
    public int d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f16239d0;
    public int e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f16240e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16241f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f16242f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16243g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f16244g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f16245h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f16246h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f16247i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final GestureDetector f16248i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f16249j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public C1592x f16250j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f16251k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public C1592x f16252k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f16253l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f16254l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16255m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f16256m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16257n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f16258n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f16259o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f16260o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16261p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f16262p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f16263q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public BaseModule f16264q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Camera f16265r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f16266r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f16267s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f16268s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f16269t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f16270t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f16271u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f16272u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final i5.z f16273v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f16274w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final C2758c f16275w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f16276x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final i5.y f16277x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f16278y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final i5.e f16279y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f16280z0;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            StringBuilder sb2 = new StringBuilder("msg=");
            sb2.append(message.what);
            sb2.append(" ");
            sb2.append(FocusView.this.f16250j0 != null);
            Log.d("FocusView", sb2.toString(), new Object[0]);
            FocusView focusView = FocusView.this;
            if (focusView.f16250j0 == null) {
            }
            switch (message.what) {
                case 4:
                    if (focusView.f16234a == 2) {
                        sendEmptyMessage(5);
                    } else {
                        focusView.c();
                    }
                    break;
                case 5:
                    if (focusView.f16263q) {
                        FocusView focusView2 = FocusView.this;
                        if (focusView2.f16246h0) {
                            focusView2.k();
                            sendEmptyMessageDelayed(5, 50L);
                        }
                    }
                    FocusView.this.u(6);
                    break;
                case 6:
                    focusView.b = 0;
                    focusView.f16260o0 = System.currentTimeMillis();
                    BaseModule baseModule = focusView.f16264q0;
                    if (baseModule != null) {
                        boolean zIsShowAeAfLockIndicator = baseModule.isShowAeAfLockIndicator();
                        i5.z zVar = focusView.f16273v0;
                        if (zIsShowAeAfLockIndicator && com.android.camera.data.data.h.d0()) {
                            focusView.d = 5;
                            zVar.f22702a = 5;
                            focusView.A();
                            break;
                        } else if (focusView.f16264q0.isShowCaptureButton() && focusView.f16264q0.isSupportTapShoot()) {
                            focusView.d = 2;
                            zVar.f22702a = 2;
                            focusView.A();
                            break;
                        }
                    }
                    break;
                case 7:
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    FocusView focusView3 = FocusView.this;
                    long j10 = jUptimeMillis - focusView3.f16262p0;
                    if (j10 < 520) {
                        focusView3.f16244g0 = j10 / 500.0f;
                        FocusView.e(focusView3);
                        FocusView.this.A();
                        sendEmptyMessageDelayed(7, 20L);
                    } else {
                        focusView3.b = 1;
                        focusView3.f16237c = 0;
                    }
                    break;
                case 8:
                    ValueAnimator valueAnimator = new ValueAnimator();
                    valueAnimator.setFloatValues(1.0f, 0.4f);
                    valueAnimator.setDuration(200L);
                    valueAnimator.setInterpolator(new Ui.g());
                    valueAnimator.addUpdateListener(new N0.a(focusView, 2));
                    valueAnimator.start();
                    if (!FocusView.this.s()) {
                        C2758c c2758c = FocusView.this.f16275w0;
                        c2758c.d.o(c2758c, false);
                    } else {
                        i5.e eVar = FocusView.this.f16279y0;
                        eVar.d.o(eVar, false);
                        eVar.f22611g.o(eVar, false);
                    }
                    break;
                case 9:
                    focusView.n(((Integer) message.obj).intValue());
                    break;
                case 10:
                    focusView.o(((Integer) message.obj).intValue());
                    break;
            }
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f16282a;

        public b(int i10) {
            this.f16282a = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            FocusView focusView = FocusView.this;
            if (focusView.f16234a == 0 || !focusView.f16267s) {
                focusView.y(this.f16282a, focusView.f16255m / 2, focusView.f16257n / 2);
                focusView.setDraw(false);
                focusView.A();
            }
        }
    }

    public class c extends GestureDetector.SimpleOnGestureListener {
        public c() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            StringBuilder sb2 = new StringBuilder("mSimpleOnGestureListener.onDown() isSupportManuallyFocusDistance()? ");
            FocusView focusView = FocusView.this;
            int i10 = FocusView.f16219M0;
            sb2.append(focusView.s());
            Log.d("FocusView", sb2.toString(), new Object[0]);
            Optional<InterfaceC1160a> optionalImpl = InterfaceC1160a.impl();
            if (!FocusView.this.f16263q || (optionalImpl.isPresent() && optionalImpl.get().K6())) {
                return false;
            }
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            if (!C3290b.Z() && !FocusView.this.getEvTouchRect().contains(rawX, rawY)) {
                return false;
            }
            FocusView focusView2 = FocusView.this;
            if (!focusView2.f16253l) {
                return false;
            }
            focusView2.f16246h0 = true;
            focusView2.f16266r0 = (int) (focusView2.f16228I0 * 0.5f);
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x01c6 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:103:0x01c8  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00d3  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00e4  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:86:0x016e  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x017d  */
        /* JADX WARN: Removed duplicated region for block: B:97:0x01a9  */
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            int i10;
            float f12;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            float f13;
            int i16 = 3;
            FocusView focusView = FocusView.this;
            if (!focusView.f16246h0 || motionEvent2 == null || !focusView.f16253l || (i10 = focusView.f16234a) == 3 || i10 == 4) {
                return false;
            }
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.I1() && focusView.f16234a != 2) {
                return false;
            }
            int i17 = (w0.b(focusView.f16265r).f17082a / 100) * 100;
            if (!focusView.s() && ((i17 != 200 || (focusView.f16268s0 / 90) % 2 != 0) && (i17 != 100 || (focusView.f16268s0 / 90) % 2 == 0))) {
                return false;
            }
            if (!focusView.s()) {
                focusView.f16236b0 = 1;
            } else if (focusView.f16236b0 == -1) {
                if (!(i17 == 200 && (focusView.f16268s0 / 90) % 2 == 0) && (i17 != 100 || (focusView.f16268s0 / 90) % 2 == 0)) {
                    focusView.f16236b0 = 2;
                } else {
                    focusView.f16236b0 = 1;
                }
                Log.d("FocusView", "mSimpleOnGestureListener.onScroll() 重新设置mBeingAdjustType值为" + focusView.f16236b0, new Object[0]);
            }
            int i18 = focusView.f16238c0;
            int i19 = focusView.f16239d0;
            float f14 = f10 * 5.0f;
            float f15 = f11 * 5.0f;
            int i20 = focusView.f16268s0;
            if (i20 != 0) {
                if (i20 == 90) {
                    i18 = (int) (i18 + f14);
                    f13 = i19 + f15;
                } else {
                    if (i20 != 180) {
                        if (i20 == 270) {
                            i18 = (int) (i18 - f14);
                            f13 = i19 - f15;
                        }
                        int i21 = focusView.f16228I0;
                        float f16 = (C3294f.f28100f / 2.0f) / (i21 / 4.0f);
                        int i22 = (int) (i18 / f16);
                        int i23 = (int) (i19 / f16);
                        i11 = focusView.f16236b0;
                        if (i11 == 1) {
                            int iClamp = MathUtils.clamp(i22, ((-i21) / 2) - FocusView.f16219M0, i21 / 2);
                            focusView.f16240e0 = iClamp;
                            if (i22 == iClamp) {
                                focusView.f16238c0 = i18;
                            }
                        } else if (i11 == 2) {
                            int iClamp2 = MathUtils.clamp(i23, ((-i21) / 2) - FocusView.f16219M0, i21 / 2);
                            focusView.f16242f0 = iClamp2;
                            if (i23 == iClamp2) {
                                focusView.f16239d0 = i19;
                            }
                        }
                        focusView.f16258n0 = true;
                        focusView.v();
                        focusView.f16230K0.sendEmptyMessageDelayed(8, 2000L);
                        int itemByCoordinate = focusView.getItemByCoordinate();
                        int focusItemByCoordinate = focusView.getFocusItemByCoordinate();
                        i12 = focusView.f16236b0;
                        if (i12 == 1) {
                            int i24 = focusView.f16254l0;
                            if (itemByCoordinate != i24) {
                                int i25 = focusView.b;
                                if (i25 != 3 && itemByCoordinate < i24 && i24 >= (i15 = focusView.f16250j0.d) && itemByCoordinate < i15) {
                                    focusView.f16262p0 = SystemClock.uptimeMillis();
                                    a aVar = focusView.f16230K0;
                                    aVar.removeMessages(7);
                                    aVar.sendEmptyMessage(7);
                                    focusView.b = 3;
                                } else if (i25 != 4 && itemByCoordinate > i24 && i24 < (i14 = focusView.f16250j0.d) && itemByCoordinate >= i14) {
                                    focusView.f16262p0 = SystemClock.uptimeMillis();
                                    a aVar2 = focusView.f16230K0;
                                    aVar2.removeMessages(7);
                                    aVar2.sendEmptyMessage(7);
                                    focusView.b = 4;
                                }
                                if (itemByCoordinate != focusView.f16254l0) {
                                    focusView.f16254l0 = itemByCoordinate;
                                    if (focusView.f16250j0 != null) {
                                        g.a.f8386a.d(V3.I.class).ifPresent(new J0(focusView, itemByCoordinate, i16));
                                    }
                                    focusView.B();
                                }
                            }
                        } else if (i12 == 2 && focusItemByCoordinate != focusView.f16256m0) {
                            focusView.setFocusCurrentItem(focusItemByCoordinate);
                        }
                        if (focusView.s()) {
                            int i26 = focusView.f16236b0;
                            if (i26 == 1) {
                                i5.e eVar = focusView.f16279y0;
                                float f17 = focusView.f16240e0;
                                float f18 = focusView.f16251k;
                                i5.r rVar = eVar.d;
                                rVar.o(eVar, true);
                                rVar.f22647I = f17;
                                eVar.e.f22663I = f18;
                                eVar.invalidateSelf();
                            } else if (i26 == 2) {
                                i5.e eVar2 = focusView.f16279y0;
                                float f19 = focusView.f16242f0;
                                i5.v vVar = eVar2.f22611g;
                                vVar.o(eVar2, true);
                                vVar.f22674I = f19;
                                eVar2.invalidateSelf();
                            }
                        } else if (focusView.f16236b0 == 1) {
                            C2758c c2758c = focusView.f16275w0;
                            float f20 = focusView.f16240e0;
                            float f21 = focusView.f16251k;
                            i5.r rVar2 = c2758c.d;
                            rVar2.o(c2758c, true);
                            rVar2.f22647I = f20;
                            c2758c.e.f22663I = f21;
                            c2758c.invalidateSelf();
                        }
                        i13 = focusView.b;
                        if (i13 == 0 || i13 == 1) {
                            focusView.b = 1;
                            FocusView.e(focusView);
                            focusView.A();
                        }
                        return true;
                    }
                    i18 = (int) (i18 + f15);
                    f12 = i19 - f14;
                }
                i19 = (int) f13;
                int i212 = focusView.f16228I0;
                float f162 = (C3294f.f28100f / 2.0f) / (i212 / 4.0f);
                int i222 = (int) (i18 / f162);
                int i232 = (int) (i19 / f162);
                i11 = focusView.f16236b0;
                if (i11 == 1) {
                }
                focusView.f16258n0 = true;
                focusView.v();
                focusView.f16230K0.sendEmptyMessageDelayed(8, 2000L);
                int itemByCoordinate2 = focusView.getItemByCoordinate();
                int focusItemByCoordinate2 = focusView.getFocusItemByCoordinate();
                i12 = focusView.f16236b0;
                if (i12 == 1) {
                }
                if (focusView.s()) {
                }
                i13 = focusView.b;
                if (i13 == 0) {
                    focusView.b = 1;
                    FocusView.e(focusView);
                    focusView.A();
                }
                return true;
            }
            i18 = (int) (i18 - f15);
            f12 = i19 + f14;
            i19 = (int) f12;
            int i2122 = focusView.f16228I0;
            float f1622 = (C3294f.f28100f / 2.0f) / (i2122 / 4.0f);
            int i2222 = (int) (i18 / f1622);
            int i2322 = (int) (i19 / f1622);
            i11 = focusView.f16236b0;
            if (i11 == 1) {
            }
            focusView.f16258n0 = true;
            focusView.v();
            focusView.f16230K0.sendEmptyMessageDelayed(8, 2000L);
            int itemByCoordinate22 = focusView.getItemByCoordinate();
            int focusItemByCoordinate22 = focusView.getFocusItemByCoordinate();
            i12 = focusView.f16236b0;
            if (i12 == 1) {
            }
            if (focusView.s()) {
            }
            i13 = focusView.b;
            if (i13 == 0) {
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            return false;
        }
    }

    public static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<FocusView> f16284a;

        @Override // java.lang.Runnable
        public final void run() {
            FocusView focusView = this.f16284a.get();
            if (focusView != null) {
                Log.v("FocusView", "[WTP]drawableInitialize: E");
                int i10 = FocusView.f16219M0;
                focusView.m();
                Log.v("FocusView", "[WTP]drawableInitialize: X");
            }
        }
    }

    public FocusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.f16237c = 0;
        this.d = 0;
        this.e = 1;
        this.f16236b0 = -1;
        this.f16270t0 = 1;
        this.f16224E0 = null;
        this.f16226G0 = 1.0f;
        this.f16230K0 = new a(Looper.getMainLooper());
        this.f16231L0 = false;
        c cVar = new c();
        Camera camera = (Camera) context;
        this.f16265r = camera;
        this.f16228I0 = C3294f.b(C3294f.w() ? 88.24f : 110.3f);
        this.f16229J0 = A.X.f(R.dimen.bwp) - C3294f.b(0.665f);
        this.f16245h = new Rect();
        GestureDetector gestureDetector = new GestureDetector(context, cVar, new Handler(Looper.getMainLooper()));
        this.f16248i0 = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        int i10 = C3294f.f28101g;
        this.f16255m = i10;
        int i11 = C3294f.f28100f;
        this.f16257n = i11;
        int i12 = i10 / 2;
        int i13 = i11 / 2;
        this.f16274w = i12;
        this.f16269t = i12;
        this.f16259o = i12;
        this.f16276x = i13;
        this.f16271u = i13;
        this.f16261p = i13;
        Drawable drawable = AppCompatResources.getDrawable(context, R.drawable.bg_capture2);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Canvas canvas = new Canvas(Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, config));
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        Drawable drawable2 = AppCompatResources.getDrawable(context, R.drawable.ic_vector_focus_sun_static_shadow);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight(), config);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        drawable2.setBounds(0, 0, canvas2.getWidth(), canvas2.getHeight());
        drawable2.draw(canvas2);
        i5.z zVar = new i5.z();
        this.f16273v0 = zVar;
        C2758c c2758c = new C2758c(getContext());
        this.f16275w0 = c2758c;
        c2758c.f22610f.f22631J = zVar;
        c2758c.setCallback(this);
        C2756a c2756a = new C2756a();
        c2756a.f22586c = -1.0f;
        c2756a.d = -1.0f;
        i5.m mVar = new i5.m(context);
        c2756a.f22585a = mVar;
        i5.r rVar = new i5.r(context);
        i5.s sVar = new i5.s(context);
        i5.n nVar = new i5.n(context);
        c2756a.b = nVar;
        mVar.l(1.0f, C3294f.b(1.0f), SupportMenu.CATEGORY_MASK, 255);
        float fB = C3294f.b(1.0f);
        int i14 = C2756a.e;
        rVar.l(1.0f, fB, i14, 255);
        sVar.l(1.0f, C3294f.b(1.0f), i14, 255);
        nVar.l(1.0f, C3294f.b(1.3f), i14, PsExtractor.VIDEO_STREAM_MASK);
        mVar.h();
        rVar.h();
        sVar.h();
        nVar.h();
        nVar.f22631J = zVar;
        i5.y yVar = new i5.y(context);
        this.f16277x0 = yVar;
        i5.z zVar2 = new i5.z();
        yVar.f22700x = zVar2;
        zVar2.f22702a = 6;
        C3294f.b(1.5f);
        i5.z zVar3 = yVar.f22700x;
        C3294f.b(5.0f);
        zVar3.getClass();
        i5.z zVar4 = yVar.f22700x;
        C3294f.b(7.5f);
        zVar4.getClass();
        i5.z zVar5 = yVar.f22700x;
        C3294f.b(5.0f);
        zVar5.getClass();
        i5.z zVar6 = yVar.f22700x;
        i5.n nVar2 = yVar.f22699w;
        nVar2.f22631J = zVar6;
        nVar2.f22630I = bitmapCreateBitmap;
        i5.z zVar7 = new i5.z();
        yVar.f22701y = zVar7;
        zVar7.f22702a = 1;
        i5.n nVar3 = yVar.f22698u;
        nVar3.f22631J = zVar7;
        nVar3.f22630I = bitmapCreateBitmap;
        i5.e eVar = new i5.e(getContext());
        this.f16279y0 = eVar;
        eVar.f22610f.f22631J = zVar;
        eVar.setCallback(this);
        int scaledTouchSlop = ViewConfiguration.get(camera).getScaledTouchSlop();
        this.f16243g = scaledTouchSlop * scaledTouchSlop;
        boolean z4 = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
        this.f16225F0 = z4;
        Log.d("FocusView", A.O.b("FocusView: is global animation available: ", z4), new Object[0]);
        Scheduler scheduler = CameraSchedulers.sCameraWorkScheduler;
        d dVar = new d();
        dVar.f16284a = new WeakReference<>(this);
        Bg.l.u(scheduler, dVar);
        if (C2797b.f22967J) {
            Paint paint = new Paint();
            this.f16227H0 = paint;
            paint.setColor(-1);
            paint.setAlpha(80);
        }
    }

    public static void e(FocusView focusView) {
        BaseModule baseModule;
        if (focusView.q()) {
            return;
        }
        int i10 = focusView.b;
        int i11 = 0;
        if (i10 == 0) {
            if (focusView.f16267s && (baseModule = focusView.f16264q0) != null && baseModule.isShowCaptureButton() && focusView.f16264q0.isSupportTapShoot()) {
                i11 = 2;
            }
            focusView.d = i11;
        } else if (i10 != 1 && i10 != 3 && i10 != 4) {
            focusView.d = 0;
        }
        focusView.f16275w0.getClass();
        focusView.f16279y0.getClass();
        focusView.f16273v0.f22702a = focusView.d;
        focusView.getCurrentAngle();
    }

    private int getCurrentAngle() {
        int iClamp;
        int i10;
        if (this.f16237c != 2 || (i10 = this.b) == 3 || i10 == 4) {
            int i11 = this.b;
            if (i11 != 1) {
                if (i11 == 3) {
                    return MathUtils.clamp((int) (this.f16244g0 * 2.0f * 135.0f), 0, 135);
                }
                if (i11 == 4) {
                    return MathUtils.clamp((int) ((1.0f - ((this.f16244g0 - 0.5f) * 2.0f)) * 135.0f), 0, 135);
                }
                return 0;
            }
            int i12 = this.f16266r0 - this.f16240e0;
            int i13 = this.f16228I0;
            int iClamp2 = MathUtils.clamp(i12, 0, i13);
            int i14 = i13 / 2;
            iClamp = MathUtils.clamp(iClamp2 >= i14 ? ((iClamp2 - i14) * CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) / i14 : 0, 0, CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
        } else {
            int i15 = this.f16254l0;
            int i16 = this.f16250j0.d;
            iClamp = MathUtils.clamp(i15 >= i16 ? ((i15 - i16) * CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) / i16 : 0, 0, CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY);
        }
        return 360 - iClamp;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getFocusItemByCoordinate() {
        int i10 = this.f16252k0.f17100c;
        return MathUtils.clamp(((this.f16266r0 - this.f16242f0) * (i10 - 1)) / this.f16228I0, 0, i10 - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getItemByCoordinate() {
        int i10 = this.f16250j0.f17100c;
        return MathUtils.clamp(((this.f16266r0 - this.f16240e0) * (i10 - 1)) / this.f16228I0, 0, i10 - 1);
    }

    public static boolean p(float f10, float f11, float f12, float f13, float f14) {
        return new RectF(f12 - f14, f13 - f14, f12 + f14, f13 + f14).contains(f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDraw(boolean z4) {
        C1592x c1592x;
        if (z4 && this.f16267s && this.f16263q != z4 && (c1592x = this.f16250j0) != null) {
            this.f16254l0 = c1592x.a(Integer.valueOf(Ch.j.i(0, Z.a.a().l("pref_camera_exposure_key", SessionDescription.SUPPORTED_SDP_VERSION))));
            B();
        }
        setAlpha(1.0f);
        this.f16263q = z4;
        if (this.f16263q) {
            return;
        }
        C2758c c2758c = this.f16275w0;
        if (c2758c != null) {
            c2758c.a();
        }
        i5.y yVar = this.f16277x0;
        if (yVar != null) {
            yVar.a();
        }
        i5.e eVar = this.f16279y0;
        if (eVar != null) {
            eVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFocusCurrentItem(int i10) {
        if (i10 == this.f16256m0 || this.f16252k0 == null) {
            return;
        }
        this.f16256m0 = i10;
        g.a.f8386a.d(InterfaceC1073h0.class).ifPresent(new D0(i10, 3));
    }

    public final void A() {
        if (Xb.G.c()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    public final void B() {
        float fFloatValue;
        Rational rationalU = F3.f.T().P().u();
        if (this.f16250j0 == null) {
            fFloatValue = 0.0f;
        } else {
            fFloatValue = rationalU.floatValue() * r1.b(this.f16254l0);
        }
        this.f16251k = fFloatValue;
    }

    @Override // com.android.camera.ui.InterfaceC1593y
    public final void a() {
        int i10 = this.f16234a;
        i5.y yVar = this.f16277x0;
        C2758c c2758c = this.f16275w0;
        if (i10 == 4) {
            c2758c.c();
            yVar.c();
        } else {
            k();
            c2758c.j();
            yVar.j();
        }
        this.f16234a = 4;
    }

    @Override // com.android.camera.ui.InterfaceC1593y
    public final void b() {
        BaseModule baseModule;
        boolean z4;
        Log.d("FocusView", "showSuccess", new Object[0]);
        int i10 = this.f16234a;
        if (i10 == 4) {
            return;
        }
        if (i10 == 1) {
            k();
            setDraw(true);
            this.f16234a = 2;
            SystemClock.uptimeMillis();
            boolean z7 = this.f16267s;
            a aVar = this.f16230K0;
            if (z7) {
                aVar.sendEmptyMessageDelayed(8, 2000L);
            } else {
                aVar.sendEmptyMessageDelayed(5, 800L);
            }
        }
        BaseModule baseModule2 = this.f16264q0;
        if (baseModule2 == null) {
            Log.d("FocusView", "needExposurePresenter", new Object[0]);
            return;
        }
        boolean zIsShowAeAfLockIndicator = baseModule2.isShowAeAfLockIndicator();
        C2758c c2758c = this.f16275w0;
        i5.e eVar = this.f16279y0;
        if (zIsShowAeAfLockIndicator) {
            this.d = 5;
            G4.a.f("3A_Locked", "CENTER_LOCK", null, "none");
        } else if (q()) {
            this.d = 1;
        } else if (this.f16264q0.isShowCaptureButton() && this.f16264q0.isSupportTapShoot()) {
            this.d = 2;
            if (this.f16267s) {
                int i11 = this.f16220A0;
                boolean z10 = (i11 == 163 || i11 == 171 || i11 == 173 || i11 == 175 || i11 == 184 || i11 == 186 || i11 == 188 || i11 == 205 || i11 == 225 || i11 == 228 || i11 == 229) && (baseModule = this.f16264q0) != null && baseModule.isSupportTapShoot() && !this.f16264q0.isShowAeAfLockIndicator();
                if (this.b == 0 && z10 && this.f16250j0 != null) {
                    InterfaceC1087o0.a().wh();
                    Optional<R0> optionalImpl = R0.impl();
                    if (optionalImpl.isPresent() && !optionalImpl.get().isDoingAction()) {
                        if (s()) {
                            eVar.i();
                        } else {
                            c2758c.i();
                        }
                        Optional<R0> optionalImpl2 = R0.impl();
                        if (optionalImpl2.isPresent() && !optionalImpl2.get().isDoingAction()) {
                            InterfaceC1088p.impl().ifPresent(new C0592m0(this, 9));
                        }
                    }
                }
            }
        } else {
            this.d = 0;
        }
        boolean zR = r();
        i5.y yVar = this.f16277x0;
        if (zR) {
            yVar.a();
            if (this.e == 1) {
                yVar.l(this.d, this.f16267s);
            } else {
                int i12 = this.d;
                if (i12 == 5) {
                    this.e = 1;
                    yVar.l(i12, this.f16267s);
                }
            }
        } else if (s()) {
            yVar.a();
            eVar.l(this.d, this.f16267s);
            boolean z11 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.I1()) {
                z4 = this.f16267s && this.f16253l;
                eVar.o(z4 ? 0 : 8);
                if (z4) {
                    eVar.p();
                }
            }
        } else {
            yVar.a();
            c2758c.l(this.d, this.f16267s);
            boolean z12 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.I1()) {
                z4 = this.f16267s && this.f16253l;
                int i13 = z4 ? 0 : 8;
                c2758c.f22590q = i13;
                c2758c.d.e = i13;
                c2758c.invalidateSelf();
                if (z4) {
                    c2758c.o();
                }
            }
        }
        g.a.f8386a.d(InterfaceC1073h0.class).ifPresent(new com.android.camera.features.mode.capture.p(11));
    }

    @Override // com.android.camera.ui.InterfaceC1593y
    public final void c() {
        if (this.f16234a == 4) {
            return;
        }
        boolean zR = r();
        i5.y yVar = this.f16277x0;
        i5.e eVar = this.f16279y0;
        C2758c c2758c = this.f16275w0;
        if (zR) {
            c2758c.a();
            eVar.a();
            yVar.k();
        } else if (s()) {
            c2758c.a();
            eVar.k();
            yVar.a();
        } else {
            eVar.a();
            c2758c.k();
            yVar.a();
        }
        Log.d("FocusView", "showFail, mState:" + this.f16234a, new Object[0]);
        if (this.f16234a == 1) {
            k();
            setDraw(true);
            this.f16234a = 3;
            SystemClock.uptimeMillis();
            this.f16230K0.sendEmptyMessageDelayed(5, 800L);
            A();
        }
    }

    @Override // com.android.camera.ui.InterfaceC1593y
    public final void d(int i10) {
        Log.d("FocusView", C0644w3.i("showStart -> timeout:", i10), new Object[0]);
        k();
        int i11 = i10 + 200;
        if (Xb.G.c()) {
            o(i11);
        } else {
            this.f16230K0.obtainMessage(10, Integer.valueOf(i11)).sendToTarget();
        }
    }

    public Rect getEvTouchRect() {
        this.f16245h.setEmpty();
        if (!this.f16263q) {
            return this.f16245h;
        }
        Rect rectF = com.android.camera.data.data.v.f();
        Rect rectP = (this.f16220A0 == 204 || C3290b.U() || C3290b.L()) ? rectF : C3290b.p(0);
        int i10 = this.f16269t + rectF.left;
        int i11 = this.f16271u + rectF.top;
        float f10 = this.f16228I0 * (C3290b.U() ? 2.0f : 1.5f);
        Rect rect = this.f16245h;
        rect.left = rectF.left;
        float f11 = i11;
        rect.top = (int) Math.max(rectP.top, f11 - f10);
        Rect rect2 = this.f16245h;
        rect2.right = rectF.right;
        rect2.bottom = (int) Math.min(Math.min(rectP.bottom, rectF.bottom), f11 + f10);
        if (C3290b.U()) {
            float f12 = i10;
            this.f16245h.left = (int) Math.max(rectP.left, f12 - f10);
            this.f16245h.right = (int) Math.min(Math.min(rectP.right, rectF.right), f12 + f10);
        }
        return this.f16245h;
    }

    public int getFocusX() {
        return this.f16269t;
    }

    public int getFocusY() {
        return this.f16271u;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        A();
    }

    public final void j(int i10) {
        Log.d("FocusView", C0644w3.i("clear: ", i10), new Object[0]);
        if (s()) {
            i5.e eVar = this.f16279y0;
            if (eVar != null) {
                eVar.a();
            }
        } else {
            C2758c c2758c = this.f16275w0;
            if (c2758c != null) {
                c2758c.a();
            }
        }
        u(i10);
    }

    public final void k() {
        a aVar = this.f16230K0;
        aVar.removeMessages(8);
        aVar.removeMessages(4);
        aVar.removeMessages(5);
        aVar.removeMessages(6);
        aVar.removeMessages(7);
        aVar.removeMessages(9);
        aVar.removeMessages(10);
    }

    public final void l() {
        boolean zR = r();
        i5.e eVar = this.f16279y0;
        C2758c c2758c = this.f16275w0;
        i5.y yVar = this.f16277x0;
        if (zR) {
            yVar.setCallback(this);
            c2758c.setCallback(null);
            eVar.setCallback(null);
        } else if (s()) {
            eVar.setCallback(this);
            c2758c.setCallback(null);
            yVar.setCallback(null);
        } else {
            c2758c.setCallback(this);
            yVar.setCallback(null);
            eVar.setCallback(null);
        }
    }

    public final void m() {
        synchronized (this) {
            try {
                if (this.f16280z0) {
                    return;
                }
                this.f16275w0.e(getContext());
                this.f16277x0.e(getContext());
                this.f16279y0.e(getContext());
                this.f16280z0 = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void n(int i10) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2;
        this.f16234a = 0;
        this.b = 0;
        this.d = 0;
        this.f16246h0 = false;
        z();
        A();
        this.e = 1;
        i5.y yVar = this.f16277x0;
        yVar.f22615k = 1;
        yVar.f22695r = 1;
        i5.n nVar = yVar.f22698u;
        nVar.o(1);
        nVar.f(-12778);
        nVar.j(-12778);
        nVar.e(255);
        nVar.i(255);
        nVar.h();
        yVar.f22699w.f22631J = yVar.f22700x;
        if (this.f16263q && (valueAnimator2 = this.f16224E0) != null && valueAnimator2.isRunning()) {
            return;
        }
        if (this.f16263q && i10 == 2 && this.f16225F0) {
            b bVar = new b(i10);
            if (this.f16224E0 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f16224E0 = valueAnimator3;
                valueAnimator3.setFloatValues(0.4f, 0.0f);
                valueAnimator3.setDuration(200L);
                valueAnimator3.setInterpolator(new Ui.g());
                valueAnimator3.addUpdateListener(new V1.s(this, 1));
            }
            this.f16224E0.removeAllListeners();
            this.f16224E0.addListener(bVar);
            this.f16224E0.start();
        } else {
            y(i10, this.f16255m / 2, this.f16257n / 2);
            setDraw(false);
            A();
        }
        if (this.f16267s && ((valueAnimator = this.f16224E0) == null || !valueAnimator.isRunning())) {
            setDraw(false);
        }
        A();
    }

    public final void o(int i10) {
        BaseModule baseModule;
        Log.d("FocusView", "handleStartShow", new Object[0]);
        this.f16234a = 1;
        this.f16237c = 1;
        SystemClock.uptimeMillis();
        setDraw(true);
        ValueAnimator valueAnimator = this.f16224E0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f16224E0.cancel();
        }
        BaseModule baseModule2 = this.f16264q0;
        if (baseModule2 != null) {
            boolean z4 = this.f16267s;
            i5.z zVar = this.f16273v0;
            if (z4 && baseModule2.isShowCaptureButton() && this.f16264q0.isSupportTapShoot()) {
                zVar.f22702a = 1;
                this.d = 1;
            } else {
                zVar.f22702a = 0;
                this.d = 0;
            }
        } else {
            Log.e("FocusView", "showStart mExposureViewListener is null ", new Object[0]);
        }
        Log.i("FocusView", "CurrentMode: " + this.f16220A0 + " MeterType: " + ((b0.K) Z.a.a().v(b0.K.class)).getComponentValue(this.f16220A0), new Object[0]);
        boolean zS = s();
        C2758c c2758c = this.f16275w0;
        i5.e eVar = this.f16279y0;
        if (zS) {
            eVar.m();
        } else {
            c2758c.m();
        }
        if (this.e == 1) {
            i5.y yVar = this.f16277x0;
            yVar.getClass();
            Log.d("CameraFocusSplitAnimateDrawable", "startTouchDownAnimation ", new Object[0]);
            yVar.m();
        }
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.I1()) {
            boolean z10 = this.f16267s && this.f16253l;
            Log.d("FocusView", A.O.b("handleStartShow() isEvFocusSeparated() needEv is ", z10), new Object[0]);
            if (s()) {
                eVar.o(z10 ? 0 : 8);
                if (z10) {
                    eVar.p();
                }
            } else {
                int i11 = z10 ? 0 : 8;
                c2758c.f22590q = i11;
                c2758c.d.e = i11;
                c2758c.invalidateSelf();
                if (z10) {
                    c2758c.o();
                }
            }
        }
        if ((this.f16267s && (baseModule = this.f16264q0) != null) ? baseModule.isMeteringAreaOnly() : false) {
            b();
        } else {
            this.d = 0;
            this.f16230K0.sendEmptyMessageDelayed(4, i10);
        }
        A();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (s()) {
            i5.e eVar = this.f16279y0;
            if (eVar != null) {
                eVar.a();
                eVar.setCallback(null);
            }
        } else {
            C2758c c2758c = this.f16275w0;
            if (c2758c != null) {
                c2758c.a();
                c2758c.setCallback(null);
            }
        }
        a aVar = this.f16230K0;
        if (aVar != null) {
            aVar.removeCallbacksAndMessages(null);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f16263q) {
            if (r()) {
                this.f16277x0.draw(canvas);
                return;
            }
            if (this.e != 3) {
                if (s()) {
                    i5.e eVar = this.f16279y0;
                    if (eVar != null) {
                        eVar.draw(canvas);
                        return;
                    }
                    return;
                }
                C2758c c2758c = this.f16275w0;
                if (c2758c != null) {
                    c2758c.draw(canvas);
                    if (C2797b.f22967J && this.f16267s && this.f16253l && this.f16227H0 != null) {
                        Rect rectF = com.android.camera.data.data.v.f();
                        Rect evTouchRect = getEvTouchRect();
                        evTouchRect.offset(-rectF.left, -rectF.top);
                        canvas.drawRect(evTouchRect, this.f16227H0);
                    }
                }
            }
        }
    }

    public final boolean q() {
        int i10 = this.f16220A0;
        if (i10 != 180 && i10 != 167 && i10 != 164) {
            if (i10 == 169) {
                boolean z4 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.r0() || !Z.a.f().I()) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean r() {
        return q() && ((b0.K) Z.a.a().v(b0.K.class)).getComponentValue(this.f16220A0).equals(ExifInterface.GPS_MEASUREMENT_2D);
    }

    public final boolean s() {
        return this.f16221B0 || (this.f16222C0 && this.f16223D0);
    }

    public void setEVVisible(boolean z4) {
        int i10;
        if (s()) {
            i10 = z4 ? 0 : 8;
            i5.e eVar = this.f16279y0;
            eVar.o(i10);
            if (!z4) {
                eVar.e.e = 8;
            }
        } else {
            i10 = z4 ? 0 : 8;
            C2758c c2758c = this.f16275w0;
            c2758c.f22590q = i10;
            c2758c.d.e = i10;
            c2758c.invalidateSelf();
            if (!z4) {
                c2758c.e.e = 8;
            }
        }
        A();
    }

    public void setEvMappingValue(float f10) {
        this.f16226G0 = f10;
    }

    public void setFocusType(boolean z4) {
        this.f16267s = z4;
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        if (r()) {
            this.f16277x0.g(f10);
        } else if (s()) {
            this.f16279y0.g(f10);
        } else {
            this.f16275w0.g(f10);
        }
    }

    public void setTrackFocusResult(Rect rect) {
        C2758c c2758c = this.f16275w0;
        c2758c.getClass();
        c2758c.n(rect.centerX(), rect.centerY(), true);
        c2758c.b.r(c2758c.f22591r, c2758c.f22592s, rect.width() / 2.0f, rect.height() / 2.0f, C3294f.b(18.0f), C3294f.b(18.0f), C3294f.b(2.0f), C3294f.b(8.0f));
        i5.y yVar = this.f16277x0;
        yVar.getClass();
        yVar.n(rect.centerX(), rect.centerY(), true);
        yVar.f22698u.o(0);
        yVar.b.r(yVar.f22693p, yVar.f22694q, rect.width() / 2.0f, rect.height() / 2.0f, C3294f.b(18.0f), C3294f.b(18.0f), C3294f.b(2.0f), C3294f.b(8.0f));
    }

    public final void t() {
        Log.d("FocusView", "onCameraOpen>>", new Object[0]);
        this.f16247i = com.android.camera.data.data.v.h();
        this.f16249j = com.android.camera.data.data.v.f();
        this.f16255m = this.f16247i.width();
        int iHeight = this.f16247i.height();
        this.f16257n = iHeight;
        int i10 = this.f16255m / 2;
        this.f16259o = i10;
        this.f16261p = iHeight / 2;
        setPivotX(i10);
        setPivotY(this.f16261p);
        boolean z4 = 1 == getLayoutDirection();
        Rect rect = this.f16249j;
        C2758c c2758c = this.f16275w0;
        i5.r rVar = c2758c.d;
        rVar.f22655R = z4;
        rVar.f22656S = rect;
        c2758c.n(this.f16259o, this.f16261p, false);
        this.f16277x0.n(this.f16259o, this.f16261p, false);
        boolean z7 = 1 == getLayoutDirection();
        Rect rect2 = this.f16247i;
        i5.e eVar = this.f16279y0;
        i5.r rVar2 = eVar.d;
        rVar2.f22655R = z7;
        rVar2.f22656S = rect2;
        i5.v vVar = eVar.f22611g;
        vVar.f22681Q = z7;
        vVar.f22682R = rect2;
        eVar.n(this.f16259o, this.f16261p);
        Range<Integer> rangeP = C0998h.p(F3.f.T().P());
        int iIntValue = rangeP == null ? 0 : ((Integer) rangeP.getLower()).intValue();
        int iIntValue2 = rangeP == null ? 0 : ((Integer) rangeP.getUpper()).intValue();
        if (iIntValue2 == 0 || iIntValue2 == iIntValue) {
            Log.w("FocusView", "reInit fail because of null CompensationRange", new Object[0]);
            return;
        }
        this.f16250j0 = new C1592x(iIntValue, iIntValue2);
        this.f16252k0 = new C1592x(-40, 40);
        Log.w("FocusView", "onCameraOpen: adapter=" + this.f16250j0, new Object[0]);
        if (this.f16250j0 == null) {
            return;
        }
        w();
        setDraw(false);
        e0.q qVarF = Z.a.f();
        this.f16220A0 = qVarF.B(qVarF.f21573r);
        C3593b.C0436b.f29857a.Y();
        this.f16221B0 = false;
        this.f16222C0 = this.f16220A0 == 163 && F3.f.T().f2680a.y() && C2797b.f22964G;
        float fFloatValue = ((Float) a4.c.impl().map(new C0737w0(17)).orElse(Float.valueOf(1.0f))).floatValue();
        this.f16223D0 = fFloatValue >= Wb.g.d() && fFloatValue <= 10.0f;
        setRotation(this.f16268s0);
        l();
        if (this.f16220A0 == 167) {
            c2758c.e.e = 0;
        } else if (s()) {
            eVar.e.e = 8;
        } else {
            c2758c.e.e = 8;
        }
        x(((C2290C) Z.a.i().v(C2290C.class)).f21750f, false);
        int iA = this.f16250j0.a(Integer.valueOf(Ch.j.i(0, Z.a.a().l("pref_camera_exposure_key", SessionDescription.SUPPORTED_SDP_VERSION))));
        if (iA < 0) {
            iA = (this.f16250j0.f17100c - 1) / 2;
        }
        this.f16254l0 = iA;
        B();
    }

    public final void u(int i10) {
        StringBuilder sbG = Mf.f.g(i10, "reset: type = ", ", is draw = ");
        sbG.append(this.f16263q);
        sbG.append(", mIsTouchFocus = ");
        sbG.append(this.f16267s);
        Log.d("FocusView", sbG.toString(), new Object[0]);
        l();
        if (i10 != 10 || this.f16234a == 4) {
            if ((this.f16263q || i10 == 8 || i10 == 2) && i10 != 3) {
                k();
                if (Xb.G.c()) {
                    n(i10);
                } else {
                    this.f16230K0.obtainMessage(9, Integer.valueOf(i10)).sendToTarget();
                }
            }
        }
    }

    public final void v() {
        a aVar = this.f16230K0;
        if (aVar.hasMessages(8)) {
            aVar.removeMessages(8);
        }
        setAlpha(1.0f);
    }

    public final void w() {
        this.f16226G0 = 1.0f;
        this.f16258n0 = false;
        this.f16251k = 0.0f;
        this.f16254l0 = 0;
        this.f16238c0 = 0;
        this.f16240e0 = 0;
        this.f16239d0 = 0;
        this.f16242f0 = 0;
        i5.e eVar = this.f16279y0;
        i5.r rVar = eVar.d;
        rVar.f22653P = false;
        rVar.f22647I = 0.0f;
        i5.v vVar = eVar.f22611g;
        vVar.f22679O = false;
        vVar.f22674I = 0.0f;
        eVar.e.f22663I = 0.0f;
        rVar.e = 8;
        vVar.e = 8;
        C2758c c2758c = this.f16275w0;
        i5.r rVar2 = c2758c.d;
        rVar2.f22653P = false;
        rVar2.f22647I = 0.0f;
        c2758c.e.f22663I = 0.0f;
        rVar2.e = 8;
    }

    public final void x(boolean z4, boolean z7) {
        int i10;
        if (this.f16250j0 != null) {
            this.f16253l = z4;
            if (s()) {
                i10 = z7 ? 0 : 8;
                i5.e eVar = this.f16279y0;
                eVar.o(i10);
                if (!z4) {
                    eVar.e.e = 8;
                }
            } else {
                i10 = z7 ? 0 : 8;
                C2758c c2758c = this.f16275w0;
                c2758c.f22590q = i10;
                c2758c.d.e = i10;
                c2758c.invalidateSelf();
                if (!z4) {
                    c2758c.e.e = 8;
                }
            }
            A();
        }
    }

    public final void y(int i10, int i11, int i12) {
        V3.I iA;
        this.f16259o = i11;
        this.f16261p = i12;
        setPivotX(i11);
        setPivotY(i12);
        this.f16274w = i11;
        this.f16269t = i11;
        this.f16259o = i11;
        this.f16276x = i12;
        this.f16271u = i12;
        this.f16261p = i12;
        this.f16275w0.n(i11, i12, false);
        this.f16277x0.n(i11, i12, false);
        this.f16279y0.n(i11, i12);
        if (!q() && this.f16220A0 != 227 && ((i10 == 1 || i10 == 2 || i10 == 5) && (iA = V3.I.a()) != null)) {
            iA.resetEvValue(false);
        }
        if (!(this.f16240e0 == 0 && this.f16242f0 == 0) && Arrays.asList(1, 5, 2).contains(Integer.valueOf(i10))) {
            w();
        }
    }

    public final void z() {
        if (this.f16258n0) {
            this.f16258n0 = false;
            V3.I iA = V3.I.a();
            if (iA != null) {
                iA.onEvChanged(0, 2);
            }
            if (s()) {
                g.a.f8386a.d(InterfaceC1073h0.class).ifPresent(new Vc.a(23));
            }
        }
    }
}
