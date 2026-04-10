package Ka;

import Fe.b;
import Ma.b;
import android.media.Image;
import android.media.ImageReader;
import android.os.HandlerThread;
import com.android.camera.effect.EffectController;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.K;
import java.util.ArrayList;
import o5.C3090f;
import rc.RunnableC3235a;
import s0.C3294f;
import s3.InterfaceC3306b;

/* JADX INFO: loaded from: classes5.dex */
public final class q implements ImageReader.OnImageAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f4309a;

    public q(r rVar) {
        this.f4309a = rVar;
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader) {
        La.d dVar;
        Image image = null;
        try {
            Image imageAcquireNextImage = imageReader.acquireNextImage();
            try {
                if (imageAcquireNextImage == null) {
                    Log.w("LiveShotManager", "onImageAvailable: null livephoto image", new Object[0]);
                    return;
                }
                long timestamp = imageAcquireNextImage.getTimestamp();
                Log.d("LiveShotManager", "onImageAvailable2_5 w: " + imageAcquireNextImage.getWidth() + " h: " + imageAcquireNextImage.getHeight() + ", ts = " + imageAcquireNextImage.getTimestamp() + ", mLiveShotEnabled = " + this.f4309a.f4320g, new Object[0]);
                if (timestamp == -3) {
                    imageAcquireNextImage.close();
                    r rVar = this.f4309a;
                    rVar.getClass();
                    Log.d("LiveShotManager", "release2_5_imagereader E", new Object[0]);
                    HandlerThread handlerThread = rVar.f4312B;
                    if (handlerThread != null) {
                        handlerThread.quit();
                        rVar.f4312B = null;
                    }
                    rVar.f4313C = null;
                    Log.d("LiveShotManager", "release2_5_imagereader X", new Object[0]);
                    return;
                }
                J j10 = this.f4309a.f4317a.get();
                if (j10 == null) {
                    imageAcquireNextImage.close();
                    return;
                }
                K moduleCallback = j10.getModuleCallback();
                if (moduleCallback == null) {
                    imageAcquireNextImage.close();
                    return;
                }
                C3090f c3090fCf = moduleCallback.Cf();
                if (c3090fCf == null) {
                    imageAcquireNextImage.close();
                    return;
                }
                InterfaceC3306b appStateMgr = j10.getAppStateMgr();
                if (appStateMgr == null) {
                    imageAcquireNextImage.close();
                    return;
                }
                this.f4309a.u(c3090fCf, appStateMgr);
                boolean z4 = (C3294f.w() || C3294f.t() || Z.a.f().K() || (Q1.e.c().d() && !C3294f.u())) && !com.android.camera.data.data.o.J();
                int iK = this.f4309a.k(timestamp);
                r rVar2 = this.f4309a;
                b bVar = rVar2.f4318c;
                if (bVar == null || (dVar = bVar.b) == null) {
                    Log.d("LiveShotManager", "onImageAvailable2_5 w: close ts = " + imageAcquireNextImage.getTimestamp(), new Object[0]);
                    imageAcquireNextImage.close();
                    return;
                }
                La.e eVar = (La.e) dVar;
                Q0.e eVar2 = rVar2.f4338y;
                b.a aVarB = EffectController.q().b();
                boolean zK = Z.a.f().K();
                try {
                    La.h hVar = new La.h();
                    hVar.f4937a = imageAcquireNextImage;
                    long timestamp2 = imageAcquireNextImage.getTimestamp();
                    hVar.b = timestamp2;
                    if (timestamp2 < 0) {
                        imageAcquireNextImage.close();
                        ArrayList arrayList = new ArrayList();
                        synchronized (eVar.f4862f) {
                            arrayList.addAll(eVar.f4862f);
                        }
                        eVar.C(arrayList);
                        return;
                    }
                    if (hVar.f4938c) {
                        return;
                    }
                    boolean[] zArr = {false};
                    Ma.b bVar2 = eVar.f4905B;
                    RunnableC3235a runnableC3235a = new RunnableC3235a(new La.g(eVar, zArr, hVar, eVar2, iK, z4, aVarB, zK, hVar));
                    b.a aVar = bVar2.f5212k;
                    if (aVar != null) {
                        runnableC3235a.a(aVar, 50L);
                    }
                    if (zArr[0]) {
                        return;
                    }
                    imageAcquireNextImage.close();
                } catch (Exception e) {
                    Log.e("CircularVideoEncoderV2", " toDrawWatermarkGL err", e);
                    imageAcquireNextImage.close();
                }
            } catch (IllegalStateException e2) {
                e = e2;
                image = imageAcquireNextImage;
                Log.e("LiveShotManager", "onImageAvailable2_5 Err", e);
                if (image != null) {
                    image.close();
                }
            }
        } catch (IllegalStateException e4) {
            e = e4;
        }
    }
}
