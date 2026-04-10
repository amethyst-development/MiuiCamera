package A;

import A3.C0671c2;
import P5.AbstractC0985a0;
import Te.a;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.view.Surface;
import android.view.View;
import androidx.room.QueryInterceptorDatabase;
import androidx.view.ComponentDialog;
import com.android.camera.ThermalDetector;
import com.android.camera.features.mode.street.StreetModule;
import com.android.camera.fragment.aiwatermark.adapter.WatermarkAdapter;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera.fragment.watermark.wmSettingV2.preview.FragmentWatermarkPreview;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogU;
import com.android.camera.module.CloneModule;
import com.android.camera.module.FilmDreamModule;
import com.android.camera.module.VideoModule;
import com.android.camera.module.pano.PanoramaModuleBase;
import com.android.camera2.compat.theme.custom.mm.filter.MasterFilterSelectView;
import com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentIDCard;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milive.mode.MiLiveMasterModule;
import f6.C2341f;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.widget.Spinner;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f151a;
    public final /* synthetic */ Object b;

    public /* synthetic */ S3(Object obj, int i10) {
        this.f151a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.activity.ComponentDialog.a(androidx.activity.ComponentDialog):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess.Ac(com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.FilmDreamModule.r9(com.android.camera.module.FilmDreamModule):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.pano.PanoramaModuleBase.C9(com.android.camera.module.pano.PanoramaModuleBase):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.filter.MasterFilterSelectView.a(com.android.camera2.compat.theme.custom.mm.filter.MasterFilterSelectView):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager.b(com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarExpandManager):void */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        float fWidth;
        float fHeight;
        switch (this.f151a) {
            case 0:
                ThermalDetector thermalDetector = (ThermalDetector) this.b;
                if (thermalDetector.f12736g) {
                    thermalDetector.d.unregisterReceiver(thermalDetector.f12735f);
                    thermalDetector.f12736g = false;
                    thermalDetector.f12734c = 0;
                    return;
                }
                return;
            case 1:
                A3.V0 v02 = (A3.V0) this.b;
                v02.f603o.q();
                v02.b = false;
                v02.f592a = false;
                com.android.camera.module.J j10 = v02.f595g.Si().f18266i;
                if (j10.getModuleIndex() == 212) {
                    ((FilmDreamModule) j10).stopVideoRecording(false, false);
                    return;
                }
                return;
            case 2:
                Be.k kVar = (Be.k) this.b;
                kVar.i();
                kVar.j();
                return;
            case 3:
                Spinner.g.this.dismiss();
                return;
            case 4:
                Fc.m mVar = (Fc.m) this.b;
                T0.c cVar = mVar.f2879j;
                if (cVar != null) {
                    cVar.d();
                    mVar.f2879j = null;
                    return;
                }
                return;
            case 5:
                G3.e eVar = (G3.e) this.b;
                eVar.getClass();
                Log.d("CacheImageDecoder", "reset", new Object[0]);
                AtomicBoolean atomicBoolean = eVar.e;
                if (!atomicBoolean.get()) {
                    Log.d("CacheImageDecoder", "already reset", new Object[0]);
                    return;
                }
                if (atomicBoolean.compareAndSet(true, false)) {
                    eVar.f3007i.onComplete();
                    eVar.f3008j.dispose();
                    eVar.f3007i = null;
                    eVar.f3008j = null;
                    ReentrantReadWriteLock.WriteLock writeLock = eVar.f3005g;
                    writeLock.lock();
                    LinkedList<Image> linkedList = eVar.f3002a;
                    try {
                        Iterator<Image> it = linkedList.iterator();
                        while (it.hasNext()) {
                            it.next().close();
                        }
                        linkedList.clear();
                        eVar.f3003c.clear();
                        eVar.b.clear();
                        eVar.d.getAndSet(0);
                        writeLock.unlock();
                        return;
                    } catch (Throwable th2) {
                        writeLock.unlock();
                        throw th2;
                    }
                }
                return;
            case 6:
                int i10 = L3.h.b;
                File file = new File(L3.h.e + "camtombstone-software-APP-" + (((L3.a) this.b).ordinal() + 110014000) + "-noPic-" + new SimpleDateFormat("yyyyMMddHHmmss", Locale.ENGLISH).format(new Date()) + ".txt");
                try {
                    try {
                        boolean zCreateNewFile = file.createNewFile();
                        LogK.i("DFXManager", "createDFXFile: " + file.getName() + " " + (zCreateNewFile ? "success" : "failed"));
                    } finally {
                        L3.h.a(i10);
                    }
                    break;
                } catch (IOException unused) {
                    Log.e("DFXManager", "create DFX file occur IOException", new Object[0]);
                }
                L3.h.a(i10);
                return;
            case 7:
                FragmentWatermarkPreview.Db((FragmentWatermarkPreview) this.b);
                return;
            case 8:
                ((FragmentVlogProProcess) this.b).f19100l0.setVisibility(8);
                return;
            case 9:
                O5.k kVar2 = (O5.k) this.b;
                kVar2.f6008l.set(true);
                kVar2.f6007k.set(false);
                if (kVar2.f6016t == null) {
                    Log.w("ZoomMap", "releaseSurfaceTexture: Null GLCanvas!", new Object[0]);
                    return;
                }
                Log.d("ZoomMap", "releaseSurfaceTexture: E", new Object[0]);
                SurfaceTexture surfaceTexture = kVar2.f6000a;
                if (surfaceTexture != null) {
                    surfaceTexture.setOnFrameAvailableListener(null);
                    O5.d dVar = kVar2.f6016t;
                    SurfaceTexture surfaceTexture2 = kVar2.f6000a;
                    synchronized (dVar.f21999h) {
                        try {
                            if (!surfaceTexture2.isReleased()) {
                                dVar.f21999h.add(surfaceTexture2);
                            }
                        } finally {
                        }
                        break;
                    }
                    kVar2.f6000a = null;
                }
                Surface surface = kVar2.e;
                if (surface != null) {
                    surface.release();
                    kVar2.e = null;
                }
                C2341f c2341f = kVar2.b;
                if (c2341f != null) {
                    c2341f.h();
                    kVar2.b = null;
                }
                f6.k kVar3 = kVar2.f6001c;
                if (kVar3 != null) {
                    kVar3.g();
                    kVar2.f6001c = null;
                }
                f6.k kVar4 = kVar2.d;
                if (kVar4 != null) {
                    kVar4.g();
                    kVar2.d = null;
                }
                kVar2.f6016t.h();
                kVar2.f6016t.f();
                Log.d("ZoomMap", "releaseSurfaceTexture: X", new Object[0]);
                return;
            case 10:
                Oc.c cVar2 = (Oc.c) this.b;
                cVar2.getClass();
                XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
                if (xmsTimeline != null) {
                    Log.d(cVar2.f6199a, "resumePlayer: ", new Object[0]);
                    XmsContext.getInstance().resume(xmsTimeline);
                    cVar2.b.updateState(9);
                    return;
                }
                return;
            case 11:
                Oc.f fVar = (Oc.f) this.b;
                if (fVar.b.f6255u == 5) {
                    return;
                }
                Oc.h hVar = fVar.b;
                if (hVar.f6251q != null) {
                    hVar.i(2);
                    com.android.camera.module.J j11 = Rc.e.this.f8268a.Si().f18266i;
                    if (j11 == null) {
                        return;
                    }
                    if (j11 instanceof MiLiveModule) {
                        ((MiLiveModule) j11).stopVideoRecording(false, true);
                    }
                    if (j11 instanceof MiLiveMasterModule) {
                        a4.d.impl().ifPresent(new F(29));
                        ((MiLiveMasterModule) j11).stopVideoRecording(false, true);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((AbstractC0985a0) this.b).y();
                return;
            case 13:
                WatermarkAdapter watermarkAdapter = (WatermarkAdapter) this.b;
                watermarkAdapter.getClass();
                LogU.i("WatermarkAdapter", "onClick startActivity Settings.ACTION_APPLICATION_DETAILS_SETTINGS negative");
                AlertDialog alertDialog = watermarkAdapter.f13516c;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    watermarkAdapter.f13516c = null;
                    return;
                }
                return;
            case 14:
                V0.h hVar2 = (V0.h) this.b;
                Ce.b bVar = hVar2.e;
                if (bVar != null) {
                    bVar.e();
                    hVar2.e = null;
                }
                com.android.camera.effect.renders.p pVar = hVar2.b;
                if (pVar != null) {
                    pVar.e();
                    hVar2.b = null;
                }
                com.android.camera.effect.renders.p pVar2 = hVar2.f8906c;
                if (pVar2 != null) {
                    pVar2.e();
                    hVar2.f8906c = null;
                }
                com.android.camera.effect.renders.p pVar3 = hVar2.d;
                if (pVar3 != null) {
                    pVar3.e();
                    hVar2.d = null;
                }
                if (hVar2.f8905a != null) {
                    hVar2.f8905a.c();
                    hVar2.f8905a = null;
                    return;
                }
                return;
            case 15:
                LogU.i(((FragmentCloneProcess) this.b).TAG, "showExitConfirm onClick negative");
                return;
            case 16:
                Wc.b bVar2 = (Wc.b) this.b;
                bVar2.getClass();
                Log.v("MIMOJI_MimojiVideoEditorImpl", "[WTP]changeTimbre: E");
                bVar2.k();
                Xb.t.b(Tc.t.f8593i);
                Xb.t.j(Tc.t.f8591g);
                bVar2.s7(0, Tc.t.f8592h);
                Log.v("MIMOJI_MimojiVideoEditorImpl", "[WTP]changeTimbre: X");
                return;
            case 17:
                ((V3.c1) this.b).alertAutoHibernationDescTip("auto_hibernation_desc", 8, oa.f.spaceIsLow_content_timerburst_infinity_storage_priority_immediately, -1L);
                return;
            case 18:
                LogU.i(((FragmentDollyZoomProcess) this.b).TAG, "showExitConfirm onClick negative");
                return;
            case 19:
                FragmentIDCard fragmentIDCard = (FragmentIDCard) this.b;
                fragmentIDCard.getClass();
                boolean zP = C0671c2.p();
                Rect rectI = com.android.camera.data.data.v.i();
                RectF iDCardRectF = fragmentIDCard.f18494a.getIDCardRectF();
                if (fragmentIDCard.d.getWidth() > 0 && (!fragmentIDCard.f18497g || fragmentIDCard.f18498h)) {
                    int width = fragmentIDCard.d.getWidth();
                    int height = fragmentIDCard.d.getHeight();
                    if (Xb.I.d(fragmentIDCard.d)) {
                        fragmentIDCard.d.setTranslationX((width / 2.0f) - C3294f.f28101g);
                    } else {
                        fragmentIDCard.d.setTranslationX((-width) / 2.0f);
                    }
                    fragmentIDCard.d.setTranslationY((-height) / 2.0f);
                    if (C3294f.z()) {
                        C3593b.C0436b.f29857a.getClass();
                        if (C3593b.T()) {
                            fWidth = (iDCardRectF.left + iDCardRectF.right) / 2.0f;
                            fHeight = ((rectI.height() - iDCardRectF.height()) / 4.0f) + iDCardRectF.bottom;
                        } else {
                            fWidth = iDCardRectF.left - ((rectI.width() - iDCardRectF.width()) / 4.0f);
                            fHeight = (iDCardRectF.top + iDCardRectF.bottom) / 2.0f;
                            fragmentIDCard.d.setRotation(90.0f);
                        }
                        View view = fragmentIDCard.d;
                        view.setTranslationX(view.getTranslationX() + fWidth);
                        View view2 = fragmentIDCard.d;
                        view2.setTranslationY(view2.getTranslationY() + fHeight);
                        fragmentIDCard.f18497g = true;
                        fragmentIDCard.f18498h = false;
                    }
                }
                fragmentIDCard.c2(zP);
                return;
            case 20:
                ComponentDialog.onBackPressedDispatcher$lambda$1((ComponentDialog) this.b);
                return;
            case 21:
                QueryInterceptorDatabase.endTransaction$lambda$4((QueryInterceptorDatabase) this.b);
                return;
            case 22:
                ((StreetModule) this.b).lambda$new$0();
                return;
            case 23:
                ((CloneModule) this.b).lambda$stopCaptureToPreviewResult$5();
                return;
            case 24:
                ((FilmDreamModule) this.b).lambda$notifyFirstFrameArrived$9();
                return;
            case 25:
                ((VideoModule) this.b).lambda$notifyFirstFrameArrived$59();
                return;
            case 26:
                ((PanoramaModuleBase) this.b).lambda$notifyFirstFrameArrived$4();
                return;
            case 27:
                ((MasterFilterSelectView) this.b).lambda$init$0();
                return;
            case 28:
                ((TopBarExpandManager) this.b).lambda$new$0();
                return;
            default:
                ((WorkInitializer) this.b).lambda$ensureContextsScheduled$1();
                return;
        }
    }
}
