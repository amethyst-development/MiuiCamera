package A3;

import com.android.camera.log.Log;
import java.util.concurrent.TimeUnit;
import k0.C2825a;

/* JADX INFO: renamed from: A3.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC0666b1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f645a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f646c;

    public /* synthetic */ RunnableC0666b1(Object obj, boolean z4, int i10) {
        this.f645a = i10;
        this.f646c = obj;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f645a) {
            case 0:
                V3.W0.impl().ifPresent(new C0706l1((com.android.camera.data.data.c) this.f646c, this.b, 0));
                break;
            default:
                P5.Z z4 = (P5.Z) this.f646c;
                boolean z7 = this.b;
                int i10 = z4.f6950a;
                e0.q qVarF = Z.a.f();
                if (C2825a.j(i10, qVarF.B(qVarF.f21573r), F3.f.T().f2680a.f2662a, F3.k.c().b) && !z7) {
                    Log.d("MiCamera2", "onIdle: not need wait cameraDevice closed", new Object[0]);
                } else {
                    if (z4.f6880P.getCount() != 0) {
                        try {
                            Log.d("MiCamera2", "onIdle: need wait cameraDevice closed", new Object[0]);
                            z4.f6880P.await(1L, TimeUnit.SECONDS);
                        } catch (InterruptedException e) {
                            Log.w("MiCamera2", "onOfflineSessionClosed: " + e.getMessage(), new Object[0]);
                        }
                    }
                    Log.d("MiCamera2", "onIdle: need release imageReaders after offlinesession closed", new Object[0]);
                    z4.f6868D.a();
                    if (z4.f6885U != null) {
                        z4.f6885U = null;
                    }
                    z4.D2();
                }
                break;
        }
    }
}
