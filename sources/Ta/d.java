package Ta;

import Xb.C;
import android.content.Context;
import android.util.Pair;
import ba.h;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.ocr.sdk.imgprocess.DocumentProcessJNI;
import ha.C2696a;
import he.C2702a;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f8521g = new d(Global.getContext());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8523c;
    public volatile Pair<h, float[]> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f8524f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2696a f8522a = new C2696a();
    public final AtomicInteger b = new AtomicInteger(0);
    public final C d = new C(new c(this), CameraSchedulers.sSDKScheduler);

    public d(Context context) {
        this.f8523c = context.getCacheDir().getAbsolutePath();
    }

    public final void a() {
        if (this.b.get() != 0) {
            this.f8524f = true;
            Log.d("DocumentManager", "releaseProcess: has unfinished shot, return", new Object[0]);
        } else {
            this.f8524f = false;
            this.d.a(C.b.b);
        }
    }

    public final float[] b(int i10, int i11, int i12, float[] fArr) {
        if (this.f8522a.f22393a.get() == null) {
            return new float[0];
        }
        C2702a.c cVarB = C2696a.b(i12);
        float[] fArr2 = new float[8];
        DocumentProcessJNI.nativeRotateDocumentYUVScanPoints(fArr, i10, i11, cVarB.ordinal(), fArr2);
        return fArr2;
    }
}
