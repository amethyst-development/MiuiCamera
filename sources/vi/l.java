package vi;

import android.view.View;
import android.widget.Switch;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.preference.CheckBoxPreference;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CheckBoxPreference f29658a;

    public l(CheckBoxPreference checkBoxPreference) {
        this.f29658a = checkBoxPreference;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        CheckBoxPreference checkBoxPreference = this.f29658a;
        accessibilityNodeInfoCompat.setCheckable(checkBoxPreference.isEnabled());
        accessibilityNodeInfoCompat.setClassName(Switch.class.getName());
        accessibilityNodeInfoCompat.setChecked(checkBoxPreference.isChecked());
        accessibilityNodeInfoCompat.setContentDescription(checkBoxPreference.toString());
    }
}
