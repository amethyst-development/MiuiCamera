package rb;

import A.P;
import android.util.Log;
import lc.InterfaceC2902d;
import rb.b;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements InterfaceC2902d<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.C0394b f27918a;

    public c(b.C0394b c0394b) {
        this.f27918a = c0394b;
    }

    @Override // lc.InterfaceC2902d
    public final void b(int i10, String str) {
        Log.println(3, e.f27921t, P.e(i10, "LyraManager registerService Lyra onError code = ", ",msg = ", str));
        b.this.f27928l.onServiceError(i10, str);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // lc.InterfaceC2902d
    public final void onSuccess(Void r32) {
        Log.println(3, e.f27921t, "Lyra registerDiscoveryListener onSuccess");
        b.this.f27928l.onServiceBind();
    }
}
