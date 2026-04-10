package f;

import com.hannto.avocado.lib.RequestListener;
import com.hannto.laser.HanntoError;
import m7.C2965e;

/* JADX INFO: loaded from: classes.dex */
public final class e implements C2965e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RequestListener f21744a;

    public e(RequestListener requestListener) {
        this.f21744a = requestListener;
    }

    @Override // m7.C2965e.a
    public final void a(HanntoError hanntoError) {
        N8.b.b("error = " + hanntoError.getMessage(), new Object[0]);
        this.f21744a.onResponse(false, null, hanntoError);
    }
}
