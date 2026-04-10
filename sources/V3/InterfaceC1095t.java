package V3;

import S3.g;
import java.util.Optional;

/* JADX INFO: renamed from: V3.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1095t extends S3.a {
    static Optional<InterfaceC1095t> impl() {
        return g.a.f8386a.d(InterfaceC1095t.class);
    }

    com.android.camera.data.data.c getSelectComponentData();

    void notifyDataSetChange();

    void notifySpecifyDataSetChange(int i10);

    boolean onCustomWheelScroll(com.android.camera.data.data.c cVar, boolean z4, boolean z7, int i10, int i11);

    void onRecordingPrepare();

    void resetManuallyUnselected();

    void updateEVState(int i10);

    void updateExposureModeAssociateParam(int i10);
}
