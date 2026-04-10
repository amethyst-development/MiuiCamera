package miuix.appcompat.internal.app.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import miuix.appcompat.internal.app.widget.ScrollingTabContainerView;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScrollingTabContainerView.TabView f25266a;

    public o(ScrollingTabContainerView.TabView tabView) {
        this.f25266a = tabView;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setSelected(view.isSelected());
        if (view.isSelected()) {
            accessibilityNodeInfoCompat.setClickable(false);
            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
        } else {
            accessibilityNodeInfoCompat.setClickable(true);
            accessibilityNodeInfoCompat.setStateDescription(this.f25266a.getContext().getResources().getString(di.h.accessibility_tab_state_description_unselect));
        }
    }
}
