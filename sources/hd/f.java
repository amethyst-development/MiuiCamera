package hd;

import A.C0542c0;
import A.C0594m2;
import A.E2;
import A.J2;
import A.N2;
import A.O;
import A.RunnableC0532a0;
import A.RunnableC0541c;
import A.RunnableC0633u2;
import A.RunnableC0640w;
import A.S;
import A.ThreadFactoryC0575i3;
import A3.B2;
import Ib.g;
import Ib.i;
import Q0.j;
import Q0.p;
import S3.g;
import Tc.t;
import Tc.v;
import V3.B;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1075i0;
import V3.c1;
import V3.e1;
import Xb.C1115e;
import ae.C1181a;
import android.graphics.Bitmap;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.media.Image;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.data.s;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.camera.FUCameraConstants;
import com.faceunity.core.camera.enumeration.FUCameraFacingEnum;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUCoordinate3DData;
import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.entity.FURenderOutputData;
import com.faceunity.core.enumeration.FUAITypeEnum;
import com.faceunity.core.enumeration.FUExternalInputEnum;
import com.faceunity.core.enumeration.FUInputBufferEnum;
import com.faceunity.core.enumeration.FUInputTextureEnum;
import com.faceunity.core.enumeration.FUTransformMatrixEnum;
import com.faceunity.core.faceunity.FUAIKit;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.faceunity.FURenderManager;
import com.faceunity.core.faceunity.FUSceneKit;
import com.faceunity.fuauth_helper.FUAuth;
import com.faceunity.pta_server.fuPTAServer;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.search.k;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.common.bean.MimojiBgItem;
import com.xiaomi.mimoji.common.bean.MimojiFilterItem;
import com.xiaomi.mimoji.common.bean.MimojiItem;
import ed.C2267a;
import f0.C2309k;
import f0.u0;
import f6.C2336a;
import f6.C2341f;
import f6.InterfaceC2342g;
import hf.C2712j;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import o5.C3090f;
import qd.C3192a;
import s0.C3290b;
import s0.C3294f;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import w7.C3593b;
import xd.C3635a;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Yc.b, id.d {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final boolean f22434u0 = Wb.f.c("camera.debug.processor.face", true);

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final boolean f22435v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final float[] f22436w0;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final AtomicBoolean f22439Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final AtomicInteger f22440Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final AtomicInteger f22442a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f22443b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f22444c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f22445c0;
    public byte[] d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public double f22446d0;
    public FURenderInputData e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public nd.e f22447e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f22449f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f22451g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[][] f22452h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f22453h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22454i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f22455i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22456j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f22457j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22458k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public C2309k f22459k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C3090f f22460l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f22461l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f22463m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final WeakReference<ActivityBase> f22464n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f22465n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p f22466o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final float[] f22467o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C3192a f22468p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f22469p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f22471q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public nd.f f22472r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f22473r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final v f22474s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public a f22475s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Handler f22476t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final b f22477t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f22478u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FURenderInputData.FURenderConfig f22479w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f22480x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f22481y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q0.e f22441a = new Q0.e();
    public final Object b = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f22448f = new j();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ExecutorService f22450g = Executors.newCachedThreadPool(new ThreadFactoryC0575i3("MIMOJI_MimojiFu2ControlImpl", 5));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float[] f22462m = new float[16];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final FUAIKit f22470q = FUAIKit.getInstance();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final AtomicBoolean f22437V = new AtomicBoolean(false);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final AtomicBoolean f22438W = new AtomicBoolean(true);

    public class a {
        public a() {
        }
    }

    public class b implements Runnable {
        @Override // java.lang.Runnable
        @JacocoForceIgnore
        public final void run() {
            InterfaceC1064d.impl().ifPresent(new g5.c(2));
        }
    }

    static {
        Wb.f.c("camera.debug.processor.body", false);
        f22435v0 = Wb.f.c("camera.debug.processor.finger", false);
        f22436w0 = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public f(ActivityBase activityBase) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f22439Y = atomicBoolean;
        this.f22440Z = new AtomicInteger(0);
        this.f22442a0 = new AtomicInteger(0);
        this.f22451g0 = true;
        this.f22467o0 = new float[4];
        this.f22469p0 = false;
        this.f22475s0 = new a();
        this.f22477t0 = new b();
        this.f22464n = new WeakReference<>(activityBase);
        this.f22460l = activityBase.f11988k0;
        this.f22476t = new Handler(Looper.getMainLooper());
        v vVar = (v) Z.a.d().a(v.class);
        this.f22474s = vVar;
        this.f22479w = new FURenderInputData.FURenderConfig(FUExternalInputEnum.EXTERNAL_INPUT_TYPE_CAMERA);
        this.f22468p = new C3192a();
        synchronized (vVar) {
            vVar.d = true;
        }
        vVar.f8603a = false;
        atomicBoolean.set(false);
        HashMap<String, Integer> map = t.f8600p;
        Integer numValueOf = Integer.valueOf(R.string.fus);
        map.put("close_state", numValueOf);
        Integer numValueOf2 = Integer.valueOf(R.string.ful);
        map.put("add_state", numValueOf2);
        C0594m2.l(R.string.fuq, map, "cyberpunk_human", R.string.fx0, "spacesuit_human");
        C0594m2.l(R.string.fw6, map, "hanbok_F_human", R.string.fw8, "hanbok_M_human");
        C0594m2.l(R.string.fws, map, "redhat_human", R.string.fty, "black_human");
        C0594m2.l(R.string.fx_, map, "yellowhat_human", R.string.fwo, "punk_human");
        C0594m2.l(R.string.fx9, map, "cartoon_chaiquan", R.string.fwq, "cartoon_tuzi");
        C0594m2.l(R.string.fu3, map, "cartoon_xiaomao", R.string.fth, "cartoon_xiaoxiong");
        C0594m2.l(R.string.fwm, map, "cartoon_xiongmao", R.string.fwn, "cartoon_zhuzai");
        HashMap<String, Integer> map2 = t.f8601q;
        map2.put("close_state", numValueOf);
        map2.put("add_state", numValueOf2);
        map2.put("cyberpunk_human", Integer.valueOf(R.string.fur));
        C0594m2.l(R.string.fx1, map2, "spacesuit_human", R.string.fw7, "hanbok_F_human");
        C0594m2.l(R.string.fw9, map2, "hanbok_M_human", R.string.fwt, "redhat_human");
        C0594m2.l(R.string.ftz, map2, "black_human", R.string.fxa, "yellowhat_human");
        map2.put("punk_human", Integer.valueOf(R.string.fwp));
        this.f22450g.execute(new B2(this, 23));
    }

    public static void m() {
        Log.d("MIMOJI_MimojiFu2ControlImpl", "update version: ", new Object[0]);
        C2712j.I(new File(t.f8590f));
        d0.j jVarG = Z.a.g();
        jVarG.f();
        jVarG.q("pref_mimoji_model_verion", "19");
        jVarG.b();
        s.g(0L);
    }

    @Override // Yc.b
    public final void A5(AvatarItem avatarItem, int i10) {
        if (avatarItem.e || this.f22447e0 == null) {
            return;
        }
        Gd.d dVar = Gd.d.f3091h;
        ReentrantLock reentrantLock = dVar.e;
        reentrantLock.lock();
        try {
            if (dVar.f3095f.get()) {
                dVar.f3094c.n(i10);
            } else {
                Cc.b.b(4, "FUDataCenter", "removeAvatar Uninitialized");
            }
            nd.e eVar = this.f22447e0;
            eVar.f26768o = 0;
            eVar.e.b = null;
            eVar.b.removeAllAvatar(null, false);
            this.f22474s.f8604c.f11664c = true;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ActivityBase B() {
        return this.f22464n.get();
    }

    @Override // Yc.b
    public final void B5(MimojiBgItem mimojiBgItem) {
        Log.d("MIMOJI_MimojiFu2ControlImpl", "onBgSelect: " + mimojiBgItem.e, new Object[0]);
        C3090f c3090f = this.f22460l;
        if (c3090f != null) {
            c3090f.t(new RunnableC0633u2(8, this, mimojiBgItem));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // Yc.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D3(int i10) {
        v vVar = this.f22474s;
        if (i10 == 0) {
            nd.e eVar = this.f22447e0;
            if (eVar != null) {
                eVar.f26770q = true;
                if (!this.f22451g0) {
                    this.f22451g0 = true;
                    eVar.f(true);
                    if (TtmlNode.TAG_BODY.equals(vVar.f8617r)) {
                        this.f22447e0.b.processorConfig.setEnableHumanProcessor(true, false);
                    }
                }
            }
        } else if (i10 == 90) {
            nd.e eVar2 = this.f22447e0;
            if (eVar2 != null) {
                eVar2.f26770q = false;
                if (this.f22451g0 && vVar != null && vVar.g() && TtmlNode.TAG_BODY.equals(vVar.f8617r)) {
                    this.f22451g0 = false;
                    this.f22476t.post(new com.android.camera2.compat.theme.custom.mm.top.editor.a(3));
                    this.f22447e0.f(false);
                    this.f22447e0.b.processorConfig.setEnableHumanProcessor(false, false);
                }
            }
        } else if (i10 != 180) {
            if (i10 == 270) {
            }
        }
        if ((i10 > 315 && i10 <= 360) || (i10 >= 0 && i10 <= 45)) {
            this.f22453h0 = 90;
            return;
        }
        if (i10 > 225 && i10 <= 315) {
            this.f22453h0 = 0;
            return;
        }
        if (i10 > 135 && i10 <= 225) {
            this.f22453h0 = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
        } else {
            if (i10 <= 45 || i10 > 135) {
                return;
            }
            this.f22453h0 = 180;
        }
    }

    @Override // Yc.b
    public final void Eh(MimojiFilterItem mimojiFilterItem) {
        int i10;
        nd.e eVar = this.f22447e0;
        if (eVar == null) {
            return;
        }
        if (mimojiFilterItem == null || (i10 = mimojiFilterItem.f19367c) == 0) {
            eVar.n(-1);
        } else {
            eVar.n(mimojiFilterItem.f19366a);
            ActivityBase activityBase = this.f22464n.get();
            if (activityBase != null) {
                String string = activityBase.getResources().getString(i10);
                i iVar = new i();
                iVar.f3746a = "key_mimoji_click";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                S.l(iVar, "attr_mimoji_type", string, "attr_operate_state", "mimoji_change_filter");
            }
        }
        this.f22474s.i(mimojiFilterItem, 4);
        e1 e1VarA = e1.a();
        if (e1VarA != null) {
            e1VarA.updateConfigItem(516);
        }
    }

    @Override // Yc.b
    public final void Fc() {
        Xd.a.d.c();
    }

    public final void G() {
        Log.d("MIMOJI_MimojiFu2ControlImpl", "initFuData: begin", new Object[0]);
        if (this.f22447e0 != null && this.f22472r != null) {
            this.f22439Y.set(false);
            FUSceneKit.getInstance().setCurrentScene(this.f22447e0.b, false);
            FUAIKit fUAIKit = this.f22470q;
            fUAIKit.setMaxFaces(1);
            fUAIKit.setMaxHumans(1);
            nd.f fVar = this.f22472r;
            int i10 = (this.f22461l0 * 2) / 3;
            int i11 = (this.f22463m0 * 2) / 3;
            fVar.b = i10;
            fVar.f26777c = i11;
            FURenderKit.getInstance().setOutputResolution(i11, i10);
            final nd.e eVar = this.f22447e0;
            eVar.f26760g.set(true);
            while (true) {
                ArrayList<Runnable> arrayList = eVar.f26759f;
                if (arrayList.isEmpty()) {
                    break;
                } else {
                    arrayList.remove(0).run();
                }
            }
            eVar.b.businessSupport.setEnableRender(true);
            eVar.n(eVar.f26769p);
            eVar.f26761h.set(true);
            if (TtmlNode.TAG_HEAD.equals(eVar.f26757a.f8617r)) {
                FUSceneKit.getInstance().executeGLAction(new InterfaceC2906a() { // from class: nd.b
                    @Override // lf.InterfaceC2906a
                    public final Object invoke() {
                        e eVar2 = eVar;
                        if (eVar2.f26762i) {
                            eVar2.b.businessSupport.setEnableTrigger(true, false);
                            eVar2.b.processorConfig.setEnableFaceProcessor(true, false);
                            eVar2.b.processorConfig.setEnableARModel(true, false);
                            if (((Avatar) eVar2.e.b) != null) {
                                ((Avatar) eVar2.e.b).animationGraph.setAnimationGraphParam("ItemAnimActive", true, false);
                            }
                            eVar2.f26762i = false;
                        } else {
                            eVar2.i();
                        }
                        eVar2.f26761h.set(false);
                        return null;
                    }
                }, false);
            } else {
                FUSceneKit.getInstance().executeGLAction(new Vb.c(eVar, 2), false);
            }
            this.f22474s.b = true;
        }
        Log.d("MIMOJI_MimojiFu2ControlImpl", "initFuData: end", new Object[0]);
    }

    @Override // Yc.b
    public final void Ha(int i10, int i11, boolean z4) {
        final nd.e eVar;
        Log.d("MIMOJI_MimojiFu2ControlImpl", "initEngine: ", new Object[0]);
        v vVar = this.f22474s;
        if (vVar.d() || vVar.e()) {
            return;
        }
        if (this.f22450g.isShutdown()) {
            this.f22450g = Executors.newCachedThreadPool(new ThreadFactoryC0575i3("MIMOJI_MimojiFu2ControlImpl", 5));
        }
        this.f22471q0 = 3;
        this.f22439Y.set(false);
        this.f22463m0 = i11;
        this.f22459k0 = (C2309k) Z.a.i().v(C2309k.class);
        this.f22457j0 = 15;
        this.f22478u = this.f22480x == z4;
        this.f22480x = z4;
        try {
            System.loadLibrary("fuai");
            System.loadLibrary("CNamaSDK");
            System.loadLibrary("FUAuthHelper");
            FURenderManager.registerFURender(FUAuth.fuAuth(), FUAuth.getExAuth());
            Log.d("MIMOJI_MimojiFu2ControlImpl", N2.g("sdkVersion : ", FURenderKit.getInstance().getVersion()), new Object[0]);
            if (this.f22472r != null) {
                String str = vVar.f8617r;
                this.f22476t.post(new G2.d(5, this, str));
                nd.f fVar = this.f22472r;
                int i12 = (i10 * 2) / 3;
                int i13 = (i11 * 2) / 3;
                fVar.b = i12;
                fVar.f26777c = i13;
                FURenderKit.getInstance().setOutputResolution(i13, i12);
                if (this.f22461l0 != i10 && TtmlNode.TAG_BODY.equals(str) && (eVar = this.f22447e0) != null) {
                    Scene scene = eVar.b;
                    if (!scene.getAvatars().isEmpty()) {
                        final FUCoordinate3DData position = scene.getAvatars().get(0).transForm.getPosition();
                        if (position == null) {
                            Log.w("DriveGLBusiness", "fuCoordinate3DData is null: ", new Object[0]);
                        } else {
                            eVar.f26761h.set(true);
                            FUSceneKit.getInstance().executeGLAction(new InterfaceC2906a() { // from class: nd.a
                                @Override // lf.InterfaceC2906a
                                public final Object invoke() {
                                    e eVar2 = eVar;
                                    eVar2.d();
                                    int i14 = eVar2.f26775v;
                                    FUCoordinate3DData fUCoordinate3DData = position;
                                    if (i14 == 0) {
                                        fUCoordinate3DData.setY(0.0f);
                                        fUCoordinate3DData.setZ(-1600.0f);
                                        if (fUCoordinate3DData.getX() > 70.0f) {
                                            fUCoordinate3DData.setX(70.0f);
                                        }
                                        if (fUCoordinate3DData.getX() < -70.0f) {
                                            fUCoordinate3DData.setX(-70.0f);
                                        }
                                    } else {
                                        fUCoordinate3DData.setX(0.0f);
                                        fUCoordinate3DData.setY(10.0f);
                                        fUCoordinate3DData.setZ(-1000.0f);
                                    }
                                    eVar2.j(fUCoordinate3DData);
                                    if (eVar2.f26757a.f8616q) {
                                        eVar2.f26775v = 2;
                                    }
                                    eVar2.f26761h.set(false);
                                    return null;
                                }
                            }, true);
                        }
                    }
                }
            }
            this.f22461l0 = i10;
            if (vVar.b || vVar.d) {
                Log.w("MIMOJI_MimojiFu2ControlImpl", "initEngine reject: " + vVar.d, new Object[0]);
                return;
            }
            nd.e eVar2 = this.f22447e0;
            if (eVar2 == null || eVar2.b == null) {
                Log.e("MIMOJI_MimojiFu2ControlImpl", "mScene isEmpty", new Object[0]);
                return;
            }
            if ("19".equals(Z.a.g().l("pref_mimoji_model_verion", "v0"))) {
                T();
                return;
            }
            try {
                this.f22450g.execute(new RunnableC0532a0(this, 26));
            } catch (RejectedExecutionException e) {
                Log.e("MIMOJI_MimojiFu2ControlImpl", "updateVersion fail " + e, new Object[0]);
            }
        } catch (UnsatisfiedLinkError e2) {
            this.f22473r0 = false;
            Log.e("MIMOJI_MimojiFu2ControlImpl", "registerFURender: error " + e2.getMessage(), new Object[0]);
        }
    }

    @Override // Yc.b
    public final void Ic() {
        C3090f c3090f = this.f22460l;
        if (c3090f == null) {
            return;
        }
        c3090f.t(new com.xiaomi.mimoji.common.module.f(this, 1));
    }

    @Override // Yc.b
    public final boolean L1(MotionEvent motionEvent) {
        float[] instanceBoundingBoxScreenCoordinateWithOffset;
        float f10;
        if (this.f22447e0 == null || this.f22472r == null) {
            Log.e("MIMOJI_MimojiFu2ControlImpl", "glSource is not initialize", new Object[0]);
            return false;
        }
        if (TtmlNode.TAG_BODY.equals(this.f22474s.f8617r) && !this.f22447e0.f26761h.get()) {
            int pointerCount = motionEvent.getPointerCount();
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    this.f22446d0 = 0.0d;
                    this.f22447e0.k();
                } else if (action != 2) {
                    if (action == 6 && motionEvent.getPointerId(motionEvent.getActionIndex()) == 0) {
                        this.f22469p0 = false;
                    }
                } else if (pointerCount == 1 && this.f22469p0) {
                    float x2 = motionEvent.getX();
                    float y10 = motionEvent.getY();
                    nd.e eVar = this.f22447e0;
                    nd.f fVar = this.f22472r;
                    int i10 = fVar.f26777c;
                    int i11 = fVar.b;
                    float f11 = x2 - this.f22443b0;
                    float f12 = y10 - this.f22445c0;
                    if (((Avatar) eVar.e.b) != null) {
                        Object obj = eVar.e.b;
                        float[] fArr = {f11, f12};
                        DisplayMetrics displayMetrics = C1181a.a().getResources().getDisplayMetrics();
                        eVar.f26767n = i10 / new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels}[0];
                        DisplayMetrics displayMetrics2 = C1181a.a().getResources().getDisplayMetrics();
                        fArr[0] = fArr[0] * eVar.f26767n;
                        fArr[1] = fArr[1] * (i11 / new int[]{displayMetrics2.widthPixels, displayMetrics2.heightPixels}[1]);
                        if (eVar.f26775v == 2) {
                            ((Avatar) eVar.e.b).transForm.setDelatTranslationFromDeltaScreenCoordWithLimit(fArr[0], -fArr[1], i10 / 4, 20.0f, (-i10) / 4, 0.0f);
                        } else {
                            ((Avatar) eVar.e.b).transForm.setDelatTranslationFromDeltaScreenCoordWithLimit(fArr[0], -fArr[1], 0.0f, 20.0f, 0.0f, 0.0f);
                        }
                    }
                    this.f22443b0 = x2;
                    this.f22445c0 = y10;
                } else if (pointerCount == 2) {
                    this.f22443b0 = motionEvent.getX(0);
                    this.f22445c0 = motionEvent.getY(0);
                    float x6 = motionEvent.getX(1);
                    float y11 = motionEvent.getY(1);
                    float f13 = this.f22443b0 - x6;
                    float f14 = this.f22445c0 - y11;
                    float fSqrt = (float) Math.sqrt((f14 * f14) + (f13 * f13));
                    double d = this.f22446d0;
                    if (d != 0.0d) {
                        nd.e eVar2 = this.f22447e0;
                        float f15 = (float) (((double) fSqrt) / d);
                        int i12 = this.f22472r.f26777c;
                        if (((Avatar) eVar2.e.b) != null) {
                            FUCoordinate3DData position = ((Avatar) eVar2.e.b).transForm.getPosition();
                            if (position == null) {
                                position = eVar2.g();
                            }
                            float z4 = position.getZ() / f15;
                            if (eVar2.f26775v == 2) {
                                ((Avatar) eVar2.e.b).transForm.setInstanceTranslationZWithLimit(z4, i12 / 6, 20.0f, (-i12) / 6, 0.0f);
                            } else {
                                ((Avatar) eVar2.e.b).transForm.setInstanceTranslationZWithLimit(z4, 0.0f, 20.0f, 0.0f, 0.0f);
                            }
                        }
                    }
                    this.f22446d0 = fSqrt;
                }
            } else {
                if (B.a() != null && this.f22474s.f8605f != 0) {
                    return false;
                }
                this.f22443b0 = motionEvent.getX();
                float y12 = motionEvent.getY();
                this.f22445c0 = y12;
                nd.e eVar3 = this.f22447e0;
                J2 j22 = this.f22460l.f27126j;
                int i13 = j22.f77s;
                int i14 = j22.f78t;
                nd.f fVar2 = this.f22472r;
                int i15 = fVar2.f26777c;
                int i16 = fVar2.b;
                float f16 = this.f22443b0;
                eVar3.getClass();
                Rect rectP = C3290b.p(((u0) Z.a.i().v(u0.class)).b());
                if (rectP.contains((int) f16, (int) y12)) {
                    Avatar avatar = (Avatar) eVar3.e.b;
                    if (avatar == null) {
                        instanceBoundingBoxScreenCoordinateWithOffset = new float[0];
                    } else {
                        FUBundleData component = avatar.getComponent("age");
                        if (component == null) {
                            instanceBoundingBoxScreenCoordinateWithOffset = new float[0];
                        } else {
                            int iC = Gd.d.f3091h.c(component.getPath());
                            if (iC == -1) {
                                instanceBoundingBoxScreenCoordinateWithOffset = new float[0];
                            } else {
                                instanceBoundingBoxScreenCoordinateWithOffset = iC == 0 ? avatar.processorConfig.getInstanceBoundingBoxScreenCoordinateWithOffset(100.0f, -6.0f, 0.0f, -100.0f, 0.0f, 0.0f) : avatar.processorConfig.getInstanceBoundingBoxScreenCoordinateWithOffset(18.0f, 0.0f, 0.0f, -18.0f, 52.0f, 0.0f);
                                Log.d("makeAvatarInScreen", O.d(new StringBuilder("getAvatarRect: "), instanceBoundingBoxScreenCoordinateWithOffset), new Object[0]);
                            }
                        }
                    }
                    if (instanceBoundingBoxScreenCoordinateWithOffset != null && instanceBoundingBoxScreenCoordinateWithOffset.length != 0) {
                        if (eVar3.f26775v == 2) {
                            f10 = i13;
                            f16 -= f10 / 4.0f;
                        } else {
                            f10 = i13;
                        }
                        float f17 = f16 / f10;
                        float f18 = i16;
                        int i17 = rectP.bottom;
                        float f19 = f18 - (((y12 - (i17 - i14)) * f18) / (i17 - rectP.top));
                        float f20 = i15;
                        if (f17 >= instanceBoundingBoxScreenCoordinateWithOffset[0] / f20 && f17 <= instanceBoundingBoxScreenCoordinateWithOffset[2] / f20 && f19 > instanceBoundingBoxScreenCoordinateWithOffset[1] && f19 < instanceBoundingBoxScreenCoordinateWithOffset[3]) {
                            this.f22469p0 = true;
                            nd.e eVar4 = this.f22447e0;
                            sd.c cVar = eVar4.f26764k;
                            if (cVar != null) {
                                HashMap map = eVar4.f26763j;
                                FUAnimationBundleData fUAnimationBundleData = (FUAnimationBundleData) map.get("move");
                                cVar.b = fUAnimationBundleData;
                                Avatar avatar2 = cVar.f28335a;
                                if (avatar2 != null) {
                                    avatar2.animation.addAnimation(fUAnimationBundleData, false);
                                }
                                eVar4.f26764k.a((FUAnimationBundleData) map.get("long_click"));
                                eVar4.f26766m = true;
                            }
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // Yc.b
    public final void Mf() {
        Log.d("MIMOJI_MimojiFu2ControlImpl", "refeshMaterialConfig: ", new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x014c  */
    @Override // Yc.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Mh(Rect rect, int i10, int i11, boolean z4, int[] iArr, boolean z7, boolean z10) {
        FURenderOutputData.FUTexture texture;
        FURenderInputData fURenderInputDataClone;
        boolean z11;
        boolean z12;
        boolean z13;
        O5.d dVar;
        C2341f c2341f;
        int i12;
        J2 j22;
        int i13;
        boolean z14;
        boolean z15;
        this.f22455i0 = z7;
        iArr[0] = -1;
        iArr[1] = -1;
        if (this.f22460l.f27132p.f1155q.e()) {
            Log.e("MIMOJI_MimojiFu2ControlImpl", "drawPreview:screen.getSurfaceTexture() is null  ", new Object[0]);
            return false;
        }
        if (B() == null) {
            return false;
        }
        C3090f c3090f = this.f22460l;
        O5.d dVar2 = c3090f.f27131o;
        C2341f c2341fH = c3090f.h();
        J2 j2B = B().B();
        int iWidth = rect.width();
        int iHeight = rect.height();
        int iWidth2 = j2B.e.width();
        int iHeight2 = j2B.e.height();
        v vVar = this.f22474s;
        boolean z16 = vVar.f8616q;
        MimojiBgItem mimojiBgItem = (MimojiBgItem) vVar.a(2);
        boolean z17 = (this.f22478u || z16 || (mimojiBgItem != null && mimojiBgItem.d > 0)) ? false : true;
        if (this.f22439Y.get() || z17) {
            this.f22460l.f27132p.f1155q.b(this.f22462m);
            n(j2B, iHeight, c2341fH, iWidth, dVar2);
            return true;
        }
        if (!this.f22473r0) {
            return false;
        }
        this.f22481y = c2341fH.b();
        EffectController effectControllerQ = EffectController.q();
        int i14 = P0.d.f6477t;
        effectControllerQ.m(dVar2, i14);
        if (dVar2.b.f(i14) == null) {
            dVar2.b.a(dVar2.f21995a.f(i14));
        }
        boolean z18 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.o0()) {
            GLES20.glViewport(0, 0, iWidth, iHeight);
        } else {
            GLES20.glViewport(0, C3294f.f28100f - j2B.e.bottom, iWidth2, iHeight2);
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        synchronized (this.b) {
            try {
                FURenderInputData fURenderInputData = this.e;
                if (fURenderInputData == null) {
                    fURenderInputDataClone = null;
                    texture = null;
                } else {
                    int i15 = this.f22471q0;
                    if (i15 > 0) {
                        this.f22471q0 = i15 - 1;
                        texture = null;
                        fURenderInputData.setImageBuffer(null);
                    } else {
                        texture = null;
                    }
                    fURenderInputDataClone = this.e.clone();
                }
            } finally {
            }
        }
        if (fURenderInputDataClone != null) {
            texture = FURenderKit.getInstance().renderWithInput(fURenderInputDataClone).getTexture();
        }
        MimojiItem mimojiItemA = this.f22474s.a(1);
        MimojiItem mimojiItemA2 = this.f22474s.a(4);
        boolean z19 = (mimojiItemA == null || "close_state".equals(((AvatarItem) mimojiItemA).f19358j)) ? false : true;
        boolean z20 = (mimojiItemA2 == null || ((MimojiFilterItem) mimojiItemA2).f19366a == -1) ? false : true;
        if (texture != null) {
            v vVar2 = this.f22474s;
            z11 = vVar2.b && (z19 || z20) && vVar2.b(0) <= 2;
        }
        if (z11) {
            int i16 = this.f22474s.f() ? j2B.b : iHeight2;
            float[] fArrA = C2267a.a(iWidth, iHeight, iWidth2, i16);
            float[] fArrB = C2267a.b(iWidth, iHeight, iWidth2, i16);
            if (z16) {
                float[] fArr = this.f22480x ? C2267a.f21677a : C2267a.b;
                if (c3593b.o0()) {
                    z15 = z16;
                    this.f22441a.a(c2341fH, fArr, new Rect(0, 0, iWidth, iHeight));
                } else {
                    z15 = z16;
                    this.f22441a.a(c2341fH, fArr, j2B.e);
                }
                dVar2.b(this.f22441a);
                iArr[0] = this.f22460l.h().b();
                if (c3593b.o0()) {
                    GLES20.glViewport(iWidth2 / 2, 0, iWidth, iHeight);
                } else {
                    GLES20.glViewport(iWidth2 / 2, C3294f.f28100f - j2B.e.bottom, iWidth2, iHeight2);
                }
                z14 = z15;
                this.f22448f.a(texture.getTexId(), C2267a.f21678c, fArrA, iWidth, iHeight);
                dVar2.b(this.f22448f);
                iArr[1] = texture.getTexId();
            } else {
                z14 = z16;
                this.f22448f.a(texture.getTexId(), (iWidth != iHeight || this.f22474s.f()) ? fArrB : Ud.a.f8791a, fArrA, iWidth, iHeight);
                dVar2.b(this.f22448f);
                iArr[0] = texture.getTexId();
            }
            this.f22440Z.set(this.f22470q.isTracking());
            if (TtmlNode.TAG_BODY.equals(this.f22474s.f8617r)) {
                this.f22442a0.set(FUAIKit.getInstance().getHumanProcessorNumResults());
            } else {
                this.f22442a0.set(0);
            }
            z12 = z11;
            z13 = z14;
            dVar = dVar2;
        } else {
            Arrays.fill(this.f22467o0, 0.0f);
            int faceProcessorFaceOcclusionResult = this.f22470q.getFaceProcessorFaceOcclusionResult(0);
            this.f22470q.getFaceProcessorFaceInfo(0, "rotation", this.f22467o0);
            AtomicInteger atomicInteger = this.f22440Z;
            float[] fArr2 = this.f22467o0;
            if (faceProcessorFaceOcclusionResult == 1) {
                j22 = j2B;
                c2341f = c2341fH;
                i12 = iWidth;
                z12 = z11;
                z13 = z16;
                dVar = dVar2;
                i13 = 6;
            } else {
                double d = fArr2[0];
                z12 = z11;
                double d10 = fArr2[1];
                z13 = z16;
                double d11 = fArr2[2];
                dVar = dVar2;
                double d12 = fArr2[3];
                double d13 = d12 * d11;
                c2341f = c2341fH;
                i12 = iWidth;
                double d14 = d10 * d10;
                j22 = j2B;
                double dAtan2 = (Math.atan2(((d10 * d11) + d13) * 2.0d, 1.0d - (((d * d) + d14) * 2.0d)) / 3.141592653589793d) * 180.0d;
                double dAsin = (Math.asin(((d12 * d10) - (d11 * d)) * 2.0d) / 3.141592653589793d) * 180.0d;
                double dAtan22 = (Math.atan2(((d * d10) + d13) * 2.0d, 1.0d - (((d11 * d11) + d14) * 2.0d)) / 3.141592653589793d) * 180.0d;
                i13 = (dAtan2 > 20.0d || dAtan2 < -20.0d || dAsin > 20.0d || dAsin < -20.0d || dAtan22 > 20.0d || dAtan22 < -20.0d) ? 9 : 0;
            }
            atomicInteger.set(i13);
            this.f22460l.f27132p.f1155q.b(this.f22462m);
            n(j22, iHeight, c2341f, i12, dVar);
        }
        if (!z4) {
            dVar.f21996c.d();
            nd.e eVar = this.f22447e0;
            if (eVar == null) {
                return true;
            }
            if (z10) {
                if (eVar.f26769p == 0) {
                    eVar.n(9);
                }
                this.f22465n0 = true;
                return true;
            }
            if (this.f22465n0) {
                this.f22465n0 = false;
                if (eVar.f26769p == 9) {
                    eVar.n(0);
                }
            }
            return true;
        }
        GLES20.glViewport(0, 0, i10, i11);
        C3090f c3090f2 = this.f22460l;
        C2341f c2341fH2 = c3090f2.h();
        if (!z12) {
            Oe.a aVar = c3090f2.f27132p.f1155q;
            float[] fArr3 = this.f22462m;
            aVar.b(fArr3);
            Q0.e eVar2 = this.f22441a;
            eVar2.a(c2341fH2, fArr3, new Rect(0, 0, i10, i11));
            dVar.b(eVar2);
            return false;
        }
        if (this.f22466o == null) {
            this.f22466o = new p();
        }
        if (z13) {
            float[] fArr4 = this.f22480x ? C2267a.f21677a : C2267a.b;
            int i17 = this.f22481y;
            j jVar = this.f22448f;
            float[] fArr5 = f22436w0;
            jVar.f7965g = true;
            jVar.f7951a = 13;
            jVar.d = i17;
            jVar.e = fArr4;
            jVar.f7964f = fArr5;
            jVar.b = i10;
            jVar.f7963c = i11;
            InterfaceC2342g interfaceC2342g = dVar;
            interfaceC2342g.b(jVar);
            GLES20.glViewport(i10 / 2, 0, i10, i11);
            int i18 = iArr[1];
            float[] fArr6 = C2267a.f21678c;
            j jVar2 = this.f22448f;
            jVar2.f7965g = false;
            jVar2.f7951a = 13;
            jVar2.d = i18;
            jVar2.e = fArr6;
            jVar2.f7964f = fArr5;
            jVar2.b = i10;
            jVar2.f7963c = i11;
            interfaceC2342g.b(jVar);
        } else {
            C2336a c2336a = dVar;
            EffectController effectControllerQ2 = EffectController.q();
            int i19 = P0.d.f6478u;
            effectControllerQ2.m(c2336a, i19);
            if (c2336a.b.f(i19) == null) {
                c2336a.b.a(c2336a.f21995a.f(i19));
            }
            p pVar = this.f22466o;
            int i20 = iArr[0];
            float[] fArr7 = Ud.a.f8791a;
            pVar.b.set(0, 0, i10, i11);
            pVar.f7968c = i20;
            pVar.f7951a = 14;
            pVar.d = fArr7;
            pVar.e = f22436w0;
            c2336a.b(pVar);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fb  */
    @Override // Yc.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int O(Image image) {
        FUCameraFacingEnum fUCameraFacingEnum;
        FUTransformMatrixEnum fUTransformMatrixEnum;
        int i10;
        int i11;
        nd.e eVar;
        if (this.f22474s.d() || this.f22474s.e()) {
            return 0;
        }
        if (B() != null && B().f11991m && (eVar = this.f22447e0) != null && eVar.f26766m) {
            this.f22476t.post(new gd.i(this, 1));
        }
        synchronized (this.b) {
            try {
                int width = image.getWidth();
                int height = image.getHeight();
                if (this.e == null || this.f22454i != width) {
                    this.f22454i = width;
                    this.f22456j = height;
                    this.e = new FURenderInputData(width, height);
                    this.f22452h = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 3, ((width * height) * ImageFormat.getBitsPerPixel(35)) / 8);
                }
                byte[][] bArr = this.f22452h;
                int i12 = this.f22458k;
                this.d = bArr[i12];
                int i13 = i12 + 1;
                this.f22458k = i13;
                this.f22458k = i13 % bArr.length;
                h0(image);
                if (this.f22480x) {
                    fUCameraFacingEnum = FUCameraFacingEnum.CAMERA_FRONT;
                    fUTransformMatrixEnum = FUTransformMatrixEnum.CCROT90_FLIPHORIZONTAL;
                    i10 = FUCameraConstants.FRONT_CAMERA_ORIENTATION;
                } else {
                    fUCameraFacingEnum = FUCameraFacingEnum.CAMERA_BACK;
                    fUTransformMatrixEnum = FUTransformMatrixEnum.CCROT270;
                    i10 = 90;
                }
                int i14 = i10;
                FUTransformMatrixEnum fUTransformMatrixEnum2 = fUTransformMatrixEnum;
                FURenderInputData.FURenderConfig fURenderConfig = this.f22479w;
                fURenderConfig.setCameraFacing(fUCameraFacingEnum);
                fURenderConfig.setDeviceOrientation(this.f22453h0);
                fURenderConfig.setInputOrientation(i14);
                fURenderConfig.setExternalInputType(FUExternalInputEnum.EXTERNAL_INPUT_TYPE_CAMERA);
                fURenderConfig.setInputBufferMatrix(fUTransformMatrixEnum);
                fURenderConfig.setInputTextureMatrix(fUTransformMatrixEnum2);
                this.e.setRenderConfig(this.f22479w);
                this.e.setWidth(this.f22454i);
                this.e.setHeight(this.f22456j);
                this.e.setImageBuffer(new FURenderInputData.FUImageBuffer(FUInputBufferEnum.FU_FORMAT_NV21_BUFFER, this.d));
                this.e.setTexture(new FURenderInputData.FUTexture(FUInputTextureEnum.FU_ADM_FLAG_EXTERNAL_OES_TEXTURE, this.f22481y));
                this.f22478u = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int i15 = this.f22457j0;
        v vVar = this.f22474s;
        if (i15 > 0) {
            this.f22457j0 = i15 - 1;
            i11 = TtmlNode.TAG_BODY.equals(vVar.f8617r) ? -1 : 0;
        } else {
            AvatarItem avatarItem = (AvatarItem) vVar.a(1);
            MimojiBgItem mimojiBgItem = (MimojiBgItem) vVar.a(2);
            boolean z4 = mimojiBgItem != null && mimojiBgItem.d > 0 && Z.a.f().K();
            if (this.f22440Z.get() >= 1 || ((z4 && !vVar.f8616q) || avatarItem == null || !this.f22455i0 || "close_state".equals(avatarItem.f19358j))) {
            }
        }
        if (this.f22474s.c()) {
            return this.f22440Z.get();
        }
        if (this.f22457j0 > 0 || !TtmlNode.TAG_BODY.equals(this.f22474s.f8617r)) {
            return i11;
        }
        MimojiItem mimojiItemA = this.f22474s.a(1);
        return this.f22442a0.get() <= 0 && !(mimojiItemA != null && "close_state".equals(((AvatarItem) mimojiItemA).f19358j)) ? i11 != 0 ? -1 : 1 : 0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v33, resolved type: com.faceunity.core.avatar.model.Avatar */
    /* JADX DEBUG: Multi-variable search result rejected for r3v42, resolved type: com.faceunity.core.avatar.model.Avatar */
    /* JADX DEBUG: Multi-variable search result rejected for r3v45, resolved type: com.faceunity.core.avatar.model.Avatar */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a2 A[Catch: all -> 0x0071, TryCatch #1 {all -> 0x0071, blocks: (B:12:0x0052, B:14:0x0062, B:18:0x0074, B:20:0x0086, B:27:0x00a2, B:28:0x00ac, B:30:0x00bf, B:32:0x00c4, B:33:0x00cd, B:34:0x00e2, B:35:0x00e5, B:52:0x0117, B:53:0x012e, B:22:0x008d, B:25:0x0094), top: B:129:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac A[Catch: all -> 0x0071, TryCatch #1 {all -> 0x0071, blocks: (B:12:0x0052, B:14:0x0062, B:18:0x0074, B:20:0x0086, B:27:0x00a2, B:28:0x00ac, B:30:0x00bf, B:32:0x00c4, B:33:0x00cd, B:34:0x00e2, B:35:0x00e5, B:52:0x0117, B:53:0x012e, B:22:0x008d, B:25:0x0094), top: B:129:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02a8 A[Catch: all -> 0x02b3, TRY_LEAVE, TryCatch #2 {all -> 0x02b3, blocks: (B:91:0x02a0, B:93:0x02a8, B:97:0x02b6), top: B:130:0x02a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02b6 A[Catch: all -> 0x02b3, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x02b3, blocks: (B:91:0x02a0, B:93:0x02a8, B:97:0x02b6), top: B:130:0x02a0 }] */
    @Override // Yc.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R4(Bitmap bitmap) {
        ActivityBase activityBaseB;
        byte[] bArrF;
        AvatarItem avatarItem;
        String str;
        Kd.e eVar;
        String str2;
        ActivityBase activityBase;
        Md.a aVar;
        AvatarItem avatarItem2;
        Avatar avatar;
        String str3;
        BaseModule baseModule;
        String str4 = "MIMOJI_MimojiFu2ControlImpl";
        if (this.f22460l == null || (activityBaseB = B()) == null) {
            return;
        }
        Gd.d.f3091h.a(this);
        int i10 = this.f22453h0;
        if (i10 == 270) {
            i10 = 90;
        }
        Bitmap bitmapH = C1115e.h(i10, bitmap);
        String str5 = Id.a.d + "temp.jpg";
        C1115e.j(bitmapH, str5);
        bitmapH.recycle();
        Qd.a aVar2 = new Qd.a();
        Xd.a aVar3 = Xd.a.d;
        ReentrantLock reentrantLock = aVar3.f10147c;
        reentrantLock.lock();
        try {
            Cc.b.b(0, "PTAHelper", "generate starts");
            K.a aVar4 = new K.a();
            if (aVar3.b.get()) {
                aVar3.f10146a.getClass();
                Cc.b.b(0, "XADataBin", "filePathToByte start");
                if (TextUtils.isEmpty(str5)) {
                    Cc.b.b(4, "XADataBin", "filePathToByte finishes imagePath is empty");
                } else {
                    Bitmap bitmapG = C1115e.g(str5);
                    if (bitmapG != null) {
                        bArrF = C1115e.f(100, bitmapG);
                        Cc.b.b(1, "XADataBin", "filePathToByte finishes");
                        if (bArrF == null) {
                            Cc.b.b(0, "PTAClientWrapper", "generate starts");
                            avatarItem = null;
                            byte[] bArrGenerate = fuPTAServer.generate(bArrF, -1, null, null, null);
                            Cc.b.b(1, "PTAClientWrapper", "generate finishes");
                            if (bArrGenerate.length == 4) {
                                int length = bArrGenerate.length;
                                int i11 = 0;
                                for (int i12 = 0; i12 < length; i12++) {
                                    i11 |= bArrGenerate[i12] << (i12 * 8);
                                }
                                Cc.b.b(1, "PTAHelper", "generate errorCode:" + i11);
                                switch (i11) {
                                    case 1:
                                        str = "invalid certificate";
                                        break;
                                    case 2:
                                        str = "this certificate don't have access to this function";
                                        break;
                                    case 3:
                                        str = "data has loaded";
                                        break;
                                    case 4:
                                        str = "data package error";
                                        break;
                                    case 5:
                                        str = "config.json error";
                                        break;
                                    case 6:
                                        str = "runners in config.json error";
                                        break;
                                    case 7:
                                        str = "file missing";
                                        break;
                                    case 8:
                                        str = "file error";
                                        break;
                                    case 9:
                                        str = "no data match";
                                        break;
                                    case 10:
                                        str = "invalid task type";
                                        break;
                                    case 11:
                                        str = "function not implement";
                                        break;
                                    default:
                                        switch (i11) {
                                            case 65665:
                                                str = "input image size error";
                                                break;
                                            case 65666:
                                                str = "no face detected";
                                                break;
                                            case 65667:
                                                str = "empty input image";
                                                break;
                                            case 65668:
                                                str = "image decode error";
                                                break;
                                            default:
                                                str = IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR;
                                                break;
                                        }
                                        break;
                                }
                                aVar4.f4176a = str;
                                Cc.b.b(4, "PTAHelper", "generate finishes errorMsg:" + str);
                            } else {
                                String str6 = new String(bArrGenerate);
                                Cc.b.b(1, "PTAHelper", "generate urlJson:".concat(str6));
                                aVar3.f10146a.h(str6, aVar4);
                                Cc.b.b(1, "PTAHelper", "generate finishes");
                            }
                            if (TextUtils.isEmpty((String) aVar4.f4176a)) {
                                str2 = "MIMOJI_MimojiFu2ControlImpl";
                                activityBase = activityBaseB;
                                avatar = avatarItem;
                            } else {
                                Kd.e eVar2 = new Kd.e();
                                Gd.d dVar = aVar2.f8099a;
                                dVar.e.lock();
                                try {
                                    if (dVar.f3095f.get()) {
                                        dVar.f3094c.b(eVar2);
                                    } else {
                                        Cc.b.b(4, "FUDataCenter", "buildGenerateAvatarModel Uninitialized");
                                    }
                                    if (((ArrayList) eVar2.f4374c).size() == 0) {
                                        Cc.b.b(4, "PTAGenerateHelper", "generate avatarModel isEmpty");
                                        str2 = "MIMOJI_MimojiFu2ControlImpl";
                                        activityBase = activityBaseB;
                                        avatar = avatarItem;
                                    } else {
                                        Vd.a aVar5 = (Vd.a) aVar4.b;
                                        eVar2.b = aVar5.f9043a;
                                        aVar2.a(eVar2, OptionalModuleUtils.FACE, aVar5.b);
                                        aVar2.a(eVar2, "eye", aVar5.f9044c);
                                        aVar2.a(eVar2, "mouth", aVar5.d);
                                        aVar2.a(eVar2, "nose", aVar5.e);
                                        aVar2.a(eVar2, "brow", aVar5.f9045f);
                                        aVar2.a(eVar2, "hair", aVar5.f9046g);
                                        aVar2.a(eVar2, "glasses", aVar5.f9047h);
                                        double[] dArr = aVar5.f9050k;
                                        HashMap map = aVar2.f8100c;
                                        try {
                                            if (map == null || !map.containsKey("hair_color")) {
                                                eVar = eVar2;
                                                str2 = "MIMOJI_MimojiFu2ControlImpl";
                                                activityBase = activityBaseB;
                                            } else {
                                                List list = (List) map.get("hair_color");
                                                double d = 2.0d;
                                                eVar = eVar2;
                                                double dPow = Math.pow(((double) ((Md.a) list.get(0)).d) - dArr[2], 2.0d) + Math.pow(((double) ((Md.a) list.get(0)).f5255c) - dArr[1], 2.0d) + Math.pow(((double) ((Md.a) list.get(0)).b) - dArr[0], 2.0d);
                                                int i13 = 1;
                                                int i14 = 0;
                                                while (i13 < list.size()) {
                                                    String str7 = str4;
                                                    ActivityBase activityBase2 = activityBaseB;
                                                    double dPow2 = Math.pow(((double) ((Md.a) list.get(i13)).d) - dArr[2], 2.0d) + Math.pow(((double) ((Md.a) list.get(i13)).f5255c) - dArr[1], 2.0d) + Math.pow(((double) ((Md.a) list.get(i13)).b) - dArr[0], d);
                                                    if (dPow2 < dPow) {
                                                        i14 = i13;
                                                        dPow = dPow2;
                                                    }
                                                    i13++;
                                                    d = 2.0d;
                                                    str4 = str7;
                                                    activityBaseB = activityBase2;
                                                }
                                                str2 = str4;
                                                activityBase = activityBaseB;
                                                aVar = i14 < list.size() ? (Md.a) list.get(i14) : null;
                                                Kd.e eVar3 = eVar;
                                                if (aVar != null) {
                                                    ((HashMap) eVar3.d).put("hair_color", aVar);
                                                }
                                                ReentrantLock reentrantLock2 = dVar.e;
                                                reentrantLock2.lock();
                                                if (dVar.f3095f.get()) {
                                                    Cc.b.b(4, "FUDataCenter", "buildGenerateAvatarItem Uninitialized");
                                                    reentrantLock2.unlock();
                                                    avatarItem2 = null;
                                                } else {
                                                    AvatarItem avatarItemA = dVar.f3094c.a(eVar3);
                                                    reentrantLock2.unlock();
                                                    avatarItem2 = avatarItemA;
                                                }
                                                Avatar avatarE = dVar.e(avatarItem2);
                                                String str8 = C3635a.f30146a;
                                                C3635a.a(dVar.i("config/editor_config.json"), dVar.i("config/color.json"), dVar.i(Jg.i.n()));
                                                String recordJson = dVar.i("others/capture_config.json");
                                                l.f(recordJson, "recordJson");
                                                String strV = Jg.i.v(recordJson);
                                                l.e(strV, "mappingToAbsolutePaths(...)");
                                                C3635a.d = strV;
                                                String controlBundle = dVar.j(Id.b.f3749a);
                                                String configBundle = dVar.f();
                                                l.f(controlBundle, "controlBundle");
                                                l.f(configBundle, "configBundle");
                                                C3635a.e = controlBundle;
                                                C3635a.f30148f = configBundle;
                                                C3635a.f30150h.addAll(Arrays.asList(Id.a.e));
                                                avatarItem = avatarItem2;
                                                avatar = avatarE;
                                            }
                                            if (dVar.f3095f.get()) {
                                            }
                                            Avatar avatarE2 = dVar.e(avatarItem2);
                                            String str82 = C3635a.f30146a;
                                            C3635a.a(dVar.i("config/editor_config.json"), dVar.i("config/color.json"), dVar.i(Jg.i.n()));
                                            String recordJson2 = dVar.i("others/capture_config.json");
                                            l.f(recordJson2, "recordJson");
                                            String strV2 = Jg.i.v(recordJson2);
                                            l.e(strV2, "mappingToAbsolutePaths(...)");
                                            C3635a.d = strV2;
                                            String controlBundle2 = dVar.j(Id.b.f3749a);
                                            String configBundle2 = dVar.f();
                                            l.f(controlBundle2, "controlBundle");
                                            l.f(configBundle2, "configBundle");
                                            C3635a.e = controlBundle2;
                                            C3635a.f30148f = configBundle2;
                                            C3635a.f30150h.addAll(Arrays.asList(Id.a.e));
                                            avatarItem = avatarItem2;
                                            avatar = avatarE2;
                                        } finally {
                                        }
                                        Kd.e eVar32 = eVar;
                                        if (aVar != null) {
                                        }
                                        ReentrantLock reentrantLock22 = dVar.e;
                                        reentrantLock22.lock();
                                    }
                                } finally {
                                }
                            }
                            C3635a.f30150h.addAll(Arrays.asList(Id.a.e));
                            if (avatar != 0) {
                                Z();
                                return;
                            }
                            CountDownLatch countDownLatch = new CountDownLatch(1);
                            this.f22460l.t(new RunnableC0640w(11, this, countDownLatch));
                            try {
                                if (!countDownLatch.await(1L, TimeUnit.SECONDS)) {
                                    Z();
                                    str3 = str2;
                                    try {
                                        Log.e(str3, "release fuData timeout ", new Object[0]);
                                        return;
                                    } catch (InterruptedException e) {
                                        e = e;
                                        Log.w(str3, "await interrupted exception" + e.getMessage(), new Object[0]);
                                        Thread.currentThread().interrupt();
                                        ce.l.f11798z = avatar.clone();
                                        ce.l.f11796A = avatar.clone();
                                        ce.l.f11797B = avatarItem;
                                        avatarItem.e = false;
                                        this.f22474s.f8615p = 203;
                                        ActivityBase activityBase3 = activityBase;
                                        activityBase3.runOnUiThread(new RunnableC0541c(4));
                                        InterfaceC1065d0.impl().ifPresent(new Y1.d(28));
                                        baseModule = (BaseModule) activityBase3.Si().f18266i;
                                        if (baseModule != null) {
                                        }
                                        i iVar = new i();
                                        iVar.f3746a = "key_mimoji_click";
                                        g gVar = new g();
                                        gVar.f3742a = new LinkedHashMap();
                                        gVar.b = new LinkedHashMap();
                                        gVar.e = new LinkedHashMap();
                                        iVar.b = gVar;
                                        S.l(iVar, "attr_feature_name", "mimoji_click_create_capture", "attr_operate_state", "create");
                                        return;
                                    }
                                }
                            } catch (InterruptedException e2) {
                                e = e2;
                                str3 = str2;
                            }
                            ce.l.f11798z = avatar.clone();
                            ce.l.f11796A = avatar.clone();
                            ce.l.f11797B = avatarItem;
                            avatarItem.e = false;
                            this.f22474s.f8615p = 203;
                            ActivityBase activityBase32 = activityBase;
                            activityBase32.runOnUiThread(new RunnableC0541c(4));
                            InterfaceC1065d0.impl().ifPresent(new Y1.d(28));
                            baseModule = (BaseModule) activityBase32.Si().f18266i;
                            if (baseModule != null) {
                                baseModule.getCameraManager().j(1);
                            }
                            i iVar2 = new i();
                            iVar2.f3746a = "key_mimoji_click";
                            g gVar2 = new g();
                            gVar2.f3742a = new LinkedHashMap();
                            gVar2.b = new LinkedHashMap();
                            gVar2.e = new LinkedHashMap();
                            iVar2.b = gVar2;
                            S.l(iVar2, "attr_feature_name", "mimoji_click_create_capture", "attr_operate_state", "create");
                            return;
                        }
                        Cc.b.b(4, "PTAHelper", "generate finishes image file is bad");
                        aVar4.f4176a = "image file is bad";
                    }
                }
                bArrF = null;
                if (bArrF == null) {
                }
            } else {
                Cc.b.b(4, "PTAHelper", "generate finishes pta sdk not init or init fail");
                aVar4.f4176a = "pta sdk not init or init fail";
            }
            reentrantLock.unlock();
            avatarItem = null;
            if (TextUtils.isEmpty((String) aVar4.f4176a)) {
            }
            C3635a.f30150h.addAll(Arrays.asList(Id.a.e));
            if (avatar != 0) {
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void S() {
        Log.d("MIMOJI_MimojiFu2ControlImpl", "releaseFuData:begin ", new Object[0]);
        this.f22439Y.set(true);
        nd.e eVar = this.f22447e0;
        if (eVar != null && eVar.f26760g.get()) {
            nd.e eVar2 = this.f22447e0;
            eVar2.f26771r = null;
            eVar2.f26760g.set(false);
            eVar2.b.businessSupport.setEnableTrigger(false);
            eVar2.b.processorConfig.setEnableFaceProcessor(false, false);
            eVar2.b.processorConfig.setEnableHumanProcessor(false, false);
            if (((Avatar) eVar2.e.b) != null) {
                ((Avatar) eVar2.e.b).animationGraph.setAnimationGraphParam("ItemAnimActive", false, false);
                ((Avatar) eVar2.e.b).processorConfig.setEnableFaceProcessorRotateByHeadCenter(false, false);
                ((Avatar) eVar2.e.b).processorConfig.setInstanceEnableHumanAnimDriver(false, false);
            }
            sd.c cVar = eVar2.f26764k;
            if (cVar != null) {
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new i1.f(cVar, 7));
            }
            eVar2.f26774u.removeCallbacksAndMessages(null);
        }
        FURenderKit.getInstance().setInputCameraTextureCacheCount(0);
        FURenderKit.getInstance().setOutputResolution(0, 0);
        FURenderKit.getInstance().release();
        this.f22474s.b = false;
        Log.d("MIMOJI_MimojiFu2ControlImpl", "releaseFuData: end", new Object[0]);
    }

    public final void T() {
        this.f22474s.f8603a = true;
        C3090f c3090f = this.f22460l;
        if (c3090f == null) {
            return;
        }
        this.f22470q.loadAIProcessor(Id.b.b, FUAITypeEnum.FUAITYPE_FACEPROCESSOR);
        c3090f.t(new k(this, 12));
    }

    @Override // Yc.b
    public final void Xb(String str) {
        v vVar = this.f22474s;
        AvatarItem avatarItem = (AvatarItem) vVar.a(1);
        if (this.f22447e0 == null) {
            return;
        }
        if (TtmlNode.TAG_HEAD.equals(str)) {
            this.f22447e0.e();
            vVar.f8616q = false;
            if (avatarItem != null) {
                i iVar = new i();
                iVar.f3746a = "key_mimoji_click";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                S.l(iVar, "attr_mimoji_type", avatarItem.f15870id, "attr_operate_state", "mimoji_change_head");
            }
            MimojiItem mimojiItemA = vVar.a(2);
            if (mimojiItemA == null || !TtmlNode.TAG_BODY.equals(((MimojiBgItem) mimojiItemA).f19365f)) {
                return;
            }
            this.f22447e0.c();
            vVar.i(null, 2);
            return;
        }
        if (TtmlNode.TAG_BODY.equals(str)) {
            vVar.e = 100;
            this.f22451g0 = true;
            Eh(null);
            nd.e eVar = this.f22447e0;
            int i10 = eVar.f26768o;
            eVar.f26761h.set(true);
            if (i10 != -1) {
                eVar.f26768o = i10;
            }
            FUSceneKit.getInstance().executeGLAction(new nd.d(eVar, 0), false);
            nd.e eVar2 = this.f22447e0;
            boolean z4 = f22435v0;
            eVar2.f26773t = z4;
            eVar2.f26765l.setHumanProcessorEnableHandProcessor(z4);
            if (((Avatar) eVar2.e.b) != null) {
                ((Avatar) eVar2.e.b).processorConfig.setEnableInstanceRiggingRetargeterBreathPalm(true ^ z4, false);
            }
            this.f22447e0.f(f22434u0);
            if (avatarItem != null) {
                i iVar2 = new i();
                iVar2.f3746a = "key_mimoji_click";
                g gVar2 = new g();
                gVar2.f3742a = new LinkedHashMap();
                gVar2.b = new LinkedHashMap();
                gVar2.e = new LinkedHashMap();
                iVar2.b = gVar2;
                S.l(iVar2, "attr_mimoji_type", avatarItem.f15870id, "attr_operate_state", "mimoji_change_body");
            }
        }
    }

    @JacocoForceIgnore
    public final void Z() {
        BaseModule baseModule;
        g.a.f8386a.d(InterfaceC1075i0.class).ifPresent(new a2.d(26));
        this.f22474s.h(0);
        if (B() != null && (baseModule = (BaseModule) B().Si().f18266i) != null) {
            baseModule.getCameraManager().j(1);
        }
        this.f22476t.post(this.f22477t0);
    }

    @Override // Yc.b
    public final void d8() {
        Log.d("MIMOJI_MimojiFu2ControlImpl", "toggleRender: ", new Object[0]);
        this.f22439Y.set(false);
        C3090f c3090f = this.f22460l;
        if (c3090f == null || this.f22447e0 == null) {
            return;
        }
        v vVar = this.f22474s;
        int i10 = vVar.f8615p;
        if (!vVar.c()) {
            boolean z4 = i10 == 203;
            Optional<Yc.f> optionalImpl = Yc.f.impl();
            int i11 = z4 ? 2 : 1;
            if (optionalImpl.isPresent()) {
                optionalImpl.get().g0(i11);
            } else {
                vVar.j(vVar.b(i11));
            }
        }
        c3090f.t(new E2(this, 28));
    }

    public final void h0(Image image) {
        int iE;
        Rect rect;
        int i10;
        Rect cropRect = image.getCropRect();
        int iWidth = cropRect.width();
        Image.Plane[] planes = image.getPlanes();
        int iHeight = cropRect.height();
        byte[] bArr = this.f22444c;
        int i11 = 0;
        if (bArr == null || bArr.length < planes[0].getRowStride()) {
            this.f22444c = new byte[planes[0].getRowStride()];
        }
        int i12 = 1;
        int i13 = 1;
        int i14 = 0;
        int i15 = 0;
        while (i14 < planes.length) {
            if (i14 != 0) {
                if (i14 == i12) {
                    i15 = (iWidth * iHeight) + i12;
                } else if (i14 == 2) {
                    i15 = iWidth * iHeight;
                }
                i13 = 2;
            } else {
                i13 = i12;
                i15 = i11;
            }
            ByteBuffer buffer = planes[i14].getBuffer();
            int rowStride = planes[i14].getRowStride();
            int pixelStride = planes[i14].getPixelStride();
            int i16 = i14 == 0 ? i11 : i12;
            int i17 = iWidth >> i16;
            int i18 = iHeight >> i16;
            buffer.position(((cropRect.left >> i16) * pixelStride) + ((cropRect.top >> i16) * rowStride));
            int i19 = 0;
            while (i19 < i18) {
                if (pixelStride == 1 && i13 == 1) {
                    buffer.get(this.d, i15, i17);
                    i15 += i17;
                    rect = cropRect;
                    i10 = iWidth;
                    iE = i17;
                } else {
                    iE = C0542c0.e(i17, 1, pixelStride, 1);
                    rect = cropRect;
                    buffer.get(this.f22444c, 0, iE);
                    int i20 = 0;
                    while (i20 < i17) {
                        this.d[i15] = this.f22444c[i20 * pixelStride];
                        i15 += i13;
                        i20++;
                        iWidth = iWidth;
                    }
                    i10 = iWidth;
                }
                if (i19 < i18 - 1) {
                    buffer.position((buffer.position() + rowStride) - iE);
                }
                i19++;
                cropRect = rect;
                iWidth = i10;
            }
            i14++;
            i12 = 1;
            i11 = 0;
        }
    }

    @Override // Yc.b
    public final boolean h4(final AvatarItem avatarItem) {
        if (avatarItem == null) {
            return false;
        }
        if (this.f22474s.e != 100) {
            if (this.f22447e0 == null) {
                Log.e("MIMOJI_MimojiFu2ControlImpl", "changeCartoonAvatar glBusiness is not initialize", new Object[0]);
                return false;
            }
            String str = avatarItem.f19358j;
            Log.d("MIMOJI_MimojiFu2ControlImpl", N2.g(" avatarItemSelect cartoon_item : ", str), new Object[0]);
            c1.impl().ifPresent(new com.android.camera.features.mode.capture.i(25));
            AvatarItem avatarItem2 = (AvatarItem) this.f22474s.a(1);
            if (str.equals("close_state")) {
                nd.e eVar = this.f22447e0;
                eVar.f26768o = 0;
                eVar.e.b = null;
                eVar.b.removeAllAvatar(null, false);
                this.f22447e0.c();
                this.f22474s.i(null, 2);
            } else if (avatarItem2 == null || !avatarItem2.f19358j.equals(str) || !str.equals(((AvatarItem) this.f22447e0.e.f3500a).f19358j)) {
                this.f22447e0.b(avatarItem);
                i iVar = new i();
                iVar.f3746a = "key_mimoji_click";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("cartoon - " + avatarItem.f15870id, "attr_mimoji_type");
                iVar.d();
            }
            this.f22474s.i(avatarItem, 1);
            return true;
        }
        String str2 = avatarItem.f19358j;
        Log.d("MIMOJI_MimojiFu2ControlImpl", N2.g(" avatarItemSelect human_item : ", str2), new Object[0]);
        if (str2 == null || str2.equals("add_state")) {
            return false;
        }
        if (this.f22447e0 == null) {
            Log.e("MIMOJI_MimojiFu2ControlImpl", "changeHumanAvatar glBusiness is not initialize", new Object[0]);
            return false;
        }
        AvatarItem avatarItem3 = (AvatarItem) this.f22474s.a(1);
        AvatarItem avatarItem4 = (AvatarItem) this.f22447e0.e.f3500a;
        if (str2.equals("close_state")) {
            nd.e eVar2 = this.f22447e0;
            eVar2.f26768o = 0;
            eVar2.e.b = null;
            eVar2.b.removeAllAvatar(null, false);
            this.f22447e0.c();
            this.f22474s.i(null, 2);
            this.f22474s.f8616q = false;
            c1.impl().ifPresent(new C1528o(14));
        } else if (avatarItem3 == null || avatarItem4 == null || !str2.equals(avatarItem3.f19358j) || !str2.equals(avatarItem4.f19358j)) {
            FUSceneKit.getInstance().executeGLAction(new InterfaceC2906a() { // from class: hd.e
                @Override // lf.InterfaceC2906a
                public final Object invoke() {
                    this.f22433a.f22447e0.a(Gd.d.f3091h.g().indexOf(avatarItem));
                    return null;
                }
            }, false);
            c1.impl().ifPresent(new Y1.d(29));
            i iVar2 = new i();
            iVar2.f3746a = "key_mimoji_click";
            Ib.g gVar2 = new Ib.g();
            gVar2.f3742a = new LinkedHashMap();
            gVar2.b = new LinkedHashMap();
            gVar2.e = new LinkedHashMap();
            iVar2.b = gVar2;
            iVar2.c("person - " + avatarItem.f15870id, "attr_mimoji_type");
            iVar2.d();
        }
        this.f22474s.i(avatarItem, 1);
        return true;
    }

    public final void n(J2 j22, int i10, C2341f c2341f, int i11, O5.d dVar) {
        boolean z4 = C3593b.f29847h;
        boolean zO0 = C3593b.C0436b.f29857a.o0();
        Q0.e eVar = this.f22441a;
        float[] fArr = this.f22462m;
        if (zO0) {
            int i12 = this.f22474s.f8610k == 2 ? (-(j22.b - i10)) / 2 : 0;
            eVar.a(c2341f, fArr, new Rect(0, i12, i11, i10 - i12));
        } else {
            eVar.a(c2341f, fArr, j22.e);
        }
        dVar.b(eVar);
    }

    @Override // Yc.b
    public final void qf() {
        C3090f c3090f;
        this.f22451g0 = true;
        v vVar = this.f22474s;
        if (vVar.d() || vVar.e() || (c3090f = this.f22460l) == null) {
            return;
        }
        c3090f.t(new RunnableC2700b(this, 1));
        ExecutorService executorService = this.f22450g;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(Yc.b.class, this);
        ((v) Z.a.d().a(v.class)).reset();
    }

    @Override // Yc.b
    public final void releaseRender() {
        this.f22439Y.set(false);
        C3090f c3090f = this.f22460l;
        if (c3090f == null) {
            return;
        }
        v vVar = this.f22474s;
        final int i10 = vVar.f8615p;
        if (!vVar.g() || i10 == 203) {
            return;
        }
        if (i10 == 201) {
            s();
        }
        c3090f.t(new Runnable() { // from class: hd.d
            @Override // java.lang.Runnable
            public final void run() {
                f fVar = this.f22432a;
                fVar.S();
                fVar.f22476t.post(new M2.a(fVar, i10, 6));
            }
        });
    }

    public final void s() {
        try {
            this.f22450g.execute(new RunnableC2700b(this, 0));
        } catch (RejectedExecutionException e) {
            Log.e("MIMOJI_MimojiFu2ControlImpl", "executeDownVersionJson fail " + e, new Object[0]);
        }
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(Yc.b.class, this);
        this.f22474s.reset();
        Gd.d.f3091h.getClass();
        Gd.d.f3092i.clear();
    }
}
