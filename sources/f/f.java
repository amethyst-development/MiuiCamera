package f;

import com.hannto.laser.HanntoError;
import m7.C2965e;

/* JADX INFO: loaded from: classes.dex */
public final class f implements C2965e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.b f21745a;

    public f(I.b bVar) {
        this.f21745a = bVar;
    }

    @Override // m7.C2965e.a
    public final void a(HanntoError hanntoError) {
        this.f21745a.onFinished(false, hanntoError);
    }
}
