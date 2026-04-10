package A;

/* JADX INFO: loaded from: classes.dex */
public final class U implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f169a;

    public U(boolean z4) {
        this.f169a = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        int i10 = F3.f.T().f2680a.f2662a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        N9.f.i(9, Integer.valueOf(iB), Integer.valueOf(i10), Long.valueOf(jCurrentTimeMillis));
        if (this.f169a) {
            N9.f.i(23, Integer.valueOf(iB), Integer.valueOf(i10), Long.valueOf(jCurrentTimeMillis), Boolean.valueOf(com.android.camera.data.data.o.l0(163)), Boolean.valueOf(com.android.camera.data.data.o.l0(162)), Boolean.valueOf(Z.a.f().g("pref_camera_dynamic_frame_rate_key", true)), Boolean.valueOf(com.android.camera.data.data.o.M()));
        }
    }
}
