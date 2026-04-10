package vi;

import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import miuix.preference.SingleChoicePreference;

/* JADX INFO: loaded from: classes6.dex */
public final class C extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f29622a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SingleChoicePreference f29623c;

    public C(SingleChoicePreference singleChoicePreference, View view, View view2) {
        this.f29623c = singleChoicePreference;
        this.f29622a = view;
        this.b = view2;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setCheckable(true);
        SingleChoicePreference singleChoicePreference = this.f29623c;
        accessibilityNodeInfoCompat.setChecked(singleChoicePreference.isChecked());
        StringBuilder sb2 = new StringBuilder();
        View view2 = this.f29622a;
        if (view2 instanceof TextView) {
            view2.setImportantForAccessibility(2);
            sb2.append(((TextView) view2).getText());
        }
        View view3 = this.b;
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
        accessibilityNodeInfoCompat.setClickable(!singleChoicePreference.isChecked());
        if (singleChoicePreference.isChecked()) {
            accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
        }
    }
}
