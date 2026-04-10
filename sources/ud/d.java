package ud;

import A3.C2;
import Bg.l;
import Xb.t;
import ae.C1183c;
import android.text.TextUtils;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.enumeration.FUAITypeEnum;
import com.faceunity.core.faceunity.FUAIKit;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.faceunity.FURenderManager;
import com.faceunity.core.faceunity.FUSceneKit;
import com.faceunity.fuauth_helper.FUAuth;
import com.faceunity.toolbox.utils.FULogger;
import com.xiaomi.camera.rx.CameraSchedulers;
import hd.f;
import io.reactivex.Scheduler;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import nd.e;
import o5.C3090f;
import vd.C3507a;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static void a(f.a aVar) throws Throwable {
        Scene scene;
        C3090f c3090f;
        Cc.b.b(0, "FaceUnityHelper", "bindControlBundle starts");
        Gd.d dVar = Gd.d.f3091h;
        String str = Id.b.f3749a;
        String strJ = dVar.j(str);
        if (TextUtils.isEmpty(strJ)) {
            Cc.b.b(4, "FaceUnityHelper", "bindControlBundle controllerCppPath isEmpty");
        } else {
            if (t.i(strJ)) {
                FUSceneKit.getInstance().bindControlBundle(new FUBundleData(strJ, str));
                Cc.b.b(1, "FaceUnityHelper", "bindControlBundle finishes");
                String str2 = C3507a.f29375a;
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdir();
                }
                String str3 = C3507a.b;
                File file2 = new File(str3);
                if (!file2.exists()) {
                    file2.mkdir();
                }
                FUSceneKit.getInstance().setProgramBinaryDirectory(str2);
                FUAIKit.getInstance().setAICacheDirectory(str3);
                Cc.b.b(1, "FaceUnityHelper", "initFaceUnity registerFURender finishes SUCCESS");
                if (aVar != null) {
                    Cc.b.b(0, "MIMOJI_MimojiFu2ControlImpl", "nama onSuccess:  code:0");
                    FUAIKit.getInstance().releaseAllAIProcessor();
                    FURenderKit.getInstance().setInputCameraTextureCacheCount(0);
                    FURenderKit.getInstance().setOutputResolution(0, 0);
                    FURenderKit.getInstance().release();
                    f fVar = f.this;
                    if (fVar.f22438W.get()) {
                        fVar.s();
                    } else {
                        fVar.f22437V.set(true);
                    }
                    nd.f fVar2 = new nd.f(dVar.h());
                    fVar.f22472r = fVar2;
                    e eVar = fVar2.f26776a;
                    fVar.f22447e0 = eVar;
                    if (eVar == null || (scene = eVar.b) == null || (c3090f = fVar.f22460l) == null) {
                        Cc.b.b(4, "MIMOJI_MimojiFu2ControlImpl", "onSurfaceCreated mScene isEmpty");
                        return;
                    }
                    scene.setEnableShadow(true);
                    FUAIKit.getInstance().setAICacheDirectory(str3);
                    fVar.f22470q.loadAIProcessor(Id.b.b, FUAITypeEnum.FUAITYPE_FACEPROCESSOR);
                    c3090f.t(new C2(aVar, 14));
                    return;
                }
                return;
            }
            Cc.b.b(4, "FaceUnityHelper", "bindControlBundle controllerCppFile isNotExists");
        }
        if (aVar != null) {
            Cc.b.b(4, "MIMOJI_MimojiFu2ControlImpl", "nama onErrorNama:bindControlBundle error");
            f.this.f22475s0 = null;
        }
    }

    public static void b(final String str, final f.a aVar) throws UnsatisfiedLinkError {
        Cc.b.b(0, "FaceUnityHelper", "initFaceUnity sourcePath:" + str);
        final byte[] exAuth = FUAuth.getExAuth();
        final byte[] bArrFuAuth = FUAuth.fuAuth();
        C1183c c1183cA = C1183c.a();
        c1183cA.f10853a = bArrFuAuth;
        c1183cA.b = exAuth;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final ReentrantLock reentrantLock = new ReentrantLock(true);
        Scheduler scheduler = CameraSchedulers.sCameraWorkScheduler;
        l.u(scheduler, new Runnable() { // from class: ud.a
            @Override // java.lang.Runnable
            public final void run() {
                AtomicInteger atomicInteger2 = atomicInteger;
                f.a aVar2 = aVar;
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                StringBuilder sb2 = new StringBuilder("initFaceUnity DataCenter initDir starts sourcePath:");
                String str2 = str;
                sb2.append(str2);
                Cc.b.b(0, "FaceUnityHelper", sb2.toString());
                Gd.d.f3091h.k(str2);
                Cc.b.b(1, "FaceUnityHelper", "initFaceUnity DataCenter initDir finishes sourcePath:" + str2);
                ReentrantLock reentrantLock2 = reentrantLock;
                reentrantLock2.lock();
                try {
                    if (atomicInteger2.get() == 2) {
                        d.a(aVar2);
                        Cc.b.b(1, "FaceUnityHelper", "initFaceUnity registerFURender finishes SUCCESS ");
                    }
                    atomicBoolean2.set(true);
                    reentrantLock2.unlock();
                } catch (Throwable th2) {
                    reentrantLock2.unlock();
                    throw th2;
                }
            }
        });
        FURenderManager.setKitDebug(FULogger.LogLevel.DEBUG);
        FURenderManager.setCoreDebug(FULogger.LogLevel.INFO);
        l.u(scheduler, new Runnable() { // from class: ud.b
            @Override // java.lang.Runnable
            public final void run() {
                Cc.b.b(0, "FaceUnityHelper", "initFaceUnity registerFURender starts");
                final ReentrantLock reentrantLock2 = reentrantLock;
                final AtomicBoolean atomicBoolean2 = atomicBoolean;
                final AtomicInteger atomicInteger2 = atomicInteger;
                final f.a aVar2 = aVar;
                FURenderManager.registerFURender(bArrFuAuth, exAuth, new FURenderManager.RegisterCallback() { // from class: ud.c
                    @Override // com.faceunity.core.faceunity.FURenderManager.RegisterCallback
                    public final void onRegister(int i10, String str2) {
                        AtomicBoolean atomicBoolean3 = atomicBoolean2;
                        AtomicInteger atomicInteger3 = atomicInteger2;
                        f.a aVar3 = aVar2;
                        if (i10 == -1) {
                            atomicInteger3.set(1);
                            Cc.b.b(4, "FaceUnityHelper", "initFaceUnity registerFURender finishes FAILED");
                            if (aVar3 != null) {
                                Cc.b.b(4, "MIMOJI_MimojiFu2ControlImpl", "nama onErrorNama:" + str2);
                                f.this.f22475s0 = null;
                                return;
                            }
                            return;
                        }
                        if (i10 != 0) {
                            return;
                        }
                        ReentrantLock reentrantLock3 = reentrantLock2;
                        reentrantLock3.lock();
                        try {
                            if (atomicBoolean3.get()) {
                                d.a(aVar3);
                                Cc.b.b(1, "FaceUnityHelper", "initFaceUnity registerFURender finishes SUCCESS");
                                atomicInteger3.set(3);
                            } else {
                                atomicInteger3.set(2);
                            }
                            reentrantLock3.unlock();
                        } catch (Throwable th2) {
                            reentrantLock3.unlock();
                            throw th2;
                        }
                    }
                });
            }
        });
    }
}
