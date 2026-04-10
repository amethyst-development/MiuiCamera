package uh;

import android.R;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ArrayAdapter;
import android.widget.RadioButton;
import android.widget.SpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatRadioButton;
import miuix.androidbasewidget.widget.CheckedTextView;
import ph.C3166a;
import uh.C3432b;

/* JADX INFO: renamed from: uh.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3431a extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28839a;
    public final /* synthetic */ C3432b b;

    public C3431a(C3432b c3432b, int i10) {
        this.b = c3432b;
        this.f28839a = i10;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        CheckedTextView checkedTextView = (CheckedTextView) view.findViewById(R.id.title);
        CheckedTextView checkedTextView2 = (CheckedTextView) view.findViewById(R.id.summary);
        AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) view.findViewById(R.id.checkbox);
        accessibilityNodeInfo.setClassName(RadioButton.class.getName());
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setCheckable(true);
        if (appCompatRadioButton == null || !appCompatRadioButton.isActivated()) {
            accessibilityNodeInfo.setChecked(false);
        } else {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.setChecked(true);
            accessibilityNodeInfo.removeAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK);
        }
        String string = checkedTextView != null ? checkedTextView.getText().toString() : null;
        String string2 = checkedTextView2 != null ? checkedTextView2.getText().toString() : null;
        if (!TextUtils.isEmpty(string) || !TextUtils.isEmpty(string2)) {
            accessibilityNodeInfo.setContentDescription(string + " " + string2);
        }
        C3432b c3432b = this.b;
        ArrayAdapter arrayAdapter = c3432b.f28840a;
        boolean z4 = arrayAdapter instanceof C3166a;
        int i10 = this.f28839a;
        if (z4 && ((C3166a) arrayAdapter).e) {
            accessibilityNodeInfo.setContentDescription(arrayAdapter.getItem(i10).toString());
        }
        SpinnerAdapter spinnerAdapter = c3432b.f28840a;
        if ((spinnerAdapter instanceof C3432b.a) && ((C3432b.a) spinnerAdapter).a()) {
            accessibilityNodeInfo.setContentDescription(c3432b.f28840a.getItem(i10).toString());
        }
    }
}
