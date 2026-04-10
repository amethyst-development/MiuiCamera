package V3;

import S3.g;
import android.view.MotionEvent;

/* JADX INFO: renamed from: V3.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC1105y extends S3.a {
    @Deprecated
    static InterfaceC1105y a() {
        return (InterfaceC1105y) g.a.f8386a.c(InterfaceC1105y.class);
    }

    void onAdjustClicked();

    void onCancelClicked();

    void onCloneGuideClicked();

    void onExitClicked();

    void onFragmentResume();

    void onGiveUpClicked();

    void onGiveUpEditClicked();

    void onPlayClicked();

    void onResetEditClicked();

    void onSaveClicked();

    void onSaveEditClicked();

    boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11);

    void onStopClicked();

    boolean onTapUp(float f10, float f11);

    void onTimeFreezeClicked();

    boolean onTouchDown(float f10, float f11);

    boolean onTouchUp(float f10, float f11);
}
