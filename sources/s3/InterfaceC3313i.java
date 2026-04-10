package s3;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;

/* JADX INFO: renamed from: s3.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC3313i {
    void enableCameraControls(boolean z4);

    boolean isIgnoreTouchEvent();

    boolean isReceiveDoubleTap();

    void onActionPause();

    void onActionStop();

    boolean onBackPressed();

    boolean onDoublePointDown();

    boolean onDoublePointUp();

    boolean onDoubleTap(MotionEvent motionEvent);

    void onFlatSelfieOnFolded();

    boolean onGestureTrack(RectF rectF, boolean z4);

    void onGradienterSwitched(boolean z4);

    boolean onKeyDown(int i10, KeyEvent keyEvent);

    boolean onKeyUp(int i10, KeyEvent keyEvent);

    void onLongPress(float f10, float f11);

    void onPreviewLayoutChanged(Rect rect, int i10);

    boolean onScale(s5.c cVar);

    boolean onScaleBegin(float f10, float f11);

    void onScaleEnd();

    void onShineChanged(int i10);

    void onSingleTapUp(int i10, int i11, boolean z4);

    void onUserInteraction();

    void setRectAndUIStyle(Rect rect, Rect rect2, int i10);

    void updatePreferenceInWorkThread(int... iArr);

    void updatePreferenceTrampoline(int... iArr);
}
