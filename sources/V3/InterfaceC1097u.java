package V3;

import S3.g;
import java.util.Optional;

/* JADX INFO: renamed from: V3.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1097u extends S3.a {
    static Optional<InterfaceC1097u> impl() {
        return g.a.f8386a.d(InterfaceC1097u.class);
    }

    int getCheckType();

    int getMonitorCount();

    boolean handleExitRequest(boolean z4);

    boolean hideGuide();

    void hidePopupBottom();

    boolean isBottomShow();

    boolean isClientVisible();

    boolean isGuideShown();

    boolean isRemoteControl();

    boolean isRemoteRecoding();

    void onRemoteCameraStateChanged(String str, int i10);

    void onRemoteMonitorStateChanged(String str, int i10);

    void onWiFiLost();

    void showPopupBottom();
}
