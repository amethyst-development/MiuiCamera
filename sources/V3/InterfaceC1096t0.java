package V3;

import S3.g;
import java.util.Optional;

/* JADX INFO: renamed from: V3.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1096t0 extends S3.a, InterfaceC1062c {
    static Optional<InterfaceC1096t0> impl() {
        return g.a.f8386a.d(InterfaceC1096t0.class);
    }

    com.android.camera.data.data.c getSelectComponentData();

    void resetManually();

    void resetManuallyUnselected();

    void updateEVState(int i10);

    void updateExposureModeAssociateParam(int i10);
}
