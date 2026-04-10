package vi;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import miuix.preference.MultiChoicePreference;

/* JADX INFO: renamed from: vi.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3565e extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f29628a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MultiChoicePreference f29629c;

    public C3565e(MultiChoicePreference multiChoicePreference, View view, View view2) {
        this.f29629c = multiChoicePreference;
        this.f29628a = view;
        this.b = view2;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setClickable(true);
        accessibilityNodeInfoCompat.setCheckable(true);
        accessibilityNodeInfoCompat.setChecked(this.f29629c.isChecked());
        accessibilityNodeInfoCompat.setClassName(CheckBox.class.getName());
        StringBuilder sb2 = new StringBuilder();
        View view2 = this.f29628a;
        if (view2 != null && view2.getVisibility() == 0 && (view2 instanceof TextView)) {
            sb2.append(((TextView) view2).getText());
        }
        View view3 = this.b;
        if (view3 != null && view3.getVisibility() == 0 && (view3 instanceof TextView)) {
            if (sb2.length() > 0) {
                sb2.append(" ");
            }
            sb2.append(((TextView) view3).getText());
        }
        if (sb2.length() > 0) {
            accessibilityNodeInfoCompat.setContentDescription(sb2.toString());
        }
    }
}
