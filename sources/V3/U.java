package V3;

import S3.g;
import android.net.Uri;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public interface U extends S3.a {
    static Optional<U> impl() {
        return g.a.f8386a.d(U.class);
    }

    default void callRemoteOnCaptureResult(Uri uri, boolean z4, String str, boolean z7) {
    }

    void callRemoteOnCenterMarkChanged(String str);

    void callRemoteOnGradienterChanged(String str);

    void callRemoteOnPrepareNormalCapture(String str);

    void callRemoteOnReferenceTypeChanged(String str);

    void callRemoteOnShutterButtonClick(int i10);

    void callRemoteOnStopTimer();

    void callRemoteOnZoomRatioChanged(float f10);

    default boolean isTransitQueueFull() {
        return false;
    }

    default void onExtendMsgFromRemoteReceived(String str, String str2) {
    }

    void onRemoteServerClose();

    void showOrHideFriendHostSign(boolean z4);

    void startFriendProcess();

    boolean tryStopFriendProcess();
}
