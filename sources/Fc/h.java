package Fc;

import A.RunnableC0571i;
import P5.W0;
import Te.a;
import Xb.C;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.opengl.EGL14;
import android.os.Bundle;
import android.text.TextUtils;
import ce.q;
import com.android.camera.ActivityBase;
import com.android.camera.features.mode.doc.DocModule;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.module.CloneModule;
import com.android.camera.module.video.VideoCastModule;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.support.FUSDKController;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import com.xiaomi.milab.videosdk.XmsTimeline;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import md.C2975a;
import ob.C3107a;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2852a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2853c;

    public /* synthetic */ h(int i10, Object obj, Object obj2) {
        this.f2852a = i10;
        this.b = obj;
        this.f2853c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.video.VideoCastModule.kj(com.android.camera.module.video.VideoCastModule, android.os.Bundle):void */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11;
        int i12;
        switch (this.f2852a) {
            case 0:
                FragmentLiveReview fragmentLiveReview = (FragmentLiveReview) this.b;
                if (fragmentLiveReview.b == null || fragmentLiveReview.f18774d0 || fragmentLiveReview.f18779g0 != 1) {
                    return;
                }
                fragmentLiveReview.yh(2);
                fragmentLiveReview.b.f();
                fragmentLiveReview.b.e((SurfaceTexture) this.f2853c);
                fragmentLiveReview.f18799q0 = true;
                return;
            case 1:
                Oc.h hVar = (Oc.h) this.b;
                hVar.m();
                hVar.f6231a0 = hVar.f6245k + File.separator + new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.ENGLISH).format(new Date()) + FUMediaConstants.VIDEO_FORMAT_MP4;
                XmsTimeline xmsTimeline = a.C0103a.f8632a.d;
                if (xmsTimeline != null) {
                    int i13 = hVar.f6241h;
                    int i14 = hVar.f6239g;
                    if (C3294f.f28108n) {
                        int iF = C3294f.f((ActivityBase) this.f2853c);
                        i11 = hVar.f6239g;
                        i10 = iF;
                        i12 = hVar.f6241h;
                    } else {
                        i10 = 0;
                        i11 = i13;
                        i12 = i14;
                    }
                    String str = hVar.f6231a0;
                    int i15 = hVar.f6239g * hVar.f6241h * 10;
                    boolean zIsEmpty = TextUtils.isEmpty(hVar.f6246l);
                    double d = hVar.f6248n;
                    xmsTimeline.startRecordPreview(str, i11, i12, hVar.f6243i, i15, 1, hVar.f6226V, hVar.f6227W, hVar.f6228Y, i10, zIsEmpty ? 1 : 0, 1, d, 1);
                    Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC0571i(hVar, 5));
                    return;
                }
                return;
            case 2:
                C c6 = (C) this.b;
                C.b bVar = (C.b) this.f2853c;
                c6.getClass();
                Log.d("SDKInitHelper", "processEvent: task started " + bVar, new Object[0]);
                C.a aVar = c6.b;
                if (bVar == C.b.f10107a) {
                    aVar.a();
                } else {
                    aVar.b();
                }
                synchronized (c6) {
                    c6.f10105a.poll();
                    c6.b();
                    break;
                }
                return;
            case 3:
                ((CloneModule) this.b).lambda$onNewUriArrived$9((Uri) this.f2853c);
                return;
            case 4:
                ((VideoCastModule) this.b).lambda$onRemoteControlRequest$0((Bundle) this.f2853c);
                return;
            case 5:
                LiveModuleSubVV.lambda$onNewUriArrived$13((String) this.b, (Uri) this.f2853c);
                return;
            case 6:
                ((DocModule) this.b).lambda$onShutter$0((W0) this.f2853c);
                return;
            case 7:
                String str2 = GalleryContainerManager.f15485s;
                GalleryContainerManager galleryContainerManager = (GalleryContainerManager) this.b;
                m3.m mVar = (m3.m) this.f2853c;
                galleryContainerManager.getClass();
                if (mVar == null) {
                    Log.w(GalleryContainerManager.f15485s, "dealData outerItemPara == null", new Object[0]);
                    return;
                }
                Log.d(GalleryContainerManager.f15485s, "outer2Inner: null", new Object[0]);
                com.android.camera.litegallery.a aVar2 = new com.android.camera.litegallery.a();
                aVar2.f15537a = 1;
                aVar2.f15540g = false;
                aVar2.f15538c = null;
                aVar2.e = false;
                aVar2.b = 0;
                aVar2.f15539f = null;
                throw null;
            case 8:
                FUSDKController.INSTANCE.createEGLContext();
                EGL14.eglGetCurrentContext();
                C2975a c2975a = (C2975a) this.b;
                c2975a.getClass();
                ((CountDownLatch) this.f2853c).countDown();
                ce.n nVar = c2975a.b;
                if (nVar != null) {
                    Log.d("MIMOJI_EmoticonPresenterImpl", "onCreateSurface: init gl environment", new Object[0]);
                    q qVar = nVar.f11823a;
                    if (qVar.d == null) {
                        Scene sceneA = qVar.e.a();
                        qVar.d = sceneA;
                        sceneA.cameraAnimation.setAnimation(new FUAnimationBundleData("pta/camera/cam_mengpai_bqt.bundle", "camera"), false);
                        qVar.d.cameraAnimationGraph.setAnimationGraphParam("BaseBlendNodeBlendTime0", 0.0f, false);
                        qVar.d.setLightingBundle(new FUBundleData("pta/light/light04.bundle", "light"), false);
                        qVar.d.setBackgroundColor(new FUColorRGBData(255.0d, 255.0d, 255.0d), false);
                    }
                    FURenderKit.getInstance().bindGLThread();
                    FURenderKit.getInstance().getSceneManager().addScene(qVar.d, new a(nVar, 6), false);
                    return;
                }
                return;
            default:
                ob.q qVar2 = (ob.q) this.b;
                qVar2.getClass();
                Z.a.g().f20609l = true;
                C3107a c3107a = qVar2.f27197c;
                if (c3107a != null) {
                    c3107a.f27162f = true;
                }
                ob.j jVar = qVar2.f27198f;
                ob.d dVar = jVar.f27189a;
                String str3 = (String) this.f2853c;
                if (dVar == null) {
                    jVar.f27189a = new ob.d(new ob.i(jVar), str3);
                } else {
                    Log.d("FileChannelSession", "startClient:client = null", new Object[0]);
                }
                Iterator it = qVar2.b.iterator();
                while (it.hasNext()) {
                    ((ob.k) it.next()).onFriendReady(str3);
                }
                return;
        }
    }
}
