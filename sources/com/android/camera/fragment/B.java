package com.android.camera.fragment;

import android.net.Uri;
import android.widget.ImageView;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CompletableFuture;
import q3.b;
import q3.d;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13267a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13268c;

    public /* synthetic */ B(Object obj, boolean z4, int i10) {
        this.f13267a = i10;
        this.f13268c = obj;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13267a) {
            case 0:
                ImageView imageView = ((FragmentMainContent) this.f13268c).f13382t;
                if (imageView != null) {
                    imageView.setVisibility(this.b ? 0 : 8);
                    return;
                }
                return;
            case 1:
                ((AudioRendererEventListener.EventDispatcher) this.f13268c).lambda$skipSilenceEnabledChanged$7(this.b);
                return;
            case 2:
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) this.f13268c;
                boolean z4 = this.b;
                String str = GalleryContainerManager.f15485s;
                synchronized (aVar) {
                    if (!aVar.c() && !z4) {
                        Log.w(com.android.camera.litegallery.a.f15536j, "releaseAll: item is active", new Object[0]);
                        return;
                    }
                    CompletableFuture completableFuture = aVar.f15541h;
                    if (completableFuture != null && !completableFuture.isCancelled()) {
                        aVar.f15541h.cancel(true);
                    }
                    aVar.f15541h = null;
                    if (aVar.d == null) {
                        GalleryContainerManager galleryContainerManagerD = GalleryContainerManager.d();
                        Uri uri = aVar.f15538c;
                        galleryContainerManagerD.getClass();
                        if (com.android.camera.litegallery.b.e(null, uri)) {
                            Log.w(com.android.camera.litegallery.a.f15536j, "releaseAll: thumb skip, because isPending true, positionInList: " + GalleryContainerManager.d().c(aVar), new Object[0]);
                        }
                    }
                    if (aVar.d != null) {
                        Log.d(com.android.camera.litegallery.a.f15536j, "releaseAll: realJpegBitmap: " + aVar.d + ", positionInList: " + GalleryContainerManager.d().c(aVar), new Object[0]);
                        aVar.d.recycle();
                        aVar.d = null;
                    }
                    return;
                }
            default:
                q3.d dVar = (q3.d) this.f13268c;
                boolean z7 = dVar.f27603c;
                boolean z10 = this.b;
                if (z7 == z10) {
                    return;
                }
                if (z10 && N3.d.c()) {
                    dVar.f27603c = true;
                    Iterator it = dVar.f27609k.iterator();
                    while (it.hasNext()) {
                        b.a aVar2 = (b.a) ((WeakReference) it.next()).get();
                        if (aVar2 != null) {
                            aVar2.a();
                        }
                    }
                    dVar.k();
                    return;
                }
                dVar.f27603c = false;
                dVar.f27602a.removeCallbacksAndMessages(null);
                if (dVar.b == null) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    d.b[] bVarArr = dVar.f27608j;
                    if (i10 >= bVarArr.length) {
                        Log.d("NormalLocationManager", "stopReceivingLocationUpdates", new Object[0]);
                        return;
                    }
                    try {
                        dVar.b.removeUpdates(bVarArr[i10]);
                    } catch (Exception e) {
                        Log.i("NormalLocationManager", "fail to remove location listeners, ignore", e);
                    }
                    bVarArr[i10].b = false;
                    i10++;
                }
                break;
        }
    }
}
