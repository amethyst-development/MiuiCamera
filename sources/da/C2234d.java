package da;

import A.N2;
import A.Q;
import Bg.l;
import K2.j;
import P5.Z;
import androidx.annotation.NonNull;
import ca.HandlerThreadC1434a;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: da.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2234d extends AbstractC2233c<Void> {
    public final HashSet e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f21510f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C2234d(int i10) {
        super(null, null);
        this.e = new HashSet();
        HashSet hashSet = new HashSet();
        this.f21510f = hashSet;
        hashSet.add(Integer.valueOf(i10));
    }

    @Override // da.AbstractC2233c
    @NonNull
    public final C2232b<Void> a() {
        HandlerThreadC1434a.b bVarB = AbstractC2233c.b();
        StringBuilder sb2 = new StringBuilder("E: closeCamera: cid = ");
        String str = this.f21509c;
        sb2.append(str);
        sb2.append(", excludes = ");
        HashSet hashSet = this.e;
        sb2.append(hashSet);
        sb2.append(", deviceHashes = ");
        HashSet hashSet2 = this.f21510f;
        sb2.append(hashSet2);
        String string = sb2.toString();
        String str2 = this.f21508a;
        LogK.i(str2, string);
        for (HandlerThreadC1434a.C0197a c0197a : bVarB.b()) {
            c0197a.f11748c = false;
            Z z4 = c0197a.e;
            if (z4 != null) {
                String strValueOf = String.valueOf(z4.f6950a);
                if (str == null || str.equals(strValueOf)) {
                    if (hashSet.isEmpty() || !hashSet.contains(strValueOf)) {
                        int iHashCode = c0197a.e.hashCode();
                        if (hashSet2.isEmpty() || hashSet2.contains(Integer.valueOf(iHashCode))) {
                            c0197a.e.n0(0);
                            c0197a.e.E2();
                            c0197a.f11747a = false;
                            c0197a.b = c0197a.e.R1(0);
                            c0197a.e = null;
                            Log.d(str2, N2.g("closeCamera: cache removed: cid = ", strValueOf), new Object[0]);
                            N9.f.i(3, strValueOf, Integer.valueOf(F3.f.T().b0(Integer.parseInt(strValueOf)) ? 1 : 0));
                        } else {
                            Log.d(str2, j.g(iHashCode, "closeCamera: deviceHash '", "' is excluded"), new Object[0]);
                        }
                    } else {
                        Log.d(str2, Q.e("closeCamera: camera '", strValueOf, "' is excluded"), new Object[0]);
                    }
                }
            }
        }
        LogK.i(str2, "X: closeCamera: cid = " + str + ", excludes = " + hashSet);
        return C2232b.a();
    }

    @Override // da.AbstractC2233c
    public final String c() {
        return "CloseCameraCallable";
    }

    @Override // da.AbstractC2233c
    public final void d(G2.d dVar) {
        Log.d(this.f21508a, "postCallback", new Object[0]);
        l.u(CameraSchedulers.sCameraSetupScheduler, dVar);
    }

    public C2234d(String... strArr) {
        super(null, null);
        HashSet hashSet = new HashSet();
        this.e = hashSet;
        this.f21510f = new HashSet();
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        hashSet.addAll(Arrays.asList(strArr));
    }
}
