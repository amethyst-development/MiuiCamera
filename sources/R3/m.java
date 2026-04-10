package R3;

import A.C0655z;
import A.W1;
import A3.B;
import A3.C0711n0;
import S3.g;
import V3.InterfaceC1065d0;
import V3.InterfaceC1094s0;
import V3.InterfaceC1095t;
import b0.F0;
import com.android.camera.module.BaseModule;
import com.android.camera.module.J;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.IntPredicate;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements c, U3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f8155a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public F0 f8156c;
    public int[] d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8157f;

    public m(BaseModule baseModule) {
        this.f8155a = new WeakReference<>(baseModule);
        this.b = baseModule.getModuleIndex();
    }

    @Override // R3.c
    public final void m() {
        this.f8156c = (F0) Z.a.a().v(F0.class);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        this.d = new int[]{167, 180, 164, 169};
        F0 f02 = this.f8156c;
        boolean z7 = f02.e;
        int i10 = this.b;
        this.e = z7 ? f02.d : Integer.parseInt(f02.getComponentValue(i10));
        F0 f03 = this.f8156c;
        this.f8157f = f03.e ? f03.d : Integer.parseInt(f03.getComponentValue(i10));
    }

    @Override // R3.g
    public final void n(int i10, int i11) {
        F0 f02;
        if (i10 == 17 && (f02 = this.f8156c) != null && f02.e && i11 != this.e) {
            this.e = i11;
            final int moduleIndex = this.f8155a.get().getModuleIndex();
            if (this.f8156c == null) {
                this.f8156c = (F0) Z.a.a().v(F0.class);
            }
            int i12 = this.e;
            if (i12 <= 0 || i12 == this.f8157f) {
                return;
            }
            Optional<U> map = InterfaceC1065d0.impl().map(new Function() { // from class: R3.k
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 16777206) && moduleIndex == 169);
                }
            });
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) map.orElse(bool)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) InterfaceC1065d0.impl().map(new C0711n0(moduleIndex, 1)).orElse(bool)).booleanValue();
            if (zBooleanValue || zBooleanValue2 || Arrays.stream(this.d).anyMatch(new IntPredicate() { // from class: R3.l
                @Override // java.util.function.IntPredicate
                public final boolean test(int i13) {
                    return (i13 != moduleIndex || i13 == 167 || i13 == 180 || i13 == 169) ? false : true;
                }
            })) {
                if (169 == moduleIndex) {
                    X3.c.impl().ifPresent(new C0655z(this, 12));
                } else if (164 == moduleIndex) {
                    InterfaceC1095t.impl().ifPresent(new W1(this, 5));
                } else {
                    InterfaceC1094s0.impl().ifPresent(new B(this, 8));
                }
                this.f8157f = this.e;
            }
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(U3.c.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(U3.c.class, this);
    }
}
