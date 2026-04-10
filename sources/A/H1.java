package A;

import P5.AbstractC0984a;
import Te.a;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.room.QueryInterceptorStatement;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.android.camera.Camera;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidEdit;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.fragment.settings.CameraCapturePreferenceFragment;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera.guide.DualScreenManager;
import com.android.camera.litegallery.GalleryAdapter;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.FaceView;
import com.android.camera.ui.zoom.ZoomRatioToggleView;
import com.android.camera2.compat.theme.custom.mm.aid.FragmentFriendDisplay;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.material.textfield.TextInputLayout;
import com.xiaomi.camera.mivi.qcom.MockCameraImageReceiver;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.mimoji.gif.FragmentGifEdit;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.internal.app.widget.ActionBarContextView;
import miuix.appcompat.internal.app.widget.ActionBarOverlayLayout;
import miuix.appcompat.internal.app.widget.ActionBarView;
import ob.C3107a;
import ob.b;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44a;
    public final /* synthetic */ Object b;

    public /* synthetic */ H1(Object obj, int i10) {
        this.f44a = i10;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x015a  */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i10;
        int i11 = 4;
        int i12 = 5;
        int i13 = 7;
        Object obj = this.b;
        switch (this.f44a) {
            case 0:
                Camera camera = (Camera) obj;
                LogU.i(camera.f12097W0, "onClick PermissionNotAskDialog allow");
                DualScreenManager.e.a();
                int displayId = camera.getDisplay() == null ? 0 : camera.getDisplay().getDisplayId();
                if (DualScreenManager.e()) {
                    G0.b.b.a().a("go_detailssettings", false);
                    DualScreenManager.c(displayId);
                }
                camera.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + camera.getPackageName())));
                break;
            case 1:
                C0540b3 c0540b3 = (C0540b3) obj;
                Camera camera2 = c0540b3.f262a.get();
                if (camera2 != null) {
                    Log.d("GalleryHelper", "bind service: camera = " + camera2 + ", mIsGalleryServiceBound = " + c0540b3.f263c, new Object[0]);
                    Disposable disposable = c0540b3.e;
                    if (disposable != null) {
                        if (!disposable.isDisposed()) {
                            c0540b3.e.dispose();
                        }
                        c0540b3.e = null;
                    }
                    if (!c0540b3.f263c) {
                        try {
                            P9.c.b().f(100, 6);
                            Intent intent = new Intent("com.miui.gallery.action.BIND_SERVICE");
                            intent.setPackage("com.miui.gallery");
                            intent.putExtra("source", camera2.getPackageName());
                            camera2.bindService(intent, c0540b3.f264f, 5);
                            c0540b3.f263c = true;
                        } catch (Exception e) {
                            Log.w("GalleryHelper", "bindServices error.", e.getCause());
                            return;
                        }
                    }
                    break;
                }
                break;
            case 2:
                A3.r2 r2Var = (A3.r2) obj;
                AlertDialog alertDialog = r2Var.f806l;
                P.i("pref_camera_download_hint_check_on_wifi_checked_key", alertDialog != null && alertDialog.g());
                r2Var.f806l = null;
                break;
            case 3:
                A3.G2 g2 = (A3.G2) obj;
                A3.I2 i22 = g2.f475f;
                if (i22 != null) {
                    if (i22.f495a != null) {
                        Log.d("VlogProPlayer", "release", new Object[0]);
                        XmsContext.getInstance().removeTimeline(i22.f495a);
                        i22.f495a = null;
                        i22.b = null;
                    }
                    g2.f475f = null;
                }
                a.C0103a.f8632a.d();
                Z.a.g().getClass();
                break;
            case 4:
                ImagePrinterManger imagePrinterManger = ImagePrinterManger.f13154a;
                ((ImagePrinterManger) obj).getClass();
                Context context = ImagePrinterManger.f13159i;
                if (context != null && ImagePrinterManger.f13156f) {
                    context.unregisterReceiver(ImagePrinterManger.f13164n);
                    ImagePrinterManger.f13156f = false;
                    break;
                }
                break;
            case 5:
                FragmentPolaroidEdit.Yf((FragmentPolaroidEdit) obj);
                break;
            case 6:
                Hc.g gVar = (Hc.g) obj;
                gVar.e();
                String str = gVar.f3476i + new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.ENGLISH).format(new Date()) + FUMediaConstants.VIDEO_FORMAT_MP4;
                gVar.f3467D = str;
                XmsTimeline xmsTimeline = a.C0103a.f8632a.d;
                int i14 = gVar.f3473f;
                int i15 = gVar.f3474g;
                xmsTimeline.startRecordPreview(str, i14, i15, gVar.f3475h, i14 * i15 * 10, 1, gVar.f3493z, gVar.f3464A, gVar.f3465B, 0, TextUtils.isEmpty(gVar.f3477j) ? 1 : 0, 0, gVar.f3479l, 2);
                break;
            case 7:
                ((View) obj).sendAccessibilityEvent(128);
                break;
            case 8:
                Oc.h hVar = (Oc.h) obj;
                hVar.l();
                hVar.i(8);
                break;
            case 9:
                ((AbstractC0984a.l) obj).b();
                break;
            case 10:
                LogU.i(((FragmentCloneProcess) obj).TAG, "showExitConfirm onClick negative");
                break;
            case 11:
                FragmentZoomToggle fragmentZoomToggle = (FragmentZoomToggle) obj;
                ZoomRatioToggleView zoomRatioToggleView = fragmentZoomToggle.f14127c;
                if (zoomRatioToggleView != null) {
                    zoomRatioToggleView.i();
                    fragmentZoomToggle.f14127c.k(fragmentZoomToggle.e, -1, false);
                    fragmentZoomToggle.f14127c.n(-1, false);
                }
                break;
            case 12:
                QueryInterceptorStatement.simpleQueryForLong$lambda$3((QueryInterceptorStatement) obj);
                break;
            case 13:
                ((FragmentTopMenu) obj).f14797n.sendAccessibilityEvent(128);
                break;
            case 14:
                com.android.camera.module.video.j jVar = (com.android.camera.module.video.j) obj;
                jVar.getClass();
                Log.d("DecibelController", "unregisterReceiver", new Object[0]);
                Context context2 = jVar.f15770c;
                if (context2 != null && jVar.f15771f) {
                    context2.unregisterReceiver(jVar.e);
                    jVar.f15771f = false;
                }
                break;
            case 15:
                float[] fArr = FaceView.f16133i0;
                ((FaceView) obj).setFaceRectVisible(0);
                break;
            case 16:
                ((FragmentFriendDisplay) obj).lambda$showBackProcessDialog$11();
                break;
            case 17:
                ((TextInputLayout) obj).lambda$onGlobalLayout$1();
                break;
            case 18:
                ((MockCameraImageReceiver) obj).openCamera();
                break;
            case 19:
                FragmentGifEdit.Ac((FragmentGifEdit) obj);
                break;
            case 20:
                GalleryAdapter galleryAdapter = (GalleryAdapter) obj;
                LinearLayoutManager linearLayoutManager = galleryAdapter.f15484c;
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1) {
                    Log.w(GalleryAdapter.e, "preloadData skip", new Object[0]);
                } else {
                    int size = (galleryAdapter.f15483a.size() - 1) - iFindFirstVisibleItemPosition;
                    int size2 = (galleryAdapter.f15483a.size() - 1) - iFindLastVisibleItemPosition;
                    GalleryContainerManager galleryContainerManagerD = GalleryContainerManager.d();
                    int iMin = Math.min(size, size2);
                    int iMax = Math.max(size, size2);
                    galleryContainerManagerD.getClass();
                    ArrayList arrayList = galleryContainerManagerD.b;
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    arrayList.clear();
                    int i16 = iMin;
                    while (true) {
                        LinkedList linkedList = galleryContainerManagerD.f15487a;
                        if (i16 > iMax) {
                            for (int i17 = iMax + 1; i17 < linkedList.size(); i17++) {
                                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) linkedList.get(i17);
                                if (i17 <= iMax + 7) {
                                    if (aVar.c()) {
                                        aVar.f(false);
                                        galleryContainerManagerD.k(aVar);
                                    }
                                    arrayList.add(aVar);
                                } else if (aVar.c()) {
                                    for (i10 = iMin - 1; i10 >= 0; i10--) {
                                        com.android.camera.litegallery.a aVar2 = (com.android.camera.litegallery.a) linkedList.get(i10);
                                        if (i10 >= iMin - 7) {
                                            if (aVar2.c()) {
                                                aVar2.f(false);
                                                galleryContainerManagerD.k(aVar2);
                                            }
                                            arrayList.add(aVar2);
                                        } else if (aVar2.c()) {
                                            arrayList2.removeAll(arrayList);
                                            Log.d(GalleryContainerManager.f15485s, "preloadData visible: (" + iMin + "~" + iMax + "), old size: " + arrayList2.size(), new Object[0]);
                                            arrayList2.stream().filter(new He.c(i11)).forEach(new com.xiaomi.microfilm.vlog.mode.a(galleryContainerManagerD, i13));
                                        } else {
                                            aVar2.f(true);
                                            galleryContainerManagerD.j(aVar2, false);
                                            galleryContainerManagerD.h(aVar2);
                                        }
                                        break;
                                    }
                                    arrayList2.removeAll(arrayList);
                                    Log.d(GalleryContainerManager.f15485s, "preloadData visible: (" + iMin + "~" + iMax + "), old size: " + arrayList2.size(), new Object[0]);
                                    arrayList2.stream().filter(new He.c(i11)).forEach(new com.xiaomi.microfilm.vlog.mode.a(galleryContainerManagerD, i13));
                                } else {
                                    aVar.f(true);
                                    galleryContainerManagerD.j(aVar, false);
                                    galleryContainerManagerD.h(aVar);
                                }
                                break;
                            }
                            while (i10 >= 0) {
                            }
                            arrayList2.removeAll(arrayList);
                            Log.d(GalleryContainerManager.f15485s, "preloadData visible: (" + iMin + "~" + iMax + "), old size: " + arrayList2.size(), new Object[0]);
                            arrayList2.stream().filter(new He.c(i11)).forEach(new com.xiaomi.microfilm.vlog.mode.a(galleryContainerManagerD, i13));
                        } else {
                            com.android.camera.litegallery.a aVar3 = (com.android.camera.litegallery.a) linkedList.get(i16);
                            if (aVar3.c()) {
                                aVar3.f(false);
                                galleryContainerManagerD.k(aVar3);
                            }
                            arrayList.add(aVar3);
                            i16++;
                        }
                    }
                }
                break;
            case 21:
                int i18 = ActionBarOverlayLayout.f24925P0;
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                if (actionBarOverlayLayout.isAttachedToWindow()) {
                    ActionBarContextView actionBarContextView = actionBarOverlayLayout.f24952g;
                    if (actionBarContextView != null) {
                        actionBarContextView.m();
                    }
                    ActionBarView actionBarView = actionBarOverlayLayout.f24943a;
                    if (actionBarView != null) {
                        actionBarView.m();
                    }
                    if (actionBarOverlayLayout.f24955h0 != null) {
                        LifecycleOwner lifecycleOwner = actionBarOverlayLayout.f24960k;
                        if (!(lifecycleOwner != null ? lifecycleOwner.getLifecycle().getState().equals(Lifecycle.State.RESUMED) : true)) {
                            actionBarOverlayLayout.f24955h0.close();
                        }
                    }
                    break;
                }
                break;
            case 22:
                b.a aVar4 = ob.d.this.f27165a;
                if (aVar4 != null) {
                    aVar4.c();
                }
                break;
            case 23:
                ob.q qVar = (ob.q) obj;
                qVar.getClass();
                Log.d("SocketManager", "disconnectAll: ", new Object[0]);
                C3107a c3107a = qVar.f27197c;
                if (c3107a != null) {
                    c3107a.f27160a.execute(new gd.i(c3107a, i12));
                    qVar.f27197c = null;
                }
                ob.j jVar2 = qVar.f27198f;
                if (jVar2.f27189a != null) {
                    Log.d("FileChannelSession", "stopClient: ", new Object[0]);
                    ob.d dVar = jVar2.f27189a;
                    ExecutorService executorService = dVar.f27168c;
                    if (executorService != null && !executorService.isShutdown() && !executorService.isTerminated()) {
                        executorService.execute(new com.xiaomi.mimoji.common.module.f(dVar, i11));
                    }
                    jVar2.f27189a = null;
                }
                qVar.c();
                Iterator it = qVar.b.iterator();
                while (it.hasNext()) {
                    ((ob.k) it.next()).onServerTimeOut();
                }
                break;
            case 24:
                CameraCapturePreferenceFragment cameraCapturePreferenceFragment = (CameraCapturePreferenceFragment) obj;
                AlertDialog alertDialog2 = cameraCapturePreferenceFragment.f14563d0;
                if (alertDialog2 != null) {
                    alertDialog2.dismiss();
                    cameraCapturePreferenceFragment.f14563d0 = null;
                }
                break;
            default:
                ((y9.h) obj).c();
                break;
        }
    }
}
