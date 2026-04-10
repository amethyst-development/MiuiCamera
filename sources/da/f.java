package da;

import A.N2;
import Bg.l;
import P5.Z;
import androidx.annotation.NonNull;
import ca.HandlerThreadC1434a;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends AbstractC2233c<Void> {
    @Override // da.AbstractC2233c
    @NonNull
    public final C2232b<Void> a() {
        for (HandlerThreadC1434a.C0197a c0197a : AbstractC2233c.b().b()) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.J3()) {
                c0197a.f11748c = true;
            }
            Z z7 = c0197a.e;
            if (z7 != null) {
                String strValueOf = String.valueOf(z7.f6950a);
                String str = this.f21509c;
                if (str == null || str.equals(strValueOf)) {
                    String str2 = this.f21508a;
                    Log.d(str2, N2.g("E: releaseCamera: cid = ", strValueOf), new Object[0]);
                    c0197a.e.J2(this);
                    Log.d(str2, "X: releaseCamera: cid = " + strValueOf, new Object[0]);
                }
            }
        }
        return C2232b.a();
    }

    @Override // da.AbstractC2233c
    public final String c() {
        return "ReleaseCameraCallable";
    }

    @Override // da.AbstractC2233c
    public final void d(G2.d dVar) {
        Log.d(this.f21508a, "postCallback", new Object[0]);
        l.u(CameraSchedulers.sCameraSetupScheduler, dVar);
    }

    public final void e(Z z4, boolean z7) {
        int iHashCode = z4.hashCode();
        Log.d(this.f21508a, "onCaptureCompleted: " + z7 + ", request to close camera, device=" + z4 + ", deviceHash=" + iHashCode, new Object[0]);
        StringBuilder sb2 = new StringBuilder("closeCamera addCameraCallable deviceHash = ");
        sb2.append(iHashCode);
        Log.d("CameraService", sb2.toString(), new Object[0]);
        ca.d.a(1, new C2234d(iHashCode));
    }
}
