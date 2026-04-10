package vb;

import android.media.MediaCodec;
import com.android.camera.log.Log;
import yb.C3718f;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29257a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f29257a = i10;
        this.b = obj;
    }

    /* JADX WARN: Type inference failed for: r9v7, types: [android.widget.RelativeLayout, y9.h$c] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29257a) {
            case 0:
                k kVar = (k) this.b;
                Log.i(kVar.f29289f, "DirectAACHandleThread run ...", new Object[0]);
                synchronized (kVar.f29272I) {
                    while (true) {
                        try {
                            if (!kVar.f29292i || kVar.f29268E <= 0) {
                                if (!kVar.f29283U) {
                                    try {
                                        Log.d(kVar.f29289f, "DirectAACHandleThread waitting mMediaMuxerStart", new Object[0]);
                                        kVar.f29272I.wait();
                                    } catch (InterruptedException e) {
                                        Log.w(kVar.f29289f, "mDirectAACHandleThread err", e);
                                        Thread.currentThread().interrupt();
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    break;
                }
                Log.d(kVar.f29289f, "writeAudioSampleData DirectAACHandle start ... mMediaMuxerStart = " + kVar.f29292i, new Object[0]);
                while (kVar.f29292i && !kVar.f29283U) {
                    C3718f c3718fB = kVar.f29290g.f30024i.b();
                    if (c3718fB != null) {
                        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
                        bufferInfo.set(0, c3718fB.b, c3718fB.f30382c, 0);
                        kVar.u(c3718fB.f30381a, bufferInfo);
                    }
                    kVar.f(false, true);
                    kVar.g();
                }
                Log.d(kVar.f29289f, "DirectAACHandleThread end ...", new Object[0]);
                return;
            default:
                ?? r92 = ((y9.e) this.b).f30334l;
                if (r92 != 0) {
                    r92.onVideoRenderStart();
                    return;
                }
                return;
        }
    }
}
