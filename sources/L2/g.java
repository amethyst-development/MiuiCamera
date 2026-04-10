package L2;

import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmIconPreference;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WmIconPreference f4634a;
    public final /* synthetic */ VisualCheckBox b;

    public g(WmIconPreference wmIconPreference, VisualCheckBox visualCheckBox) {
        this.f4634a = wmIconPreference;
        this.b = visualCheckBox;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        WmIconPreference wmIconPreference = this.f4634a;
        VisualCheckGroup visualCheckGroup = wmIconPreference.f15229c;
        if (visualCheckGroup == null) {
            kotlin.jvm.internal.l.n("watermarkIconContainer");
            throw null;
        }
        visualCheckGroup.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        HorizontalScrollView horizontalScrollView = wmIconPreference.b;
        if (horizontalScrollView != null) {
            horizontalScrollView.smoothScrollTo(this.b.getLeft(), 0);
        } else {
            kotlin.jvm.internal.l.n("mScrollView");
            throw null;
        }
    }
}
