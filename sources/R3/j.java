package R3;

import S3.g;
import b0.E0;
import com.android.camera.module.BaseModule;
import java.lang.ref.WeakReference;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements b, U3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8152a;
    public E0 b;

    public j(BaseModule baseModule) {
        new WeakReference(baseModule);
        this.f8152a = baseModule.getModuleIndex();
    }

    @Override // R3.b
    public final void m() {
        this.b = (E0) Z.a.a().v(E0.class);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        Integer.parseInt(this.b.getComponentValue(this.f8152a));
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(U3.b.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(U3.b.class, this);
    }
}
