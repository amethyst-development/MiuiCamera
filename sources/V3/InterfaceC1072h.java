package V3;

import S3.g;
import java.util.LinkedList;
import java.util.Optional;

/* JADX INFO: renamed from: V3.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1072h extends S3.a {

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final LinkedList<Y> f8959J = new LinkedList<>();

    @Deprecated
    static InterfaceC1072h a() {
        return (InterfaceC1072h) g.a.f8386a.c(InterfaceC1072h.class);
    }

    static Optional<InterfaceC1072h> impl() {
        return g.a.f8386a.d(InterfaceC1072h.class);
    }

    void H1();

    <P extends Y> void U5(P p10);

    void Ua();

    boolean handleBackStackFromTapDown(int i10, int i11);

    boolean s1();

    <P extends Y> void v3(P p10);
}
