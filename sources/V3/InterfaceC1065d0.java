package V3;

import A3.H2;
import S3.g;
import java.util.List;
import java.util.Optional;

/* JADX INFO: renamed from: V3.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1065d0 extends S3.a {
    static Optional<InterfaceC1065d0> impl() {
        return g.a.f8386a.d(InterfaceC1065d0.class);
    }

    static boolean mh(int i10, List list) {
        return (list == null || list.isEmpty() || ((Integer) H2.g(1, list)).intValue() != i10) ? false : true;
    }

    void B3(boolean z4);

    void Bd(o3.o oVar);

    boolean C5(int i10);

    int D4(int i10);

    boolean F3();

    void H2(int i10, int i11, int i12);

    boolean M8(int i10, int i11);

    void U3(int i10, int i11, int i12);

    boolean Wb(int i10, int i11);

    @Deprecated
    void h5(int i10);

    List<Integer> u0(int i10);

    int y5(int i10);
}
