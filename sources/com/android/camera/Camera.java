package com.android.camera;

import A.A0;
import A.A1;
import A.B0;
import A.B1;
import A.B2;
import A.C0534a2;
import A.C0535a3;
import A.C0540b3;
import A.C0548d1;
import A.C0554e2;
import A.C0558f1;
import A.C0559f2;
import A.C0561g;
import A.C0562g0;
import A.C0563g1;
import A.C0564g2;
import A.C0569h2;
import A.C0570h3;
import A.C0574i2;
import A.C0576j;
import A.C0577j0;
import A.C0581k;
import A.C0583k1;
import A.C0584k2;
import A.C0586l;
import A.C0589l2;
import A.C0592m0;
import A.C0593m1;
import A.C0597n0;
import A.C0598n1;
import A.C0613q1;
import A.C0617r1;
import A.C0618r2;
import A.C0622s1;
import A.C0626t0;
import A.C0627t1;
import A.C0628t2;
import A.C0630u;
import A.C0631u0;
import A.C0638v2;
import A.C0639v3;
import A.C0642w1;
import A.C0644w3;
import A.C0655z;
import A.D1;
import A.DialogInterfaceOnClickListenerC0599n2;
import A.DialogInterfaceOnClickListenerC0614q2;
import A.E1;
import A.F;
import A.F0;
import A.F1;
import A.F2;
import A.G;
import A.G0;
import A.G1;
import A.H;
import A.H0;
import A.H1;
import A.H3;
import A.I0;
import A.I1;
import A.J0;
import A.J2;
import A.K0;
import A.K1;
import A.L0;
import A.M;
import A.N;
import A.N1;
import A.N2;
import A.O;
import A.O1;
import A.P;
import A.P1;
import A.P3;
import A.Q2;
import A.Q3;
import A.R1;
import A.R3;
import A.RunnableC0532a0;
import A.RunnableC0538b1;
import A.RunnableC0541c;
import A.RunnableC0549d2;
import A.RunnableC0556f;
import A.RunnableC0568h1;
import A.RunnableC0578j1;
import A.RunnableC0588l1;
import A.RunnableC0603o1;
import A.RunnableC0604o2;
import A.RunnableC0609p2;
import A.RunnableC0615q3;
import A.RunnableC0616r0;
import A.RunnableC0621s0;
import A.RunnableC0637v1;
import A.RunnableC0652y1;
import A.RunnableC0657z1;
import A.S;
import A.S0;
import A.S1;
import A.S2;
import A.T;
import A.T1;
import A.ThreadFactoryC0575i3;
import A.U0;
import A.U1;
import A.U3;
import A.V0;
import A.W;
import A.W1;
import A.W2;
import A.W3;
import A.X1;
import A.Y0;
import A.Y1;
import A.Z0;
import A.Z3;
import A.b4;
import A.c4;
import A3.C0671c2;
import A3.C0677e0;
import A3.C0745z;
import A3.C2;
import A3.H2;
import A3.R0;
import A3.U;
import B.b;
import C3.u0;
import F3.m;
import H2.g;
import Hb.a;
import Ka.s;
import Me.C0951s;
import P5.AbstractC0984a;
import P5.C0990d;
import P5.C0998h;
import P5.Z;
import Q1.d;
import S.d;
import S3.g;
import V0.c;
import V1.C1053d;
import V3.D;
import V3.E0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1069f0;
import V3.InterfaceC1070g;
import V3.InterfaceC1072h;
import V3.InterfaceC1087o0;
import V3.InterfaceC1104x0;
import V3.InterfaceC1108z0;
import V3.M0;
import V3.X;
import V3.e1;
import V3.j1;
import V3.x1;
import Xb.A;
import Xb.C1113c;
import Xb.C1116f;
import Xb.p;
import Xb.q;
import Y.a;
import Y.c;
import Y1.a;
import Z0.b;
import a1.C1156a;
import android.animation.Animator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.app.NotificationManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentUris;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import android.provider.Settings;
import android.system.ErrnoException;
import android.system.Os;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Range;
import android.util.Size;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.Display;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.app.ActivityCompat;
import androidx.core.util.Pair;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.Lifecycle;
import androidx.view.Observer;
import androidx.view.ViewModelProvider;
import androidx.work.WorkRequest;
import b0.C1297f0;
import b0.b1;
import ca.HandlerThreadC1434a;
import com.android.camera.ActivityBase;
import com.android.camera.BatteryDetector;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.ThermalDetector;
import com.android.camera.b;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.data.observeable.VMFeature;
import com.android.camera.data.observeable.VMResource;
import com.android.camera.effect.EffectController;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.foregroundinfo.ForegroundInfoListener;
import com.android.camera.fragment.InterfaceC1480a;
import com.android.camera.fragment.dialog.CameraExitHintDialogFragment;
import com.android.camera.fragment.dialog.RemoteOnlineExitDialogFragment;
import com.android.camera.fragment.dialog.RemoteOnlineTipsDialogFragment;
import com.android.camera.fragment.dialog.VideoCastExitDialogFragment;
import com.android.camera.fragment.presentation.MainScreenSelfieActivity;
import com.android.camera.fragment.presentation.MainScreenSelfieFragment;
import com.android.camera.fragment.presentation.MainScreenSlideFragment;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogP;
import com.android.camera.log.LogU;
import com.android.camera.module.J;
import com.android.camera.module.L;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.VideoModule;
import com.android.camera.module.loader.base.StartControl;
import com.android.camera.module.video.B;
import com.android.camera.module.video.C1560b;
import com.android.camera.module.video.t;
import com.android.camera.ois.ui.OISCircleView;
import com.android.camera.ui.C1576g;
import com.android.camera.ui.CameraRootView;
import com.android.camera.ui.CardImageView;
import com.android.camera.ui.PopupMenuLayout;
import com.android.camera.ui.e0;
import com.android.camera.ui.suspendshutter.V9SuspendShutterButton;
import com.android.camera.ui.w0;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.mm.top.k1;
import com.arcsoft.camera.wideselfie.ArcWideSelfieDef;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.features.ocr.model.data.SharedViewModel;
import com.xiaomi.camera.mivi.AidlBGServiceClient;
import com.xiaomi.camera.mivi.MIVICaptureManager;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment;
import com.xiaomi.camera.videocast.VideoCastService;
import com.xiaomi.engine.MiCameraAlgo;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import com.xiaomi.renderengine.log.LogRE;
import d0.C2190c;
import d6.C2203A;
import da.AbstractC2233c;
import da.C2232b;
import defpackage.C0471;
import defpackage.C0491;
import defpackage.C0523;
import defpackage.C0529;
import e0.r;
import f0.C2308j;
import f0.d0;
import f0.s0;
import f0.v0;
import f4.C2334a;
import g3.C2627c;
import g3.C2628d;
import g5.InterfaceC2632a;
import ge.C2648c;
import ge.C2649d;
import h2.C2676c;
import h2.C2680g;
import ic.C2768a;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import j0.C2784a;
import j4.C2792a;
import j6.C2796a;
import j6.C2797b;
import j6.C2799d;
import j6.C2801f;
import j6.C2802g;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.Stack;
import java.util.TreeSet;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import k0.C2825a;
import ka.C2843a;
import ka.C2844b;
import l0.C2862b;
import l4.j;
import m0.C2940b;
import miuix.animation.internal.AnimTask;
import miuix.appcompat.app.AlertDialog;
import nb.g;
import o0.C3074b;
import o3.C3078a;
import o3.C3080c;
import o3.C3081d;
import o3.r;
import o3.u;
import o3.x;
import o5.C3085a;
import o5.C3086b;
import o5.C3090f;
import o5.C3091g;
import o5.C3092h;
import o5.C3093i;
import org.apache.xmlbeans.impl.common.NameUtil;
import p4.C3134a;
import q4.C3177a;
import q5.InterfaceC3182c;
import rc.RunnableC3235a;
import s0.C3290b;
import s0.C3292d;
import s0.C3294f;
import s0.C3299k;
import s3.InterfaceC3313i;
import s3.InterfaceC3314j;
import t3.C3364a;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import v3.C3470n;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public class Camera extends ActivityBase implements ActivityCompat.OnRequestPermissionsResultCallback, c.a, S3.a, View.OnTouchListener, N3.a, BatteryDetector.b, ThermalDetector.c, d.InterfaceC0089d {

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public static final AtomicBoolean f12073b2 = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public static final boolean f12074c2 = Wb.f.c("camera.debug.enable_monitor_draw", false);

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public static final boolean f12075d2 = Wb.f.c("camera.debug.dump_overlap_ui", false);
    public static final List<String> e2 = Arrays.asList("VideoCastExitDialogFragment", "RemoteOnlineExitDialogFragment", "RemoteOnlineTipsDialogFragment");

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    public boolean f12077B1;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public boolean f12083H1;
    public boolean I1;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public AlertDialog f12084J1;

    /* JADX INFO: renamed from: K1, reason: collision with root package name */
    public AlertDialog f12085K1;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public c4 f12086L1;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public Ag.c f12087M1;

    /* JADX INFO: renamed from: N1, reason: collision with root package name */
    public i f12088N1;

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    public Disposable f12089O1;

    /* JADX INFO: renamed from: P1, reason: collision with root package name */
    public q f12090P1;

    /* JADX INFO: renamed from: Q1, reason: collision with root package name */
    public int f12091Q1;

    /* JADX INFO: renamed from: S1, reason: collision with root package name */
    public boolean f12093S1;

    /* JADX INFO: renamed from: T1, reason: collision with root package name */
    public boolean f12094T1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public Disposable f12107b1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public V9SuspendShutterButton f12109d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public ProgressBar f12110e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public N3.b f12111f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public l4.j f12112g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public ProximitySensorLock f12113h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public volatile boolean f12114i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public boolean f12115j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public z3.b f12116k1;
    public Disposable l1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public CompositeDisposable f12117m1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public o3.l f12118n1;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public C2676c f12119o1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public StartControl f12120p1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public C3078a f12121q1;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public F3.l f12122r1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public boolean f12123s1;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public AlertDialog f12124u1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public AlertDialog f12125v1;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public C2627c f12126w1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public RunnableC0604o2 f12127x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public InterfaceC1087o0 f12128y1;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public final String f12097W0 = "Camera@" + hashCode();

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public final String f12099X0 = "resumeActivity@" + hashCode();

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public long f12101Y0 = 0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public long f12103Z0 = 0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public int f12105a1 = -1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public int f12108c1 = 0;
    public boolean t1 = false;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public boolean f12129z1 = false;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    public int f12076A1 = -1;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public final C0540b3 f12078C1 = new C0540b3(this);

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    public final A f12079D1 = new A();

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    public final C0583k1 f12080E1 = new C0583k1(this, 0);

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    public final l f12081F1 = new l();

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public boolean f12082G1 = false;

    /* JADX INFO: renamed from: R1, reason: collision with root package name */
    public volatile boolean f12092R1 = true;

    /* JADX INFO: renamed from: U1, reason: collision with root package name */
    public long f12095U1 = 0;

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    public boolean f12096V1 = false;

    /* JADX INFO: renamed from: W1, reason: collision with root package name */
    public final RunnableC0588l1 f12098W1 = new RunnableC0588l1(this, 0);

    /* JADX INFO: renamed from: X1, reason: collision with root package name */
    public final a f12100X1 = new a();

    /* JADX INFO: renamed from: Y1, reason: collision with root package name */
    public final e f12102Y1 = new e();

    /* JADX INFO: renamed from: Z1, reason: collision with root package name */
    public final f f12104Z1 = new f();

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public final g f12106a2 = new g();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Camera camera = Camera.this;
            camera.f12001r = true;
            AtomicBoolean atomicBoolean = Camera.f12073b2;
            camera.ak();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DualScreenManager dualScreenManagerA = DualScreenManager.e.a();
            Camera camera = Camera.this;
            dualScreenManagerA.k(camera, camera.getSupportFragmentManager(), true);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            DualScreenManager dualScreenManagerA = DualScreenManager.e.a();
            Camera camera = Camera.this;
            dualScreenManagerA.k(camera, camera.getSupportFragmentManager(), false);
        }
    }

    public class d {
        public d() {
        }

        public final void a() {
            Camera camera = Camera.this;
            camera.G(false);
            camera.f12006t0 = false;
            camera.Si().c().map(new C0630u(1)).ifPresent(new F(2));
            if (camera.f12109d1 != null) {
                int iZh = camera.Zh();
                camera.f12109d1.c(iZh, o.i0(iZh));
                camera.f12109d1.setEnableControls(true);
            }
        }
    }

    public class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if ("android.media.action.VOICE_COMMAND".equals(intent.getAction()) && C1116f.g(Camera.this.Zb().f10117a).equals("QUERY_CAMERA_STATUS")) {
                int iZ = Z.a.f().z();
                if (com.android.camera.data.data.h.o0()) {
                    iZ = 1;
                }
                e0.q qVarF = Z.a.f();
                C0535a3.y(qVarF.B(qVarF.f21573r), Camera.this.getApplicationContext(), iZ);
            }
            if (Camera.this.Si().f18266i == null || Camera.this.Si().f18266i.getModuleState().isDeparted()) {
                return;
            }
            Camera.this.Si().f18266i.onBroadcastReceived(context, intent);
        }
    }

    public class f extends BroadcastReceiver {
        public f() {
        }

        @Override // android.content.BroadcastReceiver
        @JacocoForceIgnore
        public final void onReceive(Context context, Intent intent) {
            int i10;
            Camera camera;
            String str;
            i10 = 0;
            String action = intent.getAction();
            camera = Camera.this;
            Log.v(camera.f12097W0, "onReceive: action=" + action);
            action.getClass();
            str = camera.f12097W0;
            switch (action) {
                case "android.intent.action.MEDIA_MOUNTED":
                    Log.d(str, "SD card available", new Object[0]);
                    C0535a3.G(context);
                    camera.U7();
                    break;
                case "android.intent.action.MEDIA_SCANNER_FINISHED":
                    if (N3.d.d() && !camera.f12004s0) {
                        camera.T6();
                    }
                    Log.d(str, "media scanner finished", new Object[0]);
                    break;
                case "android.intent.action.MEDIA_UNMOUNTED":
                case "android.intent.action.MEDIA_EJECT":
                    Log.d(str, "SD card unavailable", new Object[0]);
                    C3177a.f27613a.b();
                    camera.U7();
                    if (N3.d.d() && !camera.f12004s0) {
                        camera.T6();
                        break;
                    }
                    break;
                case "android.intent.action.MEDIA_SCANNER_STARTED":
                    Bg.l.u(Schedulers.io(), new RunnableC0609p2(i10));
                    Log.d(str, "media scanner started", new Object[0]);
                    break;
            }
        }
    }

    public class g extends BroadcastReceiver {
        public g() {
        }

        @Override // android.content.BroadcastReceiver
        @JacocoForceIgnore
        public final void onReceive(Context context, Intent intent) {
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                Camera camera = Camera.this;
                if (camera.h8()) {
                    Log.d(camera.f12097W0, "on receive screen off when goto gallery", new Object[0]);
                    if (C3299k.c()) {
                        DualScreenManager.e.a();
                        if (!DualScreenManager.d(camera)) {
                            return;
                        }
                    }
                    M9.d dVarD = camera.Si().d();
                    dVarD.b = dVarD.f5201a;
                    dVarD.f5201a = M9.c.f5193a;
                    ArrayList<Uri> arrayList = camera.f12014y;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                }
            }
        }
    }

    public static class h extends AbstractC2233c<Void> {
        @Override // da.AbstractC2233c
        @NonNull
        public final C2232b<Void> a() {
            Iterator<HandlerThreadC1434a.C0197a> it = AbstractC2233c.b().b().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Z z4 = it.next().e;
                if (z4 != null && z4.N(true)) {
                    N9.f.a(100, 60000);
                    break;
                }
            }
            return C2232b.a();
        }

        @Override // da.AbstractC2233c
        public final String c() {
            return "AdjBoostCallable";
        }
    }

    public static class i implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<Camera> f12137a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WeakReference<J> f12138c;

        public i(WeakReference<Camera> weakReference, WeakReference<J> weakReference2) {
            this.f12137a = weakReference;
            this.f12138c = weakReference2;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            AbstractC0984a abstractC0984aR;
            N1 n12;
            int i10 = 0;
            int i11 = 1;
            LogK.d("CameraRunnable", "CameraRunnable run start to close camera");
            Camera camera = this.f12137a.get();
            if (camera == null) {
                return;
            }
            J j10 = this.f12138c.get();
            if (j10 == null || !j10.getModuleState().isCreated()) {
                t.a().b(camera.hashCode());
            } else {
                j10.release(true);
            }
            AtomicBoolean atomicBoolean = Camera.f12073b2;
            Stack<WeakReference<Activity>> stack = u9.a.f28769a;
            Stack stack2 = new Stack();
            stack2.addAll(u9.a.f28769a);
            boolean zAnyMatch = stack2.stream().map(new C0597n0(i11)).anyMatch(new R1(0));
            if (!this.b || zAnyMatch) {
                Log.d("CameraRunnable", "Camera2OpenManager release ignored.", new Object[0]);
                boolean z4 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.J3() || j10 == null || (abstractC0984aR = j10.getCameraManager().r()) == null || !camera.f12120p1.isNeedSwitch()) {
                    return;
                }
                LogK.d("CameraRunnable", "switchToOffline when start releaseCameraDevice=false");
                abstractC0984aR.n1(true).subscribe(new C0618r2(this, i10));
                return;
            }
            if (camera.f11993n) {
                if (!OfflineSessionManager.getInstance().isSwitchToOffline()) {
                    Log.d("CameraRunnable", "release surfaceTexture...", new Object[0]);
                    Optional.ofNullable(camera.f11988k0).ifPresent(new G0(i11));
                }
                if (camera.f11988k0 != null) {
                    n12 = new N1(this.f12137a);
                }
            } else {
                n12 = null;
            }
            if (j10 != null) {
                j10.abandonModuleCallback();
            }
            Log.d("CameraRunnable", "start releaseCameraDevice: " + (true ^ zAnyMatch), new Object[0]);
            F3.k.c().e(n12);
        }
    }

    public final class j implements SurfaceHolder.Callback {
        public j() {
        }

        /* JADX WARN: Type inference failed for: r4v4, types: [com.android.camera.module.BaseModule, o5.j] */
        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i10, final int i11, final int i12) {
            AtomicBoolean atomicBoolean = Camera.f12073b2;
            Camera camera = Camera.this;
            camera.getClass();
            if (!C3290b.S() && C3299k.g() && (camera.f11988k0.f27134r.getWidth() != 0 || camera.f11988k0.f27134r.getHeight() != 0)) {
                camera.ej((i11 == camera.f11988k0.f27134r.getWidth() && i12 == camera.f11988k0.f27134r.getHeight()) ? 8 : 4);
            }
            if (camera.f11988k0 != null) {
                StringBuilder sbB = C0589l2.b(i10, i11, " surfaceChanged format = ", " width = ", " height = ");
                sbB.append(i12);
                Log.d(camera.f12097W0, sbB.toString(), new Object[0]);
                C3090f c3090f = camera.f11988k0;
                final Surface surface = surfaceHolder.getSurface();
                final Be.k kVar = c3090f.f27132p;
                kVar.getClass();
                LogRE.d("PreviewRenderEngine", "onSurfaceChanged start");
                kVar.k(new Runnable() { // from class: Be.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        k kVar2 = kVar;
                        Surface surface2 = surface;
                        int i13 = i11;
                        int i14 = i12;
                        kVar2.getClass();
                        Trace.beginSection("RenderEngine::onSurfaceChanged");
                        C0951s c0951s = kVar2.f1129G;
                        c0951s.getClass();
                        Trace.beginSection("PreviewRenderer::addPreviewSurface");
                        c0951s.f5549p.lock();
                        try {
                            if (c0951s.f5540g != surface2 || c0951s.f5541h != i13 || c0951s.f5542i != i14) {
                                c0951s.f5541h = i13;
                                c0951s.f5542i = i14;
                                if (!c0951s.f5544k) {
                                    c0951s.f5546m.set(0, 0, i13, i14);
                                }
                                c0951s.f5540g = surface2;
                                c0951s.f5551r = true;
                                LogRE.d("PreviewRenderer", "addPreviewSurface surface=" + surface2 + " width=" + i13 + " height=" + i14);
                            }
                            c0951s.f5550q = true;
                            c0951s.f5549p.unlock();
                            Trace.endSection();
                            LogRE.d("PreviewRenderEngine", "onSurfaceChanged start on gl thread");
                            if (!kVar2.f1140S) {
                                Ge.f fVarI = kVar2.f1129G.i();
                                LogRE.d("PreviewRenderEngine", "initWindowSurface: " + fVarI);
                                if (fVarI != null) {
                                    fVarI.g();
                                }
                                kVar2.f1140S = true;
                                kVar2.f1124B.forEach(new K0(kVar2, 2));
                                C0951s c0951s2 = kVar2.f1129G;
                                if (c0951s2 != null) {
                                    c0951s2.f5553t.forEach(new C0592m0(c0951s2, 3));
                                }
                            }
                            kVar2.g();
                            C3093i c3093i = kVar2.f1156r;
                            if (c3093i != null) {
                                C3090f c3090f2 = (C3090f) c3093i.f27145c;
                                if (c3090f2.q() != null) {
                                    c3090f2.q().Td(4);
                                    int iK = C3294f.k(c3090f2.q().getDisplayRotation());
                                    if (C3299k.g()) {
                                        iK = 0;
                                    }
                                    k kVar3 = c3090f2.f27132p;
                                    if (kVar3 != null) {
                                        kVar3.f1155q.f6266g = iK;
                                        kVar3.f1129G.f5543j = iK;
                                    }
                                }
                                if (c3090f2.f27131o == null) {
                                    c3090f2.f27131o = new O5.d(1);
                                }
                                c3090f2.f27131o.g(i13, i14);
                                StringBuilder sb2 = new StringBuilder("onSurfaceChanged width:");
                                sb2.append(i13);
                                Log.d("StateListenerV2", M.g(sb2, " height:", i14), new Object[0]);
                            }
                            kVar2.f1159u.b();
                            Ge.h hVar = kVar2.f1159u;
                            hVar.getClass();
                            hVar.f3138g = 1.0f;
                            kVar2.f1159u.g(0.0f, i14);
                            kVar2.f1159u.f(1.0f, -1.0f);
                            LogRE.d("PreviewRenderEngine", "onSurfaceChanged end on gl thread");
                            Trace.endSection();
                        } catch (Throwable th2) {
                            c0951s.f5549p.unlock();
                            throw th2;
                        }
                    }
                });
                LogRE.d("PreviewRenderEngine", "onSurfaceChanged end");
                c3090f.f27134r = new Size(i11, i12);
                ?? r42 = c3090f.f27127k;
                if (r42 != 0) {
                    c3090f.t(new R0(c3090f, r42));
                }
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
            L3.l.g().c("5.1:surfaceViewCreate");
            Camera camera = Camera.this;
            C1576g c1576g = camera.f11982f0;
            if (C3299k.g() && C3294f.z()) {
                try {
                    Surface.class.getDeclaredMethod("setInverseDisplayEnable", Boolean.TYPE).invoke(c1576g.getHolder().getSurface(), Boolean.TRUE);
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                    Log.e("MultiDisplay", "setInverseDisplayEnable: " + e.getMessage(), new Object[0]);
                }
            }
            C3090f c3090f = camera.f11988k0;
            if (c3090f != null) {
                Be.k kVar = c3090f.f27132p;
                kVar.getClass();
                LogRE.k("PreviewRenderEngine", "onSurfaceCreated start");
                kVar.k(new RunnableC0616r0(kVar, 3));
                LogRE.d("PreviewRenderEngine", "onSurfaceCreated end");
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
            S2 s22;
            C3090f c3090f = Camera.this.f11988k0;
            if (c3090f != null) {
                Be.k kVar = c3090f.f27132p;
                kVar.getClass();
                LogRE.d("PreviewRenderEngine", "onSurfaceDestroyed start");
                C3085a c3085a = kVar.f1157s;
                if (c3085a != null) {
                    WeakReference weakReference = (WeakReference) c3085a.f27113a;
                    if (weakReference.get() != null && (s22 = ((e0) weakReference.get()).B().f83y) != null) {
                        s22.releaseRender();
                    }
                }
                C0951s c0951s = kVar.f1129G;
                c0951s.getClass();
                if (!kVar.l(new RunnableC3235a(new A3.F(c0951s, 7)), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)) {
                    kVar.k(new A3.F(c0951s, 7));
                }
                LogRE.d("PreviewRenderEngine", "onSurfaceDestroyed end");
            }
        }
    }

    public static class k implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<J> f12140a;

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference<J> weakReference = this.f12140a;
            J j10 = weakReference != null ? weakReference.get() : null;
            if (j10 != null && j10.getModuleState().isCreated()) {
                j10.setDeparted();
                if (j10 instanceof MiLiveModule) {
                    ((MiLiveModule) j10).onHibernate();
                } else if (j10 instanceof MiLiveMasterModule) {
                    ((MiLiveMasterModule) j10).onHibernate();
                }
            }
            F3.k.c().e(null);
        }
    }

    public static class l implements MIVICaptureManager.ImageProcessorListener {
        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.ImageProcessorListener
        public final P9.k getYuvProcessor() {
            return c.a.f8872a.a();
        }
    }

    public class m implements MIVICaptureManager.MIVIStatusListener {
        public m() {
        }

        @Override // com.xiaomi.camera.mivi.MIVICaptureManager.MIVIStatusListener
        public final void onIdle() {
            if (Camera.this.f11993n || Camera.this.f11991m) {
                Log.d(Camera.this.f12097W0, "notifyCameraPostProcessState", new Object[0]);
                N9.f.f();
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportPureSurfaceView", type = 0)
    public final class n implements SurfaceHolder.Callback {
        public n() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            Log.d(Camera.this.f12097W0, "PureSurfaceCallback surfaceChanged", new Object[0]);
            if (Camera.this.Si().f18266i.isPurePreview()) {
                Size sizeL = Camera.this.Si().f18266i.getCameraManager().L();
                if (sizeL == null) {
                    int iE = b1.e(((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(Camera.this.Zh()));
                    sizeL = C3470n.c(iE != 1280 ? iE != 2048 ? iE != 768256 ? new Size(1920, 1080) : new Size(7680, 4320) : new Size(3840, 2160) : new Size(1280, 720));
                }
                if (sizeL.getWidth() == i11 && sizeL.getHeight() == i12) {
                    C3090f c3090f = Camera.this.f11988k0;
                    if (c3090f != null) {
                        Surface surface = surfaceHolder.getSurface();
                        c3090f.f27123g = surface;
                        Log.d("RenderEngineV2", "setPureSurface： " + surface, new Object[0]);
                        Camera.this.Td(4);
                        return;
                    }
                    return;
                }
                surfaceHolder.setFixedSize(sizeL.getWidth(), sizeL.getHeight());
                Log.d(Camera.this.f12097W0, "surfaceChanged previewSize:" + sizeL + ", width: " + i11 + ", height: " + i12, new Object[0]);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
            Log.d(Camera.this.f12097W0, "PureSurfaceCallback surfaceCreated", new Object[0]);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
            AbstractC0984a abstractC0984aR;
            Log.d(Camera.this.f12097W0, "PureSurfaceCallback surfaceDestroyed", new Object[0]);
            if (Camera.this.Si().f18266i != null && Camera.this.Si().f18266i.isPurePreview() && (abstractC0984aR = Camera.this.Si().f18266i.getCameraManager().r()) != null) {
                if ((Z3.a.h() || ((Boolean) V3.R0.impl().map(new C0586l(6)).orElse(Boolean.FALSE)).booleanValue()) && Camera.this.f11991m) {
                    Log.d(Camera.this.f12097W0, "surfaceDestroyed isRecording: " + Z3.a.h() + ", isRecorderStopping: " + ((Boolean) V3.R0.impl().map(new C0586l(6)).orElse(Boolean.FALSE)).booleanValue() + ", isActivityPaused: " + Camera.this.f11991m, new Object[0]);
                    abstractC0984aR.o0(surfaceHolder.getSurface());
                } else {
                    abstractC0984aR.k1();
                }
            }
            C3090f c3090f = Camera.this.f11988k0;
            if (c3090f != null) {
                c3090f.f27123g = null;
                Log.d("RenderEngineV2", "setPureSurface： null", new Object[0]);
            }
            Log.d(Camera.this.f12097W0, "PureSurfaceCallback surfaceDestroyed X", new Object[0]);
        }
    }

    public static void Aj(Camera camera, E3.i iVar, F3.m mVar) throws m.a {
        camera.getClass();
        boolean z4 = mVar.b == 224;
        Log.d(camera.f12097W0, O.b("BiFunction apply: isSuccess = ", z4), new Object[0]);
        int i10 = mVar.b;
        if (!z4) {
            if (i10 != 224) {
                throw new m.a(i10);
            }
            throw null;
        }
        if (iVar.b()) {
            ((J) iVar.get()).setCameraCookie(i10 == 224 ? mVar.f2694a : null);
        }
    }

    public static void yj(Camera camera, Throwable th2) {
        camera.getClass();
        if (!(th2 instanceof m.a)) {
            RxJavaPlugins.onError(th2);
        } else if (camera.isInMultiWindowMode()) {
            camera.Si().c().map(new C0581k(1)).map(new C0627t1(0)).ifPresent(new G(2));
        } else {
            camera.Si().c().ifPresent(new H(1));
            camera.Xj(((m.a) th2).f2695a);
        }
    }

    public static void zj(Camera camera, E3.i iVar) {
        int i10 = 1;
        int i11 = 0;
        Log.d(camera.f12097W0, "mCameraSetupConsumer accept", new Object[0]);
        L3.l.g().m("A8:switch_setup_consumer");
        if (iVar.b()) {
            w0.b(camera).f17087i = (J) iVar.get();
        } else {
            camera.Xj(iVar.a());
            CameraMainViewModel cameraMainViewModelSi = camera.Si();
            cameraMainViewModelSi.getClass();
            Log.d("CameraMainViewModel", "onExitMode: ", new Object[0]);
            J j10 = cameraMainViewModelSi.f18266i;
            if (j10 != null) {
                j10.release(false);
            }
            cameraMainViewModelSi.f18266i = null;
            cameraMainViewModelSi.f18265h = null;
        }
        if (!camera.f12092R1) {
            camera.Jj(camera.f12091Q1);
        }
        camera.f12092R1 = true;
        camera.f11987k = false;
        boolean z4 = BatteryDetector.f12065j;
        BatteryDetector batteryDetector = BatteryDetector.a.f12072a;
        batteryDetector.getClass();
        Log.d("BatteryDetector", "registerReceiver", new Object[0]);
        batteryDetector.d = new WeakReference<>(camera);
        if (batteryDetector.b != null) {
            Bg.l.u(CameraSchedulers.sSDKScheduler, new RunnableC0621s0(batteryDetector, i11));
        }
        C3090f c3090f = camera.f11988k0;
        if (c3090f != null) {
            Be.k kVar = c3090f.f27132p;
            kVar.f1133K = false;
            kVar.L = false;
            kVar.k(new Be.b(kVar, i10));
            LogRE.d("PreviewRenderEngine", "resetFrameAvailableFlag() called");
            c3090f.x();
        }
        Xb.G.a();
        Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new U0(camera, i11));
        AutoLockManager.a().b();
        if (com.android.camera.data.data.h.h0()) {
            Bg.l.u(CameraSchedulers.sImageProcessScheduler, new V0(i11));
        }
        E0 e0A = E0.a();
        if (e0A != null) {
            e0A.init();
            camera.f12015y0.sendEmptyMessageDelayed(9, 1000L);
        }
        if (iVar.b()) {
            J j11 = (J) iVar.get();
            C2627c c2627c = camera.f12126w1;
            int moduleIndex = j11.getModuleIndex();
            boolean zK = Z.a.f().K();
            C2628d c2628d = c2627c.b;
            c2628d.f22208a.clear();
            if (moduleIndex == 167 || moduleIndex == 180 || moduleIndex == 164) {
                ArrayList arrayList = c2628d.f22208a;
                Range range = (Range) a4.c.impl().map(new U(8)).orElse(L5.b.f4757a);
                com.android.camera.data.data.h.a0(arrayList, moduleIndex, ((Float) range.getLower()).floatValue(), ((Float) range.getUpper()).floatValue(), new ArrayList());
            } else if (zK) {
                float[] fArrO = com.android.camera.data.data.h.O(moduleIndex);
                Log.d("InputDeviceManager", O.d(new StringBuilder("updateZoomSegmentForFrontCam: "), fArrO), new Object[0]);
                for (float f10 : fArrO) {
                    c2628d.f22208a.add(Float.valueOf(f10));
                }
            } else if (L.m(moduleIndex) && com.android.camera.data.data.h.W0(moduleIndex)) {
                x1.impl().ifPresent(new C0677e0(c2628d, moduleIndex, 2));
            } else {
                c2628d.a(moduleIndex);
            }
            j11.getModuleState().Q(camera.f12126w1.f22207f);
            Z3 z3Vi = camera.Vi();
            ActivityBase activityBase = (ActivityBase) z3Vi.f225c.get();
            if (activityBase != null && !activityBase.isDestroyed() && z3Vi.d == null) {
                z3Vi.d = activityBase.getContentResolver();
                Z3.a aVar = new Z3.a(z3Vi.f230j);
                aVar.f232a = z3Vi;
                z3Vi.f227g = aVar;
                Z3.d dVar = new Z3.d(z3Vi.f230j);
                dVar.f241a = z3Vi;
                z3Vi.f228h = dVar;
                z3Vi.f230j.post(new E1(z3Vi, i10));
            }
        }
        if (!IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.enable.log")) && !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.debug.show_af")) && !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.debug.show_awb")) && !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.debug.show_aec")) && !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.debug.autoscene")) && !IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("persist.camera.debug.hht"))) {
            i10 = 0;
        }
        if (i10 != 0 || IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(Wb.f.a("camera.preview.enable.log")) || s.f4340l) {
            if (camera.f11998p0 == null || camera.f11986j0 == null) {
                FrameLayout frameLayout = (FrameLayout) ((ViewStub) camera.findViewById(R.id.debug_info_stub)).inflate();
                camera.f11998p0 = (TextView) frameLayout.findViewById(R.id.preview_debug_info_text);
                camera.f11986j0 = (OISCircleView) frameLayout.findViewById(R.id.ois_view);
            }
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) camera.f11998p0.getLayoutParams();
            layoutParams.topMargin = v.f().top;
            layoutParams.leftMargin = v.f().left;
            camera.f11998p0.setLayoutParams(layoutParams);
            camera.f11998p0.setVisibility(0);
            camera.f11986j0.setOutsideLocation(((b0.U) Z.a.a().v(b0.U.class)).getComponentValue(camera.Zh()));
            if (i10 != 0) {
                camera.f12107b1 = Flowable.interval(10L, TimeUnit.MILLISECONDS).onBackpressureDrop().observeOn(CameraSchedulers.sMainThreadScheduler).onTerminateDetach().subscribe(new Y0(camera, i11), new Z0(i11));
            }
        }
        Log.d(camera.f12097W0, "CameraSetupConsumer#accept: switch module done", new Object[0]);
        L3.l.g().c("A8:switch_setup_consumer");
    }

    @Override // com.android.camera.base.activity.BaseActivity, b1.InterfaceC1337a
    @JacocoIgnore(ignore = false, key = "!isSupportFlashScreenHalo", type = 0)
    public final void Ac(@IntRange(from = 0, to = IjkMediaMeta.AV_CH_LAYOUT_7POINT1_WIDE_BACK) int i10) {
        F2.e(0);
        F2.f(true);
        super.Ac(i10);
    }

    public final void Bj() {
        if (Zb().c() && !this.f11991m && com.xiaomi.camera.cta.requester.c.c() && !o.c0(this.f12010w) && Zb().d().equals("com.android.camera")) {
            getIntent().removeExtra("android.intent.extra.CAMERA_MODE");
            if (getIntent().getBooleanExtra("android.intent.extra.USE_FRONT_CAMERA", false)) {
                getIntent().removeExtra("android.intent.extra.USE_FRONT_CAMERA");
            }
        }
    }

    public final void Cj(final boolean z4, boolean z7) {
        boolean z10;
        String str = this.f12097W0;
        LogP.i(str, "checkPermissionAndCTA E   ");
        int i10 = 1;
        int i11 = 0;
        if (C2802g.d() && !C3294f.w() && dj()) {
            Log.d(str, "requestDismissKeyguard: mRequestDismissKeyguarding = " + this.f12013x0, new Object[0]);
            if (this.f12013x0) {
                LogP.i(str, "checkPermissionAndCTA X");
            } else {
                this.f12013x0 = true;
                C2802g.b(this).subscribe(new Consumer() { // from class: A.J1
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        AtomicBoolean atomicBoolean = Camera.f12073b2;
                        Camera camera = this.f55a;
                        camera.getClass();
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        boolean z11 = z4;
                        String str2 = camera.f12097W0;
                        if (zBooleanValue) {
                            Log.d(str2, "requestDismissKeyguard: success", new Object[0]);
                            camera.f12013x0 = false;
                            camera.Cj(z11, true);
                            return;
                        }
                        boolean zD = C2802g.d();
                        Log.d(str2, O.b("requestDismissKeyguard: isOnLockScreen=", zD), new Object[0]);
                        if (zD) {
                            camera.finish();
                        } else {
                            camera.f12013x0 = false;
                            camera.Cj(z11, true);
                        }
                    }
                }, new K1(this, i11));
                Log.d(str, "requestDismissKeyguard: setShowWhenLocked false", new Object[0]);
                setShowWhenLocked(false);
                getWindow().clearFlags(524288);
            }
        } else if (R3.a()) {
            if (C3294f.w()) {
                AlertDialog alertDialog = this.f12085K1;
                if (alertDialog == null) {
                    AlertDialog.a aVar = new AlertDialog.a(this, R.style.h64);
                    aVar.J(R.layout.efe);
                    aVar.d(false);
                    aVar.s(R.string.g2f, new B1(this));
                    AlertDialog alertDialogA = aVar.a();
                    this.f12085K1 = alertDialogA;
                    alertDialogA.setOnShowListener(new DialogInterface.OnShowListener() { // from class: A.C1
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) {
                            Camera camera = this.f14a;
                            Button button = camera.f12085K1.getButton(-2);
                            int color = camera.getResources().getColor(R.color.white_alpha_12);
                            float fApplyDimension = TypedValue.applyDimension(1, 8, camera.getResources().getDisplayMetrics());
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setShape(0);
                            gradientDrawable.setCornerRadius(fApplyDimension);
                            gradientDrawable.setColor(color);
                            button.setBackground(gradientDrawable);
                            button.setTextColor(camera.getResources().getColor(R.color.white_alpha_90));
                            button.setStateListAnimator(null);
                        }
                    });
                    this.f12085K1.setCanceledOnTouchOutside(false);
                    this.f12085K1.show();
                } else if (!alertDialog.isShowing()) {
                    AlertDialog alertDialog2 = this.f12085K1;
                    if (alertDialog2 != null) {
                        alertDialog2.dismiss();
                        this.f12085K1 = null;
                    }
                    AlertDialog.a aVar2 = new AlertDialog.a(this, R.style.h64);
                    aVar2.J(R.layout.efe);
                    aVar2.d(false);
                    aVar2.s(R.string.g2f, new B1(this));
                    AlertDialog alertDialogA2 = aVar2.a();
                    this.f12085K1 = alertDialogA2;
                    alertDialogA2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: A.C1
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) {
                            Camera camera = this.f14a;
                            Button button = camera.f12085K1.getButton(-2);
                            int color = camera.getResources().getColor(R.color.white_alpha_12);
                            float fApplyDimension = TypedValue.applyDimension(1, 8, camera.getResources().getDisplayMetrics());
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setShape(0);
                            gradientDrawable.setCornerRadius(fApplyDimension);
                            gradientDrawable.setColor(color);
                            button.setBackground(gradientDrawable);
                            button.setTextColor(camera.getResources().getColor(R.color.white_alpha_90));
                            button.setStateListAnimator(null);
                        }
                    });
                    this.f12085K1.setCanceledOnTouchOutside(false);
                    this.f12085K1.show();
                }
            } else {
                AlertDialog alertDialog3 = this.f12084J1;
                if (alertDialog3 == null) {
                    AlertDialog.a aVar3 = new AlertDialog.a(this);
                    aVar3.H(R.string.foj);
                    aVar3.n(R.string.foi);
                    aVar3.d(false);
                    aVar3.B(R.string.fok, new DialogInterfaceOnClickListenerC0614q2(this));
                    aVar3.s(R.string.foh, new DialogInterfaceOnClickListenerC0599n2(this));
                    AlertDialog alertDialogA3 = aVar3.a();
                    this.f12084J1 = alertDialogA3;
                    alertDialogA3.setCanceledOnTouchOutside(false);
                    this.f12084J1.show();
                } else if (!alertDialog3.isShowing()) {
                    AlertDialog alertDialog4 = this.f12084J1;
                    if (alertDialog4 != null) {
                        alertDialog4.dismiss();
                        this.f12084J1 = null;
                    }
                    AlertDialog.a aVar32 = new AlertDialog.a(this);
                    aVar32.H(R.string.foj);
                    aVar32.n(R.string.foi);
                    aVar32.d(false);
                    aVar32.B(R.string.fok, new DialogInterfaceOnClickListenerC0614q2(this));
                    aVar32.s(R.string.foh, new DialogInterfaceOnClickListenerC0599n2(this));
                    AlertDialog alertDialogA32 = aVar32.a();
                    this.f12084J1 = alertDialogA32;
                    alertDialogA32.setCanceledOnTouchOutside(false);
                    this.f12084J1.show();
                }
            }
        } else if (C3294f.w() && dj()) {
            CameraRootView cameraRootView = this.f12002r0;
            if (cameraRootView != null) {
                cameraRootView.post(new RunnableC0556f(this, i10));
            }
        } else if (!com.xiaomi.camera.cta.requester.c.c()) {
            StringBuilder sb2 = new StringBuilder("requestCtaDialog ");
            sb2.append(this.f12004s0);
            sb2.append("   ");
            sb2.append(z7);
            sb2.append(", ");
            Log.d(str, S.g(5, sb2), new Object[0]);
            if (!this.f12004s0 && z7 && !isFinishing()) {
                try {
                    this.f12004s0 = true;
                    com.xiaomi.camera.cta.requester.d.c(this, new C0642w1(this));
                    L3.l.g().b(L3.a.f4676f0, L3.a.f4673d0, L3.a.f4674e0);
                } catch (Exception e4) {
                    Log.e(str, "requestCtaDialog fail cause:" + e4.toString(), new Object[0]);
                    this.f12004s0 = false;
                }
            }
        } else if (!N3.d.b()) {
            Pj(!z4);
        } else if ((o.c0(this.f12010w) || o.Y()) && !N3.d.c()) {
            if (o.Y()) {
                if (!Ec.a.o() || C3594c.f29867m) {
                    z10 = false;
                } else {
                    boolean z11 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    c3593b.w();
                    c3593b.v();
                    z10 = true;
                }
                o.t0(z10);
                o.u0(true);
                o.F0(false);
            }
            Qj();
        } else if (z4) {
            Log.d(str, "onCreate(): prefixCamera2Setup", new Object[0]);
            Mj();
        }
        LogP.i(str, "checkPermissionAndCTA X");
    }

    public final void Dj() {
        CameraSchedulers.assertCameraSetupThread();
        CompositeDisposable compositeDisposable = this.f12117m1;
        String str = this.f12097W0;
        if (compositeDisposable != null && !compositeDisposable.isDisposed()) {
            Log.d(str, "closeCameraSetup: CameraPendingSetupDisposable: X", new Object[0]);
            this.f12117m1.dispose();
            this.f12117m1 = null;
        }
        Disposable disposable = this.l1;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        Log.d(str, "closeCameraSetup: CameraSetupDisposable: X", new Object[0]);
        this.l1.dispose();
        this.l1 = null;
    }

    @Override // com.android.camera.module.K
    public final void E8() {
        Ej().c(2);
    }

    public final M.g Ej() {
        return Si().a();
    }

    public final boolean Fj() {
        AbstractC0984a abstractC0984a = (AbstractC0984a) Optional.ofNullable(Si().f18266i).map(new C0581k(1)).map(new C0627t1(0)).orElse(null);
        if (abstractC0984a != null) {
            return abstractC0984a.M();
        }
        return false;
    }

    @Override // com.android.camera.module.K
    public final void G(final boolean z4) {
        Optional.ofNullable(this.f11988k0).map(new Function() { // from class: A.c1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Camera camera = this.f272a;
                boolean z7 = z4;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.getClass();
                ((com.android.camera.ui.e0) obj).G(z7);
                return camera.Si().f18266i;
            }
        }).ifPresent(new C0548d1(z4, 0));
    }

    @Override // N3.a
    public final N3.a G6(N3.b bVar) {
        this.f12111f1 = bVar;
        return this;
    }

    public final boolean Gj() {
        boolean zIsInteractive = ((PowerManager) getBaseContext().getSystemService("power")).isInteractive();
        Log.d(this.f12097W0, O.b("isScreen = ", zIsInteractive), new Object[0]);
        return zIsInteractive;
    }

    @Override // com.android.camera.module.K
    public final z3.b H4() {
        return this.f12116k1;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0325 A[PHI: r7
      0x0325: PHI (r7v14 java.util.Iterator) = (r7v10 java.util.Iterator), (r7v10 java.util.Iterator), (r7v10 java.util.Iterator), (r7v19 java.util.Iterator) binds: [B:92:0x02bd, B:94:0x02cd, B:95:0x02cf, B:202:0x0325] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Hj(c1.l lVar, StartControl startControl, L0 l02) {
        String str;
        ArrayList arrayListA;
        Iterator it;
        o3.l lVar2 = this.f12118n1;
        SparseArray<List<Integer>> sparseArrayD = lVar.d();
        int i10 = L.f15593a;
        int[] iArr = {i10};
        int iZ = Z.a.f().z();
        h2.m mVar = new h2.m(iArr, i10, iZ != 0 ? iZ != 1 ? 0 : 2 : 1);
        boolean zNeedReset = startControl.needReset();
        if (!lVar2.F3()) {
            Log.d("FeatureUIManager", "basic ui loading...", new Object[0]);
            return;
        }
        o3.t tVar = new o3.t();
        tVar.b = mVar;
        for (int i11 = 0; i11 < sparseArrayD.size(); i11++) {
            int iKeyAt = sparseArrayD.keyAt(i11);
            List<Integer> list = sparseArrayD.get(iKeyAt);
            int i12 = 0;
            while (true) {
                if (i12 >= list.size()) {
                    if (tVar.f27107a == null) {
                        tVar.f27107a = new HashMap();
                    }
                    List arrayList = (List) tVar.f27107a.get(Integer.valueOf(iKeyAt));
                    if (arrayList == null) {
                        arrayList = new ArrayList(list.size());
                    }
                    Boolean bool = (Boolean) InterfaceC1065d0.impl().map(new o3.s(iKeyAt, 0)).orElse(null);
                    if (bool != null && !bool.booleanValue()) {
                        C3081d c3081d = new C3081d(iKeyAt);
                        c3081d.b();
                        c3081d.f27063a = 22;
                        arrayList.add(c3081d);
                    }
                    Iterator<Integer> it2 = list.iterator();
                    while (it2.hasNext()) {
                        int iIntValue = it2.next().intValue();
                        C3081d c3081d2 = new C3081d(iKeyAt);
                        c3081d2.b();
                        c3081d2.f27063a = 1;
                        c3081d2.f27064c = iIntValue;
                        c3081d2.d = PsExtractor.VIDEO_STREAM_MASK;
                        if (!arrayList.contains(c3081d2)) {
                            arrayList.add(c3081d2);
                        }
                    }
                    tVar.f27107a.put(Integer.valueOf(iKeyAt), arrayList);
                } else if (list.get(i12).intValue() == 240) {
                    if (tVar.f27107a == null) {
                        tVar.f27107a = new HashMap();
                    }
                    List arrayList2 = (List) tVar.f27107a.get(Integer.valueOf(iKeyAt));
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                    } else {
                        arrayList2.clear();
                    }
                    C3081d c3081d3 = new C3081d(iKeyAt);
                    c3081d3.b();
                    c3081d3.f27063a = 21;
                    c3081d3.f27064c = 0;
                    arrayList2.add(c3081d3);
                    tVar.f27107a.put(Integer.valueOf(iKeyAt), arrayList2);
                } else {
                    i12++;
                }
            }
        }
        if (zNeedReset) {
            Iterator it3 = ((ArrayList) lVar2.f27088f.f22313a).iterator();
            while (it3.hasNext()) {
                ((r) it3.next()).reset();
            }
        }
        h2.i iVar = lVar2.f27088f;
        h2.m mVar2 = tVar.b;
        HashMap map = tVar.f27107a;
        Iterator it4 = ((ArrayList) iVar.f22313a).iterator();
        while (it4.hasNext()) {
            ((r) it4.next()).a(mVar2, map);
        }
        final C3080c c3080c = lVar2.f27089g;
        I.a aVar = new I.a(10, lVar2, l02);
        WeakReference<FragmentActivity> weakReference = c3080c.f27057g;
        boolean zBooleanValue = ((Boolean) Optional.ofNullable(weakReference.get()).map(new C3292d(1)).orElse(Boolean.TRUE)).booleanValue();
        String str2 = c3080c.f27054a;
        if (zBooleanValue) {
            Log.w(str2, "loadModuleFragment skip caz activity is null or is finishing or destroyed!", new Object[0]);
            return;
        }
        HashMap map2 = tVar.f27107a;
        Log.v(str2, "loadModule + opts " + u.c(map2));
        StringBuilder sb2 = new StringBuilder("diffOpts : ");
        HashMap map3 = c3080c.d;
        if (map3 == null) {
            str = "new " + u.c(map2);
        } else if (map2 == null) {
            str = "last " + u.c(map3);
        } else {
            ArraySet<Integer> arraySet = new ArraySet(map3.keySet());
            ArraySet arraySet2 = new ArraySet(map2.keySet());
            if (!arraySet2.isEmpty()) {
                arraySet.addAll((Collection) arraySet2);
            }
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            for (Integer num : arraySet) {
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                List list2 = (List) map3.get(num);
                if (list2 != null) {
                    arrayList3.addAll(list2);
                }
                List list3 = (List) map2.get(num);
                if (list3 != null) {
                    arrayList4.addAll(list3);
                }
                ArrayList arrayList5 = new ArrayList(arrayList3);
                arrayList5.retainAll(arrayList4);
                arrayList3.removeAll(arrayList5);
                arrayList4.removeAll(arrayList5);
                if (!arrayList3.isEmpty()) {
                    map4.put(num, arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    map5.put(num, arrayList4);
                }
            }
            str = "last " + u.c(map4) + ", new " + u.c(map5);
        }
        sb2.append(str);
        Log.v(str2, sb2.toString());
        HashMap map6 = new HashMap();
        HashMap map7 = c3080c.d;
        if (map7 == null) {
            arrayListA = C3080c.a(map6);
        } else {
            Iterator it5 = map7.keySet().iterator();
            while (it5.hasNext()) {
                Integer num2 = (Integer) it5.next();
                ArrayList arrayList6 = new ArrayList();
                if (map2 != null) {
                    List list4 = (List) c3080c.d.get(num2);
                    List list5 = (List) map2.get(num2);
                    if (list5 == null || list4 == null) {
                        it = it5;
                        c3080c.b.get(num2.intValue(), new ArrayList()).forEach(new u0(1, arrayList6, num2, map6));
                    } else {
                        int i13 = 0;
                        while (i13 < Math.min(list4.size(), list5.size())) {
                            C3081d c3081d4 = (C3081d) list5.get(i13);
                            Object obj = list4.get(i13);
                            c3081d4.getClass();
                            if (c3081d4 == obj) {
                                it = it5;
                                break;
                            }
                            if (obj != null) {
                                it = it5;
                                if (c3081d4.getClass() != obj.getClass()) {
                                    continue;
                                } else {
                                    C3081d c3081d5 = (C3081d) obj;
                                    if (c3081d4.f27063a != c3081d5.f27063a || c3081d4.b != c3081d5.b || c3081d4.f27064c != c3081d5.f27064c || c3081d4.d != c3081d5.d) {
                                    }
                                }
                            } else {
                                it = it5;
                            }
                            i13++;
                            it5 = it;
                        }
                        it = it5;
                        c3080c.b.get(num2.intValue(), new ArrayList()).forEach(new u0(1, arrayList6, num2, map6));
                    }
                }
                it5 = it;
            }
            Log.v(str2, "resetOpts : " + u.c(map6));
            c3080c.d = null;
            arrayListA = C3080c.a(map6);
        }
        if (map2 != null) {
            HashSet<Integer> hashSet = new HashSet(map2.keySet());
            Log.v(str2, "loadModule dync keys : " + tVar.b.f27068a);
            HashSet hashSet2 = tVar.b.f27068a;
            if (hashSet2 != null) {
                hashSet.addAll(hashSet2);
            }
            Log.v(str2, "loadModule types " + Arrays.toString(hashSet.stream().map(new e0.n(2)).toArray()));
            Log.v(str2, "loadModule cfs " + u.b(c3080c.f27055c.f27070c, c3080c.f27056f, weakReference.get()));
            for (Integer num3 : hashSet) {
                ArrayList arrayList7 = new ArrayList();
                List list6 = (List) map2.get(num3);
                if (list6 != null) {
                    arrayList7.addAll(list6);
                }
                final int iIntValue2 = num3.intValue();
                ArrayList arrayList8 = new ArrayList(c3080c.b(iIntValue2));
                if (!arrayList8.isEmpty() || !arrayList7.isEmpty()) {
                    arrayList8.removeIf(new Predicate() { // from class: o3.b
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj2) {
                            return c3080c.b.get(iIntValue2, new ArrayList()).contains((Integer) obj2);
                        }
                    });
                    Iterator it6 = arrayList7.iterator();
                    while (true) {
                        if (it6.hasNext()) {
                            if (((C3081d) it6.next()).f27063a == 21) {
                                break;
                            }
                        } else {
                            if (arrayList8.size() == arrayList7.size()) {
                                boolean z4 = true;
                                for (int i14 = 0; i14 < arrayList8.size(); i14++) {
                                    if (!((Integer) arrayList8.get(i14)).equals(Integer.valueOf(((C3081d) arrayList7.get(i14)).f27064c))) {
                                        z4 = false;
                                    }
                                }
                                if (z4) {
                                    Log.v(str2, "checkOperation skip :".concat(X.e.a(num3.intValue())));
                                }
                            }
                            int i15 = 0;
                            int i16 = 0;
                            while (i15 < Math.min(arrayList7.size(), arrayList8.size()) && ((Integer) arrayList8.get(i15)).equals(Integer.valueOf(((C3081d) arrayList7.get(i15)).f27064c))) {
                                i16 = i15 + 1;
                                i15 = i16;
                            }
                            if (i16 > 0) {
                                arrayList7.subList(0, i16).clear();
                            }
                            for (int size = arrayList8.size(); size > i16; size--) {
                                int iIntValue3 = ((Integer) H2.f(1, arrayList8)).intValue();
                                C3081d c3081d6 = new C3081d(iIntValue2);
                                c3081d6.b();
                                c3081d6.f27063a = 3;
                                c3081d6.f27064c = iIntValue3;
                                arrayList7.add(0, c3081d6);
                            }
                        }
                    }
                }
                arrayListA.addAll(arrayList7);
            }
        }
        if (!arrayListA.isEmpty()) {
            c3080c.c((List) arrayListA.stream().map(new k1(c3080c, 3)).collect(Collectors.toCollection(new C2203A(9))), aVar);
        }
        c3080c.d = map2;
        Log.v(str2, "loadModule - opts " + arrayListA);
    }

    public final boolean Ij() {
        G0.a aVar = G0.b.b.a().f2975a;
        return (aVar != null ? aVar.f2973a : false) && getDisplay().getDisplayId() == 0 && !dj();
    }

    public final void Jj(int i10) {
        ActivityBase.c cVar;
        Surface surface;
        int i11 = 2;
        int i12 = 0;
        int i13 = 1;
        C0540b3 c0540b3 = this.f12078C1;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        c0540b3.d = Bg.l.v(Schedulers.single(), c0540b3.f265g, 2000L);
        if (c3593b.e.g1() != -1) {
            boolean z7 = Si().f18266i != null && Si().f18266i.isDolbyVisionPreview() && com.android.camera.data.data.j.b(Zh());
            C3090f c3090f = this.f11988k0;
            if (c3090f != null && (surface = c3090f.f27132p.f1129G.f5540g) != null && surface.isValid()) {
                try {
                    this.f11988k0.f27132p.f1129G.f5540g.getClass().getMethod("setForceHdrEnabled", Boolean.TYPE).invoke(surface, Boolean.valueOf(z7));
                    if (Build.VERSION.SDK_INT >= 35) {
                        this.f12015y0.post(new RunnableC0538b1(this, 3));
                    }
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e4) {
                    Log.e(this.f12097W0, "setForceHdrEnabled failed " + e4, new Object[0]);
                }
            }
        }
        if (Zh() != 254) {
            this.f12015y0.sendEmptyMessageDelayed(2, 2000L);
        }
        if (i10 != 4 && i10 != 8) {
            synchronized (this) {
                if (Si().f18266i == null || Zh() != 254) {
                    C3090f c3090f2 = this.f11988k0;
                    Ge.a aVar = c3090f2.f27137u;
                    Log.d("RenderEngineV2", "V2: setTextureColorSpace: " + aVar, new Object[0]);
                    Be.k kVar = c3090f2.f27132p;
                    kVar.f1150l = aVar;
                    kVar.f1152n = false;
                    c3090f2.C(c3090f2.f27138v);
                    De.a aVar2 = De.a.f1929a;
                    Be.k kVar2 = c3090f2.f27132p;
                    kVar2.getClass();
                    kVar2.k(new Be.i(i12, kVar2, aVar2));
                    C0951s c0951s = kVar2.f1129G;
                    if (c0951s.e != c0951s.f5539f) {
                        kVar2.f1151m = true;
                    }
                    Log.d("RenderEngineV2", "clearAnimation", new Object[0]);
                }
            }
        }
        Bg.l.u(Schedulers.io(), new RunnableC0652y1(this, i13));
        if (Ej().b()) {
            Ej().c(i10);
        }
        Si().c().ifPresent(new P1(this, i12));
        if (this.f12129z1 && (cVar = this.f12015y0) != null) {
            if (cVar.hasMessages(6)) {
                cVar.removeMessages(6);
            }
            Message messageObtainMessage = cVar.obtainMessage();
            messageObtainMessage.what = 6;
            messageObtainMessage.obj = Integer.valueOf(this.f12076A1);
            cVar.sendMessage(messageObtainMessage);
        }
        if (this.f11955D0 > 0 && SystemClock.uptimeMillis() - this.f11955D0 > C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
            String str = B.b.e;
            b.C0005b.f1035a.a(3, -1, Zh(), System.currentTimeMillis());
        }
        this.f11955D0 = -1L;
        if (Zh() == 254) {
            this.f11988k0.y(De.a.f1932g);
        }
        J j10 = Si().f18266i;
        if ((j10 != null && V9SuspendShutterButton.o(j10.getModuleIndex())) || Z.a.f().O()) {
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.Y6()) {
                this.f12015y0.post(new F1(this, i13));
            }
        }
        this.f12015y0.post(new L0(this, i11));
        if (j10 != null) {
            j10.notifyFirstFrameArrived(i10);
        }
        F2 f22 = F2.a.f36a;
        f22.d = false;
        if (this.f12000q0) {
            this.f12000q0 = false;
            boolean z11 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.a()) {
                Log.v("CameraBrightness", "onBrightnessAdjustReady: adjustBrightness");
                f22.a();
            }
        }
        if (C3290b.S()) {
            this.e.q(true);
        }
        Bg.l.u(CameraSchedulers.sSDKScheduler, new G1(this, i13));
        boolean z12 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        c3593b2.w();
        c3593b2.v();
        if (!this.f12083H1 && !Zb().h()) {
            this.f12083H1 = true;
            if (this.f12086L1 == null) {
                this.f12086L1 = new c4();
            }
            Disposable disposable = Tb.j.f8534a;
            Tb.j.a(getApplication(), Tb.a.f8525a, getSupportFragmentManager(), this.f12097W0, this.f12086L1);
        }
        this.I1 = com.android.camera.data.data.j.Z();
        Trace.endSection();
    }

    public final void Kj(int i10, boolean z4) {
        if (z4) {
            this.f12003s = i10 == -1;
        }
        if (z4 || (C3290b.S() && this.f12003s)) {
            if (z4 && i10 == -1) {
                return;
            }
            if (z4 && Z.a.f().g("accelerometer_state_error", false)) {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.e.getClass();
                i10 = 0;
            }
            int i11 = this.f11999q;
            if (!this.f12001r) {
                this.f11999q = M9.a.d(i10, this.f11995o);
            }
            J j10 = Si().f18266i;
            if (this.f11999q != i11) {
                this.f11997p = i10;
                if (System.currentTimeMillis() - this.f12095U1 < 2000 || (j10 != null && j10.getModuleIndex() == 163 && Z.a.f().K() && !o.J())) {
                    this.f12001r = true;
                    ak();
                } else if (this.f11999q == 0) {
                    ActivityBase.c cVar = this.f12015y0;
                    a aVar = this.f12100X1;
                    cVar.removeCallbacks(aVar);
                    cVar.postDelayed(aVar, 100L);
                } else {
                    ActivityBase.c cVar2 = this.f12015y0;
                    a aVar2 = this.f12100X1;
                    cVar2.removeCallbacks(aVar2);
                    cVar2.postDelayed(aVar2, 400L);
                }
            }
            if (j10 == null || j10.getModuleIndex() != 187) {
                return;
            }
            ak();
        }
    }

    @Override // com.android.camera.module.K
    public final l4.j L2() {
        return this.f12112g1;
    }

    @Override // com.android.camera.base.activity.BaseActivity
    @NonNull
    public String Li() {
        return "Camera";
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4  */
    @MainThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Lj() {
        NotificationManager notificationManager;
        int size;
        AbstractC0984a abstractC0984a;
        Bitmap bitmapN;
        q qVar;
        ViewTreeObserver viewTreeObserver;
        int i10 = 0;
        Log.d(this.f12097W0, "pauseActivity +", new Object[0]);
        int i11 = 1;
        this.f11991m = true;
        this.f12082G1 = false;
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("Hibernation");
        if (fragmentFindFragmentByTag instanceof DialogFragment) {
            ((DialogFragment) fragmentFindFragmentByTag).dismissAllowingStateLoss();
        }
        InterfaceC1070g.impl().ifPresent(new C0534a2(i10));
        F2.e(-1);
        F2.f(false);
        AlertDialog alertDialog = this.f12124u1;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f12124u1 = null;
        }
        e2.forEach(new S0(this, i11));
        getWindow().clearFlags(128);
        Bg.l.u(Schedulers.single(), new RunnableC0588l1(this, i11));
        Y.c cVar = Y.c.f10229c;
        WeakReference<c.a> weakReference = cVar.b;
        if (weakReference != null && weakReference.get() == this) {
            cVar.b = new WeakReference<>(null);
        }
        if (f12074c2 && (qVar = this.f12090P1) != null && (viewTreeObserver = qVar.f10131a) != null && viewTreeObserver.isAlive()) {
            ViewTreeObserver viewTreeObserver2 = qVar.f10131a;
            kotlin.jvm.internal.l.c(viewTreeObserver2);
            viewTreeObserver2.removeOnDrawListener(qVar.b);
        }
        isInMultiWindowMode();
        if (!Fh()) {
            getWindow().clearFlags(1024);
        }
        if (!cj()) {
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if ((c3593b.e.P6() || com.android.camera.data.data.h.h0()) && h8()) {
                C3090f c3090f = this.f11988k0;
                if ((c3090f != null ? c3090f.n() : null) != null) {
                    Log.d(this.f12097W0, "pauseActivity: doPreviewGaussianForever move to onPrelaunchGallery()", new Object[0]);
                } else if (!c3593b.e.w4()) {
                    Log.d(this.f12097W0, "onPause: readLastFrameGaussian...", new Object[0]);
                    if (Si().f18266i == null || !Si().f18266i.isPurePreview()) {
                        C3090f c3090f2 = this.f11988k0;
                        De.a aVar = De.a.f1931f;
                        Be.k kVar = c3090f2.f27132p;
                        kVar.getClass();
                        kVar.l(new RunnableC3235a(new Be.i(i10, kVar, aVar)), 300L);
                        Log.d("RenderEngineV2", "setAnimationType: " + aVar, new Object[0]);
                    } else {
                        this.f11988k0.z(De.a.f1931f, true);
                    }
                    C3090f c3090f3 = this.f11988k0;
                    if (!c3593b.e.w4() && c3090f3 != null && (bitmapN = c3090f3.n()) != null) {
                        Scheduler schedulerIo = Schedulers.io();
                        ActivityBase.d dVar = new ActivityBase.d();
                        dVar.f12020a = bitmapN;
                        Bg.l.u(schedulerIo, dVar);
                    }
                }
            }
        }
        Disposable disposable = this.f12016z0;
        if (disposable != null) {
            disposable.dispose();
        }
        AlertDialog alertDialog2 = this.f12009v0;
        if (alertDialog2 != null) {
            alertDialog2.dismiss();
        }
        AlertDialog alertDialog3 = this.f12084J1;
        if (alertDialog3 != null) {
            alertDialog3.dismiss();
            this.f12084J1 = null;
        }
        a1();
        if (Si().d().f5201a == M9.c.f5193a) {
            if ((!C1116f.n(Zb().f10117a) || !C2802g.d()) && !this.f12012x) {
                if (C3294f.w()) {
                    DualScreenManager.e.a();
                    if (!DualScreenManager.d(this)) {
                    }
                }
                if (h8() && (notificationManager = (NotificationManager) getSystemService("notification")) != null) {
                    notificationManager.cancelAll();
                }
            }
            this.f12014y = null;
            Vi().g(null, true, false, true);
        } else if (h8()) {
            notificationManager.cancelAll();
        }
        this.f12015y0.removeMessages(1);
        l4.j jVar = this.f12112g1;
        if (jVar != null) {
            synchronized (jVar) {
                jVar.e = 1;
            }
            j.a aVar2 = jVar.f23566a.get();
            if (aVar2 != null) {
                aVar2.onRelease();
            }
            j.a aVar3 = jVar.f23566a.get();
            if (jVar.f23570h.get() == 0 && aVar3 != null) {
                aVar3.j();
            }
            Log.v("ImageSaver", "onHostPause");
        }
        this.f11952A0 = false;
        this.f12015y0.removeCallbacks(this.f12100X1);
        this.f11999q = -1;
        this.f12001r = false;
        Log.d("OrientationEvent", "updatePreviewOrientation ORIENTATION_UNKNOWN", new Object[0]);
        synchronized (this.f11953B0) {
            try {
                this.f12088N1 = new i(new WeakReference(this), new WeakReference(Si().f18266i));
                if (Wj()) {
                    Log.d(this.f12097W0, "release by module", new Object[0]);
                    this.f11952A0 = true;
                    Si().f18266i.getUserEventMgr().onActionStop();
                } else if (Zi()) {
                    Si().f18266i.getUserEventMgr().onActionPause();
                }
            } finally {
            }
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        if (c3593b2.e.J3() && (abstractC0984a = (AbstractC0984a) Optional.ofNullable(Si().f18266i).map(new C0581k(i11)).map(new C0627t1(i10)).orElse(null)) != null && abstractC0984a.w() > 0) {
            LogK.d(this.f12097W0, "pauseActivity: switchToOffline");
            final WeakReference weakReference2 = new WeakReference(this);
            final String str = this.f12097W0;
            abstractC0984a.n1(true).subscribe(new Action() { // from class: A.x1
                @Override // io.reactivex.functions.Action
                public final void run() {
                    AtomicBoolean atomicBoolean = Camera.f12073b2;
                    Log.d(str, "pauseActivity: offline callback ...", new Object[0]);
                    Optional.ofNullable((Camera) weakReference2.get()).filter(new D0(0)).map(new C0586l(1)).ifPresent(new G(1));
                }
            });
        }
        if (ThermalDetector.b.f12739a.f12734c == 1) {
            Log.w(this.f12097W0, "onThermalNotification finish activity now", new Object[0]);
            finish();
        }
        this.f12129z1 = false;
        this.f12076A1 = -1;
        this.f12126w1.getClass();
        g.a.f8386a.d(D.class).ifPresent(new a2.d(25));
        if (!C1116f.j(Zb().f10117a)) {
            b.C0201b c0201bA = b.c.f12763a.a();
            if (!com.android.camera.data.data.h.h0() || c0201bA == null || c0201bA.i()) {
                l4.j jVar2 = this.f12112g1;
                if (jVar2 != null) {
                    if (l4.j.f23560p.size() <= 0 && l4.j.f23561q.size() <= 0) {
                        synchronized (jVar2) {
                            size = jVar2.f23574l.size();
                        }
                        if (size > 0) {
                        }
                        if (!(Si().f18266i instanceof VideoModule)) {
                            if (c3593b2.y0()) {
                                ca.d.a(10, new h(null, null));
                            }
                        }
                    }
                    N9.f.a(100, 60000);
                } else if (!(Si().f18266i instanceof VideoModule) && (((VideoModule) Si().f18266i).mUserRecordSetting.h() || ((VideoModule) Si().f18266i).mUserRecordSetting.i())) {
                    N9.f.a(200, 60000);
                } else if (c3593b2.y0() || !MIVICaptureManager.hasParallelTaskData()) {
                    ca.d.a(10, new h(null, null));
                } else {
                    N9.f.a(100, 60000);
                }
            } else {
                N9.f.a(100, 60000);
            }
        }
        if (C3594c.d() && this.f11991m && !C3294f.z() && C3290b.b()) {
            Log.d(this.f12097W0, "checkConfig4FoldingPhone", new Object[0]);
            finish();
        }
        Log.d(this.f12097W0, "pauseActivity -", new Object[0]);
    }

    @Override // com.android.camera.ActivityBase
    @JacocoIgnore(ignore = false, key = "supportAutoDownloadFeature", type = 0)
    public final void Mi() {
        this.f12015y0.removeMessages(9);
        if (this.f11991m) {
            return;
        }
        int i10 = Wj() ? AnimTask.MAX_MAIN_THREAD_TASK_SIZE : 0;
        if (i10 != 0) {
            this.f12015y0.sendEmptyMessageDelayed(9, i10);
            return;
        }
        E0 e0A = E0.a();
        if (e0A != null) {
            e0A.B4();
        }
    }

    public final void Mj() {
        Pair<Integer, Integer> pairG = r.a.f21581a.g(Zb(), true, true, false);
        this.f11964M0 = pairG;
        Completable.create(new F3.o(null, null, pairG.first.intValue(), this.f11964M0.second.intValue(), C2802g.e(), true)).subscribeOn(CameraSchedulers.sCameraSetupScheduler).subscribe();
    }

    public final void Nj(boolean z4) {
        boolean andSet = f12073b2.getAndSet(false);
        final L3.l lVarG = L3.l.g();
        if (andSet) {
            lVarG.n(L3.a.f4673d0);
            lVarG.n(L3.a.f4674e0);
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: A.i1
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j10) {
                    AtomicBoolean atomicBoolean = Camera.f12073b2;
                    lVarG.p(L3.a.f4674e0);
                }
            });
        } else {
            lVarG.b(L3.a.f4673d0, L3.a.f4674e0);
            lVarG.n(L3.a.f4676f0);
        }
        if (z4) {
            lVarG.m("A1:createActivity");
            lVarG.m("1:createActivity2openCamera");
        }
        this.f11975Y = System.currentTimeMillis();
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0043  */
    @Override // com.android.camera.ActivityBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Oi(Bundle bundle) {
        boolean z4;
        String str = "onCreate start " + hashCode();
        String str2 = this.f12097W0;
        LogK.i(str2, str);
        this.f11980d0 = (CameraAppImpl) getApplication();
        Nj(true);
        Intent intent = getIntent();
        Log.i(str2, "onCreate: intent-> " + intent, new Object[0]);
        C1116f c1116fZb = Zb();
        Intent intent2 = c1116fZb.f10117a;
        if (intent2 == null) {
            z4 = false;
        } else {
            String action = intent2.getAction();
            if ((!"android.intent.action.MAIN".equals(action) || !c1116fZb.f10117a.hasCategory("android.intent.category.LAUNCHER")) && (!"android.media.action.STILL_IMAGE_CAMERA".equals(action) || (!"com.android.systemui".equals(c1116fZb.d()) && !"android".equals(c1116fZb.d())))) {
                String callingPackage = getCallingPackage();
                Log.d("CameraIntentManager", N2.g("isFromThirdParty pkgName: ", callingPackage), new Object[0]);
                if (!TextUtils.isEmpty(callingPackage) || C1116f.j(c1116fZb.f10117a) || C1116f.t(c1116fZb.f10117a)) {
                    z4 = true;
                }
            }
        }
        this.f12010w = z4;
        if ("android.media.action.VOICE_COMMAND".equals(intent.getAction()) && !Zb().c()) {
            Log.e(str2, "An illegal caller:" + Zb().d() + " use VOICE_CONTROL_INTENT!", new Object[0]);
            super.Pi(null);
            finish();
            return;
        }
        boolean zF = r5.c.f(this);
        if (!zF) {
            super.Pi(null);
            return;
        }
        C0491 c0491 = C3593b.C0436b.f29857a.e;
        c0491.getClass();
        boolean z7 = (c0491 instanceof C0471) && isInMultiWindowMode();
        C3290b.I(this);
        C2797b.e(this);
        if (C3593b.B()) {
            this.f12015y0.sendEmptyMessage(11);
        } else {
            Cj(true, bundle == null);
        }
        if (Zb().i()) {
            dk();
        }
        if (zF && z7) {
            G4.a.e("open_multi_window_camera", null, "fold", "none");
        }
    }

    public final void Oj() {
        if (this.f12118n1 != null) {
            boolean z4 = (isFinishing() || isDestroyed()) ? false : true;
            o3.l lVar = this.f12118n1;
            if (lVar.f27086a) {
                Disposable disposable = lVar.e;
                if (disposable != null) {
                    disposable.dispose();
                    lVar.e = null;
                }
                lVar.unRegisterProtocol();
                if (z4) {
                    C3080c c3080c = lVar.f27089g;
                    c3080c.getClass();
                    HashMap map = new HashMap();
                    int i10 = 0;
                    while (true) {
                        SparseArray<List<Integer>> sparseArray = c3080c.b;
                        if (i10 >= sparseArray.size()) {
                            break;
                        }
                        ArrayList arrayList = new ArrayList();
                        int iKeyAt = sparseArray.keyAt(i10);
                        C3081d c3081d = new C3081d(iKeyAt);
                        c3081d.b();
                        c3081d.f27063a = 4;
                        arrayList.add(c3081d);
                        map.put(Integer.valueOf(iKeyAt), arrayList);
                        i10++;
                    }
                    c3080c.d = null;
                    ArrayList arrayListA = C3080c.a(map);
                    Log.v(c3080c.f27054a, "clearOperation : " + arrayListA);
                    c3080c.c((List) arrayListA.stream().map(new O1.d(c3080c, 4)).collect(Collectors.toCollection(new C2203A(9))), null);
                }
                lVar.f27090h = null;
                lVar.f27086a = false;
            }
        }
    }

    @Override // com.android.camera.ActivityBase
    public void Pi(Bundle bundle) {
        boolean zA;
        CameraRootView cameraRootView;
        int i10 = 1;
        int i11 = 0;
        if (!r5.c.f(this)) {
            super.Pi(null);
            return;
        }
        super.Pi(bundle);
        this.f12114i1 = false;
        boolean zI = Zb().i();
        if (ProximitySensorLock.c() && C1116f.n(Zb().f10117a)) {
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.d == null) {
                c3593b.d = Boolean.valueOf(Wb.f.c("sys.power.nonui", false));
            }
            if (c3593b.d.booleanValue() && zI) {
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_enter_fault";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("pocket_mode_enter", "attr_operate_state");
                iVar.d();
                Log.d(this.f12097W0, "Finish from NonUI mode.", new Object[0]);
                finish();
                return;
            }
            if (c3593b.H0()) {
                this.f12113h1 = new ProximitySensorLock(this, zI);
            }
        }
        EffectController.F();
        this.f11996o0 = (CardImageView) findViewById(R.id.gl_root_cover);
        C3090f c3090f = this.f11988k0;
        Display display = getDisplay();
        if (c3090f.f27136t == null) {
            c3090f.f27136t = new C3086b(c3090f);
        }
        if (c3090f.f27124h == null) {
            c3090f.f27124h = new C3091g(c3090f);
        }
        if (c3090f.f27126j == null) {
            C3086b c3086b = c3090f.f27136t;
            C3091g c3091g = c3090f.f27124h;
            J2 j22 = new J2();
            j22.f60E = 0;
            j22.f61F = new AtomicBoolean(false);
            j22.f58C = c3086b;
            j22.f59D = new ArrayList();
            j22.c(c3091g);
            c3090f.f27126j = j22;
        }
        if (c3090f.f27128l == null) {
            c3090f.f27128l = new C3093i(c3090f);
        }
        if (c3090f.f27129m == null) {
            c3090f.f27129m = new C3085a(c3090f);
        }
        Be.k kVar = c3090f.f27132p;
        if (kVar != null) {
            kVar.f1156r = c3090f.f27128l;
            C3092h c3092h = new C3092h(c3090f);
            kVar.f1158t = c3092h;
            LogRE.d("PreviewRenderEngine", "setRequestRenderListener: " + c3092h);
        }
        Point point = new Point();
        display.getSize(point);
        c3090f.f27126j.g(point.x, point.y);
        Log.d("RenderEngineV2", "initCameraScreenNail", new Object[0]);
        this.f12118n1 = new o3.l();
        C2676c c2676c = new C2676c();
        c2676c.f22306a = this;
        this.f12119o1 = c2676c;
        Zb().h();
        this.f12126w1 = new C2627c(this);
        this.f12122r1 = new F3.l(this);
        this.f12121q1 = new C3078a();
        Y.c.f10229c.b = new WeakReference<>(this);
        C3593b.C0436b.f29857a.h0();
        registerProtocol();
        Bg.l.u(Schedulers.single(), new A.R0(this, i11));
        try {
            zA = Ih.k.a(C3290b.f28093c);
        } catch (Exception unused) {
            Log.e("DisplayHelper", "checkDeviceHasNavigationBar exception", new Object[0]);
            zA = false;
        }
        if (zA) {
            Window window = getWindow();
            window.getDecorView().setSystemUiVisibility(9984);
            window.addFlags(Integer.MIN_VALUE);
            window.getAttributes().layoutInDisplayCutoutMode = Build.VERSION.SDK_INT > 29 ? 3 : 1;
        }
        Q2.f127a = hashCode();
        ThermalDetector thermalDetector = ThermalDetector.b.f12739a;
        thermalDetector.getClass();
        Log.d("ThermalDetector", "onCreate", new Object[0]);
        thermalDetector.d = getApplicationContext();
        getLifecycle().addObserver(thermalDetector);
        boolean z4 = BatteryDetector.f12065j;
        BatteryDetector batteryDetector = BatteryDetector.a.f12072a;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        C0491 c0491 = c3593b2.e;
        c0491.getClass();
        boolean z7 = c0491 instanceof C0529;
        batteryDetector.getClass();
        Log.d("BatteryDetector", "onCreate", new Object[0]);
        if (batteryDetector.b == null) {
            batteryDetector.b = getApplicationContext();
            IntentFilter intentFilter = batteryDetector.f12066a;
            if (z7) {
                intentFilter.addAction("sys.action.lowbattery.control");
                batteryDetector.f12067c = new C0626t0(batteryDetector);
            } else {
                intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
                batteryDetector.f12067c = new C0631u0(batteryDetector);
            }
            getLifecycle().addObserver(batteryDetector);
        }
        Q3 q32 = this.f11990l0;
        if (q32 != null) {
            Log.d("StreamingController", "onActivityCreate: " + q32.f135k, new Object[0]);
            Intent intent = q32.f134j.getIntent();
            if (C1116f.k(intent) || C1116f.u(intent)) {
                q32.a();
            }
        }
        if (ForegroundInfoListener.v0()) {
            getLifecycle().addObserver(ForegroundInfoListener.u0());
        }
        if (C3593b.G()) {
            F0.g gVarC = F0.g.c();
            Lifecycle lifecycle = getLifecycle();
            gVarC.getClass();
            int iA = Q1.e.c().a();
            Log.d("FlatSelfieManager", C0644w3.i("onActivityCreate ", iA), new Object[0]);
            if (iA != 5) {
                if (iA == 6 && gVarC.e) {
                    g.a.f8386a.d(M0.class).ifPresent(new C0745z(gVarC, iA));
                    gVarC.e = false;
                }
            } else if (!com.android.camera.data.data.j.I()) {
                g.a.f8386a.d(M0.class).ifPresent(new C0558f1(iA, 21));
            }
            if (C3594c.c() && Q1.e.c().d()) {
                if (gVarC.f2531c == null) {
                    gVarC.f2531c = new F0.f();
                }
                lifecycle.addObserver(gVarC.f2531c);
            }
        }
        if (C3299k.c()) {
            DualScreenManager dualScreenManagerA = DualScreenManager.e.a();
            Lifecycle lifecycle2 = getLifecycle();
            WeakReference weakReference = new WeakReference(this);
            kotlin.jvm.internal.l.f(lifecycle2, "lifecycle");
            Activity activity = (Activity) weakReference.get();
            if (activity != null) {
                Display display2 = activity.getDisplay();
                int displayId = display2 != null ? display2.getDisplayId() : 0;
                if (displayId == 0) {
                    if (dualScreenManagerA.f15412a == null) {
                        dualScreenManagerA.f15412a = new DualScreenManager.DualScreenForegroundInfo(displayId);
                    }
                    DualScreenManager.DualScreenForegroundInfo dualScreenForegroundInfo = dualScreenManagerA.f15412a;
                    kotlin.jvm.internal.l.d(dualScreenForegroundInfo, "null cannot be cast to non-null type com.android.camera.guide.DualScreenManager.DualScreenForegroundInfo");
                    dualScreenForegroundInfo.b = new N1(activity);
                    lifecycle2.addObserver(dualScreenForegroundInfo);
                } else if (c3593b2.e.f4() && com.android.camera.data.data.j.I()) {
                    com.android.camera.data.data.j.o0(false);
                    V3.L0.impl().ifPresent(new d3.f(new O1.l(7), i11));
                }
            }
        }
        L3.l.g().c("A1:createActivity");
        if (c3593b2.y0()) {
            MIVICaptureManager.setMIVIStatusListener(new m());
        }
        MIVICaptureManager.setImageProcessorListener(this.f12081F1);
        Zj();
        ((S.c) Ki().f12774c.getValue()).b.observe(this, new Observer() { // from class: A.Q1
            @Override // androidx.view.Observer
            public final void onChanged(Object obj) {
                int i12;
                int i13;
                Camera camera = this.f126a;
                S.d dVar = (S.d) obj;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.getClass();
                if (dVar instanceof d.b) {
                    if (Q1.e.c().d()) {
                        return;
                    }
                    boolean z10 = ((camera.f11991m && !camera.Fh()) || (i13 = ((d.b) dVar).f8331a) == 0 || i13 == 1) ? false : true;
                    if (z10) {
                        ((C2784a.C0314a) Z.a.h()).b.W(1);
                        ImagePrinterManger.f13154a.getClass();
                        FragmentPolaroidReview fragmentPolaroidReview = ImagePrinterManger.f13161k;
                        if (fragmentPolaroidReview != null) {
                            fragmentPolaroidReview.f13192j = true;
                        }
                    }
                    Log.d(camera.f12097W0, O.b("needContinue ", z10), new Object[0]);
                    return;
                }
                if (dVar instanceof d.c) {
                    int i14 = ((d.c) dVar).f8332a;
                    if (camera.Si().f18264g != null) {
                        camera.Si().f18264g.a(i14);
                        g.a.f8386a.d(V3.M0.class).ifPresent(new J0(camera, i14, 0));
                        ImagePrinterManger.f13154a.getClass();
                        return;
                    }
                    return;
                }
                if (!(dVar instanceof d.a) || (i12 = ((d.a) dVar).f8330a) == 4 || C3294f.t()) {
                    return;
                }
                if (camera.Si().f18264g != null) {
                    camera.Si().f18264g.b(i12);
                }
                int iK = C3294f.k(C3294f.g(i12));
                if (iK != camera.f11995o) {
                    camera.f11995o = iK;
                    String str = camera.f12097W0;
                    StringBuilder sbG = Mf.f.g(i12, "onDeviceOrientationChange: orientation = ", ", mOrientation = ");
                    sbG.append(camera.f11995o);
                    Log.d(str, sbG.toString(), new Object[0]);
                    int iF = C3294f.f(camera);
                    if (iF != camera.f12007u) {
                        camera.f12007u = iF;
                    }
                    camera.f12005t = (camera.f11995o + camera.f12007u) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                    com.android.camera.module.J j10 = camera.Si().f18266i;
                    if (j10 != null && !j10.getModuleState().isDeparted()) {
                        int i15 = camera.f11995o;
                        j10.onOrientationChanged(i15, camera.f12005t, i15);
                    }
                    C3090f c3090f2 = camera.f11988k0;
                    if (c3090f2 != null) {
                        c3090f2.f27121c = camera.f11995o;
                    }
                }
            }
        });
        ((S.e) Ki().b.getValue()).b.observe(this, new A.L(this, i10));
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.SCREEN_OFF");
        registerReceiver(this.f12106a2, intentFilter2);
        this.t1 = true;
        if (f12074c2 && (cameraRootView = this.f12002r0) != null) {
            this.f12090P1 = new q(cameraRootView.getViewTreeObserver());
        }
        String strD = Zb().d();
        if (getIntent() != null) {
            G4.a.f("camera_caller", strD, null, "none");
        }
        if (c3593b2.G0()) {
            ((SharedViewModel) new ViewModelProvider(this).get(SharedViewModel.class)).f18370a.observe(this, new Observer() { // from class: A.a1
                @Override // androidx.view.Observer
                public final void onChanged(Object obj) {
                    AtomicBoolean atomicBoolean = Camera.f12073b2;
                    Camera camera = this.f243a;
                    camera.getClass();
                    camera.Kj(((Integer) obj).intValue(), false);
                }
            });
        }
        LogK.i(this.f12097W0, "onCreate end " + hashCode());
    }

    public final void Pj(boolean z4) {
        int i10 = 0;
        ArrayList arrayList = N3.d.f5600a;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(1, new ArrayList());
        arrayMap.put(-1, new ArrayList());
        arrayMap.put(0, new ArrayList());
        arrayMap.put(2, new ArrayList());
        ArrayList arrayListF = N3.d.f(N3.d.f5602f);
        boolean zK = N3.d.k();
        for (int i11 = 0; i11 < arrayListF.size(); i11++) {
            String str = (String) arrayListF.get(i11);
            ((List) arrayMap.get(Integer.valueOf(zK ? N3.d.g(str) : z4 ? -1 : 1))).add(str);
        }
        if (((List) arrayMap.get(-1)).size() <= 0) {
            if (((List) arrayMap.get(1)).size() > 0) {
                N3.d.n(this, 102);
                return;
            }
            return;
        }
        AlertDialog alertDialog = this.f12124u1;
        if (alertDialog == null || !alertDialog.isShowing()) {
            if (C2802g.d()) {
                this.f12124u1 = p.b(this, null, getString(R.string.fro), getString(R.string.frp), new G1(this, i10), null, null, getString(R.string.ffo), new G1(this, i10));
            } else {
                List list = (List) arrayMap.get(-1);
                int[] iArr = {R.string.frq, R.string.frr, R.string.frs, R.string.frt};
                TreeSet treeSet = new TreeSet();
                if (list.contains("android.permission.CAMERA")) {
                    treeSet.add(getString(R.string.frl));
                }
                if (list.contains("android.permission.RECORD_AUDIO")) {
                    treeSet.add(getString(R.string.frj));
                }
                if (list.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                    treeSet.add(getString(R.string.frw));
                }
                if (list.contains("android.permission.READ_MEDIA_IMAGES") || list.contains("android.permission.READ_MEDIA_VIDEO")) {
                    treeSet.add(getString(R.string.frv));
                }
                if (list.contains("android.permission.READ_MEDIA_AUDIO")) {
                    treeSet.add(getString(R.string.fru));
                }
                this.f12124u1 = p.b(this, null, getString(iArr[treeSet.size() - 1], treeSet.toArray()), getString(R.string.frn), new H1(this, i10), null, null, getString(R.string.ffo), new I1(this, i10));
            }
            this.f12124u1.setCanceledOnTouchOutside(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // com.android.camera.ActivityBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Qi() {
        int i10;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (!C3594c.f29859c) {
            c3593b.getClass();
            if (C3594c.d()) {
                i10 = C3294f.z() ? R.layout.eni : R.layout.eng;
            }
        }
        setContentView(i10);
        getWindow().setBackgroundDrawable(null);
        this.f12002r0 = (CameraRootView) findViewById(R.id.camera_app_root);
        this.f11981e0 = (FrameLayout) findViewById(R.id.preview_surface_layout);
        L3.l.g().m("5.1:surfaceViewCreate");
        this.f11981e0.setOnTouchListener(this);
        C0491 c0491 = c3593b.e;
        c0491.getClass();
        if (!(c0491 instanceof C0523) && c3593b.o0() && this.f11984h0 == null) {
            SurfaceView surfaceView = new SurfaceView(this);
            this.f11984h0 = surfaceView;
            surfaceView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            if (this.f11984h0.getParent() == null) {
                this.f12002r0.addView(this.f11984h0, 0);
            }
        }
        bk(false);
        if (C3294f.t()) {
            if (this.f11985i0 == null) {
                ImageView imageView = new ImageView(this);
                this.f11985i0 = imageView;
                imageView.setLayoutParams(new FrameLayout.LayoutParams(C3294f.f28101g - ((int) ((C3294f.f28100f * 9) / 16.0f)), -1));
            }
            if (this.f11985i0.getParent() == null) {
                this.f11981e0.addView(this.f11985i0, 0);
            }
            ck();
            this.f11985i0.setBackgroundResource(R.drawable.simple_mode_preview_bg);
        }
    }

    public final void Qj() {
        boolean z4;
        int i10 = 0;
        e0.q qVarF = Z.a.f();
        if (!Ec.a.o() || C3594c.f29867m) {
            z4 = false;
        } else {
            boolean z7 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.w();
            c3593b.v();
            z4 = true;
        }
        if (!qVarF.g("pref_first_guide_location_shown_key", z4)) {
            this.f12015y0.postDelayed(new F1(this, i10), 200L);
            return;
        }
        AlertDialog alertDialog = this.f12125v1;
        if (alertDialog == null || !alertDialog.isShowing()) {
            D1 d12 = new D1(this, i10);
            E1 e12 = new E1(this, i10);
            ArrayList arrayListF = N3.d.f(N3.d.b);
            if (!arrayListF.isEmpty() && N3.d.k()) {
                for (int i11 = 0; i11 < arrayListF.size(); i11++) {
                    if (N3.d.g((String) arrayListF.get(i11)) == -1) {
                        d12.run();
                        return;
                    }
                }
            }
            Tj(this.f12002r0, 4);
            AlertDialog alertDialogB = p.b(this, getString(R.string.fg4), getString(R.string.fg2), getString(R.string.fg3), new RunnableC0538b1(this, 2), null, null, getString(R.string.ffo), d12);
            alertDialogB.setOnDismissListener(new H3(e12, i10));
            alertDialogB.setCanceledOnTouchOutside(true);
            alertDialogB.show();
            this.f12125v1 = alertDialogB;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014f  */
    @Override // com.android.camera.ActivityBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Ri() {
        q qVar;
        int i10 = 2;
        int i11 = 0;
        Log.d(this.f12097W0, "onDestroy start", new Object[0]);
        if (t.a().f15794f.size() == 2) {
            t tVarA = t.a();
            int iHashCode = hashCode();
            LinkedHashMap<Integer, Integer> linkedHashMap = tVarA.f15794f;
            if (!linkedHashMap.isEmpty() && linkedHashMap.containsKey(Integer.valueOf(iHashCode))) {
                Log.d("MediaRecorderCreator", "releaseMediaRecorder: remove hash map", new Object[0]);
                linkedHashMap.remove(Integer.valueOf(iHashCode));
            }
        } else {
            t.a().b(hashCode());
            t tVarA2 = t.a();
            Log.d("MediaRecorderCreator", "release", new Object[0]);
            ExecutorService executorService = tVarA2.f15792a;
            if (executorService != null) {
                executorService.shutdown();
            }
            Q1.e.c().f7980a.d(tVarA2.d);
            tVarA2.d = null;
        }
        if (this.t1) {
            try {
                unregisterReceiver(this.f12106a2);
            } catch (Exception e4) {
                Log.w(this.f12097W0, W.d(e4, "unregister screen off receiver: "), new Object[0]);
            }
            this.t1 = false;
        }
        int i12 = C0562g0.f303a;
        C0562g0 c0562g0 = C0562g0.a.f304a;
        c0562g0.getClass();
        ((AudioManager) getSystemService("audio")).unregisterAudioRecordingCallback(c0562g0);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.Z()) {
            int i13 = Y1.a.f10234c;
            Y1.a aVar = a.C0142a.f10236a;
            aVar.b = null;
            ((AudioManager) getSystemService("audio")).unregisterAudioRecordingCallback(aVar);
        }
        int iQj = ActivityBase.qj();
        super.Ri();
        Zj();
        if (!Z.a.g().g("multi_camera", false)) {
            e0.q qVarF = Z.a.f();
            int iB = qVarF.B(qVarF.f21573r);
            if (iB != 164) {
                if (iB == 179) {
                    Z.a.f().Y(c3593b.e.l1() == 1 ? 209 : 163);
                } else if (iB == 183) {
                    ((C2190c) Z.a.g().v(C2190c.class)).b(null, hashCode());
                } else if (iB == 185) {
                    e0.q qVarF2 = Z.a.f();
                    c3593b.e.getClass();
                    qVarF2.Y(C3593b.f29847h ? 210 : 163);
                } else if (iB == 217) {
                    Z.a.f().Y(211);
                } else if (iB == 219) {
                    e0.q qVarF3 = Z.a.f();
                    C0491 c0491 = c3593b.e;
                    if (c0491.l1() == 2 && c0491.Q3()) {
                        i = 220;
                    }
                    qVarF3.Y(i);
                } else if (iB == 226) {
                    Z.a.f().Y(163);
                } else if (iB != 189) {
                    if (iB != 190) {
                        if (iB == 207 || iB == 208 || iB == 212 || iB == 213) {
                        }
                    }
                }
            } else {
                Z.a.i().m("pref_pro_video_recording_simple", false);
            }
        }
        Bg.l.u(Schedulers.single(), this.f12078C1.f266h);
        if (C3593b.G()) {
            F0.g gVarC = F0.g.c();
            Lifecycle lifecycle = getLifecycle();
            F0.f fVar = gVarC.f2531c;
            if (fVar != null) {
                lifecycle.removeObserver(fVar);
            }
        }
        if (C3299k.c()) {
            DualScreenManager.b bVar = DualScreenManager.e;
            DualScreenManager dualScreenManagerA = bVar.a();
            Lifecycle lifecycle2 = getLifecycle();
            int displayId = getDisplay() == null ? 0 : getDisplay().getDisplayId();
            boolean z7 = C2802g.d() && dj();
            kotlin.jvm.internal.l.f(lifecycle2, "lifecycle");
            if (displayId == 0) {
                if (z7) {
                    G0.b.b.a().a("onDismissCancelled-mainScreen-Destroy", false);
                    bVar.a();
                    DualScreenManager.c(displayId);
                }
                DualScreenManager.DualScreenForegroundInfo dualScreenForegroundInfo = dualScreenManagerA.f15412a;
                if (dualScreenForegroundInfo != null) {
                    lifecycle2.removeObserver(dualScreenForegroundInfo);
                }
                dualScreenManagerA.f15412a = null;
            }
        }
        if (ForegroundInfoListener.v0()) {
            getLifecycle().removeObserver(ForegroundInfoListener.u0());
        }
        unRegisterProtocol();
        if (!this.f12094T1) {
            g.a.f8386a.d(V3.U0.class).ifPresent(new C0558f1(i11));
        }
        DualScreenManager.e.a().l(this);
        ThermalDetector.b.f12739a.getClass();
        Log.d("ThermalDetector", "onDestroy", new Object[0]);
        l4.j jVar = this.f12112g1;
        if (jVar != null) {
            synchronized (jVar) {
                jVar.e = 2;
                jVar.w();
            }
            j.a aVar2 = jVar.f23566a.get();
            if (aVar2 != null) {
                aVar2.onRelease();
            }
            jVar.w();
            Log.v("ImageSaver", "onHostDestroy");
        }
        HashMap map = w0.f17081q;
        int iHashCode2 = hashCode();
        Log.d("V6GestureRecognizer", C0644w3.i("remove ", iHashCode2), new Object[0]);
        w0.f17081q.remove(Integer.valueOf(iHashCode2));
        int iHashCode3 = hashCode();
        int i14 = Q2.f127a;
        EffectController.q().G((EffectController.a) Q2.b.remove(Integer.valueOf(iHashCode3)));
        EffectController.F();
        Disposable disposable = this.f12107b1;
        if (disposable != null) {
            disposable.dispose();
        }
        C1116f c1116f = (C1116f) Si().f18262c.getValue();
        if (c1116f.b != null) {
            c1116f.f10117a = null;
            c1116f.b = null;
            c1116f.f10118c = null;
        }
        C3090f c3090f = this.f11988k0;
        if (c3090f != null) {
            Log.d("RenderEngineV2", "onDestroy start", new Object[0]);
            Be.k kVar = c3090f.f27132p;
            kVar.getClass();
            kVar.k(new U3(kVar, 3));
            kVar.k(new C2(c3090f, 17));
            kVar.f1158t = null;
            LogRE.d("PreviewRenderEngine", "setRequestRenderListener: null");
            LogRE.d("PreviewRenderEngine", "release start");
            kVar.k(new C2(kVar, i10));
            kVar.e = null;
            Ge.k kVar2 = kVar.d;
            if (kVar2 != null) {
                kVar2.b();
                kVar.d = null;
            }
            if (Be.k.f1121V && kVar.f1141T) {
                C2649d c2649d = C2649d.a.f22288a;
                C2649d.f22286c = 0;
                C2648c c2648c = c2649d.f22287a;
                if (c2648c != null) {
                    c2648c.b();
                }
                C2648c c2648c2 = c2649d.b;
                if (c2648c2 != null) {
                    c2648c2.b();
                }
            }
            LogRE.d("PreviewRenderEngine", "release end");
            Log.d("RenderEngineV2", "onDestroy end", new Object[0]);
        }
        Q3 q32 = this.f11990l0;
        if (q32 != null) {
            Log.d("StreamingController", "onActivityDestroy: " + q32.f135k, new Object[0]);
        }
        ((VMResource) Z.a.d().a(VMResource.class)).onDestroy();
        ((VMFeature) Z.a.d().a(VMFeature.class)).getState().clear();
        J2 j2B = B();
        if (j2B != null) {
            synchronized (j2B.f82x) {
                ArrayList arrayList = j2B.f59D;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
        }
        if (c3593b.y0()) {
            MIVICaptureManager.setMIVIStatusListener(null);
        }
        if (f12074c2 && (qVar = this.f12090P1) != null) {
            qVar.f10131a = null;
            this.f12090P1 = null;
        }
        ActivityBase.sj(iQj);
        Log.d(this.f12097W0, "onDestroy end", new Object[0]);
    }

    /* JADX DEBUG: Type inference failed for r1v112. Raw type applied. Possible types: java.util.Optional<U>, java.util.Optional */
    /* JADX DEBUG: Type inference failed for r1v83. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x07a4  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0839  */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r1v109 */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v119 */
    /* JADX WARN: Type inference failed for: r1v120 */
    /* JADX WARN: Type inference failed for: r1v134 */
    /* JADX WARN: Type inference failed for: r1v142 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v97 */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v27 */
    @MainThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Rj() {
        boolean Z10;
        boolean z4;
        boolean z7;
        boolean z10;
        InterfaceC3314j cameraManager;
        int i10;
        InterfaceC3314j cameraManager2;
        int i11;
        int i12;
        Set setEmptySet;
        int i13;
        Q3 q32;
        DualScreenManager.b bVar;
        q qVar;
        ViewTreeObserver viewTreeObserver;
        G0.a aVar;
        int i14 = 1;
        int i15 = 0;
        Log.d(this.f12097W0, "onResume start", new Object[0]);
        if (r5.c.f(this)) {
            Log.d(this.f12097W0, "resume in MultiWindowMode " + isInMultiWindowMode(), new Object[0]);
        } else {
            finish();
        }
        if (!cj()) {
            if (this.f11967P0) {
                Zb();
                Intent intent = getIntent();
                ?? r12 = intent == null ? false : intent.getBooleanExtra("is_shot_cut", false);
                if ((r12 != false || !Xi() || !this.f11988k0.f27132p.L) && !((Boolean) Ti().map(new C0576j(i14)).orElse(Boolean.FALSE)).booleanValue() && !d3.k.c()) {
                    e0.q qVarF = Z.a.f();
                    int iB = qVarF.B(qVarF.f21573r);
                    boolean zS = Z.a.f().S();
                    if (((iB == 204 && !zS) || (iB == 189 && !zS) || ((iB == 184 || iB == 203) && !zS)) == false) {
                        boolean z11 = C3593b.f29847h;
                        C3593b c3593b = C3593b.C0436b.f29857a;
                        if (!c3593b.e.x4() || !C2802g.d()) {
                            if (c3593b.e.w4()) {
                                this.f11996o0.setVisibility(8);
                            } else {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C3090f c3090f = this.f11988k0;
                                Bitmap bitmapN = c3090f != null ? c3090f.n() : null;
                                if (bitmapN == null || bitmapN.isRecycled()) {
                                    this.f12016z0 = new com.android.camera.a(this).subscribeOn(Schedulers.io()).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new T(this, jCurrentTimeMillis));
                                } else {
                                    Log.d("ActivityBase", "showBlurCover: blur bitmap from memory!", new Object[0]);
                                    oj(bitmapN);
                                }
                            }
                            this.f11954C0 = SystemClock.uptimeMillis();
                        }
                    }
                }
            }
        }
        Point point = new Point();
        getDisplay().getRealSize(point);
        boolean z12 = (C3294f.f28104j == Math.min(point.x, point.y) && C3294f.f28105k == Math.max(point.x, point.y)) ? false : true;
        Log.d("DisplayHelper", O.b("is display size change:", z12), new Object[0]);
        if (z12) {
            C2797b.e(this);
            C3290b.I(this);
            if (C3294f.r()) {
                C2796a.e(getWindow());
            }
        }
        uj();
        Sj(true);
        AutoLockManager autoLockManagerA = AutoLockManager.a();
        autoLockManagerA.getClass();
        getLifecycle().addObserver(autoLockManagerA);
        autoLockManagerA.e = this;
        boolean z13 = this.f11991m && !this.f11993n;
        this.f11991m = false;
        this.f11993n = false;
        M9.d dVarD = Si().d();
        dVarD.b = dVarD.f5201a;
        M9.c cVar = M9.c.f5193a;
        dVarD.f5201a = cVar;
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        getWindow().addFlags(1024);
        attributes.rotationAnimation = 0;
        Log.d("ViewUtil", "clearRotationAnimation", new Object[0]);
        getWindow().setAttributes(attributes);
        this.f12008u0 = false;
        this.f12012x = C2768a.a(this);
        Log.v("ActivityBase", "checkGalleryLock: galleryLocked=" + this.f12012x);
        Ni();
        if (!isRecording()) {
            if (com.xiaomi.camera.cta.requester.c.c() && this.f11975Y == 0) {
                q3.b.j().f(o.Y());
            }
            F2 f22 = F2.a.f36a;
            f22.b = false;
            f22.f32c = false;
            f22.f34g = 0.0f;
            Log.v("CameraBrightness", "onResume adjustBrightness");
            if (!f22.d) {
                f22.a();
            }
            this.f12000q0 = true;
        }
        C0535a3.G(this);
        Bg.l.u(Schedulers.single(), new RunnableC0652y1(this, i15));
        Y.c.f10229c.b = new WeakReference<>(this);
        Log.d(this.f12097W0, "resumeCamera: E", new Object[0]);
        this.f12095U1 = System.currentTimeMillis();
        e0.q qVarF2 = Z.a.f();
        boolean z14 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        ?? r52 = c3593b2.C0() || c3593b2.D0() || c3593b2.B0();
        int i16 = qVarF2.f21573r;
        if (i16 == 1 || i16 == 9) {
            if (r52 != false) {
                ((C2190c) Z.a.g().v(C2190c.class)).b(null, hashCode());
            }
        } else if ((i16 == 2) != false || C1116f.s(Zb().f10117a)) {
        }
        boolean z15 = this.f11987k;
        if (z15) {
            Log.d(this.f12097W0, "resumeCamera: isSwitchingModule() : " + z15 + " &&  getDisplayFoldState() : " + (!C3299k.a()) + ": ", new Object[0]);
            Bj();
        } else {
            int iHashCode = hashCode();
            S3.g gVar = S3.g.d;
            if ((gVar != null && gVar.f8384a == iHashCode) == true) {
                boolean zC = Zb().c();
                boolean zXi = Xi();
                if (C3290b.b() && C3593b.T() && Si().d().b == M9.c.f5196g && zXi) {
                    Log.d(this.f12097W0, "resumeCamera: from qrcode detail 4 fat display", new Object[0]);
                    if (Si().f18266i != null) {
                        Si().f18266i.getUserEventMgr().enableCameraControls(true);
                    }
                    z7 = false;
                    z4 = false;
                    i10 = 2;
                } else if ((Si().d().b != cVar) != true) {
                    int iZ = qVarF2.z();
                    int i17 = qVarF2.f21573r;
                    r.a.f21581a.g(Zb(), false, !zXi, z13);
                    int iZh = Zh();
                    e0.q qVarF3 = Z.a.f();
                    int iB2 = qVarF3.B(qVarF3.f21573r);
                    ?? r11 = Z.a.f().g("pref_retain_camera_mode_key", false) || !Z.a.f().S();
                    if (iZh == 160 && iB2 == 204 && r11 != false) {
                        G(true);
                    }
                    ?? r22 = qVarF2.f21577v > 0;
                    int i18 = qVarF2.f21573r;
                    int iB3 = qVarF2.B(i18);
                    int iZ2 = qVarF2.z();
                    if (Si().f18266i != null) {
                        z4 = Zi() && Zh() != iB3;
                        AbstractC0984a abstractC0984a = (AbstractC0984a) Optional.ofNullable(Si().f18266i.getCameraManager()).map(new C0627t1(i15)).orElse(null);
                        Z10 = abstractC0984a != null ? abstractC0984a.Z() : false;
                        if (Z10 && zXi) {
                            Si().f18266i.getUserEventMgr().enableCameraControls(true);
                        }
                    } else {
                        Z10 = false;
                        z4 = true;
                    }
                    Bj();
                    z7 = i17 != i18 || r22 == true;
                    if (i17 != 0) {
                        boolean z16 = Si().f18266i != null && Si().f18266i.isSelectingCapturedResult();
                        String str = this.f12097W0;
                        StringBuilder sbB = C0589l2.b(i17, i18, "resumeCamera: lastType=", " curType=", " captureFinish=");
                        sbB.append(z16);
                        int i19 = 0;
                        Log.d(str, sbB.toString(), new Object[0]);
                        if (i17 == i18 && z16) {
                            this.f11987k = true;
                            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new F0(this, iB3, i19));
                        } else {
                            if (z16) {
                                InterfaceC1069f0.impl().ifPresent(new G0(i19));
                            }
                            i10 = 2;
                        }
                    } else {
                        String str2 = this.f12097W0;
                        StringBuilder sbG = Mf.f.g(i17, "resumeCamera: lastType=", " | mReleaseByModule=");
                        sbG.append(this.f11952A0);
                        sbG.append(" isSessionReady =");
                        sbG.append(Z10);
                        Log.d(str2, sbG.toString(), new Object[0]);
                        if (zXi && iZ == iZ2 && !z4 && !z7 && Si().f18266i != null && !Si().f18266i.isPurePreview() && !OfflineSessionManager.getInstance().isSwitchToOffline() && Z10 && getSurfaceTexture().c() && !C1116f.s(Zb().f10117a)) {
                            if (Si().f18266i != null && (cameraManager = Si().f18266i.getCameraManager()) != null) {
                                Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0568h1(0, this, cameraManager));
                            }
                            if (z13) {
                                z10 = false;
                            } else {
                                z10 = false;
                                Optional.ofNullable(Si().f18266i).ifPresent(new H0(this, 0 == true ? 1 : 0));
                                Ej().c(2);
                            }
                            this.f11952A0 = z10;
                        }
                        i10 = 2;
                    }
                } else if ((Si().d().b == M9.c.f5194c) == false) {
                    C1116f c1116fZb = Zb();
                    Intent intent2 = c1116fZb.f10117a;
                    String stringExtra = intent2 == null ? null : intent2.getStringExtra("com.android.systemui.camera_launch_source");
                    Log.d("CameraIntentManager", N2.g("camera_launch_source = ", stringExtra), new Object[0]);
                    if ((!"long_press_camera_key".equalsIgnoreCase(stringExtra) || C1116f.r(c1116fZb.f10117a)) && !"launch_camera_and_take_photo".equalsIgnoreCase(stringExtra)) {
                        Log.d(this.f12097W0, "resumeCamera: from gallery, mReleaseByModule = " + this.f11952A0, new Object[0]);
                        if (this.f11952A0 && Si().f18266i != null && Si().f18266i.isShot2GalleryOrEnableParallel()) {
                            Si().f18266i.getUserEventMgr().enableCameraControls(true);
                            this.f11952A0 = false;
                            if (Si().f18266i != null && (cameraManager2 = Si().f18266i.getCameraManager()) != null) {
                                Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0568h1(i15, this, cameraManager2));
                            }
                            if (!z13) {
                                Optional.ofNullable(Si().f18266i).ifPresent(new A.E0(this, i15));
                                Ej().c(2);
                            }
                        }
                        z7 = false;
                        z4 = false;
                        i10 = 2;
                    }
                }
                if (qVarF2.S() || z4 || z7 || this.f12077B1) {
                    this.f12077B1 = true;
                    i11 = 4;
                } else {
                    i11 = i10;
                }
                if (i11 != 4 && zC) {
                    i12 = i10;
                } else if (i11 == 4 || qVarF2.B(qVarF2.f21573r) != 179) {
                    i12 = 1;
                } else if (((com.android.camera.data.observeable.d) Z.a.d().a(com.android.camera.data.observeable.d.class)).getCurrentState() == 7) {
                    Log.d(this.f12097W0, "resumeCamera: vv combine, return", new Object[0]);
                } else {
                    i12 = -1;
                }
                RunnableC0604o2 runnableC0604o2 = new RunnableC0604o2(this, qVarF2, i11, i12, zC && z4);
                this.f12127x1 = runnableC0604o2;
                this.f12015y0.postAtFrontOfQueue(runnableC0604o2);
            } else {
                Log.d(this.f12097W0, "resumeCamera: module is obsolete", new Object[0]);
                unRegisterProtocol();
                registerProtocol();
            }
            Log.d(this.f12097W0, "resumeCamera: X", new Object[0]);
        }
        PopupMenuLayout popupMenuLayout = (PopupMenuLayout) findViewById(R.id.popup_menu);
        if (popupMenuLayout != null && Z.a.f().O()) {
            String str3 = this.f12097W0;
            g5.e eVar = new g5.e();
            eVar.f22218a = popupMenuLayout;
            InterfaceC2632a.P3(str3, eVar);
        }
        ThermalDetector thermalDetector = ThermalDetector.b.f12739a;
        thermalDetector.getClass();
        int i20 = 0;
        Log.d("ThermalDetector", "registerReceiver", new Object[0]);
        thermalDetector.f12737h = new WeakReference<>(this);
        if (thermalDetector.d != null) {
            Bg.l.u(CameraSchedulers.sSDKScheduler, new U3(thermalDetector, i20));
        }
        if (c3593b2.L0() && !Z.a.f().U() && this.f12087M1 == null) {
            this.f12087M1 = new Ag.c();
        }
        ImagePrinterManger imagePrinterManger = ImagePrinterManger.f13154a;
        Ag.c cVar2 = this.f12087M1;
        imagePrinterManger.getClass();
        ImagePrinterManger.f13162l = cVar2;
        getLifecycle().addObserver(imagePrinterManger);
        if (Wb.f.c("camera.feature.polaroid_connect_debug", false) && c3593b2.L0()) {
            AppCompatButton appCompatButton = new AppCompatButton(this);
            appCompatButton.setText("add");
            appCompatButton.setTextColor(-1);
            appCompatButton.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            appCompatButton.setGravity(17);
            appCompatButton.setOnClickListener(new F1.k(appCompatButton, 0));
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.width = 300;
            layoutParams.height = 100;
            layoutParams.flags = 32;
            getWindowManager().addView(appCompatButton, layoutParams);
        }
        boolean z17 = C1116f.j(Zb().f10117a) || C1116f.t(Zb().f10117a);
        l4.j jVarJ = l4.j.j();
        this.f12112g1 = jVarJ;
        C2334a c2334a = this.f11961J0;
        jVarJ.getClass();
        jVarJ.f23566a = new WeakReference<>(c2334a);
        jVarJ.b = z17;
        l4.j jVar = this.f12112g1;
        synchronized (jVar) {
            jVar.b = z17;
            jVar.e = 0;
            Log.v("ImageSaver", "onHostResume: isCapture=" + jVar.b);
        }
        MIVICaptureManager.setParallelCallback(this.f12112g1);
        C0628t2 c0628t2 = C0628t2.f402f;
        c0628t2.d = c0628t2.f404c.isEnabled() && c0628t2.f404c.isTouchExplorationEnabled();
        String stringForUser = Settings.Secure.getStringForUser(c0628t2.b, "enabled_accessibility_services", UserHandle.myUserId());
        if (TextUtils.isEmpty(stringForUser)) {
            setEmptySet = Collections.emptySet();
        } else {
            HashSet hashSet = new HashSet();
            TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(NameUtil.COLON);
            simpleStringSplitter.setString(stringForUser);
            Iterator<String> it = simpleStringSplitter.iterator();
            while (it.hasNext()) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(it.next());
                if (componentNameUnflattenFromString != null) {
                    hashSet.add(componentNameUnflattenFromString);
                }
            }
            setEmptySet = hashSet;
        }
        c0628t2.e = setEmptySet.contains(ComponentName.unflattenFromString("com.miui.accessibility/com.miui.accessibility.voiceaccess.VoiceAccessAccessibilityService"));
        if (!Ij()) {
            if (N3.d.b()) {
                i13 = 0;
                Yj(false);
            }
            q32 = this.f11990l0;
            if (q32 != null) {
                Log.d("StreamingController", "onActivityResume: " + q32.f135k, new Object[i13]);
                ActivityBase activityBase = q32.f134j;
                activityBase.getClass();
                q32.f140p = C3294f.f(activityBase);
            }
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0657z1(this, getDisplay() != null ? 0 : getDisplay().getDisplayId(), 0));
            bVar = DualScreenManager.e;
            DualScreenManager dualScreenManagerA = bVar.a();
            boolean z18 = this.f12010w;
            Log.d("DualScreenManager", O.b("is fromThirdApp : ", z18), new Object[0]);
            dualScreenManagerA.f15413c = Boolean.valueOf(z18);
            if (C3299k.c() && !dj()) {
                aVar = G0.b.b.a().f2975a;
                if (!(aVar == null ? aVar.f2973a : false) && !getIntent().getBooleanExtra("isOpenFromSelfie", false)) {
                    bVar.a().h(this);
                }
            }
            if (getIntent().getBooleanExtra("isOpenFromSelfie", false)) {
                bVar.a();
                Stack<WeakReference<Activity>> stackA = u9.a.a();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = stackA.iterator();
                while (it2.hasNext()) {
                    Activity activity = (Activity) ((WeakReference) it2.next()).get();
                    if (activity != null) {
                        arrayList.add(activity);
                    }
                }
                ArrayList<MainScreenSelfieActivity> arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (obj instanceof MainScreenSelfieActivity) {
                        arrayList2.add(obj);
                    }
                }
                for (MainScreenSelfieActivity mainScreenSelfieActivity : arrayList2) {
                    Display display = mainScreenSelfieActivity.getDisplay();
                    Integer numValueOf = display != null ? Integer.valueOf(display.getDisplayId()) : null;
                    Display display2 = getDisplay();
                    if (!kotlin.jvm.internal.l.a(numValueOf, display2 != null ? Integer.valueOf(display2.getDisplayId()) : null) && mainScreenSelfieActivity.f14525k) {
                        Log.d("DualScreenManager", "registerProtocol", new Object[0]);
                        Fragment fragmentFindFragmentByTag = mainScreenSelfieActivity.getSupportFragmentManager().findFragmentByTag(String.valueOf(2560));
                        if (fragmentFindFragmentByTag instanceof MainScreenSelfieFragment) {
                            ((MainScreenSelfieFragment) fragmentFindFragmentByTag).registerProtocol();
                        }
                        Fragment fragmentFindFragmentByTag2 = mainScreenSelfieActivity.getSupportFragmentManager().findFragmentByTag(String.valueOf(ArcWideSelfieDef.MAsvlOffScreen.ASVL_PAF_MONO_UYVY));
                        if (fragmentFindFragmentByTag2 instanceof MainScreenSlideFragment) {
                            ((MainScreenSlideFragment) fragmentFindFragmentByTag2).registerProtocol();
                        }
                    }
                }
            }
            getIntent().removeExtra("isOpenFromSelfie");
            if (f12074c2 && (qVar = this.f12090P1) != null && (viewTreeObserver = qVar.f10131a) != null && viewTreeObserver.isAlive()) {
                ViewTreeObserver viewTreeObserver2 = qVar.f10131a;
                kotlin.jvm.internal.l.c(viewTreeObserver2);
                viewTreeObserver2.addOnDrawListener(qVar.b);
            }
            Log.d(this.f12097W0, "onResume end", new Object[0]);
        }
        Yj(true);
        i13 = 0;
        q32 = this.f11990l0;
        if (q32 != null) {
        }
        Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0657z1(this, getDisplay() != null ? 0 : getDisplay().getDisplayId(), 0));
        bVar = DualScreenManager.e;
        DualScreenManager dualScreenManagerA2 = bVar.a();
        boolean z182 = this.f12010w;
        Log.d("DualScreenManager", O.b("is fromThirdApp : ", z182), new Object[0]);
        dualScreenManagerA2.f15413c = Boolean.valueOf(z182);
        if (C3299k.c()) {
            aVar = G0.b.b.a().f2975a;
            if (!(aVar == null ? aVar.f2973a : false)) {
                bVar.a().h(this);
            }
        }
        if (getIntent().getBooleanExtra("isOpenFromSelfie", false)) {
        }
        getIntent().removeExtra("isOpenFromSelfie");
        if (f12074c2) {
            ViewTreeObserver viewTreeObserver22 = qVar.f10131a;
            kotlin.jvm.internal.l.c(viewTreeObserver22);
            viewTreeObserver22.addOnDrawListener(qVar.b);
        }
        Log.d(this.f12097W0, "onResume end", new Object[0]);
    }

    public final void Sj(boolean z4) {
        AbstractC0984a abstractC0984a = (AbstractC0984a) Optional.ofNullable(Si().f18266i).map(new C0581k(1)).map(new C0627t1(0)).orElse(null);
        if (abstractC0984a != null) {
            abstractC0984a.w0(z4);
        }
    }

    @Override // com.android.camera.ActivityBase, com.android.camera.ui.d0
    public final void Td(int i10) {
        boolean zUd;
        SingleEmitter<F3.m> singleEmitter;
        super.Td(i10);
        if (i10 == 4) {
            F3.l lVar = this.f12122r1;
            StringBuilder sb2 = new StringBuilder("onGlSurfaceCreated: mSingleEmitter = ");
            sb2.append(lVar.b != null);
            Log.d("Camera2OpenOnSubScribe", sb2.toString(), new Object[0]);
            SingleEmitter<F3.m> singleEmitter2 = lVar.b;
            if (singleEmitter2 == null || singleEmitter2.isDisposed()) {
                Log.d("Camera2OpenOnSubScribe", "onGlSurfaceCreated: mSingleEmitter already disposed", new Object[0]);
            } else {
                E3.k kVar = (E3.k) lVar.f2692a.get();
                if (kVar == null) {
                    Log.d("Camera2OpenOnSubScribe", "isPreviewSurfacePrepared SurfaceStateListener is null", new Object[0]);
                    zUd = false;
                } else {
                    zUd = kVar.ud();
                }
                if (zUd) {
                    Log.d("Camera2OpenOnSubScribe", "onGlSurfaceCreated: mCamera2Result = " + lVar.f2693c, new Object[0]);
                    F3.m mVar = lVar.f2693c;
                    if (mVar != null && (singleEmitter = lVar.b) != null) {
                        singleEmitter.onSuccess(mVar);
                    }
                } else {
                    Log.d("Camera2OpenOnSubScribe", "onGlSurfaceCreated preview surface not prepared", new Object[0]);
                }
            }
            int i11 = L.f15593a;
            if (i11 == 163 || i11 == 167 || i11 == 171 || i11 == 173 || i11 == 175 || i11 == 183 || i11 == 186 || i11 == 190 || i11 == 205 || i11 == 225 || i11 == 228 || i11 == 229 || C3294f.z()) {
                J j10 = Si().f18266i;
                if (j10 != null) {
                    j10.updatePreviewSurface();
                } else {
                    Log.w(this.f12097W0, "updateSurfaceState: module has not been initialized", new Object[0]);
                }
            }
        }
    }

    public final void Tj(View view, int i10) {
        String str = this.f12097W0;
        Log.d(str, C0644w3.i("setImportantForAccessibility E mode = ", i10), new Object[0]);
        if (view != null) {
            Log.d(str, C0644w3.i("setImportantForAccessibility X mode = ", i10), new Object[0]);
            view.setImportantForAccessibility(i10);
        }
    }

    public final void Uj(Single<E3.i<J>> single, E3.e eVar, E3.d dVar, E3.f fVar, E3.h hVar, Single<Boolean> single2) {
        Single singleCreate = Single.create(this.f12122r1);
        Scheduler scheduler = CameraSchedulers.sCameraSetupScheduler;
        Single singleSubscribeOn = singleCreate.subscribeOn(scheduler);
        Log.d(this.f12097W0, "setupCamera: CameraSetupDisposable: E", new Object[0]);
        Single map = single.zipWith(singleSubscribeOn, new C0559f2(this, 0)).observeOn(scheduler).map(eVar).map(dVar).observeOn(CameraSchedulers.sMainThreadScheduler).map(fVar);
        int i10 = 0;
        this.l1 = map.zipWith(single2, new C0564g2(this, i10)).map(hVar).onTerminateDetach().subscribe(new C0569h2(this, i10), new C0574i2(this, 0));
    }

    @Override // com.android.camera.BatteryDetector.b
    public final void V(int i10) {
        if (!this.f11993n && !this.f11987k) {
            this.f12015y0.post(new X1(this, i10, 0));
            return;
        }
        Log.w(this.f12097W0, "onLowBatteryNotification: isActivityPaused=" + this.f11991m + ",isSwitchingModule=" + this.f11987k, new Object[0]);
    }

    public final void Vj(StartControl startControl) {
        CameraSchedulers.assertCameraSetupThread();
        Log.d(this.f12097W0, String.format(Locale.ENGLISH, "setupCamera, startControl module 0x%x, need anim %d, need blur %b, reset type %d, fk %b.", Integer.valueOf(this.f12120p1.getTargetMode()), Integer.valueOf(this.f12120p1.getViewConfigType()), Boolean.valueOf(this.f12120p1.isNeedBlurAnimation()), Integer.valueOf(this.f12120p1.getResetType()), Boolean.valueOf(C1116f.n(Zb().f10117a))), new Object[0]);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.B()) {
            return;
        }
        if (!N3.d.b() || this.f12004s0 || this.f11991m || (C3294f.w() && dj())) {
            Log.w(this.f12097W0, "setupCamera: skipped, isCameraLaunchPermissions: " + N3.d.b() + ", mIsNewCTAShowing: " + this.f12004s0 + ", isActivityPaused: " + this.f11991m, new Object[0]);
            this.f11987k = false;
            return;
        }
        if (startControl.getResetType() == 8 && startControl.getTargetMode() == Zh() && Si().f18266i.getModuleState().isCreated()) {
            Log.w(this.f12097W0, "setupCamera: skipped since module has been created", new Object[0]);
            return;
        }
        Log.d(this.f12097W0, "setupCamera: E", new Object[0]);
        L3.l lVarG = L3.l.g();
        synchronized (lVarG.e) {
            lVarG.d = true;
        }
        final J j10 = Si().f18266i;
        if (j10 != null) {
            final boolean zIsPurePreview = Si().f18266i.isPurePreview();
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new Runnable() { // from class: A.L1
                @Override // java.lang.Runnable
                public final void run() {
                    AtomicBoolean atomicBoolean = Camera.f12073b2;
                    Camera camera = this.f95a;
                    camera.getClass();
                    j10.getUserEventMgr().onPreviewLayoutChanged(com.android.camera.data.data.v.h(), 1);
                    FrameLayout frameLayout = camera.f11981e0;
                    if (frameLayout == null) {
                        Log.w(camera.f12097W0, "There is no Parent UI mPreviewLayout for SurfaceView", new Object[0]);
                        return;
                    }
                    Object tag = frameLayout.getTag();
                    boolean z7 = tag instanceof Boolean;
                    boolean z10 = zIsPurePreview;
                    if (z7 && ((Boolean) tag).booleanValue() == z10) {
                        return;
                    }
                    camera.bk(z10);
                }
            });
        }
        Dj();
        E3.c cVar = new E3.c(startControl, getIntent(), Si().d().b == M9.c.e);
        final E3.e eVar = new E3.e(startControl.getTargetMode());
        final E3.d dVar = new E3.d(startControl.getTargetMode(), getIntent());
        final E3.f fVar = new E3.f(startControl.getTargetMode());
        final E3.h hVar = new E3.h(startControl.getTargetMode(), startControl.needNotifyUI());
        Single singleCreate = Single.create(this.f12121q1);
        Scheduler scheduler = CameraSchedulers.sMainThreadScheduler;
        final Single<Boolean> singleSubscribeOn = singleCreate.subscribeOn(scheduler);
        final Single<E3.i<J>> map = Single.just(new E3.l(224, Si().f18266i)).observeOn(CameraSchedulers.sCameraSetupScheduler).map(cVar);
        this.f12122r1.d = Si().f18266i;
        if ((o.c0(this.f12010w) || o.Y()) && !N3.d.c()) {
            Bg.l.v(scheduler, new Runnable() { // from class: A.M1
                @Override // java.lang.Runnable
                public final void run() {
                    AtomicBoolean atomicBoolean = Camera.f12073b2;
                    this.f104a.Uj(map, eVar, dVar, fVar, hVar, singleSubscribeOn);
                }
            }, 500L);
        } else {
            Uj(map, eVar, dVar, fVar, hVar, singleSubscribeOn);
        }
        Log.d(this.f12097W0, "setupCamera: X", new Object[0]);
    }

    public final boolean Wj() {
        boolean zBooleanValue = ((Boolean) Si().c().map(new C0561g(1)).orElse(Boolean.FALSE)).booleanValue();
        Log.d(this.f12097W0, O.b("shouldReleaseLater = ", zBooleanValue), new Object[0]);
        return zBooleanValue;
    }

    @JacocoForceIgnore
    public final void Xj(int i10) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_camera_exception";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("camera_hardware_error", "attr_feature_name");
        iVar.c("" + i10, "attr_error_msg");
        iVar.d();
        String str = B.b.e;
        b.C0005b.f1035a.a(4, F3.f.T().Q(F3.f.T().f2680a.f2662a), Zh(), System.currentTimeMillis());
        Message messageObtain = Message.obtain();
        messageObtain.what = 10;
        messageObtain.arg1 = i10;
        this.f12015y0.sendMessage(messageObtain);
    }

    @Override // com.android.camera.module.K
    @JacocoForceIgnore
    public final boolean Yf() {
        l4.j jVar = this.f12112g1;
        String str = this.f12097W0;
        if (jVar == null) {
            Log.w(str, "isParallelQueueFull: ImageSaver is null", new Object[0]);
            return false;
        }
        if (jVar.l()) {
            Log.d(str, "isParallelQueueFull: ImageSaver queue is full", new Object[0]);
            return true;
        }
        boolean z4 = C3594c.f29863i;
        AtomicInteger atomicInteger = jVar.f23570h;
        if (z4 && C2801f.f23014a < 6 && com.android.camera.data.data.h.w0() && atomicInteger.get() >= 3) {
            Log.d(str, "isParallelQueueFull: ImageSaver has too many HEIC tasks", new Object[0]);
            return true;
        }
        if (this.I1 && atomicInteger.get() >= 1) {
            Log.d(str, "isParallelQueueFull: ImageSaver has too many raw pixel tasks", new Object[0]);
            return true;
        }
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.k1() && !s4.i.s(Zh())) {
            EffectController effectControllerQ = EffectController.q();
            int iZh = Zh();
            effectControllerQ.getClass();
            if (effectControllerQ.x(true, v.x(iZh)) && atomicInteger.get() >= 1) {
                Log.d(str, "isParallelQueueFull: low memory limit capture with effect", new Object[0]);
                return true;
            }
        }
        return false;
    }

    public final void Yj(boolean z4) {
        byte b4 = 0;
        int i10 = 1;
        boolean zEquals = TextUtils.equals("android.providerui.cts", Zb().d());
        Log.d(this.f12097W0, O.b("showGuide: isCtsCall = ", zEquals), new Object[0]);
        if (this.f12010w || zEquals || ThermalDetector.b.f12739a.f12734c == 1) {
            return;
        }
        if (z4 || Ij()) {
            AlertDialog alertDialogB = p.b(this, getString(R.string.ffz), getString(R.string.ffy), getString(R.string.ffx), new b(), null, null, getString(R.string.ffw), new c());
            alertDialogB.setCanceledOnTouchOutside(true);
            alertDialogB.show();
            return;
        }
        if (C3290b.Y()) {
            if (dj()) {
                return;
            }
            DualScreenManager.b bVar = DualScreenManager.e;
            bVar.a();
            if (Z.a.f().g("pref_second_screen_guide_shown_key", false)) {
                return;
            }
            bVar.a();
            o3.l featureManager = this.f12118n1;
            kotlin.jvm.internal.l.f(featureManager, "featureManager");
            if (featureManager.Wb(8, 181)) {
                return;
            }
            o3.o oVarD = C0589l2.d(8, 181, 2);
            oVarD.e = true;
            oVarD.f27103c = new x();
            featureManager.Bd(oVarD);
            return;
        }
        d dVar = new d();
        if (d3.k.f20656a == 2) {
            e0.q qVarF = Z.a.f();
            qVarF.f();
            qVarF.o(2, "pref_camera_global_guide_shown_key");
            qVarF.b();
        }
        int iB = d3.k.b();
        Log.d("GuideManager", C0644w3.i("init: state = ", iB), new Object[0]);
        if (iB == 2 || C3290b.U()) {
            return;
        }
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.n2()) {
            if (!c3593b.v1() && iB == -1) {
                d3.k.e();
                iB = 0;
            }
            c3593b.e.getClass();
            if (iB < 0) {
                G(true);
                this.f12006t0 = true;
                Si().c().map(new C0630u(i10)).ifPresent(new G(3));
                V9SuspendShutterButton v9SuspendShutterButton = this.f12109d1;
                if (v9SuspendShutterButton != null) {
                    v9SuspendShutterButton.setEnableControls(false);
                }
            }
            int i11 = iB < 1 ? 8 : 2;
            if (!((Boolean) InterfaceC1065d0.impl().map(new com.android.camera.data.data.i(i11, i10)).orElse(Boolean.FALSE)).booleanValue()) {
                InterfaceC1065d0.impl().ifPresent(new J0(i11, dVar, 5));
            } else if (iB < 0) {
                d3.m.impl().ifPresent(new com.android.camera.fragment.s(21, b4));
            }
        }
    }

    @Override // com.android.camera.ActivityBase, com.android.camera.module.K
    public final void Z(final int i10, final int i11) {
        super.Z(i10, i11);
        if (Si().f18266i != null) {
            final boolean zIsPurePreview = Si().f18266i.isPurePreview();
            this.f12015y0.post(new Runnable() { // from class: A.p1
                @Override // java.lang.Runnable
                public final void run() {
                    AtomicBoolean atomicBoolean = Camera.f12073b2;
                    Camera camera = this.f363a;
                    if (!zIsPurePreview) {
                        camera.bk(false);
                        return;
                    }
                    if (camera.f11983g0 == null) {
                        return;
                    }
                    boolean zW = com.android.camera.data.data.j.W(F3.f.T().P());
                    int i12 = i10;
                    int i13 = i11;
                    Rect rectP = C3290b.p(C3294f.c(i12, i13, zW));
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(camera.f11983g0.getLayoutParams());
                    if (rectP.width() != layoutParams.width || rectP.height() != layoutParams.height) {
                        layoutParams.topMargin = rectP.top;
                        layoutParams.leftMargin = rectP.left;
                        layoutParams.width = rectP.width();
                        layoutParams.height = rectP.height();
                        camera.f11983g0.setVisibility(0);
                        camera.f11983g0.setLayoutParams(layoutParams);
                        camera.f11983g0.refreshDrawableState();
                    }
                    camera.f11983g0.getHolder().setFixedSize(i12, i13);
                    Log.d(camera.f12097W0, "reSizeSurfaceView display rect: " + rectP + ", w: " + i12 + ", h: " + i13, new Object[0]);
                }
            });
        }
    }

    @Override // com.android.camera.ActivityBase, com.android.camera.module.K
    public final InterfaceC3182c Z5() {
        return this.f12109d1;
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0144 A[EDGE_INSN: B:156:0x0144->B:49:0x0144 BREAK  A[LOOP:0: B:18:0x0077->B:47:0x013a], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0135  */
    @Override // com.android.camera.module.K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Zc(boolean z4) {
        boolean z7;
        boolean z10;
        boolean z11;
        InterfaceC3314j cameraManager;
        InterfaceC3314j cameraManager2;
        AbstractC0984a abstractC0984a;
        int i10 = 1;
        int i11 = 0;
        Rect rect = Vi().e;
        float f10 = Vi().f226f;
        if (this.f12012x && !z4 && !C3290b.Y() && (abstractC0984a = (AbstractC0984a) Optional.ofNullable(Si().f18266i.getCameraManager()).map(new C0627t1(i11)).orElse(null)) != null && abstractC0984a.Z()) {
            Log.d(this.f12097W0, "closeCameraWhenGalleryLock: ", new Object[0]);
            Scheduler scheduler = CameraSchedulers.sCameraSetupScheduler;
            RunnableC0541c runnableC0541c = new RunnableC0541c(i10);
            boolean z12 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            Bg.l.v(scheduler, runnableC0541c, 20);
        }
        C0540b3 c0540b3 = this.f12078C1;
        Camera camera = c0540b3.f262a.get();
        if (camera == null || camera.f11991m) {
            Log.d("GalleryHelper", "gotoGallery: camera=" + camera, new Object[0]);
            return;
        }
        W3 w32 = null;
        for (int i12 = 0; i12 < 5; i12++) {
            w32 = camera.Vi().f224a;
            if (w32 != null) {
                Uri uri = w32.f187a;
                if (uri == null) {
                    Log.w("GalleryHelper", "gotoGallery: thumbnail uri is not ready", new Object[0]);
                    if (!w32.d) {
                        camera.Vi().d(false);
                    }
                } else {
                    Log.e("GalleryHelper", N2.d(uri, "gotoGallery: checking thumbnail uri: "), new Object[0]);
                    Z3 z3Vi = camera.Vi();
                    Log.d("ThumbnailUpdater", "getLastUri = " + z3Vi.f231k, new Object[0]);
                    if (uri.equals(z3Vi.f231k)) {
                        if (r9.d.b() != 4 || C1113c.i(camera.getContentResolver(), uri)) {
                            break;
                        }
                    } else if (r9.d.b() >= 3) {
                        boolean z13 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.w();
                        C3074b c3074bB = C2862b.b();
                        Long lValueOf = Long.valueOf(ContentUris.parseId(uri));
                        c3074bB.getClass();
                        if (C3074b.F(lValueOf) == null) {
                            if (!C1113c.i(camera.getContentResolver(), uri)) {
                                Log.e("GalleryHelper", N2.d(uri, "gotoGallery: invalid thumbnail uri: "), new Object[0]);
                                if (!w32.d) {
                                    camera.Vi().d(false);
                                }
                            }
                        }
                    }
                }
                Log.d("GalleryHelper", "gotoGallery: sleep 100ms =" + w32.f187a, new Object[0]);
                if (i12 < 4) {
                }
            } else {
                if (i12 < 4) {
                    break;
                }
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        if (w32 == null) {
            if (z4) {
                return;
            }
            camera.yh(M9.c.e);
            if (C3290b.Y()) {
                if (C2797b.e) {
                    return;
                }
                try {
                    Log.d("GalleryHelper", "gotoGallery: com.miui.gallery.action.VIEW_EMPTY_PHOTO", new Object[0]);
                    Intent intent = new Intent("com.miui.gallery.action.VIEW_EMPTY_PHOTO");
                    intent.setPackage("com.miui.gallery");
                    intent.putExtra("from_MiuiCamera", true);
                    intent.putExtra("skip_interception", true);
                    camera.startActivity(intent);
                    return;
                } catch (ActivityNotFoundException unused2) {
                    Log.e("GalleryHelper", "gotoGallery: no gallery", new Object[0]);
                    return;
                }
            }
            if (C2797b.e) {
                return;
            }
            boolean z14 = C3593b.f29847h;
            C3593b.C0436b.f29857a.w();
            try {
                Intent intent2 = new Intent("android.intent.action.MAIN");
                intent2.setPackage("com.miui.gallery");
                camera.startActivity(intent2);
                C2802g.a(camera);
                return;
            } catch (ActivityNotFoundException unused3) {
                Log.e("GalleryHelper", "gotoGallery: no gallery", new Object[0]);
                return;
            }
        }
        Uri uri2 = w32.f187a;
        try {
            Log.d("GalleryHelper", "gotoGallery: thumbnail uri=" + uri2, new Object[0]);
            boolean z15 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.e6()) {
                if (!camera.isInMultiWindowMode() && !C3290b.Z() && camera.Si().f18266i != null && (cameraManager2 = camera.Si().f18266i.getCameraManager()) != null) {
                    camera.f12082G1 = true;
                    Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new A1(i11, camera, cameraManager2));
                }
            } else if (!camera.isInMultiWindowMode() && !C3290b.Z() && camera.Si().f18266i != null && (cameraManager = camera.Si().f18266i.getCameraManager()) != null) {
                camera.f12082G1 = true;
                Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0578j1(i11, camera, cameraManager));
            }
            c0540b3.c(w32, camera);
            C0540b3.b(camera, uri2);
            e0.q qVarF = Z.a.f();
            N9.f.i(22, Integer.valueOf(qVarF.B(qVarF.f21573r)), Integer.valueOf(F3.f.T().f2680a.f2662a), Long.valueOf(System.currentTimeMillis()));
            camera.Vi().f224a.q(null);
            camera.startActivity(C0540b3.a(camera, w32, uri2, rect, f10));
            camera.yh(M9.c.e);
            if (camera.Si().f18266i != null) {
                if (!camera.isInMultiWindowMode()) {
                    camera.Si().f18266i.getUserEventMgr().enableCameraControls(false);
                }
                G4.a.f("goto_gallery", null, null, "none");
            }
        } catch (Exception e4) {
            Log.e("GalleryHelper", "review activity not found!", e4);
            try {
                Intent intent3 = new Intent("android.intent.action.VIEW", uri2);
                if (w32.f191h) {
                    try {
                        Global.getApplication().getPackageManager().getPackageInfo("com.miui.mediaviewer", 1);
                        z11 = true;
                    } catch (PackageManager.NameNotFoundException unused4) {
                        z11 = false;
                    }
                    if (z11) {
                        boolean z16 = C3593b.f29847h;
                        intent3 = C3593b.C0436b.f29857a.K() ? new Intent("com.miui.mediaviewer.LITE_VIDEO_PLAY") : new Intent("com.miui.mediaviewer.VIDEO_PLAY");
                        intent3.setPackage("com.miui.mediaviewer");
                    }
                    intent3.setDataAndType(uri2, "video/*");
                    intent3.putExtra("request_from", "com.android.camera");
                    intent3.putExtra("title", w32.f189f);
                    intent3.putExtra("subtitle", w32.f190g);
                } else {
                    if (C3594c.f29867m) {
                        z7 = false;
                    } else {
                        boolean z17 = C3593b.f29847h;
                        C3593b c3593b = C3593b.C0436b.f29857a;
                        c3593b.w();
                        c3593b.v();
                        z7 = true;
                    }
                    try {
                        Global.getApplication().getPackageManager().getPackageInfo("com.miui.mediaviewer", 1);
                        z10 = true;
                    } catch (PackageManager.NameNotFoundException unused5) {
                        z10 = false;
                    }
                    if (z10 && z7) {
                        intent3.setPackage("com.miui.mediaviewer");
                    }
                    intent3.setDataAndType(uri2, "image/*");
                }
                intent3.putExtra("StartActivityWhenLocked", C2802g.d());
                intent3.setFlags(1);
                camera.startActivity(intent3);
                camera.yh(M9.c.e);
            } catch (Exception e7) {
                Log.e("GalleryHelper", "review image fail. uri=" + uri2, e7);
                b4.c(Global.getContext(), R.string.gsp, false);
            }
        }
        boolean z18 = C3593b.f29847h;
        C3593b c3593b2 = C3593b.C0436b.f29857a;
        if (c3593b2.u1()) {
            if (w32.f197n || !c3593b2.e.B1()) {
                Uri uri3 = w32.f187a;
                C3074b c3074bB2 = C2862b.b();
                Long lValueOf2 = Long.valueOf(ContentUris.parseId(uri3));
                c3074bB2.getClass();
                C2940b c2940bF = C3074b.F(lValueOf2);
                if (c2940bF == null) {
                    return;
                }
                AidlBGServiceClient.getInstance().setCurrentPhotoTimestamp(c2940bF.f24013r);
            }
        }
    }

    public final void Zj() {
        Stack<WeakReference<Activity>> stack = u9.a.f28769a;
        Stack stack2 = new Stack();
        stack2.addAll(u9.a.f28769a);
        boolean zAnyMatch = stack2.stream().map(new C0597n0(1)).anyMatch(new R1(0));
        Log.d(this.f12097W0, O.b("IsMultiCamera: ", zAnyMatch), new Object[0]);
        Z.a.g().m("multi_camera", zAnyMatch);
    }

    @Override // com.android.camera.module.K
    public final void a1() {
        if (isRecording()) {
            return;
        }
        this.f12015y0.removeCallbacksAndMessages(null);
        this.f12000q0 = false;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.a()) {
            F2 f22 = F2.a.f36a;
            Log.v("CameraBrightness", "onPause mUseDefaultValue=" + f22.b);
            f22.f32c = true;
            f22.f35h = false;
            if (!f22.b) {
                f22.b = true;
                f22.a();
            }
        }
        q3.b.j().f(false);
        if (this.f11974W && !c3593b.y0() && !h8()) {
            Vi().f224a = null;
            this.f11974W = false;
            return;
        }
        Vi().f();
        Z3 z3Vi = Vi();
        if (z3Vi.b != null) {
            Log.d("ThumbnailUpdater", "cancelTask: " + z3Vi.b, new Object[0]);
            z3Vi.b = null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v24, types: [A.b2] */
    @Override // com.android.camera.module.K
    @MainThread
    public final void ac(final StartControl startControl) {
        Scheduler scheduler;
        boolean z4;
        boolean zIsTemporary;
        int i10;
        V3.L0 l0A;
        this.f11976Z = System.currentTimeMillis();
        Xb.G.a();
        int i11 = 0;
        this.f12077B1 = false;
        int iZh = Zh();
        LogU.i(this.f12097W0, String.format(Locale.ENGLISH, "onModeSelected from 0x%x to 0x%x, facing = %d", Integer.valueOf(iZh), Integer.valueOf(startControl.getTargetMode()), Integer.valueOf(Z.a.f().z())));
        if (C2797b.f22990f) {
            File[] fileArrListFiles = new File("/proc/" + Process.myPid() + "/fd/").listFiles();
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                StringBuilder sbJ = N.j("DUMP_FD", "printFd start=================================================", new Object[0], "printFd pid: ");
                sbJ.append(Process.myPid());
                sbJ.append(", length: ");
                sbJ.append(length);
                Log.d("DUMP_FD", sbJ.toString(), new Object[0]);
                for (int i12 = 0; i12 < length; i12++) {
                    try {
                        Log.d("DUMP_FD", "file " + i12 + ", " + Os.readlink(fileArrListFiles[i12].getAbsolutePath()), new Object[0]);
                    } catch (ErrnoException e4) {
                        Log.e("DUMP_FD", "printFd e: " + e4 + ", files[" + i12 + "]: " + fileArrListFiles[i12], new Object[0]);
                    }
                }
                Log.d("DUMP_FD", "print fd, end =================================================", new Object[0]);
            }
        }
        if (iZh != 160 && startControl.getTargetMode() != iZh) {
            this.f12015y0.removeMessages(2);
            L3.l.g().n(L3.a.f4666Y);
            N9.f.i(4, Integer.valueOf(iZh), Integer.valueOf(startControl.getTargetMode()), Integer.valueOf(Z.a.f().z()), -1, startControl.getTargetMode() == 214 ? Z.a.a().l("pref_camera_super_night_video_quality", "6") : "");
            N9.f.i(10, Integer.valueOf(iZh), Integer.valueOf(startControl.getTargetMode()), Long.valueOf(System.currentTimeMillis()));
            L3.l.g().b(L3.a.f4712y);
            boolean z7 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.q2()) {
                P9.c.b().a(LongExposureModule.NEXT_UPDATE_DELAY, Process.myPid(), CameraSchedulers.CAMERA_SETUP_TID, ca.d.d().b.getThreadId());
            }
            int targetMode = startControl.getTargetMode();
            int iF = Z.a.f().F();
            long j10 = this.f11976Z;
            D4.i.b = iZh;
            D4.i.f1851c = targetMode;
            D4.i.d = iF;
            D4.i.e = j10;
        }
        if (iZh != 160 && (startControl.getTargetMode() != iZh || Z.a.f().z() != Z.a.f().F())) {
            N9.f.i(5, Integer.valueOf(iZh), Integer.valueOf(startControl.getTargetMode()), Integer.valueOf(Z.a.f().z()), 0);
        }
        Q3 q32 = this.f11990l0;
        if (q32 != null) {
            q32.e(startControl.getTargetMode());
            this.f11990l0.d(Z.a.f().z());
            this.f11990l0.f(0);
        }
        Scheduler scheduler2 = CameraSchedulers.sCameraSetupScheduler;
        Bg.l.u(scheduler2, new RunnableC0603o1(this, i11));
        this.f12120p1 = startControl;
        L.f15593a = startControl.getTargetMode();
        if (N3.d.f(N3.d.f5600a).isEmpty()) {
            if (Ej().b()) {
                Ej().e(false);
            }
            this.f11955D0 = -1L;
            if (startControl.isNeedBlurAnimation()) {
                this.f11955D0 = SystemClock.uptimeMillis();
            }
            this.f11987k = true;
            if (162 != startControl.getTargetMode() || 227 == iZh || com.android.camera.data.data.j.X()) {
                scheduler = scheduler2;
            } else {
                boolean z10 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.e.getClass();
                int targetMode2 = startControl.getTargetMode();
                int i13 = this.f11995o;
                boolean zIsRecording = startControl.isRecording();
                Log.d(this.f12097W0, "preCreateMediaRecorder: orientation = " + i13 + ", isRecording " + zIsRecording, new Object[0]);
                int iA = Z.a.f().A(targetMode2);
                t tVarA = t.a();
                WeakReference weakReference = new WeakReference(this);
                int iU = Ag.c.u(iA, i13, 0);
                Camera camera = (Camera) weakReference.get();
                if (!tVarA.e || camera == null) {
                    scheduler = scheduler2;
                    Log.d("MediaRecorderCreator", "createFutureMediaRecorder: FoldState changed，can't createFutureMediaRecorder", new Object[0]);
                    tVarA.e = true;
                } else {
                    StringBuilder sb2 = new StringBuilder("[VideoSwitch] createFutureMediaRecorder: mLastResult = ");
                    sb2.append(tVarA.f15793c == null);
                    sb2.append(", isRecording = ");
                    sb2.append(zIsRecording);
                    Log.d("MediaRecorderCreator", sb2.toString(), new Object[0]);
                    com.android.camera.module.video.i iVar = tVarA.f15793c;
                    if (iVar != null) {
                        int i14 = iVar.f15766c.f15717u;
                        if (i14 == 162 && i14 == targetMode2) {
                            c3593b.S0();
                        }
                        tVarA.b(camera.hashCode());
                    } else {
                        Log.d("MediaRecorderCreator", "createFutureMediaRecorder: mLastResult is null", new Object[0]);
                    }
                    ExecutorService executorService = tVarA.f15792a;
                    if (executorService == null || executorService.isShutdown()) {
                        tVarA.f15792a = Executors.newSingleThreadExecutor(new ThreadFactoryC0575i3("MediaRecorderExecutor", 5));
                    }
                    synchronized (tVarA.b) {
                        try {
                            Log.d("MediaRecorderCreator", "createFutureMediaRecorder: E", new Object[0]);
                            B b4 = new B();
                            com.android.camera.module.video.u uVar = new com.android.camera.module.video.u();
                            C1560b c1560b = new C1560b(uVar);
                            a.C0047a c0047a = new a.C0047a();
                            com.android.camera.module.video.x xVar = new com.android.camera.module.video.x(b4, uVar, c0047a);
                            if (b4.f15705i == null) {
                                C3134a c3134a = new C3134a(camera);
                                b4.f15705i = c3134a;
                                scheduler = scheduler2;
                                c3134a.g(null, false);
                                b4.l(iA, targetMode2, camera.Zb(), iU);
                            } else {
                                scheduler = scheduler2;
                            }
                            tVarA.f15793c = new com.android.camera.module.video.i(tVarA.f15792a.submit(new t.a(xVar, c1560b, camera, targetMode2)), xVar, b4, uVar, c0047a, c1560b);
                            Log.d("MediaRecorderCreator", "createFutureMediaRecorder: camera , = " + camera.hashCode() + ", mLastResult = " + tVarA.f15793c.hashCode(), new Object[0]);
                            tVarA.f15794f.put(Integer.valueOf(camera.hashCode()), Integer.valueOf(tVarA.f15793c.hashCode()));
                            Log.d("MediaRecorderCreator", "createFutureMediaRecorder: X", new Object[0]);
                        } finally {
                        }
                    }
                }
            }
            if (Si().f18266i != null) {
                int iZh2 = Zh();
                Z.a.f().f21579x = false;
                if (iZh2 == 162) {
                    boolean z11 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.Q0() && v.Q(iZh2) && C0998h.L0(F3.f.T().P())) {
                        Z.a.f().f21579x = true;
                    }
                }
            }
            if (!Zi()) {
                startControl.setNeedBlurAnimation(false);
                getWindow().clearFlags(128);
            }
            w0.b(this).f17087i = null;
            getModeUI();
            J j11 = Si().f18266i;
            int targetMode3 = startControl.getTargetMode();
            String featureNameByLocalMode = VMFeature.getFeatureNameByLocalMode(targetMode3);
            if (!TextUtils.isEmpty(featureNameByLocalMode) && ((Boolean) E0.impl().map(new A.M0(featureNameByLocalMode, 0)).orElse(Boolean.FALSE)).booleanValue()) {
                startControl.setTransMode(FragmentTopAlert.FRAGMENT_INFO);
                targetMode3 = 253;
            }
            com.android.camera.module.entry.a aVarC = C1156a.c(targetMode3);
            if (aVarC == null) {
                throw new RuntimeException("invalid module index " + startControl.getTargetMode());
            }
            final c1.l modeUI = aVarC.getModeUI();
            int moduleId = modeUI.getModuleId();
            c1.n nVar = new c1.n();
            Application context = Global.getApplication();
            kotlin.jvm.internal.l.f(context, "context");
            nVar.f11620a = new r2.f();
            Application context2 = Global.getApplication();
            kotlin.jvm.internal.l.f(context2, "context");
            nVar.b = new r2.i();
            nVar.f11621c = new p2.i(Global.getApplication(), moduleId);
            Application context3 = Global.getApplication();
            kotlin.jvm.internal.l.f(context3, "context");
            nVar.d = new C1053d();
            nVar.e = Z.a.f().K();
            int i15 = 0;
            nVar.f11622f = new C0584k2(i15);
            nVar.f11623g = new A0(moduleId);
            nVar.f11624h = new B0(i15);
            ((C2308j) Z.a.i().v(C2308j.class)).getClass();
            if (moduleId == 219 || moduleId == 220) {
                z4 = false;
            } else if (Z.a.f().K()) {
                z4 = true;
            } else {
                boolean z12 = C3593b.f29847h;
                C3593b.C0436b.f29857a.H();
                z4 = false;
            }
            nVar.f11625i = z4;
            modeUI.l(nVar);
            int iG = modeUI.f().g();
            int moduleId2 = aVarC.getModuleId();
            J module = aVarC.getModule();
            module.setParameter(new C3364a(this, moduleId2, iG, this.f11995o, this.f12005t, aVarC.getModuleDevice(), Z.a.f().z()));
            CameraMainViewModel cameraMainViewModelSi = Si();
            cameraMainViewModelSi.getClass();
            Log.d("CameraMainViewModel", "onSwitchMode: ", new Object[0]);
            J j12 = cameraMainViewModelSi.f18266i;
            if (j12 != null) {
                j12.setDeparted();
            }
            cameraMainViewModelSi.f18265h = modeUI;
            cameraMainViewModelSi.f18266i = module;
            Si().f18266i.getZoomManager().V2(startControl.getResetType());
            if (j11 != null) {
                zIsTemporary = j11.isTemporary();
                startControl.setLastMode(j11.getModuleIndex());
            } else {
                zIsTemporary = false;
            }
            if (zIsTemporary != module.isTemporary()) {
                Ni();
            }
            boolean z13 = C3593b.f29847h;
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            if (!c3593b2.o0() && Si().f18264g != null) {
                if (Si().f18265h.f().f(this) != null) {
                    C3290b.J(this, Eg.E0.d(Eg.E0.f(this, Si().f18265h, module.getModuleIndex(), this.f11960I0, Si().f18264g.f12900i)));
                } else {
                    k3.a aVar = Si().f18264g.f12897f;
                    aVar.f23171l = null;
                    C3290b.J(this, aVar);
                }
            }
            Log.i(this.f12097W0, "enterNewMode: newModule=" + module, new Object[0]);
            s0 s0VarI = Z.a.i();
            boolean z14 = startControl.getTransMode() == 253;
            s0VarI.getClass();
            Log.d("DataItemRunning", "setDummyEnable" + z14, new Object[0]);
            s0VarI.f21952s = z14;
            Completable completableCreate = Completable.create(new F3.n(this, startControl.getTargetMode(), startControl.getResetType(), this.f11988k0, getIntent()));
            if (this.f12118n1.f27086a) {
                Scheduler scheduler3 = scheduler;
                if (N3.d.b()) {
                    boolean z15 = Z.a.i().f21940J;
                    e0.q qVarF = Z.a.f();
                    if (startControl.isNeedBlurAnimation()) {
                        De.a aVar2 = De.a.b;
                        if (z15) {
                            this.f11988k0.z(aVar2, true);
                        } else {
                            this.f11988k0.y(aVar2);
                        }
                    }
                    final Completable completableSubscribeOn = Completable.create(new F3.o(j11, startControl, qVarF.z(), qVarF.B(qVarF.f21573r), C2802g.e(), false)).subscribeOn(scheduler3);
                    Log.d(this.f12097W0, "CameraPendingSetupDisposable: E", new Object[0]);
                    if (c3593b2.e.J3()) {
                        AbstractC0984a abstractC0984a = (AbstractC0984a) Optional.ofNullable(j11).map(new C0581k(1)).map(new C0627t1(0)).orElse(null);
                        if (startControl.isNeedSwitch() && abstractC0984a != null && abstractC0984a.w() > 0) {
                            LogK.d(this.f12097W0, "onModeSelected: switchToOffline");
                            completableCreate = completableCreate.andThen(abstractC0984a.n1(false).observeOn(CameraSchedulers.sMainThreadScheduler));
                        }
                    }
                    if (!C3290b.Y() || !dj()) {
                        completableCreate = completableCreate.andThen(Completable.defer(new Callable() { // from class: A.V1
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                AtomicBoolean atomicBoolean = Camera.f12073b2;
                                return completableSubscribeOn;
                            }
                        }));
                    }
                }
                if (Ej().b()) {
                    final U0 u02 = new U0(this, 1);
                    final ?? r12 = new Runnable() { // from class: A.b2
                        @Override // java.lang.Runnable
                        public final void run() {
                            AtomicBoolean atomicBoolean = Camera.f12073b2;
                            Camera camera2 = this.f260a;
                            camera2.getClass();
                            if (!C3294f.z()) {
                                u02.run();
                            }
                            camera2.Hj(modeUI, startControl, null);
                        }
                    };
                    if (C3294f.z()) {
                        u02.run();
                    }
                    CompositeDisposable compositeDisposable = new CompositeDisposable();
                    compositeDisposable.add(completableCreate.observeOn(scheduler3).subscribe(new Action() { // from class: A.c2
                        @Override // io.reactivex.functions.Action
                        public final void run() {
                            AtomicBoolean atomicBoolean = Camera.f12073b2;
                            Camera camera2 = this.f273a;
                            camera2.getClass();
                            Bg.l.u(CameraSchedulers.sMainThreadScheduler, r12);
                            camera2.Vj(startControl);
                        }
                    }));
                    M.g gVarEj = Ej();
                    gVarEj.getClass();
                    L3.l.g().m("switch_provide_animate");
                    ArrayList arrayList = new ArrayList();
                    final int targetMode4 = startControl.getTargetMode();
                    final int resetType = startControl.getResetType();
                    SparseArray<InterfaceC1480a> sparseArrayClone = gVarEj.f5056a.clone();
                    int viewConfigType = startControl.getViewConfigType();
                    if (viewConfigType == 1) {
                        for (int i16 = 0; i16 < sparseArrayClone.size(); i16++) {
                            final InterfaceC1480a interfaceC1480aValueAt = sparseArrayClone.valueAt(i16);
                            Runnable runnable = new Runnable() { // from class: M.d
                                @Override // java.lang.Runnable
                                public final void run() {
                                    interfaceC1480aValueAt.provideAnimateElement(targetMode4, null, resetType);
                                }
                            };
                            if (interfaceC1480aValueAt.canProvide()) {
                                runnable.run();
                            } else {
                                interfaceC1480aValueAt.addPaddingProvideEvent(runnable);
                            }
                        }
                    } else if (viewConfigType == 2) {
                        for (int i17 = 0; i17 < sparseArrayClone.size(); i17++) {
                            InterfaceC1480a interfaceC1480aValueAt2 = sparseArrayClone.valueAt(i17);
                            M.c cVar = new M.c(interfaceC1480aValueAt2, targetMode4, arrayList, resetType);
                            if (interfaceC1480aValueAt2.canProvide()) {
                                cVar.run();
                            } else {
                                interfaceC1480aValueAt2.addPaddingProvideEvent(cVar);
                            }
                        }
                    } else if (viewConfigType == 3) {
                        for (int i18 = 0; i18 < sparseArrayClone.size(); i18++) {
                            final InterfaceC1480a interfaceC1480aValueAt3 = sparseArrayClone.valueAt(i18);
                            if (interfaceC1480aValueAt3.needViewClear()) {
                                Runnable runnable2 = new Runnable() { // from class: M.e
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        interfaceC1480aValueAt3.provideAnimateElement(targetMode4, null, resetType);
                                    }
                                };
                                if (interfaceC1480aValueAt3.canProvide()) {
                                    runnable2.run();
                                } else {
                                    interfaceC1480aValueAt3.addPaddingProvideEvent(runnable2);
                                }
                            }
                        }
                    }
                    Disposable disposable = gVarEj.f5058f;
                    if (disposable != null && !disposable.isDisposed()) {
                        gVarEj.f5058f.dispose();
                    }
                    gVarEj.f5058f = Completable.merge(arrayList).subscribe();
                    L3.l.g().c("switch_provide_animate");
                    compositeDisposable.add(gVarEj.f5058f);
                    Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0549d2(0, this, compositeDisposable));
                } else {
                    Log.v(this.f12097W0, "delegateMode fail because mActivity is null");
                }
            } else {
                completableCreate.observeOn(scheduler).subscribe(new S1(0, this, startControl));
                if (c3593b2.e.f4() && (l0A = V3.L0.a()) != null) {
                    l0A.Me(Ej(), startControl.getTargetMode());
                }
                o3.l lVar = this.f12118n1;
                C3080c c3080c = new C3080c(this, this.f12119o1, this.f11960I0);
                h2.i iVar2 = new h2.i();
                ArrayList arrayList2 = new ArrayList(2);
                iVar2.f22313a = arrayList2;
                if (!C2680g.b().f22311a.isEmpty()) {
                    arrayList2.add(C2680g.b());
                }
                if (o3.v.f27108c == null) {
                    o3.v.f27108c = new o3.v();
                }
                if (!o3.v.f27108c.f27109a.isEmpty()) {
                    if (o3.v.f27108c == null) {
                        o3.v.f27108c = new o3.v();
                    }
                    arrayList2.add(o3.v.f27108c);
                }
                if (h2.j.d == null) {
                    h2.j.d = new h2.j();
                }
                if (!h2.j.d.f27109a.isEmpty()) {
                    if (h2.j.d == null) {
                        h2.j.d = new h2.j();
                    }
                    arrayList2.add(h2.j.d);
                }
                boolean zB = this.f12119o1.b();
                T1 t1 = new T1(this);
                lVar.f27086a = true;
                lVar.b = zB;
                lVar.f27089g = c3080c;
                lVar.f27088f = iVar2;
                lVar.e = Observable.create(new C0577j0(lVar, 8)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(lVar);
                lVar.registerProtocol();
                lVar.f27090h = t1;
                lVar.f27091i = lVar.f27089g.f27055c;
                int i19 = 0;
                if (N3.d.b()) {
                    Yj(false);
                }
                o3.l lVar2 = this.f12118n1;
                getSupportFragmentManager();
                U1 u12 = new U1(i19, this, modeUI, startControl);
                lVar2.getClass();
                RunnableC0615q3 runnableC0615q3 = new RunnableC0615q3(12, lVar2, u12);
                C3080c c3080c2 = lVar2.f27089g;
                c3080c2.getClass();
                SparseArray<List<Integer>> sparseArray = c3080c2.b;
                ArrayList arrayList3 = new ArrayList(sparseArray.size());
                for (int i20 = 0; i20 < sparseArray.size(); i20++) {
                    sparseArray.valueAt(i20).stream().filter(new C0990d(3)).forEach(new com.android.camera.features.mode.capture.q(c3080c2, sparseArray.keyAt(i20), arrayList3));
                }
                Log.v(c3080c2.f27054a, "loadBasic  opts ：" + arrayList3);
                c3080c2.c(arrayList3, runnableC0615q3);
            }
            if (this.f12004s0 || this.f12006t0 || this.f12109d1 == null) {
                i10 = 0;
            } else {
                if (C3593b.C0436b.f29857a.e.Y6() && (V9SuspendShutterButton.o(startControl.getTargetMode()) || Z.a.f().O())) {
                    this.f12109d1.c(startControl.getTargetMode(), o.i0(startControl.getTargetMode()));
                }
                i10 = 0;
                this.f12109d1.setEnableControls(false);
            }
            if (f12075d2) {
                Xb.v.a(i10, findViewById(android.R.id.content));
            }
        }
    }

    @Override // Y.c.a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void ah(a.C0140a c0140a) {
        ActivityBase.c cVar = this.f12015y0;
        cVar.removeMessages(8);
        cVar.sendMessageAtFrontOfQueue(cVar.obtainMessage(8, c0140a));
    }

    public final void ak() {
        boolean z4;
        int i10 = 1;
        int i11 = this.f11999q;
        int i12 = 0;
        if (i11 == -1) {
            Log.d("OrientationEvent", "mPreviewOrientation Unknown", new Object[0]);
            this.f12001r = false;
            return;
        }
        int i13 = this.f11995o;
        this.f11995o = i11;
        if (i13 == i11) {
            z4 = false;
        } else {
            StringBuilder sbG = Mf.f.g(i13, "updatePreviewOrientation: ", " -> ");
            sbG.append(this.f11995o);
            sbG.append(", realOrientation = ");
            sbG.append(this.f11997p);
            Log.d("OrientationEvent", sbG.toString(), new Object[0]);
            z4 = true;
        }
        C3090f c3090f = this.f11988k0;
        if (c3090f != null) {
            c3090f.f27121c = this.f11995o;
        }
        Log.d("OrientationEvent", "updatePreviewOrientation:  , orientation = " + this.f11997p + ", mOrientation = " + this.f11995o, new Object[0]);
        int iF = C3294f.f(this);
        if (iF != this.f12007u) {
            this.f12007u = iF;
        } else {
            z4 = false;
        }
        int i14 = this.f12005t;
        this.f12005t = (this.f11995o + this.f12007u) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        if (C3294f.t() && this.f12005t == 180) {
            this.f12001r = false;
            return;
        }
        int i15 = this.f11997p;
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.q2()) {
            int i16 = this.f11995o;
            if (C3290b.b() && (i16 != 0 ? Math.abs(i15 - i16) >= 60 : !(i15 < 30 || i15 > 300))) {
                P9.c cVarB = P9.c.b();
                CameraRootView cameraRootView = this.f12002r0;
                if (cVarB.f7694c != null && System.currentTimeMillis() - cVarB.d > cVarB.e) {
                    cVarB.f7694c.setAccessible(true);
                    cVarB.d = System.currentTimeMillis();
                    cVarB.e = 2000;
                    try {
                        if (P9.c.f7691o == 0) {
                            P9.c.f7691o = Process.myPid();
                        }
                        int[] iArr = {P9.c.f7691o, P9.c.c(cameraRootView)};
                        Log.d("BoostFrameworkImpl", " ready to speedUI , renderTid = " + iArr[1], new Object[0]);
                        cVarB.f7694c.invoke(cVarB.b, iArr, 2000, Integer.valueOf(P9.c.f7687k));
                    } catch (IllegalAccessException | InvocationTargetException e4) {
                        Log.d("BoostFrameworkImpl", "start speedUI exception", e4);
                    }
                }
            }
        }
        J j10 = Si().f18266i;
        if (j10 != null) {
            if (i14 == this.f12005t && z4) {
                j10.resetOrientation();
            }
            if (!j10.getModuleState().isDeparted()) {
                j10.onOrientationChanged(this.f11995o, this.f12005t, i15);
            }
        }
        Q3 q32 = this.f11990l0;
        if (q32 != null) {
            q32.f140p = this.f12007u;
            int i17 = this.f11995o;
            if (i17 >= 0 && i17 % 90 == 0) {
                q32.f141q = i17;
            }
        }
        if (Ej().b() && ((!C3294f.z() || C3290b.Z()) && this.f12118n1.F3())) {
            Ej().a(this.f12005t);
        }
        if (!C3294f.z() || C3290b.Z()) {
            InterfaceC1070g.impl().ifPresent(new C0655z(this, i10));
        }
        g.a.f8386a.d(M0.class).ifPresent(new W1(this, i12));
        this.f12001r = false;
    }

    public final void bk(boolean z4) {
        int i10 = 1;
        if (z4) {
            LogK.i(this.f12097W0, "initAndAddPureSurfaceView");
            if (this.f11983g0 == null) {
                C1576g c1576g = new C1576g(this);
                c1576g.e = -1;
                this.f11983g0 = c1576g;
                float radius = MiThemeCompat.getImpl().getOperationPreview().getRadius(this);
                float border = MiThemeCompat.getImpl().getOperationPreview().getBorder();
                MiThemeCompat.getImpl().getOperationPreview().getColor();
                c1576g.setRadius(radius);
                Paint paint = c1576g.d;
                paint.setStrokeWidth(border);
                paint.setColor(0);
                c1576g.invalidate();
                this.f11983g0.getHolder().addCallback(new n());
            }
            if (this.f11983g0.getParent() == null) {
                this.f11981e0.addView(this.f11983g0, 0);
                Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0538b1(this, i10));
            }
            this.f11981e0.setTag(Boolean.TRUE);
            return;
        }
        LogK.i(this.f12097W0, "initAndAddGpuSurfaceView");
        if (this.f11982f0 == null) {
            C1576g c1576g2 = new C1576g(this);
            c1576g2.e = -1;
            this.f11982f0 = c1576g2;
            float radius2 = MiThemeCompat.getImpl().getOperationPreview().getRadius(this);
            float border2 = MiThemeCompat.getImpl().getOperationPreview().getBorder();
            MiThemeCompat.getImpl().getOperationPreview().getColor();
            c1576g2.setRadius(radius2);
            Paint paint2 = c1576g2.d;
            paint2.setStrokeWidth(border2);
            paint2.setColor(0);
            c1576g2.invalidate();
            this.f11982f0.getHolder().addCallback(new j());
            if (C3299k.g()) {
                boolean z7 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.o0() || C3294f.z()) {
                    this.f11982f0.getHolder().setFixedSize(C3294f.f28104j, C3294f.f28105k);
                }
            }
        }
        if (Si().f18266i != null && com.android.camera.data.data.j.H()) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            F2.d(true);
        }
        if (this.f11982f0.getParent() == null) {
            this.f11981e0.addView(this.f11982f0, 0);
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0637v1(this, i10));
        }
        this.f11981e0.setTag(Boolean.FALSE);
    }

    @SuppressLint({"RtlHardcoded"})
    public final void ck() {
        ImageView imageView = this.f11985i0;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            if (C3290b.X()) {
                layoutParams.gravity = 5;
            } else {
                layoutParams.gravity = 3;
            }
            this.f11985i0.setLayoutParams(layoutParams);
            wj();
        }
    }

    @Override // com.android.camera.module.K
    public final boolean d1() {
        return this.f12114i1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x010b, code lost:
    
        if (Z.a.f().g("pref_second_screen_guide_shown_key", false) == false) goto L61;
     */
    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    @JacocoForceIgnore
    @SuppressLint({"RestrictedApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int keyCode;
        ProximitySensorLock proximitySensorLock = this.f12113h1;
        if (proximitySensorLock != null && ProximitySensorLock.c() && proximitySensorLock.a() && keyEvent != null && proximitySensorLock.a() && (keyCode = keyEvent.getKeyCode()) != 79 && keyCode != 126 && keyCode != 127) {
            switch (keyCode) {
                case 85:
                case 86:
                case 87:
                    break;
                default:
                    boolean z4 = keyEvent.getAction() == 0;
                    int iE = ProximitySensorLock.e(keyEvent.getKeyCode());
                    if (proximitySensorLock.e == 0) {
                        proximitySensorLock.d = 0;
                        proximitySensorLock.e = 0;
                    }
                    if (z4) {
                        proximitySensorLock.d |= iE;
                        proximitySensorLock.e |= iE;
                    } else {
                        proximitySensorLock.e &= ~iE;
                    }
                    if (proximitySensorLock.d == proximitySensorLock.f12157l) {
                        Ib.i iVar = new Ib.i();
                        iVar.f3746a = "key_pocket_mode_keyguard_exit";
                        Ib.g gVar = new Ib.g();
                        gVar.f3742a = new LinkedHashMap();
                        gVar.b = new LinkedHashMap();
                        gVar.e = new LinkedHashMap();
                        iVar.b = gVar;
                        iVar.c("keyguard_exit_dismiss", "attr_operate_state");
                        iVar.d();
                        proximitySensorLock.j();
                    }
                    break;
            }
            return true;
        }
        boolean z7 = Si().f18264g != null && Si().f18264g.e();
        String str = this.f12097W0;
        if (z7) {
            Log.d(str, "Key event intercept caz layout change.", new Object[0]);
            return true;
        }
        InterfaceC1108z0 interfaceC1108z0OrElse = InterfaceC1108z0.impl().orElse(null);
        if (interfaceC1108z0OrElse != null && interfaceC1108z0OrElse.S2()) {
            Log.d(str, "Key event intercept caz mode change.", new Object[0]);
            return true;
        }
        Optional<x1> optionalImpl = x1.impl();
        if (optionalImpl.isPresent() && optionalImpl.get().J7()) {
            Log.d(str, "Key event intercept caz zoom ring scroll.", new Object[0]);
            return true;
        }
        if (C3294f.w()) {
            if (!dj()) {
                DualScreenManager.e.a();
            }
            return false;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    @Override // android.app.Activity, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        C2627c c2627c;
        if (this.f11991m) {
            return true;
        }
        ProximitySensorLock proximitySensorLock = this.f12113h1;
        if (proximitySensorLock != null && proximitySensorLock.a()) {
            return true;
        }
        if (Si().f18266i == null || Si().f18266i.getUserEventMgr().isIgnoreTouchEvent()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() != 5) {
            z4 = false;
        } else {
            d0 d0Var = (d0) Z.a.i().v(d0.class);
            if (d0Var.f21793a0) {
                z4 = d0Var.f21812l0;
            }
        }
        if (z4) {
            Log.d(this.f12097W0, "Touch event intercept caz shine comparing.", new Object[0]);
        } else {
            InterfaceC1108z0 interfaceC1108z0OrElse = InterfaceC1108z0.impl().orElse(null);
            if (interfaceC1108z0OrElse != null && interfaceC1108z0OrElse.S2()) {
                if (motionEvent.getActionMasked() == 5) {
                    Log.d(this.f12097W0, "Touch event intercept caz mode change.", new Object[0]);
                }
                if (super.dispatchTouchEvent(motionEvent)) {
                    return true;
                }
            }
            if (motionEvent.getActionMasked() == 5 && ((Boolean) V3.A0.impl().map(new C0586l(2)).orElse(Boolean.FALSE)).booleanValue()) {
                Log.d(this.f12097W0, "Touch event intercept caz mode selector is touching!", new Object[0]);
            } else {
                if (!(Si().f18264g != null && Si().f18264g.e())) {
                    if (motionEvent.getActionMasked() == 0 && (c2627c = this.f12126w1) != null) {
                        if ((c2627c.f22207f & 1) > 0) {
                            float rawY = motionEvent.getRawY();
                            float fI = C3294f.f28100f - C3294f.i();
                            Log.d(this.f12097W0, "isExitHideNavBar: y = " + rawY + " navBarTop = " + fI, new Object[0]);
                            if (rawY > fI) {
                                Log.d(this.f12097W0, "Touch event intercept caz handle is connecting!", new Object[0]);
                            }
                        }
                    }
                    Optional<U> map = e1.impl().map(new C0593m1(0));
                    Boolean bool = Boolean.FALSE;
                    if (!((Boolean) map.orElse(bool)).booleanValue() && !((Boolean) j1.impl().map(new C0598n1(0)).orElse(bool)).booleanValue()) {
                        if (this.f12128y1 == null) {
                            this.f12128y1 = InterfaceC1087o0.a();
                        }
                        InterfaceC1087o0 interfaceC1087o0 = this.f12128y1;
                        if (interfaceC1087o0 != null) {
                            interfaceC1087o0.pc(motionEvent);
                            if (this.f12128y1.z2()) {
                                w0.b(this).d(motionEvent);
                                Log.d(this.f12097W0, "Touch event intercept caz focus-exposure separation.", new Object[0]);
                            }
                        }
                        if (Si().f18266i instanceof CaptureModule) {
                            CaptureModule captureModule = (CaptureModule) Si().f18266i;
                            if (captureModule.isLongPressedRecording() && motionEvent.getAction() == 262) {
                                captureModule.onSingleTapUp((int) motionEvent.getX(1), (int) motionEvent.getY(1), false);
                            }
                        }
                        w0 w0VarB = w0.b(this);
                        int iZh = Zh();
                        w0VarB.getClass();
                        if (iZh == 254 && (motionEvent.getRawY() < C3294f.f28100f - C3290b.i() || !C3290b.S())) {
                            w0VarB.d(motionEvent);
                        }
                    }
                    return super.dispatchTouchEvent(motionEvent) || w0.b(this).d(motionEvent);
                }
                Log.d(this.f12097W0, "Touch event intercept caz layout change.", new Object[0]);
            }
        }
        Log.w(this.f12097W0, "Touch event is intercepted!", new Object[0]);
        return true;
    }

    public final void dk() {
        PowerManager powerManager = (PowerManager) getSystemService("power");
        boolean zIsInteractive = powerManager.isInteractive();
        if (C1116f.n(getIntent()) && !this.f12013x0) {
            Log.d(this.f12097W0, "wakeUpAndUnlock: setShowWhenLocked true", new Object[0]);
            setShowWhenLocked(true);
        }
        if (zIsInteractive) {
            return;
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(268435466, "bright");
        wakeLockNewWakeLock.acquire();
        wakeLockNewWakeLock.release();
    }

    @Override // com.android.camera.ActivityBase
    public final void ej(int i10) {
        AbstractC0984a abstractC0984aR;
        Trace.beginSection("Camera::notifyOnFirstFrameArrived");
        this.f12091Q1 = i10;
        if (C3593b.P()) {
            b.C0156b.f10406a.a(this.f11980d0);
        }
        this.f12015y0.post(new O1(this, 0));
        if (!this.f12096V1 && com.xiaomi.camera.cta.requester.c.c()) {
            this.f12096V1 = true;
            Bg.l.u(CameraSchedulers.sSDKScheduler, new I1(this, 1));
        }
        Si().c().ifPresent(new C0554e2(this, i10, 0));
        J j10 = Si().f18266i;
        if (j10 != null && (abstractC0984aR = j10.getCameraManager().r()) != null) {
            CopyOnWriteArrayList copyOnWriteArrayListL = abstractC0984aR.l();
            C3593b.C0436b.f29857a.e.getClass();
            copyOnWriteArrayListL.clear();
        }
        if (this.f11987k) {
            this.f12092R1 = false;
        } else {
            this.f12092R1 = true;
        }
        if (!Zi() || this.f11987k || isDestroyed()) {
            Trace.endSection();
        } else {
            Jj(i10);
        }
    }

    @Override // com.android.camera.ThermalDetector.c
    @JacocoForceIgnore
    public final void f0(int i10) {
        if (C2797b.f22994j) {
            return;
        }
        if (ThermalDetector.b.f12739a.f12734c == 1) {
            if (this.f11991m) {
                return;
            } else {
                this.f12015y0.sendEmptyMessage(3);
            }
        }
        this.f12076A1 = i10;
        xj(i10);
    }

    @Override // com.android.camera.base.activity.BaseActivity, b1.InterfaceC1337a
    @JacocoIgnore(ignore = false, key = "!isSupportFlashScreenHalo", type = 0)
    public final void fa(@IntRange(from = 0, to = IjkMediaMeta.AV_CH_LAYOUT_7POINT1_WIDE_BACK) int i10) {
        super.fa(i10);
        F2.e(-1);
        F2.f(false);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, android.app.Activity
    public final void finish() {
        Log.d(this.f12097W0, S.g(5, new StringBuilder("finish Activity from: ")), new Object[0]);
        super.finish();
    }

    @Override // android.app.Activity
    public final void finishAndRemoveTask() {
        Log.d(this.f12097W0, S.g(5, new StringBuilder("finishAndRemoveTask Activity from: ")), new Object[0]);
        super.finishAndRemoveTask();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    @Override // com.android.camera.ActivityBase
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void fj(a.C0140a c0140a) {
        boolean z4;
        e1 e1VarA;
        boolean z7;
        if (c0140a == null || !Ej().b()) {
            return;
        }
        Y.a aVar = Y.a.f10219f;
        aVar.e = 0;
        if (c0140a.d) {
            z4 = false;
        } else {
            b0.D d10 = (b0.D) Z.a.a().v(b0.D.class);
            if (!d10.isEmpty() && !d10.y(c0140a.f10225a)) {
                if (b0.D.A(c0140a.f10225a, Z.a.f().z())) {
                    String componentValue = d10.getComponentValue(c0140a.f10225a);
                    if ("104".equals(componentValue)) {
                        aVar.e = 1;
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (ExifInterface.GPS_MEASUREMENT_2D.equals(componentValue)) {
                        C3593b.C0436b.f29857a.s0();
                    }
                    int i10 = Y.c.f10229c.f10230a;
                    if ("105".equals(componentValue) && d10.f11184h && i10 == 1 && !c0140a.b) {
                        aVar.e = 1;
                        z4 = true;
                    }
                    if (c0140a.f10226c) {
                        aVar.e = 1;
                        z4 = true;
                    }
                    if (C3290b.L()) {
                        z4 = false;
                    }
                    int iB = ((f0.u0) Z.a.i().v(f0.u0.class)).b();
                    if (C3294f.t() && iB == 0) {
                        z4 = false;
                    }
                    if (v.x(c0140a.f10225a)) {
                        z4 = false;
                    }
                    if (C3290b.Y() && iB != 3) {
                        z4 = false;
                    }
                    StringBuilder sbH = M.h("flashValue:", componentValue, " currentThemeMode:", i10, " fromConfig:");
                    sbH.append(c0140a.b);
                    sbH.append(" forceOn:");
                    sbH.append(c0140a.f10226c);
                    sbH.append(" showHalo = ");
                    sbH.append(z4);
                    Log.i("FlashHalo", sbH.toString(), new Object[0]);
                }
            }
        }
        Y.c cVar = Y.c.f10229c;
        int i11 = cVar.f10230a;
        boolean z10 = ((s4.e) Z.a.g().v(s4.e.class)).b() || ((e1VarA = e1.a()) != null && e1VarA.isExtraMenuShowing());
        if (z10) {
            z4 = (i11 != 1 || v.x(c0140a.f10225a) || C3290b.L() || C3290b.P()) ? false : true;
        }
        boolean z11 = (z10 || aVar.e == i11) ? false : true;
        if (z11) {
            int i12 = aVar.e;
            if (cVar.f10230a != i12) {
                if (i12 != 1) {
                    Y.d.f10231c.b = null;
                } else {
                    Y.d.f10231c.b = "light";
                }
                cVar.f10230a = i12;
            }
            aVar.b = aVar.e == 1;
            aVar.f10223a = z4;
        }
        StringBuilder sbH2 = P.h("reConfigScreenHalo:  ", " > current halo state: ", z4);
        sbH2.append(aVar.f10223a);
        sbH2.append(" themeMode:");
        sbH2.append(cVar.f10230a);
        Log.i("FlashHalo", sbH2.toString(), new Object[0]);
        if (aVar.f10223a != z4) {
            aVar.f10223a = z4;
            X.impl().ifPresent(new C0617r1(28));
            z7 = z11;
        } else {
            int i13 = c0140a.f10225a;
            float fT = C0998h.T() / 255.0f;
            if (aVar.b && i13 == 162) {
                fT = 0.78431374f;
            }
            Log.d("FlashHalo", S.e(fT, "getHaloBrightness: "), new Object[0]);
            z7 = z11;
            if (Float.compare(fT, aVar.f10224c) != 0) {
                aVar.f10224c = fT;
                z7 = true;
            }
        }
        if (z7) {
            int i14 = !c0140a.e ? 1 : 0;
            int iF = C1116f.f(Zb().f10117a);
            e0.q qVarF = Z.a.f();
            int iB2 = qVarF.B(qVarF.f21573r);
            s0 s0VarI = Z.a.i();
            v0 v0VarB = v0.b(iB2);
            v0VarB.e = C0671c2.l(iB2, iF);
            v0VarB.d = C0671c2.o(iB2);
            C0671c2.q(iB2);
            ((f0.u0) s0VarI.v(f0.u0.class)).c(v0VarB);
            M.g gVarEj = Ej();
            StartControl startControl = this.f12120p1;
            gVarEj.getClass();
            int targetMode = startControl.getTargetMode();
            SparseArray<InterfaceC1480a> sparseArray = gVarEj.f5056a;
            if (sparseArray.size() > 0) {
                for (int i15 = 0; i15 < sparseArray.size(); i15++) {
                    InterfaceC1480a interfaceC1480aValueAt = sparseArray.valueAt(i15);
                    if (interfaceC1480aValueAt.canProvide()) {
                        interfaceC1480aValueAt.notifyThemeChanged(targetMode, i14);
                    }
                }
            }
            uj();
        }
    }

    @Override // com.android.camera.ActivityBase
    public void gj() {
        int iQj = ActivityBase.qj();
        V9SuspendShutterButton v9SuspendShutterButton = this.f12109d1;
        if (v9SuspendShutterButton != null) {
            v9SuspendShutterButton.setEnableControls(false);
        }
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        if (Wb.f.e("persist.camera.feature.jacoco", 0) != 0) {
            getApplicationContext();
        }
        if (Wb.f.c("camera.feature.cppCoverage", false)) {
            MiCameraAlgo.dumpGcov();
        }
        if (isInMultiWindowMode()) {
            Log.d(this.f12097W0, "onPause start mwm", new Object[0]);
            this.f11991m = true;
            Y.c.f10229c.b = new WeakReference<>(null);
            Log.d(this.f12097W0, "onPause end mwm", new Object[0]);
        } else {
            Lj();
            Sj(false);
        }
        Q3 q32 = this.f11990l0;
        if (q32 != null) {
            Log.d("StreamingController", "onActivityPause: " + q32.f135k, new Object[0]);
        }
        ActivityBase.sj(iQj);
        if (Zh() != 225) {
            L3.l.g().b(L3.a.f4676f0, L3.a.f4673d0, L3.a.f4674e0, L3.a.f4666Y, L3.a.f4712y);
        }
        if (c3593b.u1()) {
            l4.D.b().f23467a = false;
        }
        c3593b.e.getClass();
        H2.g gVar = g.c.f3288a;
        gVar.f();
        Log.d("WatermarkGeocoder", "stopLocationAddressUpdate: stop looping", new Object[0]);
        Disposable disposable = gVar.f3281c;
        if (disposable == null || disposable.isDisposed()) {
            return;
        }
        gVar.f3281c.dispose();
    }

    @Override // com.android.camera.ActivityBase
    @JacocoForceIgnore
    public final void hj() {
        String str = this.f12097W0;
        Log.d(str, "recoverFromCameraError: E", new Object[0]);
        super.hj();
        e0.q qVarF = Z.a.f();
        ac(StartControl.create(qVarF.B(qVarF.f21573r)).setViewConfigType(1).setNeedBlurAnimation(false));
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        int i10 = CameraExitHintDialogFragment.f13999i;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("CameraExitHint");
        Log.d("CameraExitHint", "hideErrorScreen, fragment: " + fragmentFindFragmentByTag, new Object[0]);
        if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof CameraExitHintDialogFragment)) {
            CameraExitHintDialogFragment cameraExitHintDialogFragment = (CameraExitHintDialogFragment) fragmentFindFragmentByTag;
            cameraExitHintDialogFragment.f14000a = -1;
            supportFragmentManager.beginTransaction().remove(cameraExitHintDialogFragment).commitAllowingStateLoss();
        }
        this.f12008u0 = false;
        Log.d(str, "recoverFromCameraError: X", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0023  */
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isStreaming() {
        boolean z4;
        nb.g gVar;
        Q3 q32 = this.f11990l0;
        if (q32 == null) {
            return false;
        }
        synchronized (q32.f128a) {
            try {
            } catch (g.d e4) {
                Log.w("StreamingController", "isStreaming failed", e4);
            }
            if (!q32.f129c || (gVar = q32.d) == null) {
                z4 = false;
            } else if (gVar.e()) {
                z4 = true;
            }
        }
        return z4;
    }

    @Override // com.android.camera.ActivityBase
    public final void jj() {
        int i10 = 1;
        Disposable disposable = this.f12089O1;
        if (disposable != null && !disposable.isDisposed()) {
            LogK.d(this.f12097W0, "onRestart restartActivity mCameraReleaseDisposable dispose");
            this.f12089O1.dispose();
            i iVar = this.f12088N1;
            if (iVar != null) {
                iVar.b = false;
            }
        }
        this.f12089O1 = null;
        L3.l lVarG = L3.l.g();
        if (lVarG.f4747o) {
            Bg.l.u(Schedulers.computation(), new A3.F(lVarG, 6));
        } else {
            LogP.i("PerformanceManager", "not allow traceStart");
        }
        Log.d(this.f12097W0, "onRestart start", new Object[0]);
        Nj(false);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3593b.B()) {
            Cj(!Xi() && C2825a.j(F3.f.T().f2680a.f2662a, F3.k.c().b, F3.f.T().f2680a.f2662a, F3.k.c().b), true);
            this.f12079D1.c(this.f12080E1, CameraSchedulers.sMainThreadScheduler, 5000L);
        }
        Scheduler schedulerSingle = Schedulers.single();
        C0540b3 c0540b3 = this.f12078C1;
        Objects.requireNonNull(c0540b3);
        Bg.l.u(schedulerSingle, new RunnableC0532a0(c0540b3, i10));
        C3290b.I(this);
        Log.d(this.f12097W0, "onRestart end", new Object[0]);
    }

    @Override // com.android.camera.ActivityBase
    public final void kj() {
        Log.d(this.f12097W0, "onResume start", new Object[0]);
        L3.l.g().m(this.f12099X0);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.B()) {
            return;
        }
        if ((getIntent().getFlags() & 67141632) == 0) {
            c3593b.w();
            c3593b.v();
        }
        Cj(false, true);
    }

    @Override // com.android.camera.ActivityBase
    public void lj() {
        int i10 = 1;
        InterfaceC3314j cameraManager = Si().f18266i == null ? null : Si().f18266i.getCameraManager();
        if (this.f12109d1 != null && cameraManager != null && cameraManager.i0()) {
            this.f12109d1.setEnableControls(true);
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        Wb.f.e("persist.camera.feature.jacoco", 0);
        this.f12079D1.a(this.f12080E1);
        Rj();
        L3.l.g().c(this.f12099X0);
        Log.d(this.f12097W0, "onResume end", new Object[0]);
        setVolumeControlStream(3);
        Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC0603o1(this, i10));
        if (c3593b.u1()) {
            l4.D.b().f23467a = true;
        }
        c3593b.e.getClass();
    }

    @Override // com.android.camera.module.K
    @JacocoIgnore(ignore = false, key = "isRemoteOnlineSupported", type = 0)
    public final void mf(String str) {
        if (e2.contains(str) && getSupportFragmentManager().findFragmentByTag(str) == null && !isFinishing()) {
            if ("VideoCastExitDialogFragment".equals(str)) {
                VideoCastExitDialogFragment videoCastExitDialogFragment = new VideoCastExitDialogFragment();
                videoCastExitDialogFragment.setStyle(2, R.style.h4v);
                getSupportFragmentManager().beginTransaction().add(videoCastExitDialogFragment, "VideoCastExitDialogFragment").commitAllowingStateLoss();
            } else if ("RemoteOnlineExitDialogFragment".equals(str)) {
                RemoteOnlineExitDialogFragment remoteOnlineExitDialogFragment = new RemoteOnlineExitDialogFragment();
                remoteOnlineExitDialogFragment.setStyle(2, R.style.h4v);
                getSupportFragmentManager().beginTransaction().add(remoteOnlineExitDialogFragment, "RemoteOnlineExitDialogFragment").commitAllowingStateLoss();
            } else if ("RemoteOnlineTipsDialogFragment".equals(str)) {
                RemoteOnlineTipsDialogFragment remoteOnlineTipsDialogFragment = new RemoteOnlineTipsDialogFragment();
                remoteOnlineTipsDialogFragment.setStyle(2, R.style.h4v);
                getSupportFragmentManager().beginTransaction().add(remoteOnlineTipsDialogFragment, "RemoteOnlineTipsDialogFragment").commitAllowingStateLoss();
            }
        }
    }

    @Override // com.android.camera.ActivityBase, com.android.camera.module.K, com.android.camera.ui.d0
    public final void n() {
        super.n();
        if (Zh() == 225 || Zh() == 229) {
            Bg.l.u(CameraSchedulers.sMainThreadScheduler, new I0(0));
        }
    }

    @Override // com.android.camera.module.K
    @JacocoForceIgnore
    public final boolean na() {
        int iZh;
        boolean z4 = Z.a.f().f21568m;
        if (z4 || this.f11991m) {
            String str = this.f12097W0;
            StringBuilder sbH = P.h("retryOnceIfCameraError, retried: ", ", activityPaused: ", z4);
            sbH.append(this.f11991m);
            Log.w(str, sbH.toString(), new Object[0]);
            return false;
        }
        if (Zh() == 160) {
            e0.q qVarF = Z.a.f();
            iZh = qVarF.B(qVarF.f21573r);
        } else {
            iZh = Zh();
        }
        Log.e(this.f12097W0, "onCameraException: retry1", new Object[0]);
        Z.a.f().f21568m = true;
        this.f12008u0 = false;
        this.f12015y0.post(new F0(this, iZh, 1));
        return true;
    }

    @Override // com.android.camera.module.K
    public final void notifyDataChanged(int i10, int i11) {
        SparseArray<InterfaceC1480a> sparseArray = Ej().f5056a;
        if (sparseArray.size() > 0) {
            for (int i12 = 0; i12 < sparseArray.size(); i12++) {
                InterfaceC1480a interfaceC1480aValueAt = sparseArray.valueAt(i12);
                if (interfaceC1480aValueAt.canProvide()) {
                    interfaceC1480aValueAt.notifyDataChanged(i10, i11);
                }
            }
        }
    }

    @Override // com.android.camera.ActivityBase, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        Log.d(this.f12097W0, B2.e(i10, i11, "onActivityResult requestCode= ", ",  resultCode= "), new Object[0]);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        LogU.i(this.f12097W0, "onBackPressed");
        if (Si().f18266i == null || !Si().f18266i.getUserEventMgr().onBackPressed()) {
            if (C2802g.d()) {
                moveTaskToBack(true);
            } else {
                super.onBackPressed();
            }
        }
    }

    @Override // com.android.camera.ActivityBase, miuix.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Log.d(this.f12097W0, "onConfigurationChanged " + configuration, new Object[0]);
    }

    @Override // Q1.d.InterfaceC0089d
    public final void onFoldStateChange(int i10, int i11, boolean z4) {
        StringBuilder sbB = C0589l2.b(i10, i11, "onFoldStateChange(): state = ", " preState = ", " baseStateChange = ");
        sbB.append(z4);
        sbB.append(" isAppForeground = ");
        sbB.append(Fj());
        Log.d(this.f12097W0, sbB.toString(), new Object[0]);
        if (Z.a.f().f21572q && Fj() && i10 == 0 && i11 != -1 && !z4) {
            setShowWhenLocked(false);
            finish();
        }
    }

    @Override // android.app.Activity
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        LogU.i(this.f12097W0, "onGenericMotionEvent: event action" + motionEvent.getAction());
        return (this.f11991m || Si().f18266i == null || !Zi() || !Si().f18266i.getCameraManager().i0()) ? super.onGenericMotionEvent(motionEvent) : ((Boolean) g.a.f8386a.d(InterfaceC1104x0.class).map(new C0613q1(motionEvent, 0)).orElse(Boolean.FALSE)).booleanValue() || super.onGenericMotionEvent(motionEvent);
    }

    @Override // com.android.camera.ActivityBase, miuix.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    @JacocoForceIgnore
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        int i11 = 0;
        if (this.f11991m || Si().f18266i == null) {
            return super.onKeyDown(i10, keyEvent);
        }
        LogU.i(this.f12097W0, "onKeyDown: keycode " + i10);
        if (C3299k.c() && GalleryContainerManager.d().f()) {
            return super.onKeyDown(i10, keyEvent);
        }
        if (i10 == 193 && !Ae.b.o(keyEvent)) {
            Log.d(this.f12097W0, K2.j.g(i10, "onKeyDown: keyCode : ", " is not XiaomiStylus"), new Object[0]);
            return true;
        }
        if (keyEvent.getRepeatCount() == 0 && (i10 == 66 || i10 == 27 || i10 == 88 || i10 == 87 || i10 == 24 || i10 == 25)) {
            if (this.f12103Z0 != 0 && keyEvent.getEventTime() < this.f12103Z0) {
                this.f12105a1 = i10;
                this.f12103Z0 = 0L;
                return true;
            }
            if (this.f12103Z0 != 0 && !o.y(false).equals(getString(R.string.gcc)) && !this.f12126w1.d.contains(Ae.b.j(keyEvent.getDevice()))) {
                boolean zT = Jg.i.t(keyEvent.getEventTime(), this.f12101Y0, 250L);
                boolean z4 = this.f12103Z0 > this.f12101Y0;
                if (!zT || z4) {
                    Log.i(this.f12097W0, "isFromOneShotKeyPressed: lastUpTIme " + this.f12101Y0 + " | eventTime " + keyEvent.getEventTime() + " isKeyEventOrderWrong: " + z4, new Object[0]);
                    Log.d(this.f12097W0, C0644w3.i("onKeyDown: isFromOneShotKeyPressed and return! keyCode is ", i10), new Object[0]);
                    this.f12105a1 = i10;
                    this.f12103Z0 = 0L;
                    return true;
                }
            }
            this.f12105a1 = -1;
            this.f12103Z0 = keyEvent.getEventTime();
        } else if (keyEvent.getRepeatCount() > 0 && i10 == this.f12105a1) {
            this.f12105a1 = -1;
        }
        if (Zi() && Si().f18266i.getCameraManager().i0()) {
            if (i10 == 27) {
                boolean z7 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.L0() && Si().f18266i.getModuleIndex() != 228 && ((e0.p) Z.a.f().v(e0.p.class)).f21556f.contains(228)) {
                    Log.d(this.f12097W0, "switch mode by polaroid device.", new Object[0]);
                    InterfaceC1108z0.impl().ifPresent(new C0563g1(i11));
                    return true;
                }
            }
            return Si().f18266i.getUserEventMgr().onKeyDown(i10, keyEvent) || super.onKeyDown(i10, keyEvent);
        }
        if (i10 == 24 || i10 == 25 || i10 == 27 || i10 == 66 || i10 == 80 || i10 == 87 || i10 == 88) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    @JacocoForceIgnore
    public final boolean onKeyUp(final int i10, final KeyEvent keyEvent) {
        if (this.f11991m) {
            return super.onKeyUp(i10, keyEvent);
        }
        if (C3299k.c() && GalleryContainerManager.d().f()) {
            return super.onKeyUp(i10, keyEvent);
        }
        if (i10 == 4 && (!keyEvent.isTracking() || keyEvent.isCanceled())) {
            Log.d(this.f12097W0, "onKeyUp: keyCode KeyEvent.KEYCODE_BACK is not isTracking or isCanceled", new Object[0]);
            return false;
        }
        if (i10 == 193 && !Ae.b.o(keyEvent)) {
            Log.d(this.f12097W0, K2.j.g(i10, "onKeyUp: keyCode : ", " is not XiaomiStylus"), new Object[0]);
            return true;
        }
        if (i10 == this.f12105a1) {
            this.f12101Y0 = 0L;
            this.f12105a1 = -1;
            Log.d(this.f12097W0, C0644w3.i("onKeyUp: key is lastIgnore key   keyCode : ", i10), new Object[0]);
            return true;
        }
        this.f12101Y0 = keyEvent.getEventTime();
        LogU.i(this.f12097W0, "onKeyUp: mLastKeyUpEventTime " + this.f12101Y0 + " keyCode : " + i10);
        if (i10 != 82 || C2802g.e() || Zh() == 160) {
            return ((Boolean) Si().c().map(new C0630u(1)).map(new Function() { // from class: A.u1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    AtomicBoolean atomicBoolean = Camera.f12073b2;
                    return Boolean.valueOf(((InterfaceC3313i) obj).onKeyUp(i10, keyEvent));
                }
            }).orElse(Boolean.FALSE)).booleanValue() || super.onKeyUp(i10, keyEvent);
        }
        Z6();
        return true;
    }

    @Override // com.android.camera.ActivityBase, com.android.camera.display.manager.CamLayoutManager.a
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final void onLayoutChange(k3.g gVar, k3.g gVar2) {
        super.onLayoutChange(gVar, gVar2);
        if (Ej().b() && !gVar.e(gVar2)) {
            M.g gVarEj = Ej();
            int i10 = 0;
            while (true) {
                SparseArray<k3.j> sparseArray = gVarEj.b;
                if (i10 >= sparseArray.size()) {
                    break;
                }
                k3.j jVarValueAt = sparseArray.valueAt(i10);
                if (jVarValueAt.canProvide()) {
                    jVarValueAt.onLayoutChange(gVar, gVar2);
                }
                i10++;
            }
            uj();
        }
        ck();
        ProximitySensorLock proximitySensorLock = this.f12113h1;
        if (proximitySensorLock != null) {
            proximitySensorLock.b();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        Log.d(this.f12097W0, "onLowMemory is called，system may be lowMemory", new Object[0]);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @JacocoIgnore(ignore = false, key = "supportMultiWindow", type = 0)
    public final void onMultiWindowModeChanged(boolean z4) {
        super.onMultiWindowModeChanged(z4);
        Log.d(this.f12097W0, "onMultiWindowModeChanged " + z4 + ", configuration = " + getResources().getConfiguration(), new Object[0]);
        if (!r5.c.f(this) && !isFinishing()) {
            finish();
        } else {
            if (z4) {
                return;
            }
            C3593b.C0436b.f29857a.e.getClass();
        }
    }

    @Override // com.android.camera.ActivityBase, androidx.view.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        Log.i(this.f12097W0, "onNewIntent start, intent-> " + intent, new Object[0]);
        Intent intent2 = getIntent();
        setIntent(intent);
        super.onNewIntent(intent);
        if (C1116f.n(intent) && C1116f.n(getIntent())) {
            Log.d(this.f12097W0, "onNewIntent: setShowWhenLocked:true", new Object[0]);
            setShowWhenLocked(true);
        }
        if (Zb().i()) {
            dk();
        }
        C1116f c1116fZb = Zb();
        c1116fZb.f10117a = null;
        c1116fZb.b = null;
        c1116fZb.f10118c = null;
        this.f12114i1 = false;
        Zb().x(intent);
        C1116f c1116fZb2 = Zb();
        c1116fZb2.getClass();
        c1116fZb2.b = getReferrer();
        if (!TextUtils.equals(intent2.getAction(), intent.getAction()) || !TextUtils.equals(intent2.getStringExtra("com.android.systemui.camera_launch_source"), intent.getStringExtra("com.android.systemui.camera_launch_source")) || C0638v2.c(intent2) != C0638v2.c(intent)) {
            M9.d dVarD = Si().d();
            dVarD.b = dVarD.f5201a;
            dVarD.f5201a = M9.c.f5193a;
            if (this.f11987k) {
                Log.w(this.f12097W0, "Action changed, reset module switching state!", new Object[0]);
                this.f11987k = false;
            }
        }
        Log.d(this.f12097W0, "onNewIntent end", new Object[0]);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        L3.l.g().b(L3.a.f4673d0, L3.a.f4676f0, L3.a.f4674e0);
        N3.b bVar = this.f12111f1;
        if (bVar != null && bVar.r9()) {
            this.f12111f1.onRequestPermissionsResult(i10, strArr, iArr);
            return;
        }
        String str = this.f12097W0;
        if (i10 == 101) {
            if (strArr.length == 0 && iArr.length == 0) {
                Log.w(str, "ignore this onRequestPermissionsResult callback", new Object[0]);
                return;
            }
            o.u0(false);
            ArrayList arrayList = N3.d.f5600a;
            if (strArr.length < 1) {
                return;
            }
            for (String str2 : strArr) {
                if (N3.d.b.contains(str2)) {
                    boolean zI = N3.d.i(strArr, iArr);
                    LogU.i(str, "onRequestPermissionsResult: is location granted = " + zI);
                    o.F0(zI);
                    j1.impl().ifPresent(new Y1(0, strArr, iArr));
                    return;
                }
            }
            return;
        }
        if (i10 != 102 || strArr.length == 0 || iArr.length == 0) {
            return;
        }
        ArrayList arrayList2 = N3.d.f5600a;
        HashMap map = new HashMap();
        map.put("android.permission.CAMERA", 0);
        map.put("android.permission.RECORD_AUDIO", 0);
        if (Build.VERSION.SDK_INT >= 33) {
            map.put("android.permission.READ_MEDIA_IMAGES", 0);
            map.put("android.permission.READ_MEDIA_AUDIO", 0);
            map.put("android.permission.READ_MEDIA_VIDEO", 0);
        } else {
            map.put("android.permission.WRITE_EXTERNAL_STORAGE", 0);
        }
        for (int i11 = 0; i11 < strArr.length; i11++) {
            map.put(strArr[i11], Integer.valueOf(iArr[i11]));
        }
        if (Build.VERSION.SDK_INT < 33 ? !(((Integer) map.get("android.permission.CAMERA")).intValue() == 0 && ((Integer) map.get("android.permission.RECORD_AUDIO")).intValue() == 0 && ((Integer) map.get("android.permission.WRITE_EXTERNAL_STORAGE")).intValue() == 0) : !(((Integer) map.get("android.permission.CAMERA")).intValue() == 0 && ((Integer) map.get("android.permission.RECORD_AUDIO")).intValue() == 0 && ((Integer) map.get("android.permission.READ_MEDIA_IMAGES")).intValue() == 0 && ((Integer) map.get("android.permission.READ_MEDIA_VIDEO")).intValue() == 0 && ((Integer) map.get("android.permission.READ_MEDIA_AUDIO")).intValue() == 0)) {
            if (!N3.d.o(this, i10)) {
                Pj(true);
                return;
            }
            Log.w(str, "onRequestPermissionsResult: permission is denied, " + Arrays.toString(strArr) + Arrays.toString(iArr), new Object[0]);
            finish();
            return;
        }
        if (N3.d.j(strArr)) {
            F3.f.T().v(true);
            Log.d(str, "has camera permissions, retry init Camera2DataContainer", new Object[0]);
        }
        Mj();
        if (N3.d.j(strArr)) {
            ac(this.f12120p1);
        } else {
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0637v1(this, 0));
        }
        if (!o.c0(this.f12010w) || N3.d.c()) {
            return;
        }
        Qj();
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onSaveInstanceState(Bundle bundle) {
        Log.d(this.f12097W0, "onSaveInstanceState", new Object[0]);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (!Zi() || view.getId() != R.id.preview_surface_layout) {
            return false;
        }
        boolean zContains = new RectF(Si().f18266i.getModuleState().h()).contains(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getActionMasked() == 0 && !zContains) {
            w0.b(this).f17088j = false;
            Log.d("CameraGestureRecognizer", "setScaleDetectorEnable: false", new Object[0]);
            this.f12115j1 = true;
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            w0.b(this).f17088j = true;
            Log.d("CameraGestureRecognizer", "setScaleDetectorEnable: true", new Object[0]);
            this.f12115j1 = false;
        }
        if (this.f12115j1) {
            w0.b(this).d(motionEvent);
        }
        Log.d(this.f12097W0, "onTouchEvent: getPointerCount " + motionEvent.getPointerCount() + " | action = " + motionEvent.getAction() + " | mCatchUnTapableEvent " + this.f12115j1, new Object[0]);
        return this.f12115j1;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Log.v(this.f12097W0, C0644w3.i("onTrimMemory: level=", i10));
        C0570h3.b = i10;
        C2844b c2844b = C2844b.a.f23291a;
        c2844b.getClass();
        Log.d("ByteArrayPool", "trimMemory E: level=" + i10, new Object[0]);
        if (i10 >= 40) {
            c2844b.a();
        } else if (i10 >= 20) {
            C2843a c2843a = c2844b.f23290a;
            c2843a.trimToSize(c2843a.maxSize() / 2);
        }
        Log.d("ByteArrayPool", "trimMemory X", new Object[0]);
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        super.onUserInteraction();
        Log.d(this.f12097W0, "onUserInteraction", new Object[0]);
        AutoLockManager.a().b();
        Si().c().map(new C0630u(1)).ifPresent(new C0622s1(0));
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z4) {
        Object obj;
        int i10 = 0;
        boolean zN = C1116f.n(Zb().f10117a);
        LogK.i(this.f12097W0, "onWindowFocusChanged: hasFocus=" + z4 + ", isLockScreenLaunch=" + zN);
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.e.getClass();
        super.onWindowFocusChanged(z4);
        AbstractC0984a abstractC0984aR = Si().f18266i != null ? Si().f18266i.getCameraManager().r() : null;
        boolean zQ = abstractC0984aR != null ? abstractC0984aR.Q() : true;
        LogK.i(this.f12097W0, "camera2Proxy=" + abstractC0984aR + "; isCameraDisconnected=" + zQ);
        if (isInMultiWindowMode() && z4 && zQ) {
            Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0538b1(this, i10));
        }
        if (Zb().c() && !Zb().o()) {
            RunnableC0588l1 runnableC0588l1 = this.f12098W1;
            ActivityBase.c cVar = this.f12015y0;
            if (!z4 || cVar.hasCallbacks(runnableC0588l1)) {
                cVar.removeCallbacks(runnableC0588l1);
            } else {
                cVar.postDelayed(runnableC0588l1, 300L);
            }
        }
        if (!InterfaceC1070g.impl().isPresent()) {
            if (Si().f18266i != null) {
                Si().f18266i.onWindowFocusChanged(z4);
            }
            F2 f22 = F2.a.f36a;
            f22.getClass();
            if (c3593b.a()) {
                Log.v("CameraBrightness", "onWindowFocusChanged hasFocus=" + z4);
                if ((!f22.d || !z4) && f22.b == z4) {
                    f22.b = true ^ z4;
                    f22.a();
                }
            }
        }
        CameraMainViewModel cameraMainViewModelSi = Si();
        cameraMainViewModelSi.getClass();
        if (c3593b.e.n4() && Build.VERSION.SDK_INT >= 34 && (obj = ((C0639v3) cameraMainViewModelSi.b.getValue()).f413a) != null) {
            int i11 = z4 ? 257 : 256;
            try {
                LogP.i("PalmRejectHelper", "[E] setTouchMode: touchId0 mode:25 value" + i11);
                Class<?> cls = obj.getClass();
                Class cls2 = Integer.TYPE;
                LogP.i("PalmRejectHelper", "[X] setTouchMode: result = " + ((Boolean) Ci.a.f(cls, obj, "setTouchMode", new Class[]{cls2, cls2, cls2}, 0, 25, Integer.valueOf(i11))).booleanValue());
            } catch (Exception e4) {
                Log.e("PalmRejectHelper", e4.toString(), new Object[0]);
            }
        }
        if (!z4 || Si().f18266i == null) {
            return;
        }
        Si().f18266i.checkActivityOrientation();
    }

    @Override // com.android.camera.ActivityBase
    public void pj() {
        Log.d(this.f12097W0, "onStart start", new Object[0]);
        boolean z4 = true;
        this.f11989l = true;
        super.pj();
        if (Ej().b()) {
            M.g gVarEj = Ej();
            gVarEj.f5057c.set(true);
            gVarEj.f5062j = 0;
            gVarEj.d.set(true);
        }
        Q3 q32 = this.f11990l0;
        if (q32 != null) {
            Log.d("StreamingController", "onActivityStart: " + q32.f135k, new Object[0]);
            ActivityBase activityBase = q32.f134j;
            Intent intent = activityBase.getIntent();
            if (C1116f.k(intent) || C1116f.u(intent)) {
                q32.f132h = intent.getIntExtra("device_id", -1);
                Log.d("StreamingController", "onActivityStart: remote device id = " + q32.f132h, new Object[0]);
                if (!C1116f.u(intent)) {
                    z4 = false;
                } else if (q32.b == null) {
                    q32.b = new P3(q32);
                    activityBase.registerReceiver(q32.b, new IntentFilter("com.xiaomi.camera.videocast.action.DISMISS_ACTIVITIES"), C2796a.d());
                }
                q32.g(z4);
            }
        }
        Configuration configuration = getResources().getConfiguration();
        String str = this.f12097W0;
        StringBuilder sb2 = new StringBuilder("onStart end, ds= ");
        boolean z7 = C3593b.f29847h;
        sb2.append(C3593b.C0436b.f29857a.o0());
        sb2.append("\noriginal density = ");
        sb2.append(miuix.autodensity.e.c().b());
        sb2.append(" original default density = ");
        miuix.autodensity.h hVarA = miuix.autodensity.e.c().a();
        sb2.append(hVarA == null ? 160 : hVarA.f25604f);
        sb2.append(" dynamic density = ");
        sb2.append(getResources().getDisplayMetrics().densityDpi);
        sb2.append("\noriginal smallest width = ");
        sb2.append(configuration.smallestScreenWidthDp);
        sb2.append(" dynamic smallest width = ");
        float f10 = getResources().getDisplayMetrics().density;
        Point point = new Point();
        Ih.o.b(this, point);
        int i10 = (int) ((point.x / f10) + 0.5f);
        point.x = i10;
        point.y = (int) ((point.y / f10) + 0.5f);
        sb2.append(i10);
        sb2.append("\nconfiguration = ");
        sb2.append(configuration);
        Log.d(str, sb2.toString(), new Object[0]);
        C3294f.f28110p = (miuix.autodensity.e.c().a() != null ? r9.f25604f : 160) / miuix.autodensity.e.c().b();
    }

    @Override // S3.a
    public final void registerProtocol() {
        int iHashCode = hashCode();
        S3.g gVar = S3.g.d;
        if (gVar != null) {
            gVar.b.clear();
            S3.g.d = null;
        }
        S3.g gVar2 = g.a.f8386a;
        S3.g.d = gVar2;
        gVar2.f8384a = iHashCode;
        Q2.f127a = hashCode();
        z3.b bVar = new z3.b(this);
        this.f12116k1 = bVar;
        bVar.e(InterfaceC1072h.class, E0.class, InterfaceC1104x0.class, D.class, InterfaceC2632a.class, V3.K0.class);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3594c.c()) {
            Q1.e.c().f7980a.c(this);
        }
        c3593b.A0();
        if (C2792a.d()) {
            this.f12116k1.e(S3.e.class);
        }
        if (c3593b.N0()) {
            this.f12116k1.e(V3.U0.class);
        }
        if (c3593b.e.f4()) {
            this.f12116k1.e(V3.L0.class);
        }
        if (C3593b.G()) {
            this.f12116k1.e(M0.class);
        }
        e0.q qVarF = Z.a.f();
        r.a.f21581a.g(Zb(), false, true, false);
        ac(StartControl.create(qVarF.B(qVarF.f21573r)).setResetType(qVarF.S() ? 4 : 2));
        this.f12126w1.registerProtocol();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    @Override // com.android.camera.ActivityBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void rj() {
        C0583k1 c0583k1;
        V3.L0 l0A;
        int i10 = 0;
        if (isInMultiWindowMode()) {
            Lj();
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.f4() && (l0A = V3.L0.a()) != null) {
            if (C3299k.c()) {
                DualScreenManager.e.a();
                if (DualScreenManager.d(this)) {
                    l0A.cancel();
                }
            }
        }
        Log.d(this.f12097W0, "onStop start", new Object[0]);
        int iQj = ActivityBase.qj();
        super.rj();
        L3.l lVarG = L3.l.g();
        L3.a aVar = L3.a.f4645B0;
        lVarG.n(aVar);
        if (lVarG.f4747o) {
            Bg.l.u(Schedulers.computation(), new W2(lVarG, 4));
        } else {
            LogP.i("PerformanceManager", "not allow traceStop");
        }
        G(false);
        Log.d(this.f12097W0, "removeNewBie = null", new Object[0]);
        getSupportFragmentManager().beginTransaction().commitAllowingStateLoss();
        this.f12013x0 = false;
        this.f11993n = true;
        this.f11989l = false;
        Sj(false);
        Fb().f();
        Bg.l.u(CameraSchedulers.sCameraSetupScheduler, new RunnableC0603o1(this, i10));
        Z.a.f().V();
        this.f11987k = false;
        F2.a.f36a.d = true;
        if (!this.f12094T1) {
            g.a.f8386a.d(V3.U0.class).ifPresent(new C0617r1(i10));
        }
        if (Ej().b()) {
            M.g gVarEj = Ej();
            gVarEj.f5057c.set(false);
            C1113c.a(new Animator[]{gVarEj.f5059g}, Yb.d.f10301a);
            gVarEj.f5059g = null;
        }
        if (!this.f11952A0) {
            sf(Si().f18266i, true);
        }
        A a10 = this.f12079D1;
        if (a10 != null && (c0583k1 = this.f12080E1) != null) {
            a10.a(c0583k1);
        }
        C0540b3 c0540b3 = this.f12078C1;
        c0540b3.e = Bg.l.v(Schedulers.single(), c0540b3.f266h, WorkRequest.MIN_BACKOFF_MILLIS);
        if (!h8() && !E6() && !aj()) {
            g4.c.a();
        }
        if (C3593b.G()) {
            F0.g.c().getClass();
        }
        if (C3299k.c() && !this.f12093S1) {
            Log.d(this.f12097W0, "the main screen presentation stop", new Object[0]);
            DualScreenManager dualScreenManagerA = DualScreenManager.e.a();
            if (DualScreenManager.d(this)) {
                Log.d("DualScreenManager", "the second screen presentation stop", new Object[0]);
                dualScreenManagerA.l(this);
                DualScreenManager.j(C2799d.a(), true);
            } else if (!DualScreenManager.d(this)) {
                Log.d("DualScreenManager", "the main screen presentation stop", new Object[0]);
                DualScreenManager.j(0, true);
            }
        }
        Q3 q32 = this.f11990l0;
        if (q32 != null) {
            Log.d("StreamingController", "onActivityStop: " + q32.f135k, new Object[0]);
            ActivityBase activityBase = q32.f134j;
            Intent intent = activityBase.getIntent();
            if (C1116f.k(intent) || C1116f.u(intent)) {
                Log.d("StreamingController", "onActivityStop: remote device id = " + q32.f132h, new Object[0]);
                if (C1116f.u(intent)) {
                    P3 p32 = q32.b;
                    if (p32 != null) {
                        activityBase.unregisterReceiver(p32);
                        q32.b = null;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putInt("device_id", q32.f132h);
                    String str = VideoCastService.f18592l;
                    Intent intent2 = new Intent(activityBase, (Class<?>) VideoCastService.class);
                    intent2.setAction("com.xiaomi.camera.videocast.action.DISCONNET");
                    intent2.putExtra("args", bundle);
                    activityBase.startForegroundService(intent2);
                }
                q32.f132h = -1;
                q32.h();
                q32.c();
                if (!activityBase.isFinishing()) {
                    activityBase.finish();
                }
            }
        }
        ActivityBase.sj(iQj);
        if (this.f12128y1 != null) {
            this.f12128y1 = null;
        }
        Disposable disposable = Tb.j.f8534a;
        if (disposable != null) {
            disposable.dispose();
        }
        UpdateDialogFragment updateDialogFragment = Tb.j.b;
        if (updateDialogFragment != null) {
            LinkedList<UpdateDialogFragment.a> linkedList = updateDialogFragment.b;
            if (linkedList.size() > 0) {
                linkedList.clear();
            }
            updateDialogFragment.Ma();
        }
        if (c3593b.y0() && !MIVICaptureManager.hasParallelTaskData()) {
            N9.f.f();
        }
        Log.d(this.f12097W0, "onStop end", new Object[0]);
        Zj();
        lVarG.p(aVar);
        synchronized (lVarG.f4738f) {
            lVarG.b.clear();
        }
        M9.d dVarD = Si().d();
        if (C1116f.n(Zb().f10117a)) {
            if (this.f12011w0 || !Gj()) {
                boolean zIsChangingConfigurations = isChangingConfigurations();
                Log.d(this.f12097W0, "onStop: clearFlag --> FLAG_TURN_SCREEN_ON and isChangingConfigurations is " + zIsChangingConfigurations + ", jumpFlag is " + dVarD, new Object[0]);
                setTurnScreenOn(false);
                if (dVarD.f5201a == M9.c.f5193a && !zIsChangingConfigurations) {
                    boolean zIsStreaming = isStreaming();
                    Log.d(this.f12097W0, O.b("onStop: isStreaming = ", zIsStreaming), new Object[0]);
                    if (zIsStreaming || Gj()) {
                        return;
                    }
                    finish();
                }
            }
        }
    }

    @Override // com.android.camera.module.K
    public final void setClickEnable(boolean z4) {
        Ej().e(z4);
    }

    @Override // com.android.camera.module.K
    public final void sf(J j10, boolean z4) {
        synchronized (this.f11953B0) {
            try {
                if (!this.f11993n) {
                    this.f11952A0 = false;
                    Log.d(this.f12097W0, "releaseAll: isActivityStopped: " + this.f11993n, new Object[0]);
                    return;
                }
                boolean zIsFinishing = isFinishing();
                String str = this.f12097W0;
                StringBuilder sbH = P.h("releaseAll: releaseDevice = ", ", isCurrentModuleAlive = ", z4);
                sbH.append(Zi());
                sbH.append(", isFinishing = ");
                sbH.append(zIsFinishing);
                Log.d(str, sbH.toString(), new Object[0]);
                this.f11952A0 = false;
                if (j10 != null) {
                    j10.setDeparted();
                }
                if (this.f12088N1 == null) {
                    Log.d(this.f12097W0, "mCameraReleaseRunnable null recreate", new Object[0]);
                    this.f12088N1 = new i(new WeakReference(this), new WeakReference(j10));
                }
                i iVar = this.f12088N1;
                iVar.b = z4;
                Scheduler scheduler = CameraSchedulers.sCameraSetupScheduler;
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.e.getClass();
                this.f12089O1 = Bg.l.v(scheduler, iVar, 20);
                this.f12116k1.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        z3.b bVar = this.f12116k1;
        if (bVar != null) {
            bVar.b(bVar.b);
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c()) {
            Q1.e.c().f7980a.d(this);
        }
        Oj();
        C2627c c2627c = this.f12126w1;
        if (c2627c != null) {
            c2627c.unRegisterProtocol();
        }
    }

    @Override // com.android.camera.module.K
    public final void v2() {
        this.f12114i1 = true;
    }

    @Override // com.android.camera.ActivityBase, com.android.camera.display.manager.b.InterfaceC0204b
    @JacocoIgnore(ignore = false, key = "isFoldingPhone", type = 0)
    public final void vb(k3.g gVar, Rect rect, float f10, k3.o oVar) {
        super.vb(gVar, rect, f10, oVar);
        if (!Ej().b()) {
            return;
        }
        M.g gVarEj = Ej();
        int i10 = 0;
        while (true) {
            SparseArray<k3.j> sparseArray = gVarEj.b;
            if (i10 >= sparseArray.size()) {
                return;
            }
            k3.j jVarValueAt = sparseArray.valueAt(i10);
            if (jVarValueAt.canProvide()) {
                jVarValueAt.notifyPreviewRectChange(gVar, rect, f10, oVar);
            }
            i10++;
        }
    }

    @Override // com.android.camera.ActivityBase
    @JacocoForceIgnore
    public final void xj(int i10) {
        V3.B bA = V3.B.a();
        String str = this.f12097W0;
        if (bA == null) {
            Log.w(str, "onThermalNotification config is null", new Object[0]);
            this.f12129z1 = true;
        } else {
            try {
                this.f12129z1 = bA.f0(i10);
            } catch (Exception e4) {
                Log.w(str, "onThermalNotification error", e4);
            }
        }
    }

    @Override // com.android.camera.module.K
    public final SensorStateManager zh() {
        return this.e;
    }
}
