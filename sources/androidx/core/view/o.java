package androidx.core.view;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.core.view.DifferentialMotionFlingController;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements DifferentialMotionFlingController.DifferentialVelocityProvider {
    @Override // androidx.core.view.DifferentialMotionFlingController.DifferentialVelocityProvider
    public final float getCurrentVelocity(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        return DifferentialMotionFlingController.getCurrentVelocity(velocityTracker, motionEvent, i10);
    }
}
