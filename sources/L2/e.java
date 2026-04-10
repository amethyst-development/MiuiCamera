package L2;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmIconPreference;
import miuix.visual.check.VisualCheckGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WmIconPreference f4633a;

    public e(WmIconPreference wmIconPreference) {
        this.f4633a = wmIconPreference;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        WmIconPreference wmIconPreference = this.f4633a;
        VisualCheckGroup visualCheckGroup = wmIconPreference.f15229c;
        if (visualCheckGroup == null) {
            kotlin.jvm.internal.l.n("watermarkIconContainer");
            throw null;
        }
        visualCheckGroup.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        VisualCheckGroup visualCheckGroup2 = wmIconPreference.f15229c;
        if (visualCheckGroup2 == null) {
            kotlin.jvm.internal.l.n("watermarkIconContainer");
            throw null;
        }
        View childAt = visualCheckGroup2.getChildAt(visualCheckGroup2.getChildCount() - 1);
        HorizontalScrollView horizontalScrollView = wmIconPreference.b;
        if (horizontalScrollView != null) {
            horizontalScrollView.post(new J0.b(1, wmIconPreference, childAt));
        } else {
            kotlin.jvm.internal.l.n("mScrollView");
            throw null;
        }
    }
}
