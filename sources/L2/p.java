package L2;

import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmSignaturePreference;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WmSignaturePreference f4642a;
    public final /* synthetic */ VisualCheckBox b;

    public p(WmSignaturePreference wmSignaturePreference, VisualCheckBox visualCheckBox) {
        this.f4642a = wmSignaturePreference;
        this.b = visualCheckBox;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        WmSignaturePreference wmSignaturePreference = this.f4642a;
        VisualCheckGroup visualCheckGroup = wmSignaturePreference.f15254c;
        if (visualCheckGroup == null) {
            kotlin.jvm.internal.l.n("watermarkSignatureContainer");
            throw null;
        }
        visualCheckGroup.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        HorizontalScrollView horizontalScrollView = wmSignaturePreference.b;
        if (horizontalScrollView != null) {
            horizontalScrollView.smoothScrollTo(this.b.getLeft(), 0);
        } else {
            kotlin.jvm.internal.l.n("mScrollView");
            throw null;
        }
    }
}
