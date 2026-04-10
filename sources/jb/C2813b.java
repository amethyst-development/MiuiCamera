package jb;

import A.N2;
import android.media.Image;
import com.android.camera.log.Log;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.camera.isp.ISPResult;
import v9.b;
import w7.C3594c;

/* JADX INFO: renamed from: jb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2813b implements ReprocessData.OnDataAvailableListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.a f23056a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2812a f23057c;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public C2813b(C2812a c2812a, b.a aVar, int i10) {
        this.f23057c = c2812a;
        this.f23056a = aVar;
        this.b = i10;
    }

    @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
    public final void onEarlyMetaAvailable(ISPResult iSPResult) {
        Log.d("MultiFrameProcessor", "onEarlyMetaAvailable", new Object[0]);
    }

    @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
    public final void onError(String str, String str2) {
        synchronized (this.f23057c.f23050c) {
            try {
                Log.v("MultiFrameProcessor", "onError>>tag=" + str2 + " reason=" + str);
                if (C3594c.b) {
                    throw new RuntimeException("reprocessImage failed image = " + str2 + " reason = " + str);
                }
                C2812a c2812a = this.f23057c;
                c2812a.b = false;
                c2812a.f23050c.notify();
                Log.v("MultiFrameProcessor", "onError<<cost=" + (System.currentTimeMillis() - this.f23057c.f23049a));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
    public final void onJpegAvailable(byte[] bArr, String str) {
        Log.w("MultiFrameProcessor", N2.g("onJpegAvailable: unexpected. imageTag = ", str), new Object[0]);
    }

    @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
    public final void onJpegImageAvailable(Image image, String str, boolean z4) {
        Log.w("MultiFrameProcessor", N2.g("onJpegImageAvailable: unexpected. imageTag = ", str), new Object[0]);
    }

    @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
    public final void onTuningImageAvailable(Image image, String str, boolean z4) {
    }

    @Override // com.xiaomi.camera.imagecodec.ReprocessData.OnDataAvailableListener
    public final void onYuvAvailable(Image image, String str, boolean z4) {
        synchronized (this.f23057c.f23050c) {
            Log.v("MultiFrameProcessor", "onYuvAvailable>>tag=" + str);
            this.f23057c.b = false;
            this.f23056a.e(image, this.b, z4);
            this.f23057c.f23050c.notify();
            Log.v("MultiFrameProcessor", "onYuvAvailable<<cost=" + (System.currentTimeMillis() - this.f23057c.f23049a));
        }
    }
}
