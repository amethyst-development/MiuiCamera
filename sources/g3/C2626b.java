package g3;

import Bg.l;
import S3.g;
import V3.Z;
import android.content.IntentFilter;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import com.google.android.material.search.k;
import dc.RunnableC2236a;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: renamed from: g3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2626b implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22199a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile String f22200c;
    public volatile String d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ActivityBase f22201f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public IntentFilter f22202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C2625a f22203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InterfaceC2629e f22204i;

    @Override // V3.Z
    public final String I4() {
        if (hf()) {
            return this.f22199a ? this.f22200c : this.d;
        }
        return null;
    }

    @Override // V3.Z
    public final void Og(InterfaceC2629e interfaceC2629e) {
        Log.d("HandleDetectorImpl", "setListener: ", new Object[0]);
        this.f22204i = interfaceC2629e;
    }

    @Override // V3.Z
    public final boolean V5() {
        return this.f22199a;
    }

    @Override // V3.Z
    public final boolean hf() {
        return this.f22199a || this.b;
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(Z.class, this);
        l.u(Schedulers.single(), new RunnableC2236a(this, 1));
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(Z.class, this);
        l.u(Schedulers.single(), new k(this, 11));
    }
}
