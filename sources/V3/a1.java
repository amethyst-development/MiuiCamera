package V3;

import S3.g;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface a1 extends S3.a {
    static Optional<a1> impl() {
        return g.a.f8386a.d(a1.class);
    }

    boolean C1();

    boolean Ca();

    void F7();

    String M2();

    void Qb();

    boolean R1(long j10);

    int Sg(int i10, boolean z4);

    int Ug(int i10);

    boolean Yd();

    boolean Z9(int i10);

    boolean isInCountDown();

    boolean isShooting();

    int lg(int i10);

    void onComplete();

    void onError(Throwable th2);

    void p2(long j10);

    void pd(int i10);

    void tryRemoveCountDownMessage();

    void xd(int i10, int i11);
}
