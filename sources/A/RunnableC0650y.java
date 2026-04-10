package A;

import Te.a;
import android.content.Context;
import android.media.ImageReader;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.view.View;
import androidx.room.QueryInterceptorStatement;
import androidx.view.ComputableLiveData;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.b;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidEdit;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.clone.FragmentTimeFreezeProcess;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.fragment.top.TopExpendView;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.module.CloneModule;
import com.android.camera.module.DollyZoomModule;
import com.android.camera.module.SuperMoonModule;
import com.android.camera.module.WideSelfieModule;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera.ui.ConfirmBar;
import com.android.camera.ui.FaceView;
import com.android.camera.ui.HorizontalScopeZoomView;
import com.android.camera.ui.TextureVideoView;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.PostProcServiceClient;
import com.xiaomi.camera.mivi.qcom.MockCameraImageReceiver;
import com.xiaomi.engine.BufferFormat;
import com.xiaomi.milab.videosdk.XmsTimeline;
import io.reactivex.disposables.Disposable;
import j6.C2796a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: renamed from: A.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0650y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f428a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0650y(TextureVideoView textureVideoView, MediaPlayer mediaPlayer) {
        this.f428a = 25;
        this.b = textureVideoView;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.features.mode.polaroid.ui.FragmentPolaroidEdit.Cf(com.android.camera.features.mode.polaroid.ui.FragmentPolaroidEdit):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.ui.ConfirmBar.b(com.android.camera.ui.ConfirmBar):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.camera.mivi.PostProcServiceClient.a(com.xiaomi.camera.mivi.PostProcServiceClient):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f428a) {
            case 0:
                ActivityBase activityBase = (ActivityBase) this.b;
                if (activityBase.f11970S0 == 2) {
                    activityBase.f11982f0.setVisibility(4);
                    activityBase.f11982f0.setVisibility(0);
                }
                break;
            case 1:
                C0540b3 c0540b3 = (C0540b3) this.b;
                Camera camera = c0540b3.f262a.get();
                if (camera != null && !camera.f11989l) {
                    Log.d("GalleryHelper", "unbind service: camera = " + camera + ", mIsGalleryServiceBound = " + c0540b3.f263c, new Object[0]);
                    Disposable disposable = c0540b3.d;
                    if (disposable != null) {
                        if (!disposable.isDisposed()) {
                            c0540b3.d.dispose();
                        }
                        c0540b3.d = null;
                    }
                    if (c0540b3.f263c) {
                        try {
                            camera.unbindService(c0540b3.f264f);
                        } catch (IllegalArgumentException e) {
                            Log.e("GalleryHelper", "failed to unbind service", e);
                        }
                        c0540b3.f263c = false;
                    }
                    break;
                }
                break;
            case 2:
                A3.r2 r2Var = (A3.r2) this.b;
                AlertDialog alertDialog = r2Var.f806l;
                P.i("pref_camera_download_hint_check_on_wifi_checked_key", alertDialog != null && alertDialog.g());
                r2Var.f806l = null;
                break;
            case 3:
                ((Ai.c) this.b).d = false;
                break;
            case 4:
                Log.d(((FragmentPolaroidEdit) this.b).TAG, "showCancelDialog onClick negative", new Object[0]);
                break;
            case 5:
                Hc.g gVar = (Hc.g) this.b;
                gVar.getClass();
                XmsTimeline xmsTimeline = a.C0103a.f8632a.d;
                if (xmsTimeline != null) {
                    xmsTimeline.stopPreviewRecording();
                } else {
                    Log.e(gVar.f3471a, "stopRecording: error timeline is remove", new Object[0]);
                }
                break;
            case 6:
                ((I9.e) this.b).a();
                break;
            case 7:
                Ka.r rVar = (Ka.r) this.b;
                ImageReader imageReader = rVar.f4331r;
                if (imageReader != null) {
                    imageReader.close();
                }
                rVar.f4331r = null;
                Log.d("LiveShotManager", "mImageReaderStream closed", new Object[0]);
                break;
            case 8:
                Object systemService = Global.getApplication().getSystemService(ConnectivityManager.class);
                kotlin.jvm.internal.l.e(systemService, "getSystemService(...)");
                ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                boolean zHasCapability = networkCapabilities != null ? networkCapabilities.hasCapability(12) : false;
                Context context = (Context) this.b;
                if (!zHasCapability) {
                    Log.d("downloadWatermarkDialog", "check networkError", new Object[0]);
                    b4.c(context, J9.b.download_network_error, false);
                    L9.q.f4847a = null;
                } else {
                    L9.i.e(context, 0);
                    L9.q.f4847a = null;
                }
                break;
            case 9:
                ((Me.A) this.b).i();
                break;
            case 10:
                b.c.f12763a.a().b((BufferFormat) this.b);
                break;
            case 11:
                ((FragmentCloneProcess) this.b).f13891m0 = false;
                break;
            case 12:
                ((FragmentTimeFreezeProcess) this.b).L7();
                break;
            case 13:
                ComputableLiveData.refreshRunnable$lambda$0((ComputableLiveData) this.b);
                break;
            case 14:
                QueryInterceptorStatement.executeInsert$lambda$2((QueryInterceptorStatement) this.b);
                break;
            case 15:
                ((FragmentTopAlert) this.b).lambda$showCloseConfirm$38();
                break;
            case 16:
                com.android.camera.fragment.top.N n5 = (com.android.camera.fragment.top.N) this.b;
                Iterator it = n5.f14854c.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setEnabled(true);
                }
                r2.g gVar2 = (r2.g) n5.d.getTag();
                if (gVar2 != null) {
                    if (gVar2.f27820c != 193 || n5.f14853a) {
                        n5.d.setAlpha(1.0f);
                    } else {
                        n5.d.setAlpha(0.4f);
                    }
                }
                n5.d.setEnabled(true);
                TopExpendView topExpendView = n5.e;
                if (topExpendView != null) {
                    topExpendView.setVisibility(8);
                    n5.e.setOnClickListener(null);
                }
                n5.f14854c.clear();
                n5.e = null;
                break;
            case 17:
                ((CloneModule) this.b).lambda$onFragmentResume$11();
                break;
            case 18:
                ((DollyZoomModule) this.b).lambda$notifyFirstFrameArrived$14();
                break;
            case 19:
                ((SuperMoonModule) this.b).lambda$setOrientationParameter$12();
                break;
            case 20:
                ((WideSelfieModule) this.b).lambda$notifyFirstFrameArrived$5();
                break;
            case 21:
                com.android.camera.module.video.j jVar = (com.android.camera.module.video.j) this.b;
                jVar.getClass();
                Log.d("DecibelController", "registerReceiver", new Object[0]);
                Context context2 = jVar.f15770c;
                if (context2 != null && !jVar.f15771f) {
                    context2.registerReceiver(jVar.e, jVar.d, C2796a.d());
                    jVar.f15771f = true;
                }
                break;
            case 22:
                ConfirmBar.setCancelCallback$lambda$5$lambda$4$lambda$2((ConfirmBar) this.b);
                break;
            case 23:
                float[] fArr = FaceView.f16133i0;
                ((FaceView) this.b).setFaceRectVisible(0);
                break;
            case 24:
                int i10 = HorizontalScopeZoomView.f16366r0;
                HorizontalScopeZoomView horizontalScopeZoomView = (HorizontalScopeZoomView) this.b;
                horizontalScopeZoomView.f16369a0 = horizontalScopeZoomView.f16834c != AbstractC1571c.b.f16843a ? horizontalScopeZoomView.getContext().getResources().getDimensionPixelSize(R.dimen.e21) : horizontalScopeZoomView.getContext().getResources().getDimensionPixelSize(R.dimen.e20);
                horizontalScopeZoomView.f16375g0 = horizontalScopeZoomView.n((int) ((com.android.camera.fragment.manually.adapter.n) horizontalScopeZoomView.b).mapValueToPosition(horizontalScopeZoomView.f16379k0));
                horizontalScopeZoomView.f16376h0 = horizontalScopeZoomView.n((int) ((com.android.camera.fragment.manually.adapter.n) horizontalScopeZoomView.b).mapValueToPosition(horizontalScopeZoomView.f16380l0));
                horizontalScopeZoomView.invalidate();
                break;
            case 25:
                TextureVideoView.d dVar = ((TextureVideoView) this.b).f16649k;
                if (dVar != null) {
                    dVar.g();
                }
                break;
            case 26:
                ((PostProcServiceClient) this.b).lambda$new$0();
                break;
            case 27:
                ((MockCameraImageReceiver) this.b).createCaptureSession();
                break;
            case 28:
                String str = GalleryContainerManager.f15485s;
                StringBuilder sb2 = new StringBuilder("unregisterAllRealJpegContentObserver+: ");
                GalleryContainerManager galleryContainerManager = (GalleryContainerManager) this.b;
                CopyOnWriteArrayList<m3.y> copyOnWriteArrayList = galleryContainerManager.f15489f;
                sb2.append(copyOnWriteArrayList.size());
                String str2 = GalleryContainerManager.f15485s;
                Log.d(str2, sb2.toString(), new Object[0]);
                copyOnWriteArrayList.forEach(new com.xiaomi.microfilm.dualcam.mode.c(galleryContainerManager, 5));
                copyOnWriteArrayList.clear();
                Log.d(str2, "unregisterAllRealJpegContentObserver-", new Object[0]);
                break;
            default:
                ob.d dVar2 = ob.d.this;
                dVar2.f27165a.b();
                LinkedBlockingQueue<ob.u> linkedBlockingQueue = dVar2.b;
                ob.u uVarPoll = linkedBlockingQueue.poll();
                AtomicBoolean atomicBoolean = dVar2.f27169f;
                if (uVarPoll == null) {
                    atomicBoolean.set(false);
                } else {
                    StringBuilder sb3 = new StringBuilder("consumeTransitFile : ");
                    String str3 = uVarPoll.b;
                    sb3.append(str3);
                    sb3.append(", size  = ");
                    sb3.append(linkedBlockingQueue.size());
                    String string = sb3.toString();
                    boolean z4 = ob.t.f27213a;
                    android.util.Log.println(3, "FileChannelClient", string);
                    dVar2.f(uVarPoll.f27215c, uVarPoll.f27214a, str3, uVarPoll.d);
                    atomicBoolean.set(!linkedBlockingQueue.isEmpty());
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0650y(Object obj, int i10) {
        this.f428a = i10;
        this.b = obj;
    }
}
