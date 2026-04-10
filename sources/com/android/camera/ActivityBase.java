package com.android.camera;

import A.C0546d;
import A.C0550d3;
import A.C0551e;
import A.C0561g;
import A.C0581k;
import A.C0586l;
import A.C0594m2;
import A.C0606p;
import A.C0611q;
import A.C0625t;
import A.C0630u;
import A.C0635v;
import A.C0655z;
import A.D;
import A.D1;
import A.DialogInterfaceOnDismissListenerC0601o;
import A.E;
import A.H;
import A.I;
import A.J2;
import A.M;
import A.M3;
import A.N;
import A.N2;
import A.O;
import A.P;
import A.Q;
import A.Q3;
import A.RunnableC0541c;
import A.RunnableC0556f;
import A.RunnableC0571i;
import A.RunnableC0578j1;
import A.RunnableC0640w;
import A.RunnableC0645x;
import A.RunnableC0650y;
import A.S;
import A.S2;
import A.U;
import A.V;
import A.W;
import A.W3;
import A.X3;
import A.Z3;
import A.b4;
import A.r;
import A3.C0673d0;
import A3.C0680f;
import A3.C0688h;
import A3.C0705l0;
import A3.C0723r1;
import A3.C0732u1;
import A3.C0747z1;
import B.b;
import Be.e;
import Bg.l;
import E3.k;
import Ef.F;
import Eg.C0833f;
import F0.h;
import Ib.g;
import Ib.i;
import Ma.b;
import P5.C0998h;
import Q1.d;
import S3.g;
import V3.B;
import V3.InterfaceC1069f0;
import V3.InterfaceC1078k;
import V3.InterfaceC1080l;
import V3.InterfaceC1082m;
import V3.InterfaceC1086o;
import V3.InterfaceC1092r0;
import V3.InterfaceC1094s0;
import V3.InterfaceC1098u0;
import V3.L0;
import V3.N0;
import V3.e1;
import Wb.f;
import We.s;
import Xb.C1111a;
import Xb.C1115e;
import Xb.C1116f;
import Xb.G;
import Y.a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.camera2.CameraManager;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import androidx.view.LifecycleOwnerKt;
import androidx.view.Observer;
import androidx.view.ViewModelProvider;
import androidx.work.BackoffPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import b0.AbstractC1286a;
import b0.C1284B;
import b0.C1294e;
import b0.C1304j;
import c0.C1411c;
import c5.C1426a;
import ca.HandlerThreadC1434a;
import cc.C1437b;
import cc.C1439d;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.base.activity.BaseActivity;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.display.manager.CamLayoutManager;
import com.android.camera.display.manager.CamLayoutManagerImpl;
import com.android.camera.display.manager.ScreenOrientationManager;
import com.android.camera.display.manager.b;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.features.mode.polaroid.PolaroidModule;
import com.android.camera.features.mode.polaroid.ui.ActivityInstantPhoto;
import com.android.camera.fragment.dialog.CameraExitHintDialogFragment;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogP;
import com.android.camera.module.A;
import com.android.camera.module.J;
import com.android.camera.module.K;
import com.android.camera.module.L;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera.ois.ui.OISCircleView;
import com.android.camera.provider.CameraAgentProvider;
import com.android.camera.storage.MigrateWorker;
import com.android.camera.ui.C1576g;
import com.android.camera.ui.CameraRootView;
import com.android.camera.ui.CardImageView;
import com.android.camera.ui.d0;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.beauty.ComponentRunningBeautyLevelMM;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.renderengine.log.LogRE;
import d0.C2189b;
import e0.p;
import e0.q;
import f0.C2290C;
import f0.C2321x;
import f0.u0;
import f4.C2334a;
import f6.C2336a;
import f6.C2341f;
import f6.InterfaceC2342g;
import g3.InterfaceC2629e;
import h2.C2674a;
import ia.C2767a;
import ic.C2768a;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import j6.C2796a;
import j6.C2797b;
import j6.C2802g;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import l3.C2872i;
import l4.C2877d;
import lf.InterfaceC2906a;
import miuix.appcompat.app.AlertDialog;
import miuix.view.HapticCompat;
import nb.g;
import o5.C3090f;
import o5.InterfaceC3087c;
import q5.InterfaceC3182c;
import rc.RunnableC3235a;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import s3.C3305a;
import s3.InterfaceC3306b;
import ub.C3414a;
import w7.C3593b;
import w7.C3594c;
import y7.C3698a;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityBase extends BaseActivity implements k, h, K, d0, CamLayoutManager.a, b.InterfaceC0204b, InterfaceC2629e {

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public static final /* synthetic */ int f11951V0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public boolean f11952A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final Object f11953B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public long f11954C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public long f11955D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f11956E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public String f11957F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public boolean f11958G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public ScreenOrientationManager f11959H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public C2674a f11960I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public final C2334a f11961J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final String f11962K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public final String f11963L0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public Pair<Integer, Integer> f11964M0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public boolean f11965N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public int f11966O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public boolean f11967P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public volatile CameraMainViewModel f11968Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public final a f11969R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public int f11970S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public CameraManager f11971T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public final b f11972U0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public long f11973V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f11974W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f11975Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f11976Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f11977a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f11978b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Z3 f11979c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public CameraAppImpl f11980d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public FrameLayout f11981e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public C1576g f11982f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public C1576g f11983g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public SurfaceView f11984h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public ImageView f11985i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public OISCircleView f11986j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11987k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public C3090f f11988k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f11989l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Q3 f11990l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f11991m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public A f11992m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f11993n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public F0.k f11994n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public CardImageView f11996o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public TextView f11998p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public volatile boolean f12000q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public CameraRootView f12002r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f12004s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f12006t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f12007u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f12008u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public AlertDialog f12009v0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList<Uri> f12014y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final c f12015y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public Disposable f12016z0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11995o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11997p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11999q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f12001r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f12003s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f12005t = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f12010w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f12012x = false;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f12011w0 = false;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f12013x0 = false;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        @JacocoIgnore(ignore = false, key = "isSupportPureSurfaceView", type = 0)
        public final void onAnimationEnd(Animator animator) {
            ActivityBase activityBase = ActivityBase.this;
            Drawable drawable = activityBase.f11996o0.getDrawable();
            Bitmap bitmap = drawable instanceof BitmapDrawable ? ((BitmapDrawable) drawable).getBitmap() : null;
            activityBase.f11996o0.setImageBitmap(null);
            activityBase.f11996o0.setVisibility(8);
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    public class b extends CameraManager.AvailabilityCallback {
        public b() {
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        @JacocoForceIgnore
        public final void onCameraAvailable(@NonNull String str) {
            String str2;
            Log.d("ActivityBase", N2.g("onCameraAvailable: ", str), new Object[0]);
            ActivityBase activityBase = ActivityBase.this;
            if (activityBase.f11956E0 && (str2 = activityBase.f11957F0) != null && str2.equals(str) && C3594c.d && !C2797b.f22994j) {
                activityBase.hj();
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        @JacocoForceIgnore
        public final void onCameraUnavailable(@NonNull String str) {
            Log.d("ActivityBase", N2.g("onCameraUnavailable: ", str), new Object[0]);
        }
    }

    public static class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<ActivityBase> f12019a;

        public c(ActivityBase activityBase) {
            this.f12019a = new WeakReference<>(activityBase);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i10 = 1;
            ActivityBase activityBase = this.f12019a.get();
            if (activityBase == null) {
            }
            switch (message.what) {
                case 1:
                    Log.d("ActivityBase", "handleMessage:  set mIsFinishInKeyguard = true;", new Object[0]);
                    activityBase.f12011w0 = true;
                    break;
                case 2:
                    int iZh = activityBase.Zh();
                    if (224 == iZh) {
                        i iVar = new i();
                        iVar.f3746a = "key_common";
                        g gVar = new g();
                        gVar.f3742a = new LinkedHashMap();
                        gVar.b = new LinkedHashMap();
                        gVar.e = new LinkedHashMap();
                        iVar.b = gVar;
                        iVar.b(new H4.b());
                        iVar.d();
                    } else if (179 != iZh) {
                        boolean z4 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.getClass();
                        if (!C3593b.G()) {
                            G4.a.e("target_mode", C1426a.j(L.f15593a), "click", "none");
                        } else {
                            G4.a.e("target_mode", C1426a.j(L.f15593a), "click", "icon");
                        }
                    }
                    break;
                case 3:
                    if (activityBase.getSupportFragmentManager().findFragmentByTag("CameraExitHint") == null) {
                        CameraExitHintDialogFragment cameraExitHintDialogFragment = new CameraExitHintDialogFragment();
                        cameraExitHintDialogFragment.f14000a = 3;
                        cameraExitHintDialogFragment.setStyle(2, R.style.h4v);
                        activityBase.getSupportFragmentManager().beginTransaction().add(cameraExitHintDialogFragment, "CameraExitHint").commitAllowingStateLoss();
                        String str = B.b.e;
                        b.C0005b.f1035a.a(12, -1, activityBase.Zh(), System.currentTimeMillis());
                        ActivityBase.tj("high_temp", 50L);
                        Log.w("ActivityBase", "onThermalNotification finish activity after 3 seconds", new Object[0]);
                    }
                    break;
                case 6:
                    activityBase.xj(((Integer) message.obj).intValue());
                    break;
                case 7:
                    int i11 = ActivityBase.f11951V0;
                    Log.d("ActivityBase", "giveUpRecoverFromCameraError", new Object[0]);
                    activityBase.f11956E0 = false;
                    activityBase.f11957F0 = null;
                    if (!activityBase.f11991m) {
                        Log.d("ActivityBase", "giveUpRecoverFromCameraError: finish " + activityBase, new Object[0]);
                        activityBase.finish();
                    }
                    break;
                case 8:
                    activityBase.fj((a.C0140a) message.obj);
                    break;
                case 9:
                    activityBase.Mi();
                    break;
                case 10:
                    int i12 = message.arg1;
                    Log.d("ActivityBase", String.format(Locale.ENGLISH, "exception occurs, msg = %s , exception = 0x%x", message, Integer.valueOf(i12)), new Object[0]);
                    if (i12 != 230 && i12 != 231) {
                        if (i12 == 236) {
                            ActivityBase.tj("camera_thread_stuck", Long.valueOf(WorkRequest.MIN_BACKOFF_MILLIS));
                        } else if (i12 != 237 && i12 != 239) {
                            switch (i12) {
                                case 227:
                                    activityBase.i1(R.string.f4v, true);
                                    activityBase.f12008u0 = true;
                            }
                        }
                    }
                    CameraExitHintDialogFragment.Db(activityBase.getSupportFragmentManager(), o.E0() <= 1 ? 1 : 2, i12 != 239);
                    activityBase.f12008u0 = true;
                    break;
                case 11:
                    CameraExitHintDialogFragment cameraExitHintDialogFragment2 = new CameraExitHintDialogFragment();
                    cameraExitHintDialogFragment2.f14000a = 4;
                    cameraExitHintDialogFragment2.setStyle(2, R.style.h4v);
                    activityBase.getSupportFragmentManager().beginTransaction().add(cameraExitHintDialogFragment2, "CameraExitHint").commitAllowingStateLoss();
                    Log.w("ActivityBase", "on APK version error, finish activity after 3 seconds", new Object[0]);
                    break;
                case 12:
                    C3090f c3090f = activityBase.f11988k0;
                    if (!activityBase.f11989l && c3090f != null) {
                        Log.d("RenderEngineV2", "releaseWindowSurface", new Object[0]);
                        Be.k kVar = c3090f.f27132p;
                        kVar.getClass();
                        kVar.k(new e(kVar, i10));
                        break;
                    }
                    break;
                case 13:
                    b4.c(activityBase, R.string.g3z, false);
                    break;
            }
        }
    }

    public static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bitmap f12020a;

        @Override // java.lang.Runnable
        public final void run() {
            Bitmap bitmap = this.f12020a;
            if (bitmap.isRecycled()) {
                return;
            }
            Log.d("ActivityBase", "saveLastFrameGaussian2File: start... blurBitmap = " + bitmap, new Object[0]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zK = C1115e.k(bitmap, new File(Global.getApplication().getFilesDir(), "blur.jpg").getPath());
            StringBuilder sb2 = new StringBuilder("saveLastFrameGaussian2File: blurBitmap = ");
            sb2.append(bitmap);
            sb2.append(", save result = ");
            sb2.append(zK);
            sb2.append(", cost time = ");
            Log.d("ActivityBase", W.a(jCurrentTimeMillis, "ms", sb2), new Object[0]);
        }
    }

    public ActivityBase() {
        c cVar = new c(this);
        this.f12015y0 = cVar;
        this.f11953B0 = new Object();
        this.f11954C0 = -1L;
        this.f11955D0 = -1L;
        this.f11961J0 = new C2334a(this, cVar);
        this.f11962K0 = "[WMS]onStart_2_onResume_" + hashCode();
        this.f11963L0 = "[WMS]onPause_2_onStop_" + hashCode();
        this.f11967P0 = true;
        this.f11969R0 = new a();
        this.f11970S0 = 1;
        this.f11972U0 = new b();
    }

    public static int qj() {
        return P9.c.b().f(LongExposureModule.NEXT_UPDATE_DELAY, 6);
    }

    public static void sj(int i10) {
        P9.c.b().i(i10);
    }

    public static void tj(String str, Long l8) {
        i iVar = new i();
        iVar.f3746a = "key_camera_exception";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("camera_stuck", "attr_feature_name");
        iVar.c(str, "attr_error_msg");
        iVar.c(l8, "attr_cost_time");
        iVar.d();
    }

    @Override // com.android.camera.module.K
    public final void Aa(Uri uri, boolean z4, String str, boolean z7) {
        long jB;
        Ti().ifPresent(new C0625t(0, uri, str, z4, z7));
        synchronized (C0550d3.f281a) {
            C0550d3.f281a.getClass();
            jB = C0550d3.a.b(str);
        }
        ArrayList<Uri> arrayList = this.f12014y;
        boolean z10 = (arrayList == null || arrayList.contains(uri) || (jB > 0 && jB - this.f11973V < 0)) ? false : true;
        if (uri != null) {
            H9(uri, z10);
        }
    }

    @Override // com.android.camera.module.K
    public final J2 B() {
        C3090f c3090f = this.f11988k0;
        if (c3090f != null) {
            return c3090f.f27126j;
        }
        return null;
    }

    @Override // com.android.camera.module.K
    @JacocoForceIgnore
    public final boolean C9() {
        return !this.f12008u0;
    }

    @Override // com.android.camera.module.K
    public final C3090f Cf() {
        return this.f11988k0;
    }

    @Override // com.android.camera.ui.d0
    public final boolean Db() {
        C2872i c2872i;
        int iZh = Zh();
        CamLayoutManagerImpl camLayoutManagerImpl = Si().f18264g;
        boolean z4 = C3593b.f29847h;
        return (C3593b.C0436b.f29857a.O0() || iZh == 184 || iZh == 203) && camLayoutManagerImpl != null && (c2872i = camLayoutManagerImpl.f12899h.f12909a) != null && c2872i.isStarted();
    }

    @Override // com.android.camera.module.K
    public final boolean E6() {
        return Si().d().f5201a == M9.c.b;
    }

    @Override // com.android.camera.module.K
    public final ArrayList<Uri> E9() {
        return this.f12014y;
    }

    @Override // com.android.camera.module.K
    public final void Eg(boolean z4) {
        this.f11974W = z4;
    }

    @Override // com.android.camera.module.K
    public final ba.d Fb() {
        return (ba.d) Si().f18263f.getValue();
    }

    @Override // com.android.camera.module.K
    public final boolean Fh() {
        return Si().d().f5201a == M9.c.f5199j;
    }

    @Override // com.android.camera.module.K
    public final void G3() {
        CardImageView cardImageView = this.f11996o0;
        if (cardImageView != null) {
            if (cardImageView.getVisibility() == 8) {
                this.f11954C0 = -1L;
                return;
            } else if (G.c()) {
                LogP.i("ActivityBase", "dismissBlurCover.");
                mj();
            } else {
                this.f12015y0.postAtFrontOfQueue(new RunnableC0556f(this, 0));
            }
        }
        this.f11954C0 = -1L;
    }

    @Override // com.android.camera.module.K
    @JacocoIgnore(ignore = false, key = "isSupportPureSurfaceView", type = 0)
    public final void Gd(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return;
        }
        Rect rectP = C3290b.p(C3294f.n(bitmap.getHeight(), bitmap.getWidth()));
        Log.i("ActivityBase", "showBlurCoverForCapture display rect: " + rectP + ",bitmap: " + bitmap.getWidth() + " x " + bitmap.getHeight(), new Object[0]);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f11996o0.getLayoutParams();
        marginLayoutParams.topMargin = rectP.top;
        marginLayoutParams.leftMargin = rectP.left;
        marginLayoutParams.height = rectP.height();
        marginLayoutParams.width = rectP.width();
        this.f11996o0.a(rectP, MiThemeCompat.getImpl().getOperationPreview().getRadius(this), MiThemeCompat.getImpl().getOperationPreview().getColor());
        runOnUiThread(new RunnableC0645x(0, this, rectP, bitmap));
    }

    @Override // com.android.camera.module.K
    public final void H9(Uri uri, boolean z4) {
        ArrayList<Uri> arrayList = this.f12014y;
        if (arrayList != null) {
            if (arrayList.size() == 100) {
                this.f12014y.remove(0);
            }
            if (z4) {
                this.f12014y.add(uri);
            }
        }
    }

    @Override // com.android.camera.module.K
    public final void K9(Bundle bundle) {
        Q3 q32 = this.f11990l0;
        if (q32 != null) {
            synchronized (q32.f128a) {
                nb.g gVar = q32.d;
                if (gVar != null) {
                    try {
                        gVar.a(bundle);
                    } catch (g.d e) {
                        Log.d("StreamingController", "customClientRequest failed", e);
                    }
                }
            }
        }
    }

    @Override // com.android.camera.ui.d0
    public final void L6(InterfaceC2342g interfaceC2342g, Q0.b bVar) {
        Q3 q32 = this.f11990l0;
        if (q32 == null || q32.f130f == null) {
            return;
        }
        if (bVar.f7951a != 8) {
            Log.d("StreamingController", "onSurfaceTextureUpdated: only ext_texture is supported!", new Object[0]);
            return;
        }
        synchronized (q32.f128a) {
            try {
                if (q32.f130f != null) {
                    b.C0075b c0075b = q32.f138n;
                    Q0.e eVar = (Q0.e) bVar;
                    c0075b.getClass();
                    c0075b.a(eVar.d, eVar.f7955c, eVar.b);
                    b.C0075b c0075b2 = q32.f138n;
                    c0075b2.f5229j = q32.f141q;
                    boolean z4 = q32.e;
                    c0075b2.f5231l = !z4;
                    if (!z4) {
                        if (q32.f140p != 0 && q32.f137m) {
                            System.arraycopy(c0075b2.f7955c, 0, q32.f139o, 0, 16);
                            Matrix.translateM(q32.f139o, 0, 0.5f, 0.5f, 0.0f);
                            Matrix.rotateM(q32.f139o, 0, q32.f140p, 0.0f, 0.0f, 1.0f);
                            Matrix.translateM(q32.f139o, 0, -0.5f, -0.5f, 0.0f);
                            q32.f138n.f7955c = q32.f139o;
                        }
                        if (q32.f136l) {
                            Ma.b bVar2 = q32.f130f;
                            C2341f c2341f = q32.f138n.d;
                            bVar2.i(c2341f.d, c2341f.f22005c);
                        } else {
                            Ma.b bVar3 = q32.f130f;
                            C2341f c2341f2 = q32.f138n.d;
                            bVar3.i(c2341f2.f22005c, c2341f2.d);
                        }
                    } else if (q32.f140p != 0 && ((C2336a) interfaceC2342g).f22000i > ((C2336a) interfaceC2342g).f22001j && q32.f137m) {
                        System.arraycopy(c0075b2.f7955c, 0, q32.f139o, 0, 16);
                        Matrix.translateM(q32.f139o, 0, 0.5f, 0.5f, 0.0f);
                        Matrix.rotateM(q32.f139o, 0, 90.0f, 0.0f, 0.0f, 1.0f);
                        Matrix.translateM(q32.f139o, 0, -0.5f, -0.5f, 0.0f);
                        q32.f138n.f7955c = q32.f139o;
                    }
                    b.C0075b c0075b3 = q32.f138n;
                    c0075b3.f5243x = true;
                    c0075b3.f5228B = EffectController.q().b();
                    q32.f130f.d(q32.f138n, -1L, 0L);
                }
            } finally {
            }
        }
    }

    @Override // com.android.camera.module.K
    public final void Ma(float[] fArr) {
        OISCircleView oISCircleView = this.f11986j0;
        if (oISCircleView == null || fArr == null || fArr.length < 4) {
            return;
        }
        if (oISCircleView.getVisibility() == 8) {
            this.f11986j0.setVisibility(0);
        }
        OISCircleView oISCircleView2 = this.f11986j0;
        float f10 = fArr[3];
        float f11 = fArr[2] - 2048.0f;
        float f12 = oISCircleView2.f15833h;
        float f13 = (f10 - 1536.0f) + f12;
        if (f13 > oISCircleView2.f15835j || f13 < 0.0f) {
            return;
        }
        float f14 = oISCircleView2.f15834i + f11;
        if (f14 > oISCircleView2.f15836k || f14 < 0.0f) {
            return;
        }
        oISCircleView2.f15831f = f13;
        oISCircleView2.f15832g = f14;
        if (Math.abs(f12 - f13) > 25.0f || Math.abs(oISCircleView2.f15834i - oISCircleView2.f15832g) > 25.0f) {
            Paint paint = oISCircleView2.f15829a;
            Resources resources = oISCircleView2.f15830c.getResources();
            int i10 = Sb.b.popup_title_color;
            paint.setColor(resources.getColor(i10));
            oISCircleView2.b.setColor(oISCircleView2.f15830c.getResources().getColor(i10));
        } else {
            Paint paint2 = oISCircleView2.f15829a;
            Resources resources2 = oISCircleView2.f15830c.getResources();
            int i11 = Sb.b.common_color_f5a92d;
            paint2.setColor(resources2.getColor(i11));
            oISCircleView2.b.setColor(oISCircleView2.f15830c.getResources().getColor(i11));
        }
        oISCircleView2.invalidate();
    }

    @JacocoIgnore(ignore = false, key = "supportAutoDownloadFeature", type = 0)
    public void Mi() {
    }

    public final void Ni() {
        String str;
        boolean zN = C1116f.n(Zb().f10117a);
        if (zN && !this.f12011w0 && C2802g.d() && !this.f12013x0) {
            Log.d("ActivityBase", "checkKeyguard: setShowWhenLocked:true", new Object[0]);
            setShowWhenLocked(true);
            this.f12011w0 = false;
            this.f12015y0.sendEmptyMessageDelayed(1, 200L);
        }
        if (!zN) {
            Intent intent = Zb().f10117a;
            if (!"knock".equalsIgnoreCase(intent == null ? null : intent.getStringExtra("com.android.systemui.camera_launch_source"))) {
                Log.d("ActivityBase", "checkKeyguard: setShowWhenLocked:false", new Object[0]);
                super.setShowWhenLocked(false);
            }
        }
        Z.a.f().f21572q = zN && C2802g.d();
        if ((!C1116f.n(Zb().f10117a) || !C2802g.d()) && !this.f12012x && !Yi() && !C3294f.w()) {
            this.f12014y = null;
            this.f11973V = 0L;
        } else if (this.f12014y == null) {
            this.f12014y = new ArrayList<>();
            this.f11973V = System.currentTimeMillis() / 1000;
        }
        StringBuilder sbH = P.h("checkKeyguard: isLockScreenLaunch=", ", isOnLockScreen=", zN);
        sbH.append(C2802g.d());
        sbH.append(", secureUriList is ");
        if (this.f12014y == null) {
            str = "null";
        } else {
            str = "not null (" + this.f12014y.size() + ")";
        }
        sbH.append(str);
        Log.v("ActivityBase", sbH.toString());
    }

    public abstract void Oi(Bundle bundle);

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Pi(Bundle bundle) {
        F0.k kVar;
        int iB;
        int i10 = 9;
        int i11 = 0;
        int i12 = 2;
        boolean z4 = getWindowManager().getDefaultDisplay().getState() == 2;
        boolean zI = Zb().i();
        if (!z4 || zI) {
            Log.d("ActivityBase", "onCreate: addFlag --> FLAG_TURN_SCREEN_ON", new Object[0]);
            setTurnScreenOn(true);
        }
        this.f11988k0 = new C3090f(this);
        l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0571i(this, i11));
        A a10 = !f.c("com.android.camera.showtime", false) ? null : new A();
        this.f11992m0 = a10;
        C3090f c3090f = this.f11988k0;
        if (c3090f != null && a10 != null) {
            c3090f.t(new RunnableC0578j1(i10, c3090f, a10));
        }
        if (Build.VERSION.SDK_INT <= 33) {
            kVar = null;
        } else {
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.o0() || (C3299k.g() && C3294f.z())) {
                kVar = new F0.k();
            }
        }
        this.f11994n0 = kVar;
        C3090f c3090f2 = this.f11988k0;
        if (c3090f2 != null && kVar != null) {
            c3090f2.t(new RunnableC0578j1(i10, c3090f2, kVar));
        }
        C1116f c1116fZb = Zb();
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.o0() && c1116fZb != null && C1116f.t(c1116fZb.f10117a)) {
            Be.k kVar2 = this.f11988k0.f27132p;
            kVar2.getClass();
            LogRE.d("PreviewRenderEngine", "setFrameCountThreshold:0");
            kVar2.k(new D1(kVar2, i12));
        }
        C3090f c3090f3 = this.f11988k0;
        if (c3090f3 != null) {
            boolean z10 = C3593b.f29847h;
            c3593b.e.getClass();
            Be.k kVar3 = c3090f3.f27132p;
            synchronized (kVar3.f1154p) {
                kVar3.f1138Q = true;
            }
        }
        this.f11990l0 = new Q3(this);
        boolean z11 = getResources().getConfiguration().smallestScreenWidthDp >= 600;
        if (C3593b.T()) {
            if (!z11 && getRequestedOrientation() != 1) {
                setRequestedOrientation(1);
            } else if (z11 && !C3594c.d()) {
                setRequestedOrientation(Q1.a.f7969a);
            }
        }
        if (z11 || C3290b.Z()) {
            ScreenOrientationManager screenOrientationManager = new ScreenOrientationManager(this);
            Log.d("ScreenOrientationManager", "sSupportSeamless " + C3299k.g(), new Object[0]);
            this.f11959H0 = screenOrientationManager;
            getLifecycle().addObserver(this.f11959H0);
        }
        this.f11960I0 = new C2674a(this);
        Pair<Integer, Integer> pair = this.f11964M0;
        if (pair != null) {
            iB = pair.second.intValue();
        } else {
            Log.d("ActivityBase", "create layoutManager before intent parsed", new Object[0]);
            q qVarF = Z.a.f();
            iB = qVarF.B(qVarF.f21573r);
        }
        CamLayoutManagerImpl camLayoutManagerImpl = new CamLayoutManagerImpl(this, iB, this.f11960I0, this, this, this);
        getLifecycle().addObserver(camLayoutManagerImpl);
        Si().f18264g = camLayoutManagerImpl;
        if (C3593b.G()) {
            final Q1.d dVar = Q1.e.c().f7980a;
            dVar.getClass();
            dVar.b = new CopyOnWriteArrayList();
            try {
                if (dVar.f7976c == null) {
                    d.b bVar = new d.b();
                    bVar.f7979a = null;
                    Object objNewProxyInstance = Proxy.newProxyInstance(Q1.d.class.getClassLoader(), new Class[]{Class.forName("android.hardware.devicestate.DeviceStateManager$DeviceStateCallback")}, bVar);
                    dVar.f7976c = objNewProxyInstance;
                    d.a aVar = dVar.f7977f;
                    bVar.f7979a = objNewProxyInstance;
                    bVar.b = aVar;
                }
            } catch (ClassNotFoundException e) {
                Log.w("FoldState", e);
            }
            Log.d("FoldState", "init", new Object[0]);
            Executor executor = new Executor() { // from class: Q1.b
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    dVar.e.post(runnable);
                }
            };
            Object obj = dVar.f7976c;
            Object systemService = C3290b.f28093c.getSystemService("device_state");
            Log.d("FoldState", C0594m2.e(obj, "registerCallback "), new Object[0]);
            try {
                Class.forName("android.hardware.devicestate.DeviceStateManager").getDeclaredMethod("registerCallback", Executor.class, Class.forName("android.hardware.devicestate.DeviceStateManager$DeviceStateCallback")).invoke(systemService, executor, obj);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
                Log.w("FoldState", e2);
            }
            dVar.d = true;
            d.c.a();
            M3.a(this);
            ((p) Z.a.f().v(p.class)).x(true);
        }
        c3593b.t0();
        bj();
        C1439d c1439dF = C1439d.f();
        boolean zQ6 = c3593b.e.Q6();
        boolean zA1 = c3593b.a1();
        c3593b.e.getClass();
        float[] fArr = {0.0f, 0.2f, 0.0f};
        if (c1439dF.b == null) {
            c1439dF.b = new Ti.a(Global.getApplication());
        }
        c1439dF.b.getClass();
        if (Ti.a.b) {
            boolean zEquals = HapticCompat.f26590a.equals("2.0");
            if (zEquals) {
                float[] fArr2 = c1439dF.f11763a;
                if (fArr2 != null) {
                    fArr = fArr2;
                }
                c1439dF.d = new C1437b(c1439dF.b, zA1, fArr);
            } else {
                c1439dF.d = new F(c1439dF.b);
            }
            Log.d("VibratorContext", O.b("VibratorContext: init LinearMotorStrategy: isHapticVersion2 = ", zEquals), new Object[0]);
        }
        c1439dF.f11764c = zQ6;
    }

    public abstract void Qi();

    public void Ri() {
        Z3 z3Vi = Vi();
        z3Vi.f230j.post(new X3(z3Vi, 0));
        ij(this.f11992m0);
        ij(this.f11994n0);
        if (this.f11959H0 != null) {
            getLifecycle().removeObserver(this.f11959H0);
            this.f11959H0 = null;
        }
        if (Si().f18264g != null) {
            getLifecycle().removeObserver(Si().f18264g);
            Si().f18264g = null;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.G()) {
            Q1.d dVar = Q1.e.c().f7980a;
            if (dVar.f7976c != null) {
                Log.d("FoldState", "unInit", new Object[0]);
                Object obj = dVar.f7976c;
                Object systemService = C3290b.f28093c.getSystemService("device_state");
                Log.d("FoldState", C0594m2.e(obj, "unregisterCallback "), new Object[0]);
                try {
                    Class.forName("android.hardware.devicestate.DeviceStateManager").getDeclaredMethod("unregisterCallback", Class.forName("android.hardware.devicestate.DeviceStateManager$DeviceStateCallback")).invoke(systemService, obj);
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                    Log.w("FoldState", e);
                }
                dVar.f7976c = null;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = dVar.b;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.clear();
                dVar.b = null;
            }
            dVar.d = false;
        }
        c3593b.t0();
        bj();
    }

    @Override // com.android.camera.module.K
    public final void S(L3.a aVar) {
        if (L3.b.c()) {
            l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0640w(0, this, aVar));
        }
    }

    @NonNull
    public final CameraMainViewModel Si() throws IllegalStateException {
        if (this.f11968Q0 != null) {
            return this.f11968Q0;
        }
        throw new IllegalStateException("called before activity onCreate!");
    }

    @Override // com.android.camera.module.K, com.android.camera.ui.d0
    public final void T(int i10) {
        boolean z4;
        Trace.beginSection("ActivityBase::onFrameAvailable");
        L3.l lVarG = L3.l.g();
        synchronized (lVarG.e) {
            z4 = lVarG.d;
        }
        if (z4) {
            lVarG.c("6:[HAL]startPreview2firstFrame");
            synchronized (lVarG.e) {
                lVarG.d = false;
            }
        }
        if (1 == i10 && this.f11975Y != 0) {
            try {
                final long jCurrentTimeMillis = System.currentTimeMillis() - this.f11975Y;
                this.f11977a0 = System.currentTimeMillis();
                L3.a aVar = L3.a.f4666Y;
                if (lVarG.j(aVar)) {
                    lVarG.b(L3.a.f4673d0, L3.a.f4676f0);
                    lVarG.p(aVar);
                } else {
                    L3.a aVar2 = L3.a.f4673d0;
                    final boolean zJ = lVarG.j(aVar2);
                    long jP = lVarG.p(aVar2, L3.a.f4676f0);
                    if (jP > 2000) {
                        tj("launch_stuck", Long.valueOf(jP));
                    }
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > WorkRequest.MIN_BACKOFF_MILLIS) {
                        throw new IllegalArgumentException("The time cost when start app is illegal: " + jCurrentTimeMillis);
                    }
                    D4.i.a(new InterfaceC2906a() { // from class: D4.e
                        @Override // lf.InterfaceC2906a
                        public final Object invoke() {
                            Ib.i iVar = new Ib.i();
                            iVar.f3746a = "key_camera_performance";
                            Ib.g gVar = new Ib.g();
                            gVar.f3742a = new LinkedHashMap();
                            gVar.b = new LinkedHashMap();
                            gVar.e = new LinkedHashMap();
                            iVar.b = gVar;
                            iVar.a(new a("start_app_cost", Long.valueOf(jCurrentTimeMillis)));
                            iVar.c(Integer.valueOf(zJ ? 1 : 0), "attr_cold_launch");
                            iVar.d();
                            return s.f9920a;
                        }
                    });
                    Log.d("ActivityBase", "onFrameAvailable: trackStartAppCost: " + jCurrentTimeMillis, new Object[0]);
                    l.u(CameraSchedulers.sCameraWorkScheduler, new U(zJ));
                }
            } catch (IllegalArgumentException e) {
                Log.w("ActivityBase", e.getMessage() + ", start time: " + this.f11975Y + ", now: " + System.currentTimeMillis(), new Object[0]);
            }
            this.f11975Y = 0L;
            if (!this.f11991m) {
                q3.b.j().f(o.Y());
            }
        } else if (this.f11976Z != 0 && D4.i.f1855i == 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Log.d("ActivityBase", V1.A.c(jCurrentTimeMillis2 - this.f11976Z, "onFrameAvailable: trackModeSwitchCost: "), new Object[0]);
            final long jCurrentTimeMillis3 = System.currentTimeMillis() - this.f11977a0;
            final int i11 = D4.i.f1856j;
            final int i12 = D4.i.f1857k;
            final long j10 = jCurrentTimeMillis2 - D4.i.e;
            D4.i.f1856j = 0;
            D4.i.f1857k = 0;
            D4.i.a(new InterfaceC2906a() { // from class: D4.c
                @Override // lf.InterfaceC2906a
                public final Object invoke() {
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_camera_performance";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    int i13 = i.b;
                    int i14 = i.f1851c;
                    int i15 = i.d;
                    iVar.a(new n(i13, jCurrentTimeMillis3, i14, i11, i12, i15));
                    iVar.a(new a(null, Long.valueOf(j10)));
                    iVar.d();
                    return s.f9920a;
                }
            });
            this.f11977a0 = System.currentTimeMillis();
            long jP2 = lVarG.p(L3.a.f4666Y);
            if (jP2 > 2000) {
                tj("switch_module", Long.valueOf(jP2));
            }
            L3.a aVar3 = L3.a.f4664V;
            if (lVarG.j(aVar3)) {
                lVarG.p(aVar3);
            } else {
                L3.a aVar4 = L3.a.f4665W;
                if (lVarG.j(aVar4)) {
                    lVarG.p(aVar4);
                }
            }
            this.f11976Z = 0L;
            l.u(CameraSchedulers.sCameraWorkScheduler, new U(false));
        }
        if (D4.i.f1855i != 0) {
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            Log.d("ActivityBase", Q.d(jCurrentTimeMillis4, D4.i.f1855i, new StringBuilder("onFrameAvailable: trackCameraSwitchCost: ")), new Object[0]);
            final long jCurrentTimeMillis5 = System.currentTimeMillis() - this.f11977a0;
            final long j11 = jCurrentTimeMillis4 - D4.i.f1855i;
            final int i13 = D4.i.f1856j;
            final int i14 = D4.i.f1857k;
            D4.i.f1855i = 0L;
            D4.i.f1856j = 0;
            D4.i.f1857k = 0;
            D4.i.a(new InterfaceC2906a() { // from class: D4.f
                @Override // lf.InterfaceC2906a
                public final Object invoke() {
                    Ib.i iVar = new Ib.i();
                    iVar.f3746a = "key_camera_performance";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.a(new m(i.f1852f, jCurrentTimeMillis5, i.f1853g, i.f1854h, i13, i14));
                    iVar.a(new a(null, Long.valueOf(j11)));
                    iVar.d();
                    return s.f9920a;
                }
            });
            this.f11977a0 = System.currentTimeMillis();
            long jP3 = lVarG.p(L3.a.f4712y);
            if (jP3 > 2000) {
                tj("switch_lens", Long.valueOf(jP3));
            }
            l.u(CameraSchedulers.sCameraWorkScheduler, new U(false));
        }
        ej(i10);
        Trace.endSection();
    }

    @Override // com.android.camera.module.K
    public final void T6() {
        Vi().c();
    }

    @Override // com.android.camera.ui.d0
    public synchronized void Td(int i10) {
        Log.d("ActivityBase", "updateSurfaceState: " + i10, new Object[0]);
        this.f11970S0 = i10;
    }

    public final Optional<J> Ti() {
        return Optional.ofNullable(Si().f18266i);
    }

    @Override // com.android.camera.module.K
    public final void U7() {
        C0833f.b(LifecycleOwnerKt.getLifecycleScope(this), null, new R.c(this, null), 3);
    }

    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final Rect Ui(int i10, int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f11982f0.getLayoutParams();
        Rect rect = new Rect(layoutParams.getMarginStart(), layoutParams.topMargin, layoutParams.getMarginStart() + layoutParams.width, layoutParams.topMargin + layoutParams.height);
        if (i10 == i11) {
            return rect;
        }
        Size sizeJ = C3294f.j();
        int i12 = ((i11 - i10) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        boolean z4 = i10 == 90 || i10 == 270;
        int height = z4 ? sizeJ.getHeight() : sizeJ.getWidth();
        int width = z4 ? sizeJ.getWidth() : sizeJ.getHeight();
        Rect rect2 = new Rect();
        if (i12 == 0) {
            rect2.set(rect);
        } else if (i12 == 90) {
            rect2.set(rect.top, height - rect.right, rect.bottom, height - rect.left);
        } else if (i12 == 180) {
            rect2.set(height - rect.right, width - rect.bottom, height - rect.left, width - rect.top);
        } else if (i12 == 270) {
            rect2.set(width - rect.bottom, rect.left, width - rect.top, rect.right);
        }
        return rect2;
    }

    @Override // com.android.camera.module.K
    @JacocoForceIgnore
    public final void V2(int i10) {
        Locale locale = Locale.ENGLISH;
        Log.d("ActivityBase", M.f("handleCameraError: recovering = ", ", paused = ", this.f11956E0, this.f11991m), new Object[0]);
        if (this.f11956E0 || this.f11991m || -1 == i10) {
            return;
        }
        if (this.f11978b0 == 0 || System.currentTimeMillis() - this.f11978b0 >= C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            D4.i.f1857k++;
            this.f11978b0 = System.currentTimeMillis();
        }
        this.f11957F0 = String.valueOf(i10);
        this.f11956E0 = true;
        this.f12015y0.sendEmptyMessageDelayed(7, 5000L);
    }

    @NonNull
    public final Z3 Vi() {
        Looper looper;
        if (this.f11979c0 == null) {
            Z3 z32 = new Z3();
            z32.f225c = new WeakReference(this);
            L3.i iVarE = L3.l.g().e("ThumbnailUpdaterWork");
            if (iVarE == null) {
                HandlerThread handlerThread = new HandlerThread("ThumbnailUpdaterWork");
                z32.f229i = handlerThread;
                handlerThread.start();
                looper = z32.f229i.getLooper();
            } else {
                z32.f229i = iVarE.f4726a;
                looper = iVarE.b;
            }
            z32.f230j = new Handler(looper);
            this.f11979c0 = z32;
        }
        return this.f11979c0;
    }

    @Override // g3.InterfaceC2629e
    public final void W3(boolean z4) {
        int i10 = 0;
        Log.d("ActivityBase", O.b("onExternalDeviceStateChanged: ", z4), new Object[0]);
        if (Z.a.f().O()) {
            if (!z4 || d3.k.d()) {
                boolean z7 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.E();
                c3593b.E();
                if (!z4) {
                    B.impl().ifPresent(new A.F(i10));
                }
                e1.impl().ifPresent(new A.G(i10));
                InterfaceC1082m.impl().ifPresent(new H(z4));
            }
        }
    }

    public final void Wi(Class cls, String str, String str2, boolean z4) {
        if (E6()) {
            return;
        }
        Intent intent = new Intent("android.settings.SETTINGS");
        intent.putExtra("from_where", Zh());
        intent.putExtra("is_need_highlight", z4);
        if (str2 != null) {
            intent.putExtra("highlight_preference_key", str2);
        }
        intent.putExtra("target_tag", str);
        intent.setClass(this, cls);
        startActivity(intent);
        yh(M9.c.b);
    }

    public final boolean Xi() {
        boolean z4;
        HandlerThreadC1434a.b bVarC = ca.d.c();
        if (bVarC != null) {
            Iterator<HandlerThreadC1434a.C0197a> it = bVarC.b().iterator();
            while (it.hasNext()) {
                if (it.next().e != null) {
                    z4 = true;
                    break;
                }
            }
            z4 = false;
        } else {
            z4 = false;
        }
        Boolean bool = (Boolean) Ti().map(new C0635v(0)).orElse(Boolean.FALSE);
        boolean zBooleanValue = bool.booleanValue();
        Log.d("ActivityBase", "isCameraAliveWhenResume: releaseByModule: " + this.f11952A0 + ", isModuleAlive: " + bool + ", isCameraDevicesAlive: " + z4, new Object[0]);
        return (this.f11952A0 || zBooleanValue) && z4;
    }

    public final boolean Yi() {
        return ((Boolean) Ti().map(new C0561g(0)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // com.android.camera.module.K
    public void Z(int i10, int i11) {
        if (this.f11988k0 != null) {
            u0 u0Var = (u0) Z.a.i().v(u0.class);
            boolean z4 = C3294f.f28104j > C3294f.f28105k && u0Var != null && u0Var.b() == 3;
            C3090f c3090f = this.f11988k0;
            c3090f.getClass();
            Size size = new Size(i10, i11);
            StringBuilder sb2 = new StringBuilder("setPreviewSize oldSize:");
            Be.k kVar = c3090f.f27132p;
            sb2.append(kVar.f1147i);
            sb2.append(" newSize:");
            sb2.append(size);
            LogRE.d("PreviewRenderEngine", sb2.toString());
            if (!size.equals(kVar.f1147i)) {
                kVar.f1147i = size;
                kVar.f1148j = z4;
                int iL = z4 ? bc.f.l(size) : bc.f.k(size);
                int iK = z4 ? bc.f.k(size) : bc.f.l(size);
                Oe.a aVar = kVar.f1155q;
                aVar.d(iL, iK);
                Be.a aVar2 = new Be.a(kVar, 1);
                if (aVar.e()) {
                    kVar.l(new RunnableC3235a(aVar2), -1L);
                } else {
                    kVar.k(aVar2);
                }
            }
            J2 j22 = c3090f.f27126j;
            if (j22 != null) {
                j22.g(i10, i11);
            }
            if (z4) {
                c3090f.f27125i = new Size(Math.min(i10, i11), Math.max(i10, i11));
            } else {
                c3090f.f27125i = new Size(Math.max(i10, i11), Math.min(i10, i11));
            }
        }
    }

    @Override // com.android.camera.module.K
    public InterfaceC3182c Z5() {
        return null;
    }

    @Override // com.android.camera.module.K
    public final void Z6() {
        if (E6()) {
            return;
        }
        q qVarF = Z.a.f();
        int i10 = qVarF.f21573r;
        Intent intent = new Intent();
        intent.putExtra("from_where", Zh());
        intent.putExtra("intent_type", i10);
        if (i10 == 2) {
            intent.putExtra("intent_video_quality", qVarF.f21574s);
        }
        if (C1116f.n(Zb().f10117a)) {
            C1116f.w(intent, true);
        }
        intent.setClass(this, CameraPreferenceActivity.class);
        startActivity(intent);
        yh(M9.c.b);
        G4.a.f("goto_settings", null, null, "none");
    }

    @Override // com.android.camera.module.K
    public final C1116f Zb() {
        return (C1116f) Si().f18262c.getValue();
    }

    @Override // com.android.camera.module.K
    public final int Zh() {
        return ((Integer) Si().c().filter(new C0606p(0)).map(new C0611q(0)).orElse(160)).intValue();
    }

    public final boolean Zi() {
        return ((Boolean) Si().c().map(new C0581k(0)).map(new C0586l(0)).orElse(Boolean.FALSE)).booleanValue();
    }

    public final boolean aj() {
        return Si().d().f5201a == M9.c.f5197h;
    }

    public final void bj() {
        StringBuilder sb2 = new StringBuilder("isMainScreen: ");
        DualScreenManager.e.a();
        sb2.append(DualScreenManager.d(this));
        Log.d("ActivityBase", sb2.toString(), new Object[0]);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
    }

    public final boolean cj() {
        if (Zb().h()) {
            return ((Boolean) InterfaceC1069f0.impl().map(new C0630u(0)).orElse(Boolean.FALSE)).booleanValue();
        }
        return false;
    }

    public final boolean dj() {
        return (N3.d.b() && com.xiaomi.camera.cta.requester.c.c() && (!o.c0(this.f12010w) || N3.d.c())) ? false : true;
    }

    @UiThread
    public abstract void ej(int i10);

    @JacocoForceIgnore
    public void fj(a.C0140a c0140a) {
    }

    @Override // com.android.camera.ui.d0
    public final int getDisplayRotation() {
        return C3294f.f(this);
    }

    @Override // com.android.camera.module.K
    public final c1.l getModeUI() {
        return Si().f18265h;
    }

    @Override // com.android.camera.module.K
    public final int getOrientation() {
        return this.f11995o;
    }

    @Override // com.android.camera.module.K
    public final Oe.a getSurfaceTexture() {
        C3090f c3090f = this.f11988k0;
        if (c3090f != null) {
            return c3090f.f27132p.f1155q;
        }
        return null;
    }

    public void gj() {
    }

    @Override // com.android.camera.module.K
    public final long h0() {
        C3090f c3090f = this.f11988k0;
        if (c3090f != null) {
            return c3090f.r();
        }
        return 0L;
    }

    @Override // com.android.camera.module.K
    public final void h7() {
        Vi().h(true, true);
    }

    @Override // com.android.camera.module.K
    public final boolean h8() {
        return Si().d().f5201a == M9.c.e;
    }

    @Override // com.android.camera.module.K
    public final void hb() {
        Vi().d(true);
    }

    @JacocoForceIgnore
    public void hj() {
        this.f11956E0 = false;
        this.f11957F0 = null;
        this.f12015y0.removeMessages(7);
    }

    @Override // com.android.camera.module.K
    @JacocoForceIgnore
    public final void i1(int i10, boolean z4) {
        if (isFinishing()) {
            return;
        }
        final boolean z7 = i10 == R.string.f7g || i10 == R.string.g2k || i10 == R.string.f7f;
        LogK.e("ActivityBase", "showErrorAndFinish: " + getResources().getString(i10));
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: A.n
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                int i12 = ActivityBase.f11951V0;
                ActivityBase activityBase = this.f341a;
                activityBase.getClass();
                if (z7) {
                    C2767a.b();
                }
                F3.f.T().reset();
                activityBase.finish();
            }
        };
        AlertDialog.a aVar = new AlertDialog.a(this);
        aVar.d(false);
        aVar.k(android.R.attr.alertDialogIcon);
        aVar.H(R.string.f4w);
        aVar.n(i10);
        aVar.u(R.string.fg5, onClickListener);
        AlertDialog alertDialogL = aVar.L();
        if (z7) {
            i iVar = new i();
            iVar.f3746a = "key_camera_exception";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("camera_error_dialog_show", "attr_feature_name");
            iVar.d();
        }
        if (C2797b.f22996l && !z4 && C3594c.f29864j && z7 && !C2797b.f22986c) {
            if (C3414a.a(true)) {
                i iVar2 = new i();
                iVar2.f3746a = "key_camera_exception";
                Ib.g gVar2 = new Ib.g();
                gVar2.f3742a = new LinkedHashMap();
                gVar2.b = new LinkedHashMap();
                gVar2.e = new LinkedHashMap();
                iVar2.b = gVar2;
                iVar2.c("camera_broadcast_kill_service", "attr_feature_name");
                iVar2.d();
                tj("kill_provider", 2000L);
            }
            Button button = alertDialogL.getButton(-3);
            button.setEnabled(false);
            alertDialogL.setOnDismissListener(new DialogInterfaceOnDismissListenerC0601o(new V(this, button).start(), 0));
        }
        this.f12009v0 = alertDialogL;
    }

    @Override // com.android.camera.module.K
    public final void i8() {
        this.f11958G0 = true;
    }

    @Override // com.android.camera.module.K
    public final void ie(W3 w32, boolean z4, boolean z7) {
        Vi().g(w32, z4, z7, true);
    }

    public final void ij(Me.C c6) {
        C3090f c3090f = this.f11988k0;
        if (c3090f == null || c6 == null) {
            return;
        }
        c3090f.t(new Fc.k(9, c3090f, c6));
    }

    @Override // com.android.camera.module.K
    public final boolean isActivityPaused() {
        return this.f11991m;
    }

    @Override // com.android.camera.ui.d0
    public final boolean isPurePreview() {
        J j10 = Si().f18266i;
        return j10 != null && j10.isPurePreview();
    }

    public final boolean isRecording() {
        return ((Boolean) Si().c().map(new A.J(0)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // com.android.camera.module.K
    @JacocoForceIgnore
    public final void jc(int i10) {
        if (this.f11991m) {
            return;
        }
        ((Camera) this).ac(StartControl.create(i10).setViewConfigType(3).setNeedBlurAnimation(true));
    }

    public void jj() {
    }

    @Override // com.android.camera.module.K
    public final void ke(String str) {
        if (((AlertDialog) this.f12766g.getValue()).isShowing()) {
            return;
        }
        b4.e(Global.getContext(), str, true);
    }

    public abstract void kj();

    public void lj() {
    }

    @Override // F0.h
    public final boolean m9(int i10) {
        try {
            Single.just(new E3.l(224, Si().f18266i)).map(new E3.h(Zh(), i10)).subscribe();
            return true;
        } catch (Exception e) {
            Log.e("ActivityBase", S.h(e, new StringBuilder("updateLayout: ")), new Object[0]);
            return false;
        }
    }

    @Override // com.android.camera.ui.d0
    @JacocoForceIgnore
    public final void mi(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        int iN = C3294f.n(bitmap.getHeight(), bitmap.getWidth());
        Rect rectQ = C3290b.q(iN, false);
        J j10 = Si().f18266i;
        if (j10 != null && this.f11966O0 == 180 && (j10.getModuleIndex() == 180 || j10.getModuleIndex() == 167)) {
            rectQ = C3290b.q(iN, true);
        }
        Log.i("ActivityBase", "showBlurCoverForSwitch display rect: " + rectQ + ",bitmap: " + bitmap.getWidth() + " x " + bitmap.getHeight(), new Object[0]);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f11996o0.getLayoutParams();
        marginLayoutParams.topMargin = rectQ.top;
        marginLayoutParams.leftMargin = rectQ.left;
        marginLayoutParams.height = rectQ.height();
        marginLayoutParams.width = rectQ.width();
        this.f11996o0.a(rectQ, MiThemeCompat.getImpl().getOperationPreview().getRadius(this), MiThemeCompat.getImpl().getOperationPreview().getColor());
        runOnUiThread(new I(0, this, rectQ, bitmap));
    }

    public final void mj() {
        this.f11996o0.setVisibility(8);
        if (this.f11954C0 > -1 && SystemClock.uptimeMillis() - this.f11954C0 > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            String str = B.b.e;
            b.C0005b.f1035a.a(3, -1, Zh(), System.currentTimeMillis());
        }
        this.f11954C0 = -1L;
    }

    @Override // com.android.camera.module.K, com.android.camera.ui.d0
    public void n() {
        J j10 = Si().f18266i;
        if (!this.f11965N0) {
            G3();
            this.f11965N0 = j10 != null && j10.isPurePreview();
        }
        this.f11966O0 = j10 != null ? j10.getModuleIndex() : 0;
    }

    @Override // com.android.camera.module.K
    public final void n3(int i10) {
        Q3 q32 = this.f11990l0;
        if (q32 != null) {
            q32.f(i10);
        }
    }

    public final boolean nj() {
        return ((C1116f.n(Zb().f10117a) && C2802g.d()) || this.f12012x || Yi() || C3294f.w()) && Si().d().b == M9.c.f5193a;
    }

    public final void oj(Bitmap bitmap) {
        Rect rectH = v.h();
        Log.i("ActivityBase", "showBlurView display rect: " + rectH + ",bitmap: " + bitmap.getWidth() + "x" + bitmap.getHeight() + ", uiStyle: " + ((u0) Z.a.i().v(u0.class)).a(false), new Object[0]);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f11996o0.getLayoutParams();
        marginLayoutParams.topMargin = rectH.top;
        marginLayoutParams.setMarginStart(rectH.left);
        marginLayoutParams.height = rectH.height();
        marginLayoutParams.width = rectH.width();
        this.f11996o0.a(rectH, MiThemeCompat.getImpl().getOperationPreview().getRadius(this), MiThemeCompat.getImpl().getOperationPreview().getColor());
        this.f11996o0.setLayoutParams(marginLayoutParams);
        runOnUiThread(new D(0, this, rectH, bitmap));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(final int i10, final int i11, final Intent intent) {
        super.onActivityResult(i10, i11, intent);
        Ti().ifPresent(new Consumer() { // from class: A.h
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                int i12 = ActivityBase.f11951V0;
                ActivityBase activityBase = this.f308a;
                activityBase.getClass();
                ((com.android.camera.module.J) obj).onActivityResult(activityBase, i10, i11, intent);
            }
        });
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    @JacocoIgnore(ignore = false, key = "supportMultiWindow", type = 0)
    public void onConfigurationChanged(Configuration configuration) {
        int i10 = 0;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.q2()) {
            P9.c.b().a(2000, Process.myPid());
        }
        C3290b.I(this);
        Q3 q32 = this.f11990l0;
        if (q32 != null) {
            q32.f140p = C3294f.f(this);
        }
        super.onConfigurationChanged(configuration);
        boolean zC = Si().f18264g != null ? Si().f18264g.c(configuration) : false;
        ScreenOrientationManager screenOrientationManager = this.f11959H0;
        if (screenOrientationManager != null && !zC) {
            zC = screenOrientationManager.c(configuration);
        }
        if (zC && isRecording()) {
            Ti().ifPresent(new r(i10));
        }
    }

    @Override // com.android.camera.base.activity.BaseActivity, miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Log.d("ActivityBase", "onCreate + " + hashCode(), new Object[0]);
        G.a();
        this.f11968Q0 = (CameraMainViewModel) new ViewModelProvider(this).get(CameraMainViewModel.class);
        int iQj = qj();
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.q2()) {
            P9.c.b().a(c3593b.e.H0(), Process.myPid(), CameraSchedulers.CAMERA_SETUP_TID, ca.d.d().b.getThreadId());
        }
        N9.f.a(800, 0);
        L3.l lVarG = L3.l.g();
        if (lVarG.f4747o) {
            l.u(Schedulers.computation(), new A3.F(lVarG, 6));
        } else {
            LogP.i("PerformanceManager", "not allow traceStart");
        }
        Zb().x(getIntent());
        C1116f c1116fZb = Zb();
        c1116fZb.getClass();
        c1116fZb.b = getReferrer();
        q3.b bVarJ = q3.b.j();
        boolean zH = q3.b.h(this);
        boolean zA = Zb().a(this);
        boolean zY = o.Y();
        bVarJ.b = zH;
        bVarJ.f27600c = zA;
        bVarJ.d = zY;
        bVarJ.i();
        Oi(bundle);
        Qi();
        if (C3294f.r()) {
            C2796a.e(getWindow());
        }
        if (MiThemeCompat.getImpl().getOperationCommon().supportThemeOxanium()) {
            setTheme(R.style.hew);
        }
        super.onCreate(bundle);
        Pi(bundle);
        l4.C.f23465s.observe(this, new A.L(this, 0));
        CameraAgentProvider.b.observe(this, new Observer() { // from class: A.b
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:409:0x0848, code lost:
            
                if (r0.isContain(r10, r0.getItems(), true) == false) goto L117;
             */
            /* JADX WARN: Code restructure failed: missing block: B:414:0x0860, code lost:
            
                if (r0.isContain("normal", r0.getItems(), true) != false) goto L421;
             */
            /* JADX WARN: Code restructure failed: missing block: B:754:0x1064, code lost:
            
                if (r0.b == false) goto L755;
             */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:147:0x02ec  */
            /* JADX WARN: Removed duplicated region for block: B:150:0x0305  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x0327  */
            /* JADX WARN: Removed duplicated region for block: B:154:0x0331  */
            /* JADX WARN: Removed duplicated region for block: B:159:0x0352 A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:193:0x04f9  */
            /* JADX WARN: Removed duplicated region for block: B:346:0x073e  */
            /* JADX WARN: Removed duplicated region for block: B:423:0x0898  */
            /* JADX WARN: Removed duplicated region for block: B:460:0x09dd  */
            /* JADX WARN: Removed duplicated region for block: B:466:0x09f4  */
            /* JADX WARN: Removed duplicated region for block: B:473:0x0a04  */
            /* JADX WARN: Removed duplicated region for block: B:474:0x0a15  */
            /* JADX WARN: Removed duplicated region for block: B:480:0x0a36  */
            /* JADX WARN: Removed duplicated region for block: B:506:0x0adb  */
            @Override // androidx.view.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onChanged(Object obj) {
                com.android.camera.features.mode.capture.s sVar;
                int iZh;
                String str;
                final String strValueOf;
                String str2;
                String string;
                int iC;
                int iIntValue;
                e0.e eVar;
                String str3;
                SimpleArrayMap<Float, Float> simpleArrayMap;
                float fFloatValue;
                float fFloatValue2;
                float f10;
                String str4;
                boolean z4;
                boolean z7;
                com.android.camera.data.data.c cVar;
                int iIntValue2;
                final String str5;
                InterfaceC1098u0 interfaceC1098u0A;
                String str6;
                AbstractC1286a abstractC1286a;
                int i10;
                String str7;
                boolean z10;
                final int i11 = 0;
                final int i12 = 1;
                ActivityBase activityBase = this.f248a;
                CameraAgentProvider.FunctionInput functionInput = (CameraAgentProvider.FunctionInput) obj;
                int i13 = ActivityBase.f11951V0;
                if (activityBase.Si().f18266i == null || !activityBase.Si().f18266i.getCameraManager().i0()) {
                    Log.d("ActivityBase", "agent function detected, module not ready", new Object[0]);
                    C0638v2.a(1, functionInput.d, functionInput.e);
                    return;
                }
                new com.android.camera.features.mode.capture.r();
                sVar = new com.android.camera.features.mode.capture.s();
                String str8 = functionInput.f15865a;
                String str9 = functionInput.b;
                String str10 = functionInput.f15866c;
                String str11 = functionInput.d;
                String str12 = functionInput.e;
                sVar.f13058a = str8;
                sVar.b = str9;
                sVar.f13059c = str10;
                sVar.d = str11;
                sVar.e = str12;
                iZh = activityBase.Zh();
                str = sVar.f13058a;
                strValueOf = sVar.b;
                str2 = sVar.f13059c;
                Z.a.i().f21947n = new Pair<>(Integer.valueOf(Z.a.f().A(iZh)), Integer.valueOf(iZh));
                if (!C2797b.f22994j) {
                    Z.a.i().f21946m = str;
                }
                String str13 = TextUtils.isEmpty(str2) ? strValueOf : str2;
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_action";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a(new B4.a(iZh, "agent_function", str, str13));
                iVar.d();
                str.getClass();
                string = null;
                switch (str) {
                    case "ComponentLiveTimerBurstCount":
                        d0.e eVar2 = (d0.e) Z.a.g().v(d0.e.class);
                        eVar2.getClass();
                        string = activityBase.getString(O9.f.timer_burst_param_total_count);
                        iC = com.android.camera.features.mode.capture.r.c(eVar2, iZh, strValueOf, str2);
                        break;
                    case "ComponentLiveTimerBurst":
                        d0.d dVar = (d0.d) Z.a.g().v(d0.d.class);
                        dVar.getClass();
                        string = activityBase.getString(O9.f.timer_burst);
                        iC = com.android.camera.features.mode.capture.r.b(dVar, iZh, strValueOf);
                        break;
                    case "ComponentConfigMotionCapture":
                        b0.L l8 = (b0.L) Z.a.a().v(b0.L.class);
                        l8.getClass();
                        string = activityBase.getString(O9.f.pref_camera_predictive_shutter_title);
                        if (iZh == 171) {
                            boolean z11 = C3593b.f29847h;
                            if (C3593b.C0436b.f29857a.e.W0() != 0) {
                                break;
                            }
                            iC = 1;
                            break;
                        }
                        android.util.Pair<Integer, String> componentValueJudgeSelect = l8.getComponentValueJudgeSelect(iZh, strValueOf);
                        iIntValue = ((Integer) componentValueJudgeSelect.first).intValue();
                        String str14 = (String) componentValueJudgeSelect.second;
                        if (!TextUtils.isEmpty(str14) && iIntValue != 1) {
                            V3.B.impl().ifPresent(new C0705l0(str14, 3));
                            iIntValue = 0;
                        }
                        iC = iIntValue;
                        break;
                    case "ComponentConfigTrueColour":
                        C1411c c1411c = (C1411c) Z.a.a().v(C1411c.class);
                        c1411c.getClass();
                        string = activityBase.getString(O9.f.pref_true_colour_video_mode_title);
                        if (c1411c.isSupportMode(iZh) && c1411c.e) {
                            strValueOf.getClass();
                            if (strValueOf.equals(com.android.camera.data.data.c.VALUE_ON) ? !c1411c.j() : !strValueOf.equals(com.android.camera.data.data.c.VALUE_OFF) || c1411c.j()) {
                                V3.B.impl().ifPresent(new Consumer() { // from class: com.android.camera.features.mode.capture.m
                                    @Override // java.util.function.Consumer
                                    public final void accept(Object obj2) {
                                        V3.B b4 = (V3.B) obj2;
                                        switch (i12) {
                                            case 0:
                                                b4.B1(226, strValueOf);
                                                break;
                                            default:
                                                b4.fb(strValueOf);
                                                break;
                                        }
                                    }
                                });
                            }
                            iC = 0;
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentConfigFlash":
                        b0.D d10 = (b0.D) Z.a.a().v(b0.D.class);
                        d10.getClass();
                        string = activityBase.getString(O9.f.pref_camera_flashmode_title);
                        if (!d10.y(iZh)) {
                            if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(strValueOf) && !d10.isContain(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, d10.getItems(), true) && d10.isContain(ExifInterface.GPS_MEASUREMENT_2D, d10.getItems(), true)) {
                                strValueOf = ExifInterface.GPS_MEASUREMENT_2D;
                            }
                            if (!d10.isEmpty() && d10.isContain(strValueOf, d10.getItems(), true)) {
                                final String componentValue = d10.getComponentValue(iZh);
                                if (!componentValue.equals(strValueOf)) {
                                    Y.a.f10219f.getClass();
                                    Y.a.n(iZh, false, false, false, false);
                                }
                                final boolean zR = ((b0.F) Z.a.a().v(b0.F.class)).r(iZh, componentValue, strValueOf);
                                if (zR) {
                                    V3.e1.impl().ifPresent(new Vc.a(6));
                                }
                                V3.B.impl().ifPresent(new Consumer() { // from class: com.android.camera.features.mode.capture.l
                                    @Override // java.util.function.Consumer
                                    public final void accept(Object obj2) {
                                        ((V3.B) obj2).Nh(componentValue, strValueOf, zR);
                                    }
                                });
                                V3.c1.impl().ifPresent(new C0732u1(strValueOf, 1));
                                V3.j1.impl().ifPresent(new r(28));
                                iC = 0;
                            }
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentConfigRatio":
                        b0.U u10 = (b0.U) Z.a.a().v(b0.U.class);
                        u10.getClass();
                        string = activityBase.getString(O9.f.pref_camera_picturesize_title_simple_mode);
                        if (!u10.isEmpty() && u10.getItems().size() != 1 && iZh != 175 && iZh != 187) {
                            String componentValue2 = u10.getComponentValue(iZh);
                            List<com.android.camera.data.data.d> items = u10.getItems();
                            if (strValueOf.equals("full")) {
                                Iterator<com.android.camera.data.data.d> it = items.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        com.android.camera.data.data.d next = it.next();
                                        if (next.f12801m == R.string.etk) {
                                            strValueOf = next.f12804p;
                                        }
                                    }
                                }
                            }
                            if (u10.isContain(strValueOf, items, true)) {
                                if (!strValueOf.equals(componentValue2)) {
                                    u10.setComponentValue(iZh, strValueOf);
                                    V3.B.impl().ifPresent(new C0723r1(strValueOf, 1));
                                    V3.j1.impl().ifPresent(new com.android.camera.features.mode.capture.i(0));
                                }
                                iC = 0;
                            }
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentLiveReferenceLine":
                        C2189b c2189b = (C2189b) Z.a.g().v(C2189b.class);
                        c2189b.getClass();
                        string = activityBase.getString(O9.f.pref_camera_reference_capture_title);
                        if (c2189b.isSupportMode(iZh)) {
                            eVar = (e0.e) Z.a.f().v(e0.e.class);
                            strValueOf.getClass();
                            switch (strValueOf) {
                                case "golden_section":
                                    eVar.h(true);
                                    break;
                                case "jiugongge":
                                    eVar.h(true);
                                    break;
                                case "off":
                                    eVar.h(false);
                                    break;
                            }
                            V3.B.impl().ifPresent(new com.android.camera.features.mode.capture.h(strValueOf, 0));
                            V3.j1.impl().ifPresent(new C0680f(24));
                            iC = 0;
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentConfigPortraitRepair":
                        b0.O o10 = (b0.O) Z.a.a().v(b0.O.class);
                        o10.getClass();
                        string = activityBase.getString(O9.f.config_name_portrait_repair);
                        if (o10.b) {
                            strValueOf.getClass();
                            if (strValueOf.equals(com.android.camera.data.data.c.VALUE_ON) ? !com.android.camera.data.data.h.H0() : !strValueOf.equals(com.android.camera.data.data.c.VALUE_OFF) || com.android.camera.data.data.h.H0()) {
                                V3.B.a().i7(MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR);
                            }
                            iC = 0;
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentConfigLiveShot":
                        b0.G g2 = (b0.G) Z.a.a().v(b0.G.class);
                        g2.getClass();
                        string = activityBase.getString(O9.f.pref_retain_live_shot);
                        android.util.Pair<Integer, String> componentValueJudgeSelect2 = g2.getComponentValueJudgeSelect(iZh, strValueOf);
                        if (((Integer) componentValueJudgeSelect2.first).intValue() != 1) {
                            strValueOf.getClass();
                            if (strValueOf.equals(com.android.camera.data.data.c.VALUE_ON) ? !com.android.camera.data.data.j.L() : !strValueOf.equals(com.android.camera.data.data.c.VALUE_OFF) || com.android.camera.data.data.j.L()) {
                                iIntValue = ((Integer) componentValueJudgeSelect2.first).intValue();
                                if (!TextUtils.isEmpty((String) componentValueJudgeSelect2.second) && iIntValue != 1) {
                                    V3.B.impl().ifPresent(new com.android.camera.features.mode.capture.f(1));
                                    iIntValue = 0;
                                }
                                iC = iIntValue;
                                break;
                            }
                            iC = 0;
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentRunningMacroMode":
                        f0.Y y10 = (f0.Y) Z.a.i().v(f0.Y.class);
                        y10.getClass();
                        string = activityBase.getString(O9.f.macro_mode);
                        if (TextUtils.isEmpty(str2)) {
                            android.util.Pair<Integer, String> componentValueJudgeSelect3 = y10.getComponentValueJudgeSelect(iZh, strValueOf);
                            iIntValue = ((Integer) componentValueJudgeSelect3.first).intValue();
                            str3 = (String) componentValueJudgeSelect3.second;
                        } else {
                            android.util.Pair<Integer, String> componentValueJudgeSelect4 = y10.getComponentValueJudgeSelect(iZh, str2);
                            iIntValue = ((Integer) componentValueJudgeSelect4.first).intValue();
                            str3 = (String) componentValueJudgeSelect4.second;
                        }
                        if (!TextUtils.isEmpty(str3) && iIntValue != 1) {
                            V3.B.impl().ifPresent(new C0673d0(str3, 5));
                            iC = 0;
                            break;
                        }
                        iC = iIntValue;
                        break;
                    case "ComponentRunningFocal":
                        f0.P p10 = (f0.P) Z.a.i().v(f0.P.class);
                        p10.getClass();
                        String string2 = activityBase.getString(O9.f.accessibility_focal);
                        float[] fArrN = com.android.camera.data.data.h.N(iZh, false);
                        if (iZh == 188) {
                            fArrN = null;
                        }
                        float fJ = com.android.camera.data.data.h.J(iZh);
                        SparseArray<C3698a> sparseArray = p10.f21771a;
                        float f11 = 0.0f;
                        if (sparseArray == null || sparseArray.size() <= 1) {
                            float fG = -1.0f;
                            if (!TextUtils.isEmpty(str2)) {
                                float fG2 = p10.g(fJ);
                                str2.getClass();
                                if (str2.equals(com.android.camera.data.data.c.VALUE_SELECT_UP)) {
                                    float fI = f0.q0.i(fArrN, fJ, true);
                                    if (fI <= 0.0f) {
                                        f10 = 1.2f;
                                        fG = fG2 * f10;
                                    } else {
                                        fG = p10.g(fI);
                                    }
                                } else if (str2.equals(com.android.camera.data.data.c.VALUE_SELECT_DOWN)) {
                                    float fI2 = f0.q0.i(fArrN, fJ, false);
                                    if (fI2 <= 0.0f) {
                                        f10 = 0.8f;
                                        fG = fG2 * f10;
                                    } else {
                                        fG = p10.g(fI2);
                                    }
                                } else if (str2.startsWith(com.android.camera.data.data.c.VALUE_SELECT_ADD)) {
                                    String[] strArrSplit = str2.split("_");
                                    fG = Float.parseFloat(strArrSplit.length == 2 ? strArrSplit[1] : "5f") + fG2;
                                } else if (str2.startsWith(com.android.camera.data.data.c.VALUE_SELECT_SUB)) {
                                    String[] strArrSplit2 = str2.split("_");
                                    fG = fG2 - Float.parseFloat(strArrSplit2.length == 2 ? strArrSplit2[1] : "5f");
                                } else if (str2.startsWith(com.android.camera.data.data.c.VALUE_SELECT_MULTIPLY)) {
                                    String[] strArrSplit3 = str2.split("_");
                                    fG = Float.parseFloat(strArrSplit3.length == 2 ? strArrSplit3[1] : "3f") * fG2;
                                } else if (str2.startsWith(com.android.camera.data.data.c.VALUE_SELECT_DIVIDE)) {
                                    String[] strArrSplit4 = str2.split("_");
                                    fG = fG2 / Float.parseFloat(strArrSplit4.length == 2 ? strArrSplit4[1] : "3f");
                                }
                            }
                            if (fG > 0.0f) {
                                strValueOf = String.valueOf(fG);
                                str2 = null;
                            }
                            if (!TextUtils.isEmpty(strValueOf)) {
                                float f12 = Float.parseFloat(strValueOf);
                                int i14 = 0;
                                while (true) {
                                    simpleArrayMap = p10.b;
                                    if (i14 >= simpleArrayMap.size()) {
                                        fFloatValue = 0.0f;
                                        fFloatValue2 = 0.0f;
                                    } else if (i14 != simpleArrayMap.size() - 1 && (f12 < simpleArrayMap.keyAt(i14).floatValue() || f12 >= simpleArrayMap.keyAt(i14 + 1).floatValue())) {
                                        i14++;
                                    }
                                }
                                fFloatValue = simpleArrayMap.valueAt(i14).floatValue();
                                fFloatValue2 = simpleArrayMap.keyAt(i14).floatValue();
                                strValueOf = String.valueOf(fFloatValue != 0.0f ? (f12 / fFloatValue2) * fFloatValue : 1.0f);
                            }
                            iC = com.android.camera.features.mode.capture.r.d(com.android.camera.data.data.h.l(iZh), iZh, strValueOf, str2);
                        } else {
                            if (TextUtils.isEmpty(str2)) {
                                android.util.Pair<Integer, String> pairH = p10.h(iZh, strValueOf, fJ);
                                iC = ((Integer) pairH.first).intValue();
                                str4 = (String) pairH.second;
                            } else {
                                android.util.Pair<Integer, String> pairH2 = p10.h(iZh, str2, fJ);
                                iC = ((Integer) pairH2.first).intValue();
                                str4 = (String) pairH2.second;
                            }
                            if (iC != 1) {
                                int iIntValue3 = Integer.valueOf(str4).intValue();
                                if (com.android.camera.module.L.m(iZh) && C0998h.K2()) {
                                    z7 = false;
                                    z4 = true;
                                } else {
                                    z4 = false;
                                    z7 = true;
                                }
                                int i15 = 0;
                                while (true) {
                                    if (i15 < sparseArray.size()) {
                                        if (sparseArray.keyAt(i15) == iIntValue3) {
                                            C3698a c3698aValueAt = sparseArray.valueAt(i15);
                                            f11 = z7 ? c3698aValueAt.f30299a : c3698aValueAt.b;
                                        } else {
                                            i15++;
                                        }
                                    }
                                }
                                if (z4) {
                                    V3.x1.impl().ifPresent(new C0747z1(iIntValue3, 2));
                                } else {
                                    InterfaceC1098u0 interfaceC1098u0A2 = InterfaceC1098u0.a();
                                    if (interfaceC1098u0A2 != null) {
                                        interfaceC1098u0A2.I1(f11, 18);
                                    }
                                }
                            }
                        }
                        string = string2;
                        break;
                    case "ComponentRunningTimer":
                        f0.l0 l0Var = (f0.l0) Z.a.i().v(f0.l0.class);
                        l0Var.getClass();
                        string = activityBase.getString(O9.f.pref_camera_delay_capture_title);
                        if (l0Var.isSupportMode(iZh)) {
                            if (!strValueOf.equals(l0Var.getComponentValue(iZh))) {
                                if (Z.a.i().f21957x) {
                                    V3.a1.impl().ifPresent(new a2.e(5));
                                }
                                V3.B.impl().ifPresent(new Consumer() { // from class: com.android.camera.features.mode.capture.m
                                    @Override // java.util.function.Consumer
                                    public final void accept(Object obj2) {
                                        V3.B b4 = (V3.B) obj2;
                                        switch (i11) {
                                            case 0:
                                                b4.B1(226, strValueOf);
                                                break;
                                            default:
                                                b4.fb(strValueOf);
                                                break;
                                        }
                                    }
                                });
                                V3.e1.impl().ifPresent(new Zc.c(1));
                                V3.j1.impl().ifPresent(new com.android.camera.features.mode.capture.i(1));
                            }
                            iC = 0;
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentConfigAiBeauty":
                        ((C1294e) Z.a.a().v(C1294e.class)).getClass();
                        string = activityBase.getString(O9.f.beauty_extra_ai);
                        if (((f0.d0) Z.a.i().v(f0.d0.class)).f21794b0) {
                            strValueOf.getClass();
                            if (!strValueOf.equals(com.android.camera.data.data.c.VALUE_ON)) {
                                if (!strValueOf.equals(com.android.camera.data.data.c.VALUE_OFF) || com.android.camera.data.data.j.A()) {
                                    boolean zEquals = strValueOf.equals(com.android.camera.data.data.c.VALUE_ON);
                                    Optional<InterfaceC1078k> optionalImpl = InterfaceC1078k.impl();
                                    if (optionalImpl.isPresent()) {
                                        optionalImpl.get().Od(zEquals);
                                    } else {
                                        V3.B.a().qa(f0.X.g(), zEquals);
                                        InterfaceC1086o.impl().ifPresent(new H(28));
                                    }
                                }
                                iC = 0;
                            } else {
                                if (com.android.camera.data.data.j.N()) {
                                    com.android.camera.data.data.j.n0(false);
                                }
                                if (!com.android.camera.data.data.j.O()) {
                                    com.android.camera.data.data.j.C0(true);
                                }
                                if (com.android.camera.data.data.j.A()) {
                                    InterfaceC1086o.impl().ifPresent(new V1.p(3));
                                }
                                iC = 0;
                            }
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentManuallyEV":
                        b0.B0 b02 = (b0.B0) Z.a.a().v(b0.B0.class);
                        b02.getClass();
                        final int i16 = O9.f.pref_camera_manually_exposure_value_abbr;
                        String string3 = activityBase.getString(i16);
                        boolean zI = Z.a.f().I();
                        if (!zI || !b0.B0.l(iZh)) {
                            if (zI) {
                                boolean z12 = C3593b.f29847h;
                                if (C3593b.C0436b.f29857a.e.b6() && b0.B0.k(iZh)) {
                                    cVar = b02;
                                }
                                if (cVar != null && (cVar != b02 || b02.d == null)) {
                                    if (TextUtils.isEmpty(str2)) {
                                        android.util.Pair<Integer, String> componentValueJudgeSelect5 = cVar.getComponentValueJudgeSelect(iZh, str2);
                                        iIntValue2 = ((Integer) componentValueJudgeSelect5.first).intValue();
                                        str5 = (String) componentValueJudgeSelect5.second;
                                    } else {
                                        android.util.Pair<Integer, String> componentValueJudgeSelect6 = cVar.getComponentValueJudgeSelect(iZh, strValueOf);
                                        iIntValue2 = ((Integer) componentValueJudgeSelect6.first).intValue();
                                        str5 = (String) componentValueJudgeSelect6.second;
                                    }
                                    if (!TextUtils.isEmpty(str5) && iIntValue2 != 1) {
                                        cVar.setComponentValue(iZh, str5);
                                        interfaceC1098u0A = InterfaceC1098u0.a();
                                        if (interfaceC1098u0A != null) {
                                            interfaceC1098u0A.ge(1, str5);
                                            V3.N0.impl().ifPresent(new Consumer() { // from class: com.android.camera.features.mode.capture.k
                                                @Override // java.util.function.Consumer
                                                public final void accept(Object obj2) {
                                                    ((N0) obj2).updateWithNewValue(i16, str5);
                                                }
                                            });
                                            if (iZh == 169) {
                                                X3.c.impl().ifPresent(new A3.I0(i16, 2));
                                            } else {
                                                InterfaceC1094s0.impl().ifPresent(new E2.j(i16, 3));
                                            }
                                        }
                                        InterfaceC1086o.impl().ifPresent(new H(29));
                                    }
                                } else {
                                    iIntValue2 = 1;
                                }
                                string = string3;
                                iC = iIntValue2;
                            }
                            C2290C c2290c = (C2290C) Z.a.i().v(C2290C.class);
                            boolean z13 = c2290c.f21750f;
                            cVar = c2290c;
                            if (!z13) {
                                cVar = null;
                            }
                            if (cVar != null) {
                                if (TextUtils.isEmpty(str2)) {
                                }
                                if (!TextUtils.isEmpty(str5)) {
                                    cVar.setComponentValue(iZh, str5);
                                    interfaceC1098u0A = InterfaceC1098u0.a();
                                    if (interfaceC1098u0A != null) {
                                    }
                                    InterfaceC1086o.impl().ifPresent(new H(29));
                                }
                                string = string3;
                                iC = iIntValue2;
                                break;
                            }
                            break;
                        }
                        break;
                    case "ComponentConfigGradienter":
                        b0.E e = (b0.E) Z.a.a().v(b0.E.class);
                        e.getClass();
                        string = activityBase.getString(O9.f.pref_camera_gradienter_title);
                        if (e.isSupportMode(iZh)) {
                            strValueOf.getClass();
                            if (strValueOf.equals(com.android.camera.data.data.c.VALUE_ON) ? !com.android.camera.data.data.o.K() : !strValueOf.equals(com.android.camera.data.data.c.VALUE_OFF) || com.android.camera.data.data.o.K()) {
                                V3.B.impl().ifPresent(new Zc.c(2));
                                V3.j1.impl().ifPresent(new com.android.camera.features.mode.capture.i(2));
                            }
                            iC = 0;
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentRunningCvLens":
                        C2321x c2321x = (C2321x) Z.a.i().v(C2321x.class);
                        string = activityBase.getString(c2321x.getDisplayTitleString());
                        String componentValue3 = c2321x.getComponentValue(iZh);
                        if (TextUtils.isEmpty(str2)) {
                            android.util.Pair<Integer, String> componentValueJudgeSelect7 = c2321x.getComponentValueJudgeSelect(iZh, strValueOf);
                            iC = ((Integer) componentValueJudgeSelect7.first).intValue();
                            str6 = (String) componentValueJudgeSelect7.second;
                        } else {
                            android.util.Pair<Integer, String> componentValueJudgeSelect8 = c2321x.getComponentValueJudgeSelect(iZh, str2);
                            iC = ((Integer) componentValueJudgeSelect8.first).intValue();
                            str6 = (String) componentValueJudgeSelect8.second;
                        }
                        if (!TextUtils.isEmpty(str6) && iC != 1 && !str6.equals(componentValue3)) {
                            V3.B.a().Bg(str6);
                            V3.L.impl().ifPresent(new Qc.c(11));
                            break;
                        }
                        break;
                    case "ComponentConfigHdr":
                        b0.F f13 = (b0.F) Z.a.a().v(b0.F.class);
                        f13.getClass();
                        string = activityBase.getString(O9.f.pref_camera_hdr_title);
                        if (!f13.isEmpty() && iZh != 164 && iZh != 180) {
                            strValueOf.getClass();
                            if (strValueOf.equals("on")) {
                                if (!f13.isContain("on", f13.getItems(), true)) {
                                    if (f13.isContain(TtmlNode.TEXT_EMPHASIS_AUTO, f13.getItems(), true)) {
                                        strValueOf = TtmlNode.TEXT_EMPHASIS_AUTO;
                                    }
                                }
                                V3.B.impl().ifPresent(new V1.v(8));
                                if (((b0.D) Z.a.a().v(b0.D.class)).C(iZh, strValueOf)) {
                                }
                                V3.B.impl().ifPresent(new A3.L1(strValueOf, 2));
                                V3.B.impl().ifPresent(new C0688h(strValueOf, 1));
                                V3.e1.impl().ifPresent(new Wc.a(6));
                                V3.j1.impl().ifPresent(new P.a(8));
                                iC = 0;
                            } else if (strValueOf.equals(TtmlNode.TEXT_EMPHASIS_AUTO)) {
                                if (!f13.isContain(TtmlNode.TEXT_EMPHASIS_AUTO, f13.getItems(), true)) {
                                    strValueOf = "normal";
                                }
                                V3.B.impl().ifPresent(new V1.v(8));
                                if (((b0.D) Z.a.a().v(b0.D.class)).C(iZh, strValueOf)) {
                                    V3.e1.impl().ifPresent(new V3.i1(5));
                                }
                                V3.B.impl().ifPresent(new A3.L1(strValueOf, 2));
                                V3.B.impl().ifPresent(new C0688h(strValueOf, 1));
                                V3.e1.impl().ifPresent(new Wc.a(6));
                                V3.j1.impl().ifPresent(new P.a(8));
                                iC = 0;
                                break;
                            }
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentRunningFilter":
                        byte b4 = 7;
                        List<Integer> list = C1284B.e;
                        ((f0.L) Z.a.a().v(C1284B.class)).getClass();
                        String string4 = activityBase.getString(O9.f.pref_camera_coloreffect_title);
                        f0.d0 d0Var = (f0.d0) Z.a.i().v(f0.d0.class);
                        if (!d0Var.isEmpty()) {
                            boolean zH2 = d0Var.h("16");
                            if (zH2) {
                                abstractC1286a = b0.J.j(iZh) ? (AbstractC1286a) Z.a.a().v(b0.J.class) : (AbstractC1286a) Z.a.i().v(f0.W.class);
                                boolean z14 = C3593b.f29847h;
                                if (C3593b.C0436b.f29857a.e.d7()) {
                                    abstractC1286a.mapToCloudItems(iZh, S0.i.b());
                                } else {
                                    abstractC1286a.initItems(iZh);
                                }
                            } else {
                                abstractC1286a = (AbstractC1286a) Z.a.a().v(C1284B.class);
                                boolean z15 = C3593b.f29847h;
                                C3593b.C0436b.f29857a.C1();
                                abstractC1286a.mapToCloudItems(iZh, S0.i.b());
                            }
                            strValueOf.getClass();
                            switch (strValueOf.hashCode()) {
                                case 49530610:
                                    b4 = !strValueOf.equals("41032") ? (byte) -1 : (byte) 0;
                                    break;
                                case 49530611:
                                    b4 = !strValueOf.equals("41033") ? (byte) -1 : (byte) 1;
                                    break;
                                case 1451436451:
                                    b4 = !strValueOf.equals("131134") ? (byte) -1 : (byte) 2;
                                    break;
                                case 1451436455:
                                    b4 = !strValueOf.equals("131138") ? (byte) -1 : (byte) 3;
                                    break;
                                case 1451436483:
                                    b4 = !strValueOf.equals("131145") ? (byte) -1 : (byte) 4;
                                    break;
                                case 1451436509:
                                    b4 = !strValueOf.equals("131150") ? (byte) -1 : (byte) 5;
                                    break;
                                case 1451436515:
                                    b4 = !strValueOf.equals("131156") ? (byte) -1 : (byte) 6;
                                    break;
                                case 1451436516:
                                    if (!strValueOf.equals("131157")) {
                                        b4 = -1;
                                    }
                                    break;
                                case 1451436517:
                                    b4 = !strValueOf.equals("131158") ? (byte) -1 : (byte) 8;
                                    break;
                                case 1451436544:
                                    b4 = !strValueOf.equals("131164") ? (byte) -1 : (byte) 9;
                                    break;
                                case 1451436545:
                                    b4 = !strValueOf.equals("131165") ? (byte) -1 : (byte) 10;
                                    break;
                                case 1451436546:
                                    b4 = !strValueOf.equals("131166") ? (byte) -1 : (byte) 11;
                                    break;
                                case 1451436547:
                                    b4 = !strValueOf.equals("131167") ? (byte) -1 : (byte) 12;
                                    break;
                                case 1451436548:
                                    b4 = !strValueOf.equals("131168") ? (byte) -1 : (byte) 13;
                                    break;
                                case 1596551230:
                                    b4 = !strValueOf.equals("655411") ? (byte) -1 : (byte) 14;
                                    break;
                                case 1596551231:
                                    b4 = !strValueOf.equals("655412") ? (byte) -1 : (byte) 15;
                                    break;
                                case 1596551232:
                                    b4 = !strValueOf.equals("655413") ? (byte) -1 : (byte) 16;
                                    break;
                                case 1596551233:
                                    b4 = !strValueOf.equals("655414") ? (byte) -1 : (byte) 17;
                                    break;
                                case 1596551234:
                                    b4 = !strValueOf.equals("655415") ? (byte) -1 : (byte) 18;
                                    break;
                                case 1596551235:
                                    b4 = !strValueOf.equals("655416") ? (byte) -1 : (byte) 19;
                                    break;
                                case 1596551236:
                                    b4 = !strValueOf.equals("655417") ? (byte) -1 : (byte) 20;
                                    break;
                                case 1596551269:
                                    b4 = !strValueOf.equals("655429") ? (byte) -1 : (byte) 21;
                                    break;
                                case 1596551297:
                                    b4 = !strValueOf.equals("655436") ? (byte) -1 : (byte) 22;
                                    break;
                                case 1596551325:
                                    b4 = !strValueOf.equals("655443") ? (byte) -1 : (byte) 23;
                                    break;
                                case 1596551329:
                                    b4 = !strValueOf.equals("655447") ? (byte) -1 : (byte) 24;
                                    break;
                                case 1596551330:
                                    b4 = !strValueOf.equals("655448") ? (byte) -1 : (byte) 25;
                                    break;
                                case 1596551331:
                                    b4 = !strValueOf.equals("655449") ? (byte) -1 : Ascii.SUB;
                                    break;
                                case 1596551353:
                                    b4 = !strValueOf.equals("655450") ? (byte) -1 : Ascii.ESC;
                                    break;
                                case 1596552410:
                                    b4 = !strValueOf.equals("655583") ? (byte) -1 : Ascii.FS;
                                    break;
                                case 1596552412:
                                    b4 = !strValueOf.equals("655585") ? (byte) -1 : (byte) 29;
                                    break;
                                default:
                                    b4 = -1;
                                    break;
                            }
                            switch (b4) {
                                case 0:
                                    break;
                                case 1:
                                    break;
                                case 2:
                                    break;
                                case 3:
                                    break;
                                case 4:
                                    break;
                                case 5:
                                    break;
                                case 6:
                                    break;
                                case 7:
                                    break;
                                case 8:
                                    break;
                                case 9:
                                    break;
                                case 10:
                                    break;
                                case 11:
                                    break;
                                case 12:
                                    break;
                                case 13:
                                    break;
                                case 14:
                                    break;
                                case 15:
                                    if (C3593b.C0436b.f29857a.v1()) {
                                        break;
                                    }
                                    break;
                                case 16:
                                    break;
                                case 17:
                                    break;
                                case 18:
                                    break;
                                case 19:
                                    break;
                                case 20:
                                    break;
                                case 21:
                                    break;
                                case 22:
                                    break;
                                case 23:
                                    break;
                                case 24:
                                    break;
                                case 25:
                                    break;
                                case 26:
                                    break;
                                case 27:
                                    break;
                                case 28:
                                    break;
                                case 29:
                                    break;
                            }
                            List<com.android.camera.data.data.d> items2 = abstractC1286a.getItems();
                            String string5 = r13 > 0 ? activityBase.getString(r13) : null;
                            Iterator it2 = ((ArrayList) items2).iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    com.android.camera.data.data.d dVar2 = (com.android.camera.data.data.d) it2.next();
                                    com.android.camera.data.data.b bVar = dVar2.f12792a;
                                    if (bVar != null) {
                                        if (string5 != null ? string5.equals(bVar.f12785g) : strValueOf.equals(dVar2.f12804p)) {
                                            strValueOf = bVar.f12782a == 17 ? dVar2.f12804p : null;
                                        }
                                    } else if (dVar2.f12799k == r13) {
                                        strValueOf = dVar2.f12804p;
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(strValueOf)) {
                                iC = 1;
                            } else {
                                if (abstractC1286a.isContain(strValueOf, abstractC1286a.getItems(), false)) {
                                    final int i17 = Integer.parseInt(strValueOf);
                                    V3.B bA = V3.B.a();
                                    if (bA != null) {
                                        if (zH2) {
                                            bA.J8(i17);
                                        } else {
                                            bA.Rg(i17);
                                            InterfaceC1086o.impl().ifPresent(new a2.e(4));
                                        }
                                        X3.e.impl().ifPresent(new Consumer() { // from class: com.android.camera.features.mode.capture.g
                                            @Override // java.util.function.Consumer
                                            public final void accept(Object obj2) {
                                                ((X3.e) obj2).b2(i17);
                                            }
                                        });
                                    }
                                    i10 = 0;
                                } else {
                                    i10 = 1;
                                }
                                iC = i10;
                            }
                            string = string4;
                            break;
                        }
                        break;
                    case "ComponentConfigCenterMark":
                        C1304j c1304j = (C1304j) Z.a.a().v(C1304j.class);
                        c1304j.getClass();
                        string = activityBase.getString(O9.f.center_mark);
                        if (c1304j.isSupportMode(iZh)) {
                            strValueOf.getClass();
                            if (strValueOf.equals(com.android.camera.data.data.c.VALUE_ON) ? !com.android.camera.data.data.o.E() : !strValueOf.equals(com.android.camera.data.data.c.VALUE_OFF) || com.android.camera.data.data.o.E()) {
                                V3.B.impl().ifPresent(new com.android.camera.features.mode.capture.p(0));
                                V3.j1.impl().ifPresent(new Vc.a(7));
                            }
                            iC = 0;
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentRunningZoom":
                        f0.q0 q0VarL = com.android.camera.data.data.h.l(iZh);
                        q0VarL.getClass();
                        string = activityBase.getString(O9.f.accessibility_zoom_button);
                        iC = com.android.camera.features.mode.capture.r.d(q0VarL, iZh, strValueOf, str2);
                        break;
                    case "ComponentConfigMutexBeauty":
                        ((b0.N) Z.a.a().v(b0.N.class)).getClass();
                        string = activityBase.getString(O9.f.pref_camera_beauty);
                        iC = com.android.camera.features.mode.capture.r.a(sVar, iZh, strValueOf, str2);
                        break;
                    case "ComponentLiveTimerBurstInterval":
                        d0.f fVar = (d0.f) Z.a.g().v(d0.f.class);
                        fVar.getClass();
                        string = activityBase.getString(O9.f.timer_burst_param_interval);
                        if (((d0.d) Z.a.g().v(d0.d.class)).isSupportMode(iZh)) {
                            if (!com.android.camera.data.data.v.f0()) {
                                V3.B.impl().ifPresent(new V1.v(7));
                            }
                            android.util.Pair<Integer, String> componentValueJudgeSelect9 = fVar.getComponentValueJudgeSelect(iZh, strValueOf);
                            iIntValue = ((Integer) componentValueJudgeSelect9.first).intValue();
                            com.android.camera.data.data.s.h(Integer.valueOf((String) componentValueJudgeSelect9.second).intValue());
                            V3.e1.impl().ifPresent(new V3.i1(4));
                            V3.j1.impl().ifPresent(new a2.i(2));
                            iC = iIntValue;
                            break;
                        }
                        iC = 1;
                        break;
                    case "ComponentRunningMakeups":
                        b0.I i18 = (b0.I) Z.a.a().v(b0.I.class);
                        i18.getClass();
                        string = activityBase.getString(O9.f.beauty_fragment_tab_name_makeups);
                        f0.d0 d0Var2 = (f0.d0) Z.a.i().v(f0.d0.class);
                        if (d0Var2.h("FrontMakeupsCapture")) {
                            com.android.camera.data.data.j.m0(iZh, X.b.f9960r[Integer.valueOf(strValueOf).intValue()]);
                            com.android.camera.fragment.beauty.F.b(false);
                            InterfaceC1086o.impl().ifPresent(new a2.d(3));
                            InterfaceC1092r0.impl().ifPresent(new com.android.camera.features.mode.capture.q(d0Var2, i18, iZh));
                            InterfaceC1092r0.impl().ifPresent(new a2.e(6));
                            iC = 0;
                            break;
                        }
                        iC = 1;
                        break;
                    default:
                        Iterator<com.android.camera.data.data.c> it3 = sVar.getComponentDataList(iZh).iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            } else {
                                com.android.camera.data.data.c next2 = it3.next();
                                if (str.equals(next2.getKey(iZh))) {
                                    string = activityBase.getString(next2.getDisplayTitleString());
                                    if (f0.X.g() != null) {
                                        S5.b bVar2 = ((f0.d0) Z.a.i().v(f0.d0.class)).f21803h;
                                        boolean z16 = iZh == 162;
                                        List<String> listCreateBeautyData = ComponentRunningBeautyLevelMM.createBeautyData(str);
                                        Range range = new Range(Integer.valueOf(Integer.parseInt(listCreateBeautyData.get(0))), Integer.valueOf(Integer.parseInt((String) A3.H2.g(1, listCreateBeautyData))));
                                        int iV = com.android.camera.data.data.h.v(str, bVar2);
                                        int iQ = com.android.camera.data.data.h.q(str, bVar2);
                                        if (TextUtils.isEmpty(str2)) {
                                            android.util.Pair<Integer, String> componentValueJudgeSelect10 = ComponentRunningBeautyLevelMM.getComponentValueJudgeSelect(iV, range, iQ, iZh, strValueOf);
                                            iC = ((Integer) componentValueJudgeSelect10.first).intValue();
                                            str7 = (String) componentValueJudgeSelect10.second;
                                        } else {
                                            android.util.Pair<Integer, String> componentValueJudgeSelect11 = ComponentRunningBeautyLevelMM.getComponentValueJudgeSelect(iV, range, iQ, iZh, str2);
                                            iC = ((Integer) componentValueJudgeSelect11.first).intValue();
                                            str7 = (String) componentValueJudgeSelect11.second;
                                        }
                                        if (!TextUtils.isEmpty(str7) && iC != 1) {
                                            Optional<InterfaceC1078k> optionalImpl2 = InterfaceC1078k.impl();
                                            Optional optionalD = g.a.f8386a.d(InterfaceC1080l.class);
                                            if (com.android.camera.data.data.j.N() || !com.android.camera.data.data.j.F(iZh, !z16)) {
                                                if (optionalImpl2.isPresent() && com.android.camera.data.data.j.N()) {
                                                    optionalImpl2.get().d0();
                                                } else if (!optionalD.isPresent() || com.android.camera.data.data.j.F(iZh, !z16)) {
                                                    com.android.camera.data.data.j.n0(false);
                                                    com.android.camera.data.data.j.C0(true);
                                                    com.android.camera.data.data.j.A0(iZh, true);
                                                    z10 = true;
                                                    if (com.android.camera.data.data.j.A()) {
                                                        com.android.camera.data.data.j.l0(false);
                                                        com.android.camera.data.data.j.k0(-1);
                                                        InterfaceC1078k.impl().ifPresent(new Vc.a(5));
                                                    }
                                                    if (!com.android.camera.data.data.j.O()) {
                                                        com.android.camera.data.data.j.C0(true);
                                                    }
                                                    int iIntValue4 = Integer.valueOf(str7).intValue();
                                                    b0.W0 w0A = Z.a.a();
                                                    w0A.f();
                                                    w0A.o(iIntValue4, com.android.camera.data.data.h.v1(str));
                                                    w0A.b();
                                                    if (optionalD.isPresent()) {
                                                        ((InterfaceC1080l) optionalD.get()).Gg(iIntValue4);
                                                    } else if (optionalImpl2.isPresent()) {
                                                        optionalImpl2.get().sb(iZh, iIntValue4, str);
                                                    } else {
                                                        com.android.camera.fragment.beauty.F.b(false);
                                                        InterfaceC1086o.impl().ifPresent(new com.android.camera.features.mode.capture.f(0));
                                                    }
                                                    if (z16 && z10) {
                                                        com.android.camera.data.data.j.D0(!com.android.camera.data.data.j.N());
                                                        V3.B.impl().ifPresent(new a2.d(2));
                                                    }
                                                } else {
                                                    ((InterfaceC1080l) optionalD.get()).d0();
                                                }
                                                z10 = false;
                                                if (com.android.camera.data.data.j.A()) {
                                                }
                                                if (!com.android.camera.data.data.j.O()) {
                                                }
                                                int iIntValue42 = Integer.valueOf(str7).intValue();
                                                b0.W0 w0A2 = Z.a.a();
                                                w0A2.f();
                                                w0A2.o(iIntValue42, com.android.camera.data.data.h.v1(str));
                                                w0A2.b();
                                                if (optionalD.isPresent()) {
                                                }
                                                if (z16) {
                                                    com.android.camera.data.data.j.D0(!com.android.camera.data.data.j.N());
                                                    V3.B.impl().ifPresent(new a2.d(2));
                                                }
                                            } else {
                                                z10 = false;
                                                if (com.android.camera.data.data.j.A()) {
                                                }
                                                if (!com.android.camera.data.data.j.O()) {
                                                }
                                                int iIntValue422 = Integer.valueOf(str7).intValue();
                                                b0.W0 w0A22 = Z.a.a();
                                                w0A22.f();
                                                w0A22.o(iIntValue422, com.android.camera.data.data.h.v1(str));
                                                w0A22.b();
                                                if (optionalD.isPresent()) {
                                                }
                                                if (z16) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        iC = 0;
                        break;
                }
                if (C2797b.f22994j ? C2797b.f22974R : true) {
                    if (iC == 0) {
                        b4.d(activityBase, activityBase.getString(R.string.ex8, string));
                    } else if (iC == 1) {
                        b4.c(activityBase, R.string.exa, false);
                    } else if (iC == 2) {
                        b4.c(activityBase, R.string.ex9, false);
                    } else if (iC == 3) {
                        b4.c(activityBase, R.string.ex_, false);
                    }
                }
                C0638v2.a(iC, sVar.d, sVar.e);
            }
        });
        l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0541c(0));
        sj(iQj);
        Log.d("ActivityBase", "onCreate -", new Object[0]);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Log.d("ActivityBase", "onDestroy +" + hashCode(), new Object[0]);
        Ri();
        super.onDestroy();
        L3.l.g().f4748p.clear();
        Log.d("ActivityBase", "onDestroy -", new Object[0]);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    @JacocoForceIgnore
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 == 84 && keyEvent.isLongPress()) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // com.android.camera.display.manager.CamLayoutManager.a
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    @CallSuper
    public void onLayoutChange(k3.g gVar, k3.g gVar2) {
        int i10 = 0;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.t0();
        Ti().filter(new C0546d(i10)).ifPresent(new C0551e(i10, gVar, gVar2));
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f12012x = C2768a.a(this);
        Log.v("ActivityBase", "checkGalleryLock: galleryLocked=" + this.f12012x);
        Ni();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        Log.d("ActivityBase", "onPause +" + hashCode(), new Object[0]);
        gj();
        super.onPause();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.D();
        L3.l.g().m(this.f11963L0);
        Log.d("ActivityBase", "onPause -", new Object[0]);
    }

    @Override // com.android.camera.ui.d0
    public final void onPreviewPixelsRead(byte[] bArr, int i10, int i11, De.c cVar, boolean z4) {
        Log.d("ActivityBase", "onPreviewPixelsRead", new Object[0]);
        J j10 = Si().f18266i;
        if (j10 == null) {
            return;
        }
        if (cVar != De.c.e && cVar != De.c.f1940f) {
            j10.getSurfaceTextureMgr().onPreviewPixelsRead(bArr, i10, i11, cVar, z4);
            return;
        }
        InterfaceC3087c interfaceC3087c = this.f11988k0.e;
        if (interfaceC3087c != null) {
            InterfaceC3306b appStateMgr = j10.getAppStateMgr();
            int i12 = C3294f.t() ? ((C3305a) appStateMgr).b : ((C3305a) appStateMgr).f28147c;
            ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            if (j10.isWCGOn()) {
                colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
            }
            interfaceC3087c.b(bArr, i10, i11, i12, colorSpace);
        }
    }

    @Override // com.android.camera.ui.d0
    public final void onRenderRequested() {
        Ti().ifPresent(new A.B(0));
    }

    @Override // android.app.Activity
    public final void onRestart() {
        Log.d("ActivityBase", "onRestart +" + hashCode(), new Object[0]);
        super.onRestart();
        jj();
        Log.d("ActivityBase", "onRestart -", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        Log.d("ActivityBase", "onResume +" + hashCode(), new Object[0]);
        L3.l.g().c(this.f11962K0);
        int iQj = qj();
        q3.b bVarJ = q3.b.j();
        boolean zH = q3.b.h(this);
        boolean zA = Zb().a(this);
        boolean zY = o.Y();
        bVarJ.b = zH;
        bVarJ.f27600c = zA;
        bVarJ.d = zY;
        bVarJ.i();
        kj();
        super.onResume();
        C3593b.C0436b.f29857a.D();
        OfflineSessionManager.getInstance().setExitCamera(false);
        lj();
        r9.d.f27878a = -1;
        Long l8 = C2877d.b;
        Context context = Global.getContext();
        kotlin.jvm.internal.l.f(context, "context");
        try {
            Settings.Global.getInt(context.getContentResolver(), "auto_time");
            Settings.Global.getInt(context.getContentResolver(), "auto_time_zone");
        } catch (Exception e) {
            Log.e("CamAccInfo", e.getMessage(), new Object[0]);
        }
        this.f11967P0 = false;
        StringBuilder sbJ = N.j("ActivityBase", Q.e("onResume - version: ", "G".concat("6.2.000870.5"), " buildType: release"), new Object[0], "onResume - camera ppp: ");
        sbJ.append(r9.d.a());
        sbJ.append(" gallery ppp: ");
        sbJ.append(r9.d.b());
        Log.i("ActivityBase", sbJ.toString(), new Object[0]);
        sj(iQj);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    @JacocoForceIgnore
    public final boolean onSearchRequested() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        Log.d("ActivityBase", "onStart +" + hashCode(), new Object[0]);
        int iQj = qj();
        super.onStart();
        pj();
        sj(iQj);
        L3.l.g().m(this.f11962K0);
        Log.d("ActivityBase", "onStart -", new Object[0]);
        if (((F1.A) Z.a.d().a(F1.A.class)).b && (Si().f18266i instanceof PolaroidModule)) {
            Log.d("ActivityBase", "onStart ActivityInstantPhoto continue", new Object[0]);
            C1111a.b(this, ActivityInstantPhoto.class);
        }
        if (r9.d.d()) {
            File file = l4.p.f23581a;
            Log.d("PhotoDeferredWriter", "cancelMigrateToCameraDirectoryTask", new Object[0]);
            WorkManager workManager = WorkManager.getInstance(Global.getContext());
            kotlin.jvm.internal.l.e(workManager, "getInstance(...)");
            workManager.cancelUniqueWork("MIGRATE_TO_CAMERA_DIRECTORY");
        }
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        L3.l.g().c(this.f11963L0);
        super.onStop();
        Log.d("ActivityBase", "onStop +" + hashCode(), new Object[0]);
        rj();
        Log.d("ActivityBase", "onStop -", new Object[0]);
        if (r9.d.d()) {
            File file = l4.p.f23581a;
            Log.d("PhotoDeferredWriter", "scheduleMigrateToCameraDirectoryWithWorkManager", new Object[0]);
            WorkManager workManager = WorkManager.getInstance(Global.getContext());
            kotlin.jvm.internal.l.e(workManager, "getInstance(...)");
            OneTimeWorkRequest.Builder builder = new OneTimeWorkRequest.Builder(MigrateWorker.class);
            TimeUnit timeUnit = TimeUnit.MINUTES;
            workManager.enqueueUniqueWork("MIGRATE_TO_CAMERA_DIRECTORY", ExistingWorkPolicy.KEEP, builder.setInitialDelay(10L, timeUnit).setBackoffCriteria(BackoffPolicy.LINEAR, 10L, timeUnit).build());
        }
    }

    @Override // com.android.camera.ui.d0
    public final void onSurfaceTextureUpdated(Q0.b bVar) {
        Ti().ifPresent(new C0655z(bVar, 0));
    }

    public void pj() {
        Kb.a.b = false;
        Kb.a.f4362c = 0;
        Kb.a.d = 0;
        C3090f c3090f = this.f11988k0;
        if (c3090f != null) {
            c3090f.s();
        }
        Log.d("ActivityBase", "registerAvailabilityCallback", new Object[0]);
        CameraManager cameraManager = (CameraManager) Global.getApplication().getSystemService("camera");
        this.f11971T0 = cameraManager;
        if (cameraManager != null) {
            cameraManager.registerAvailabilityCallback(this.f11972U0, this.f12015y0);
        }
        DualScreenManager.e.a();
        DualScreenManager.c(getDisplay() != null ? getDisplay().getDisplayId() : 0);
    }

    @Override // com.android.camera.module.K
    public final W3 rf() {
        return Vi().f224a;
    }

    public void rj() {
        i iVar = new i();
        iVar.f3746a = "key_thermal_result";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.d();
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.f11977a0;
        final int i10 = D4.i.f1856j;
        final int i11 = D4.i.f1857k;
        D4.i.f1856j = 0;
        D4.i.f1857k = 0;
        D4.i.a(new InterfaceC2906a() { // from class: D4.d
            @Override // lf.InterfaceC2906a
            public final Object invoke() {
                Ib.i iVar2 = new Ib.i();
                iVar2.f3746a = "key_camera_performance";
                Ib.g gVar2 = new Ib.g();
                gVar2.f3742a = new LinkedHashMap();
                gVar2.b = new LinkedHashMap();
                gVar2.e = new LinkedHashMap();
                iVar2.b = gVar2;
                iVar2.a(new j(jCurrentTimeMillis, i10, i11));
                iVar2.a(new a(null, null));
                iVar2.d();
                return s.f9920a;
            }
        });
        if ((h8() || E6() || Si().d().f5201a == M9.c.f5198i || Si().d().f5201a == M9.c.d || aj()) && C1116f.n(Zb().f10117a) && C2802g.d()) {
            Log.d("ActivityBase", "stopActivity: setShowWhenLocked:true", new Object[0]);
            setShowWhenLocked(true);
        }
        C3090f c3090f = this.f11988k0;
        if (c3090f != null) {
            Log.d("RenderEngineV2", "onPause start", new Object[0]);
            J2 j22 = c3090f.f27126j;
            S2 s22 = j22 != null ? j22.f83y : null;
            if (s22 != null) {
                s22.onSurfaceViewPause();
            }
            Be.k kVar = c3090f.f27132p;
            kVar.getClass();
            LogRE.w("PreviewRenderEngine", "setSurfaceTextureDataSpaceTranslator: null");
            kVar.f1153o = null;
            Be.k kVar2 = c3090f.f27132p;
            kVar2.getClass();
            kVar2.k(new e(kVar2, 0));
            Ge.k kVar3 = c3090f.f27135s;
            if (kVar3 != null) {
                kVar3.b();
                c3090f.f27135s = null;
            }
            Optional.ofNullable(c3090f.q()).ifPresent(new g5.c(6));
            Log.d("RenderEngineV2", "onPause end", new Object[0]);
        }
        CameraManager cameraManager = this.f11971T0;
        if (cameraManager != null) {
            cameraManager.unregisterAvailabilityCallback(this.f11972U0);
        }
    }

    @Override // com.android.camera.module.K
    public final k3.k s() {
        CamLayoutManagerImpl camLayoutManagerImpl = Si().f18264g;
        if (camLayoutManagerImpl == null) {
            return null;
        }
        return camLayoutManagerImpl.f12897f.s();
    }

    @Override // com.android.camera.module.K
    public final boolean sc() {
        return this.f11993n;
    }

    @Override // android.app.Activity
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void setRequestedOrientation(int i10) {
        Q1.a.a(this, i10 == Q1.a.f7969a);
        Log.d("ActivityBase", "setRequestedOrientation " + i10, new Object[0]);
        super.setRequestedOrientation(i10);
    }

    @Override // android.app.Activity
    public final void setShowWhenLocked(boolean z4) {
        if (z4 && C2802g.d() && dj()) {
            return;
        }
        super.setShowWhenLocked(z4);
    }

    @Override // com.android.camera.module.K
    public final int tb() {
        CamLayoutManagerImpl camLayoutManagerImpl = Si().f18264g;
        if (camLayoutManagerImpl == null) {
            return -1;
        }
        return camLayoutManagerImpl.f12900i;
    }

    @Override // E3.k
    @JacocoForceIgnore
    public final synchronized boolean ud() {
        try {
            int i10 = this.f11970S0;
            boolean z4 = false;
            if (i10 != 2) {
                if (i10 == 4) {
                    if (Si().f18266i.isPurePreview()) {
                        Surface surface = this.f11983g0 != null ? this.f11988k0.f27123g : null;
                        if (surface != null && surface.isValid()) {
                            z4 = true;
                        }
                        return z4;
                    }
                    if (!getSurfaceTexture().e()) {
                        return true;
                    }
                    C3090f c3090f = this.f11988k0;
                    if (c3090f != null) {
                        c3090f.s();
                    } else {
                        Log.w("ActivityBase", "hasSurface():SURFACE_STATE_OK mRenderEngine is null", new Object[0]);
                    }
                    return false;
                }
                Log.v("ActivityBase", "hasSurface(): mCurrentSurfaceState=" + this.f11970S0);
            } else if (C3294f.v()) {
                this.f12015y0.post(new RunnableC0650y(this, 0));
            } else {
                C3090f c3090f2 = this.f11988k0;
                if (c3090f2 != null) {
                    c3090f2.s();
                } else {
                    Log.w("ActivityBase", "hasSurface():SURFACE_STATE_PAUSED mRenderEngine is null", new Object[0]);
                }
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void uj() {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.o0()) {
            ColorDrawable colorDrawable = (ColorDrawable) this.f11981e0.getBackground();
            int iA = Y.d.f10231c.a(R.color.foreground_normal, true);
            if (colorDrawable == null || colorDrawable.getColor() != iA) {
                this.f11981e0.setBackgroundColor(iA);
            }
            wj();
        }
    }

    @Override // com.android.camera.ui.d0
    public final void v4() {
        Ti().ifPresent(new A.A(0));
    }

    @Override // com.android.camera.module.K
    public final void v9(int i10, Rect rect) {
        boolean z4 = C3593b.f29847h;
        if (!C3593b.C0436b.f29857a.o0()) {
            C3090f c3090f = this.f11988k0;
            if (c3090f != null) {
                c3090f.A(rect);
                return;
            }
            return;
        }
        Log.d("ActivityBase", "onLayoutChange " + rect + ", changeType " + i10, new Object[0]);
        C1576g c1576g = this.f11982f0;
        if (c1576g != null) {
            if (i10 == 4) {
                r5.c.q(c1576g, rect);
            } else {
                if (i10 == 5 || Si().f18264g == null) {
                    return;
                }
                Si().f18264g.g(k3.l.f23217f);
            }
        }
    }

    @Override // com.android.camera.display.manager.b.InterfaceC0204b
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    @CallSuper
    public void vb(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        int i10 = 0;
        boolean z4 = oVar == k3.o.f23228c;
        boolean z7 = C3593b.f29847h;
        boolean z10 = C3593b.C0436b.f29857a.e.f4() && j.I();
        if (z4 && z10) {
            L0.impl().ifPresent(new E(i10));
        }
    }

    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final void vj(Rect rect) {
        r5.c.q(this.f11983g0, rect);
        r5.c.q(this.f11982f0, rect);
        r5.c.q(this.f11996o0, rect);
        C3090f c3090f = this.f11988k0;
        if (c3090f != null) {
            c3090f.A(rect);
        }
    }

    public final void wj() {
        ImageView imageView = this.f11985i0;
        if (imageView != null) {
            if (Y.a.f10219f.b) {
                if (imageView.getVisibility() != 8) {
                    this.f11985i0.setVisibility(8);
                }
            } else if (imageView.getVisibility() != 0) {
                this.f11985i0.setVisibility(0);
            }
        }
    }

    @Override // com.android.camera.module.K
    public final J x0() {
        return Si().f18266i;
    }

    @Override // com.android.camera.module.K
    @JacocoForceIgnore
    public final void x2(String str) {
        TextView textView = this.f11998p0;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @JacocoForceIgnore
    public void xj(int i10) {
    }

    @Override // com.android.camera.module.K
    @JacocoForceIgnore
    public final void y7() {
        this.f12008u0 = true;
    }

    @Override // com.android.camera.module.K
    public final void yh(M9.c cVar) {
        Si().d().a(cVar);
    }
}
