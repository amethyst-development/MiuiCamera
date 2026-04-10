package V3;

import S3.g;
import java.util.Optional;

/* JADX INFO: renamed from: V3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1066e extends S3.a {
    static Optional<InterfaceC1066e> impl() {
        return g.a.f8386a.d(InterfaceC1066e.class);
    }

    boolean cancelCapture();

    boolean getAutoFinish();

    int getDuration();

    boolean getPressAnimationEnabled();

    boolean getTripodAsdEnable();

    void onSceneModeSelect(int i10, int i11);

    void onShutterAnimationEnd();

    boolean shouldDisableStopButton();

    void updateTips(int i10);
}
