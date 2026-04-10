package V3;

import S3.g;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface M extends S3.a {
    static Optional<M> impl() {
        return Optional.ofNullable((M) g.a.f8386a.c(M.class));
    }

    void Ee();

    void j6(float f10);

    @Override // S3.a
    default void registerProtocol() {
        g.a.f8386a.a(M.class, this);
    }

    @Override // S3.a
    default void unRegisterProtocol() {
        g.a.f8386a.b(M.class, this);
    }

    void y0();
}
