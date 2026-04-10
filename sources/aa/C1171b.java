package aa;

import A.C0564g2;
import A3.C0713o;
import Bg.o;
import C3.C0774b;
import Eg.B;
import O1.C0967a;
import O1.g;
import V3.InterfaceC1088p;
import V3.InterfaceC1108z0;
import V3.R0;
import Wb.f;
import We.s;
import Xb.C;
import ba.AbstractC1364a;
import ba.d;
import ba.h;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.android.camera.module.C1552o;
import com.android.camera.module.Camera2Module;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import e3.C2253a;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import java.io.File;
import kotlin.jvm.internal.k;
import lf.l;

/* JADX INFO: renamed from: aa.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C1171b extends AbstractC1364a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final boolean f10825n = f.c("camera.hand_gesture.dump", false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C1552o f10826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile FlowableEmitter<h> f10827j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f10828k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f10829l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f10830m;

    /* JADX INFO: renamed from: aa.b$a */
    public static final /* synthetic */ class a extends k implements l<h, Boolean> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
        @Override // lf.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Boolean invoke(h hVar) {
            boolean z4;
            h p02 = hVar;
            kotlin.jvm.internal.l.f(p02, "p0");
            C1171b c1171b = (C1171b) this.receiver;
            int iMax = Math.max(((Camera2Module) c1171b.f11463a.f11473a.b).lambda$generateDecoderParams$19().intValue(), 0);
            int i10 = c1171b.f11463a.b;
            c1171b.f10826i.getClass();
            int i11 = Camera2Module.lambda$getHandGestureDecoderFactory$0().booleanValue() ? (i10 + iMax) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY : ((i10 - iMax) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
            C2253a c2253a = e.f10832a;
            byte[] data = p02.f11475a;
            int i12 = p02.b;
            int i13 = p02.f11476c;
            kotlin.jvm.internal.l.f(data, "data");
            C2253a c2253a2 = e.f10832a;
            synchronized (c2253a2) {
                if (c2253a2.b) {
                    z4 = c2253a2.f21582a.detectGesture(data, i12, i13, i11) > 0;
                }
            }
            Log.d(c1171b.f10828k, "decode: hasDetected=" + z4 + ", correctDegree=" + i11, new Object[0]);
            if (C1171b.f10825n) {
                boolean z7 = ba.d.e;
                File externalFilesDir = Global.getContext().getExternalFilesDir(null);
                kotlin.jvm.internal.l.c(externalFilesDir);
                d.a.a(p02, externalFilesDir, "handgesture", "hand", String.valueOf(z4));
            }
            return Boolean.valueOf(z4);
        }
    }

    /* JADX INFO: renamed from: aa.b$b, reason: collision with other inner class name */
    public static final /* synthetic */ class C0166b extends k implements l<Boolean, s> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final s invoke(Boolean bool) {
            boolean zBooleanValue = bool.booleanValue();
            C1171b c1171b = (C1171b) this.receiver;
            c1171b.getClass();
            if (((Boolean) R0.impl().map(new g(new B(4), 2)).orElse(Boolean.TRUE)).booleanValue()) {
                Log.d(c1171b.f10828k, "onDetectionDone: is busy, return", new Object[0]);
            } else if (((Boolean) InterfaceC1108z0.impl().map(new C1170a(new O1.h(2), 0)).orElse(Boolean.FALSE)).booleanValue()) {
                Log.d(c1171b.f10828k, "onDetectionDone: mode changing, return", new Object[0]);
            } else if (zBooleanValue && c1171b.f11465f) {
                Log.d(c1171b.f10828k, "onDetectionDone: triggering countdown capture...", new Object[0]);
                InterfaceC1088p.impl().ifPresent(new C0713o(new J2.b(3), 8));
                c1171b.f11465f = false;
            }
            return s.f9920a;
        }
    }

    public C1171b(d dVar) {
        super(dVar);
        this.f10826i = dVar.e;
        this.f10828k = "HandGestureDecoder";
        this.f10829l = 5000;
        this.f10830m = 62L;
    }

    @Override // ba.AbstractC1364a
    public final long a() {
        return this.f10830m;
    }

    @Override // ba.AbstractC1364a
    public final int b() {
        return this.f10829l;
    }

    @Override // ba.AbstractC1364a
    public final String e() {
        return this.f10828k;
    }

    @Override // ba.AbstractC1364a
    public final boolean h() {
        return super.h() && e.f10832a.b;
    }

    @Override // ba.AbstractC1364a
    public final void j(h hVar) {
        n();
        FlowableEmitter<h> flowableEmitter = this.f10827j;
        if (flowableEmitter != null) {
            flowableEmitter.onNext(hVar);
        }
    }

    @Override // ba.AbstractC1364a
    public final void k() {
        int i10 = 2;
        int i11 = 4;
        C2253a c2253a = e.f10832a;
        e.f10833c.set(this.f11463a.hashCode());
        ((C) e.b.getValue()).a(C.b.f10107a);
        Flowable.create(new C0564g2(this, i11), BackpressureStrategy.DROP).observeOn(CameraSchedulers.sCameraWorkScheduler, false, 1).onBackpressureDrop(new E2.e(new C0774b(3), 3)).doAfterNext(new Tc.f(new o(6), i10)).filter(new G3.a(new C0967a(this, 1), 5)).map(new G3.b(new a(1, this, C1171b.class, "decode", "decode(Lcom/xiaomi/camera/decoder/preview/PreviewImage;)Z", 0), i10)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new E2.g(new C0166b(1, this, C1171b.class, "onDetectionDone", "onDetectionDone(Z)V", 0), i11));
    }

    @Override // ba.AbstractC1364a
    public final void l() {
        super.l();
        FlowableEmitter<h> flowableEmitter = this.f10827j;
        if (flowableEmitter != null) {
            flowableEmitter.onComplete();
        }
        this.f10827j = null;
        C2253a c2253a = e.f10832a;
        if (e.f10833c.get() == this.f11463a.hashCode()) {
            ((C) e.b.getValue()).a(C.b.b);
        }
        Log.d(this.f10828k, "quit: done", new Object[0]);
    }

    @Override // ba.AbstractC1364a
    public final void m() {
        super.m();
        this.f11465f = true;
    }
}
