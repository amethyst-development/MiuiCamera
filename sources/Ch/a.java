package Ch;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import miuix.androidbasewidget.widget.CheckedTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CheckedTextView f1801a;

    public a(CheckedTextView checkedTextView) {
        this.f1801a = checkedTextView;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setCheckable(true);
        CheckedTextView checkedTextView = this.f1801a;
        accessibilityNodeInfoCompat.setChecked(checkedTextView.isChecked());
        String string = checkedTextView.getText().toString();
        if (!TextUtils.isEmpty(string)) {
            accessibilityNodeInfoCompat.setContentDescription(string);
        }
        if (checkedTextView.isChecked()) {
            return;
        }
        accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
    }
}
