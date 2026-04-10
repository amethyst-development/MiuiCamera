package vi;

import android.view.View;
import android.widget.Switch;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.preference.SwitchPreference;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SwitchPreference f29659a;

    public m(SwitchPreference switchPreference) {
        this.f29659a = switchPreference;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        SwitchPreference switchPreference = this.f29659a;
        accessibilityNodeInfoCompat.setCheckable(switchPreference.isEnabled());
        accessibilityNodeInfoCompat.setClassName(Switch.class.getName());
        accessibilityNodeInfoCompat.setChecked(switchPreference.isChecked());
        accessibilityNodeInfoCompat.setContentDescription(switchPreference.toString());
    }
}
