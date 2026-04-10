package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import androidx.core.view.DifferentialMotionFlingController;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements DifferentialMotionFlingController.FlingVelocityThresholdCalculator {
    @Override // androidx.core.view.DifferentialMotionFlingController.FlingVelocityThresholdCalculator
    public final void calculateFlingVelocityThresholds(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        DifferentialMotionFlingController.calculateFlingVelocityThresholds(context, iArr, motionEvent, i10);
    }
}
