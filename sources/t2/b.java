package t2;

import A.RunnableC0648x2;
import Ge.k;
import P5.C0996g;
import P5.C0998h;
import Xb.I;
import android.app.Presentation;
import android.content.Context;
import android.graphics.Rect;
import android.opengl.Matrix;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.topalert.RecordingTimeView;
import com.google.android.material.internal.ViewUtils;
import com.xiaomi.gl.core.MIEGL;
import com.xiaomi.renderengine.log.LogRE;
import f0.u0;
import java.util.concurrent.locks.ReentrantLock;
import o5.C3090f;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends Presentation implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final boolean f28443f0 = Wb.f.c("camera.debug.dump.presentation", false);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public LottieAnimationView f28444V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public AlphaAnimation f28445W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public int f28446Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final int[] f28447Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28448a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public C3363a f28449a0;
    public final Camera b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Object f28450b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SurfaceView f28451c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Je.a f28452c0;
    public TextView d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public k f28453d0;
    public View e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Ge.a f28454e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f28455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f28456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f28457h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28458i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f28459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f28460k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f28461l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f28462m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f28463n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f28464o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f28465p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f28466q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f28467r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public LinearLayout f28468s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TextView f28469t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f28470u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public RecordingTimeView f28471w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ImageView f28472x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public FrameLayout f28473y;

    @RequiresApi(api = 30)
    public b(Context context, Display display, int i10, int i11) {
        super(context, display);
        this.f28446Y = 0;
        this.f28447Z = new int[1];
        this.f28450b0 = new Object();
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.v1()) {
            getContext().setTheme(R.style.hew);
        }
        Log.d("CameraPresentation", "show on display#" + display.getDisplayId(), new Object[0]);
        this.b = (Camera) context;
        getWindow().addFlags(8);
        getWindow().getDecorView().setSystemUiVisibility(ViewUtils.EDGE_TO_EDGE_FLAGS);
        if (C3594c.c()) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 3;
            getWindow().setAttributes(attributes);
        }
        this.f28458i = getDisplay().getMode().getPhysicalHeight();
        this.f28459j = getDisplay().getMode().getPhysicalWidth();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getDisplay().getMetrics(displayMetrics);
        this.f28460k = displayMetrics.density;
        this.f28448a = i10;
        this.f28466q = i11;
    }

    public static boolean a() {
        if (C3290b.S()) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (!C3593b.G()) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        Log.d("CameraPresentation", "release", new Object[0]);
        AlphaAnimation alphaAnimation = this.f28445W;
        if (alphaAnimation != null) {
            alphaAnimation.cancel();
        }
        k kVar = this.f28453d0;
        Handler handler = kVar != null ? kVar.b : null;
        if (handler != null) {
            handler.post(new com.xiaomi.mimoji.common.module.f(this, 5));
        }
    }

    public final void c(int i10) {
        this.f28466q = i10;
        float f10 = i10;
        this.f28472x.setRotation(f10);
        this.f28444V.setRotation(f10);
        int i11 = this.f28466q;
        if (i11 == 0) {
            this.f28468s.setRotation(0.0f);
            return;
        }
        if (i11 == 90) {
            this.f28468s.setRotation(0.0f);
        } else if (i11 == 180) {
            this.f28468s.setRotation(180.0f);
        } else {
            if (i11 != 270) {
                return;
            }
            this.f28468s.setRotation(0.0f);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        Log.d("CameraPresentation", "cancel", new Object[0]);
        b();
        Log.d("CameraPresentation", "releaseGL start", new Object[0]);
        k kVar = this.f28453d0;
        Handler handler = kVar != null ? kVar.b : null;
        if (handler != null) {
            handler.post(new RunnableC0648x2(this, 29));
        }
        Log.d("CameraPresentation", "releaseGL end", new Object[0]);
        super.cancel();
        this.b.ij(this.f28449a0);
        this.f28449a0 = null;
        Log.d("CameraPresentation", "unRegisterListener", new Object[0]);
    }

    public final void d() {
        if (this.f28463n) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            boolean zC = C3594c.c();
            int i10 = this.f28458i;
            int i11 = this.f28459j;
            if (zC) {
                this.f28461l = i11;
                int iB = ((u0) Z.a.i().v(u0.class)).b();
                if (iB == 0) {
                    this.f28462m = (i11 * 4) / 3;
                } else if (iB == 1) {
                    this.f28462m = (i11 * 16) / 9;
                } else if (iB == 3) {
                    this.f28462m = (int) (i11 * (C3294f.f28102h / C3294f.f28103i));
                } else if (iB == 4) {
                    this.f28462m = i10;
                    this.f28461l = i10;
                } else if (iB == 5) {
                    this.f28462m = (int) (i11 * 2.39f);
                }
                this.f28465p = 0;
                this.f28464o = (i10 - this.f28462m) / 2;
                return;
            }
            if (a()) {
                this.f28462m = i10;
                int iB2 = ((u0) Z.a.i().v(u0.class)).b();
                if (iB2 == 0) {
                    int i12 = (i10 * 3) / 4;
                    this.f28461l = i12;
                    this.f28465p = (i11 - i12) - getResources().getDimensionPixelSize(R.dimen.bbe);
                } else if (iB2 == 1) {
                    int i13 = (i10 * 9) / 16;
                    this.f28461l = i13;
                    this.f28465p = (i11 - i13) - getResources().getDimensionPixelSize(R.dimen.bbd);
                } else if (iB2 == 3) {
                    int i14 = (int) (i10 / (C3294f.f28102h / C3294f.f28103i));
                    this.f28461l = i14;
                    this.f28465p = (i11 - i14) - getResources().getDimensionPixelSize(R.dimen.dfl);
                } else if (iB2 == 4) {
                    this.f28461l = i10;
                    this.f28465p = i11 - i10;
                } else if (iB2 == 5) {
                    int i15 = (int) (i10 / 2.39f);
                    this.f28461l = i15;
                    this.f28465p = (i11 - i15) - getResources().getDimensionPixelSize(R.dimen.dfk);
                }
                this.f28464o = 0;
                return;
            }
            int iB3 = ((u0) Z.a.i().v(u0.class)).b();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f28455f.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) this.f28456g.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) this.f28457h.getLayoutParams();
            C0996g c0996gP = F3.f.T().P();
            this.f28465p = 0;
            if (iB3 == 0) {
                this.f28461l = i11;
                int i16 = (i11 * 4) / 3;
                this.f28462m = i16;
                this.f28464o = (i10 - i16) / 2;
            } else if (iB3 == 1) {
                this.f28461l = i11;
                int i17 = (i11 * 16) / 9;
                this.f28462m = i17;
                this.f28464o = (i10 - i17) / 2;
            } else if (iB3 == 3) {
                this.f28461l = i11;
                int i18 = (int) (i11 * (C3294f.f28102h / C3294f.f28103i));
                this.f28462m = i18;
                this.f28464o = (i10 - i18) / 2;
            } else if (iB3 != 4) {
                if (iB3 == 5 || iB3 == 6) {
                    Rect rectA = this.b.f11988k0.a();
                    this.f28461l = rectA.width();
                    int iHeight = rectA.height();
                    this.f28462m = iHeight;
                    this.f28464o = (i10 - iHeight) / 2;
                    this.f28465p = (i11 - this.f28461l) / 2;
                }
            } else if (C0998h.v3(c0996gP)) {
                this.f28461l = i11;
                this.f28462m = i11;
                this.f28464o = (i10 - i11) / 2;
            } else {
                this.f28461l = i11;
                int i19 = (i11 * 4) / 3;
                this.f28462m = i19;
                this.f28464o = (i10 - i19) / 2;
            }
            if (iB3 == 5) {
                this.f28456g.setVisibility(0);
                this.f28457h.setVisibility(0);
                this.e.setVisibility(8);
                this.f28455f.setVisibility(8);
                marginLayoutParams.height = 0;
                marginLayoutParams2.height = 0;
                int i20 = (int) ((i11 - (this.f28462m / 2.39f)) / 2.0f);
                marginLayoutParams3.width = i20;
                marginLayoutParams4.width = i20;
                return;
            }
            if (C0998h.v3(c0996gP) || iB3 != 4) {
                this.f28456g.setVisibility(8);
                this.f28457h.setVisibility(8);
                this.e.setVisibility(8);
                this.f28455f.setVisibility(8);
                marginLayoutParams3.width = 0;
                marginLayoutParams4.width = 0;
                marginLayoutParams.height = 0;
                marginLayoutParams2.height = 0;
                return;
            }
            this.e.setVisibility(0);
            this.f28455f.setVisibility(0);
            this.f28456g.setVisibility(8);
            this.f28457h.setVisibility(8);
            int i21 = (i10 - i11) / 2;
            marginLayoutParams.height = i21;
            marginLayoutParams2.height = i21;
            marginLayoutParams3.width = 0;
            marginLayoutParams4.width = 0;
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d("CameraPresentation", "onCreate", new Object[0]);
        Log.d("CameraPresentation", "initGL start", new Object[0]);
        if (this.f28453d0 == null) {
            C3090f c3090f = this.b.f11988k0;
            if (c3090f.f27135s == null) {
                c3090f.f27135s = new k("ExternalGLThread", c3090f.f27132p.f1146h, MIEGL.EGL_CONFIG_R8G8B8A8S0D0);
            }
            k kVar = c3090f.f27135s;
            this.f28453d0 = kVar;
            this.f28452c0 = new Je.a(kVar);
        }
        Log.d("CameraPresentation", "initGL end", new Object[0]);
        this.f28454e0 = Ge.a.f3097a;
        setContentView(R.layout.e6v);
        SurfaceView surfaceView = (SurfaceView) findViewById(R.id.presenation_textureview);
        this.f28451c = surfaceView;
        surfaceView.getHolder().addCallback(this);
        this.d = (TextView) findViewById(R.id.presenation_delay_number);
        this.e = findViewById(R.id.cover_top);
        this.f28455f = findViewById(R.id.cover_bottom);
        this.f28456g = findViewById(R.id.cover_left);
        this.f28457h = findViewById(R.id.cover_right);
        this.f28467r = findViewById(R.id.presenation_hibernation_cover);
        this.f28468s = (LinearLayout) findViewById(R.id.presenation_timer_burst);
        this.f28469t = (TextView) findViewById(R.id.presenation_timer_burst_index);
        this.f28470u = (TextView) findViewById(R.id.presenation_timer_burst_total);
        this.f28471w = (RecordingTimeView) findViewById(R.id.ll_alert_recording_time_view);
        this.f28473y = (FrameLayout) findViewById(R.id.presenation_record_loading_layout);
        this.f28472x = (ImageView) findViewById(R.id.presenation_record_loading);
        this.f28444V = (LottieAnimationView) findViewById(R.id.presenation_record_2s);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        C3294f.h(0);
        boolean zA = a();
        int i10 = this.f28458i;
        int i11 = this.f28459j;
        if (zA) {
            layoutParams.gravity = 49;
            layoutParams.topMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.dfh);
        } else {
            layoutParams.topMargin = ((i10 - i11) / 2) - ((int) (i11 * 0.06f));
        }
        this.d.setLayoutParams(layoutParams);
        this.d.setTextSize(getResources().getDimensionPixelSize(R.dimen.dar) / this.f28460k);
        int i12 = (i11 * 16) / 9;
        ((ViewGroup.MarginLayoutParams) this.f28468s.getLayoutParams()).bottomMargin = androidx.appcompat.widget.a.b(i10, i12, 2, i12);
        float f10 = i11;
        ((ViewGroup.MarginLayoutParams) this.f28473y.getLayoutParams()).bottomMargin = Math.round(0.08f * f10) + ((i10 - ((i11 * 4) / 3)) / 2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f28444V.getLayoutParams();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dat);
        marginLayoutParams.width = dimensionPixelSize;
        marginLayoutParams.height = dimensionPixelSize;
        c(this.f28466q);
        this.f28463n = true;
        d();
        if (a()) {
            this.f28473y.setVisibility(8);
            this.d.setTranslationX(((this.f28461l / 2.0f) + this.f28465p) - (f10 / 2.0f));
        }
        RecordingTimeView recordingTimeView = this.f28471w;
        if (recordingTimeView == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) recordingTimeView.getLayoutParams();
        layoutParams2.gravity = 49;
        if (a()) {
            layoutParams2.topMargin = getContext().getResources().getDimensionPixelOffset(R.dimen.dfh);
            this.f28471w.setTranslationX(((this.f28461l / 2.0f) + this.f28465p) - (f10 / 2.0f));
        } else {
            int i13 = i11 / 2;
            int dimensionPixelSize2 = i13 - this.f28471w.getResources().getDimensionPixelSize(R.dimen.dhd);
            int dimensionPixelSize3 = i13 - this.f28471w.getResources().getDimensionPixelSize(R.dimen.dhe);
            layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.bty);
            if (!I.b(this.f28471w.getContext())) {
                dimensionPixelSize2 = dimensionPixelSize3;
            }
            layoutParams2.setMarginStart(dimensionPixelSize2);
        }
        this.f28471w.setLayoutParams(layoutParams2);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        Je.a aVar = this.f28452c0;
        if (aVar != null) {
            aVar.getClass();
            LogRE.d("PresentationRenderEngine", "surfaceChangedsize = " + i11 + " x " + i12);
            aVar.f4077h = surfaceHolder.getSurface();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
        Log.d("CameraPresentation", "surfaceCreated", new Object[0]);
        k kVar = this.f28453d0;
        if (kVar != null) {
            s4.d dVar = new s4.d(this, 2);
            Handler handler = kVar.b;
            if (handler != null) {
                handler.post(dVar);
            }
        }
        Je.a aVar = this.f28452c0;
        if (aVar != null) {
            LogRE.d("PresentationRenderEngine", "surfaceCreated");
            aVar.f4077h = surfaceHolder.getSurface();
            Ge.h hVar = aVar.f4074c;
            if (hVar != null) {
                float[] fArr = hVar.e;
                Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
                Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
                Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
        Je.a aVar = this.f28452c0;
        if (aVar != null) {
            aVar.getClass();
            LogRE.d("PresentationRenderEngine", "surfaceDestroyed");
            ReentrantLock reentrantLock = aVar.f4078i;
            reentrantLock.lock();
            try {
                aVar.f4077h.release();
                aVar.f4077h = null;
            } finally {
                reentrantLock.unlock();
            }
        }
    }
}
