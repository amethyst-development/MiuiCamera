package L2;

import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmSignaturePreference;
import miuix.visual.check.VisualCheckGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WmSignaturePreference f4641a;

    public n(WmSignaturePreference wmSignaturePreference) {
        this.f4641a = wmSignaturePreference;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        WmSignaturePreference wmSignaturePreference = this.f4641a;
        VisualCheckGroup visualCheckGroup = wmSignaturePreference.f15254c;
        if (visualCheckGroup == null) {
            kotlin.jvm.internal.l.n("watermarkSignatureContainer");
            throw null;
        }
        visualCheckGroup.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        VisualCheckGroup visualCheckGroup2 = wmSignaturePreference.f15254c;
        if (visualCheckGroup2 == null) {
            kotlin.jvm.internal.l.n("watermarkSignatureContainer");
            throw null;
        }
        View childAt = visualCheckGroup2.getChildAt(visualCheckGroup2.getChildCount() - 1);
        HorizontalScrollView horizontalScrollView = wmSignaturePreference.b;
        if (horizontalScrollView != null) {
            horizontalScrollView.post(new Be.f(5, wmSignaturePreference, childAt));
        } else {
            kotlin.jvm.internal.l.n("mScrollView");
            throw null;
        }
    }
}
