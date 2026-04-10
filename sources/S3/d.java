package S3;

import S3.g;
import V3.InterfaceC1062c;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface d extends a, InterfaceC1062c {
    static Optional<d> impl() {
        return g.a.f8386a.d(d.class);
    }

    void callHostFriendSnap();

    void callHostPictureReceived(byte[] bArr, String str, int i10);

    void callHostStopTimer();

    boolean exitFriendMode();

    int getRatioUiType();

    void onClientStreamStream(boolean z4);

    void onExtendValueChanged(int i10, String str);

    void onHostPictureSaveFinished();

    void onReceiveHeartBeat();

    void onSocketClose();

    void onTimerFinish();

    void prepareCapture(h hVar);

    void startCaptureAnimation();
}
