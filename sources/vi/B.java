package vi;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import miuix.preference.RadioButtonPreference;

/* JADX INFO: loaded from: classes6.dex */
public final class B extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f29621a;
    public final /* synthetic */ RadioButtonPreference b;

    public B(RadioButtonPreference radioButtonPreference, View view) {
        this.b = radioButtonPreference;
        this.f29621a = view;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setCheckable(true);
        RadioButtonPreference radioButtonPreference = this.b;
        accessibilityNodeInfoCompat.setChecked(radioButtonPreference.isChecked());
        StringBuilder sb2 = new StringBuilder();
        View view2 = radioButtonPreference.f26325g;
        if (view2 instanceof TextView) {
            view2.setImportantForAccessibility(2);
            sb2.append(((TextView) radioButtonPreference.f26325g).getText());
        }
        View view3 = this.f29621a;
        if (view3 instanceof TextView) {
            view3.setImportantForAccessibility(2);
            if (sb2.length() > 0) {
                sb2.append(" ");
            }
            sb2.append(((TextView) view3).getText());
        }
        if (sb2.length() > 0) {
            accessibilityNodeInfoCompat.setContentDescription(sb2.toString());
        }
        accessibilityNodeInfoCompat.setClassName(RadioButton.class.getName());
        accessibilityNodeInfoCompat.setClickable(!radioButtonPreference.isChecked());
        if (radioButtonPreference.isChecked()) {
            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
        }
    }
}
