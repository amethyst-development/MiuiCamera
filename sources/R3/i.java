package R3;

import A.K0;
import A3.C0713o;
import A3.C0739x;
import A3.D1;
import S3.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1094s0;
import V3.InterfaceC1095t;
import b0.A0;
import b0.D0;
import com.android.camera.module.BaseModule;
import com.android.camera.module.J;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Optional;
import java.util.function.IntPredicate;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements a, U3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f8149a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A0 f8150c;
    public int[] d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f8151f;

    public i(BaseModule baseModule) {
        this.f8149a = new WeakReference<>(baseModule);
        this.b = baseModule.getModuleIndex();
    }

    @Override // R3.a
    public final void m() {
        this.f8150c = (A0) Z.a.a().v(A0.class);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        this.d = new int[]{167, 180, 164, 169};
        A0 a02 = this.f8150c;
        long j10 = a02.f11172f;
        this.e = j10;
        if (!a02.e) {
            j10 = Long.parseLong(a02.getComponentValue(this.b));
        }
        this.f8151f = j10;
    }

    @Override // R3.f
    public final void n(int i10, long j10) {
        if (i10 == 16 && this.f8150c != null) {
            D0 d02 = (D0) Z.a.a().v(D0.class);
            if (!(d02.f11192h ? (!d02.i() && this.f8150c.e) || d02.i() : this.f8150c.e) || j10 == this.e) {
                return;
            }
            this.e = j10;
            final int moduleIndex = this.f8149a.get().getModuleIndex();
            if (this.f8150c == null) {
                this.f8150c = (A0) Z.a.a().v(A0.class);
            }
            Optional<U> map = InterfaceC1065d0.impl().map(new D1(moduleIndex, 1));
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) InterfaceC1065d0.impl().map(new N0.e(moduleIndex, 1)).orElse(bool)).booleanValue();
            if ((zBooleanValue || zBooleanValue2 || Arrays.stream(this.d).anyMatch(new IntPredicate() { // from class: R3.h
                @Override // java.util.function.IntPredicate
                public final boolean test(int i11) {
                    return (i11 != moduleIndex || i11 == 167 || i11 == 180 || i11 == 169) ? false : true;
                }
            })) && this.e != this.f8151f) {
                if (169 == moduleIndex) {
                    X3.c.impl().ifPresent(new C0739x(this, 7));
                } else if (164 == moduleIndex) {
                    InterfaceC1095t.impl().ifPresent(new K0(this, 5));
                } else {
                    InterfaceC1094s0.impl().ifPresent(new C0713o(this, 7));
                }
                this.f8151f = this.e;
            }
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(U3.a.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(U3.a.class, this);
    }
}
