package La;

import A.C0594m2;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f4929a;
    public final /* synthetic */ boolean[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f4930c;
    public final /* synthetic */ e d;

    public f(e eVar, long j10, boolean[] zArr, h hVar) {
        this.d = eVar;
        this.f4929a = j10;
        this.b = zArr;
        this.f4930c = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (System.currentTimeMillis() - this.f4929a > 50) {
            return;
        }
        this.b[0] = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        e eVar = this.d;
        h hVar = this.f4930c;
        eVar.H(hVar);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 30) {
            StringBuilder sb2 = new StringBuilder("drawWartermark ");
            sb2.append(hVar.b / 1000);
            Log.e("CircularVideoEncoderV2", C0594m2.c(jCurrentTimeMillis2, "Ms, ", sb2), new Object[0]);
        }
    }
}
