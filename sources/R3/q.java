package R3;

import A.C0591m;
import A.H2;
import A3.C0690h1;
import S3.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1094s0;
import V3.InterfaceC1095t;
import b0.T;
import b0.U0;
import com.android.camera.module.BaseModule;
import com.android.camera.module.J;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Optional;
import java.util.function.Function;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements d, U3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f8161a;
    public U0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f8162c;
    public int d;
    public int e;

    public q(BaseModule baseModule) {
        this.f8161a = new WeakReference<>(baseModule);
        baseModule.getModuleIndex();
    }

    @Override // R3.d
    public final void m() {
        this.b = (U0) Z.a.a().v(U0.class);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        this.f8162c = new int[]{167, 180, 164, 169};
        this.d = this.b.h();
        this.e = 0;
    }

    @Override // R3.e
    public final void n(int i10, int i11) {
        U0 u02;
        if (i10 == 14 && (u02 = this.b) != null && u02.f11234a && i11 != this.d) {
            this.d = i11;
            final int moduleIndex = this.f8161a.get().getModuleIndex();
            if (this.b == null) {
                this.b = (U0) Z.a.a().v(U0.class);
            }
            int i12 = this.d;
            if (i12 <= 0 || i12 == this.e) {
                return;
            }
            Optional<U> map = InterfaceC1065d0.impl().map(new n(moduleIndex, 0));
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) InterfaceC1065d0.impl().map(new Function() { // from class: R3.o
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    int i13;
                    return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(6, 202) && ((T) Z.a.a().v(T.class)).g() && ((i13 = moduleIndex) == 167 || i13 == 180));
                }
            }).orElse(bool)).booleanValue();
            if (zBooleanValue || zBooleanValue2 || Arrays.stream(this.f8162c).anyMatch(new p(moduleIndex, 0))) {
                if (169 == moduleIndex) {
                    X3.c.impl().ifPresent(new H2(this, 6));
                } else if (164 == moduleIndex) {
                    InterfaceC1095t.impl().ifPresent(new C0690h1(this, 6));
                } else {
                    InterfaceC1094s0.impl().ifPresent(new C0591m(this, 7));
                }
                this.e = this.d;
            }
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(U3.d.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(U3.d.class, this);
    }
}
