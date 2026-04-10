package Ch;

import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends AccessibilityDelegateCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f1802a;

    public c(i iVar) {
        this.f1802a = iVar;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setClickable(true);
        i iVar = this.f1802a;
        miuix.appcompat.internal.view.menu.f fVar = iVar.f1818a;
        String string = fVar != null ? fVar.e.toString() : null;
        if (!TextUtils.isEmpty(string)) {
            accessibilityNodeInfoCompat.setContentDescription(string);
        }
        if (iVar.f1819c && !iVar.e) {
            accessibilityNodeInfoCompat.setStateDescription(view.getContext().getResources().getString(C3113a.k.miuix_appcompat_accessibility_collapse_state));
        } else if (iVar.e) {
            accessibilityNodeInfoCompat.setStateDescription(view.getContext().getResources().getString(C3113a.k.miuix_appcompat_accessibility_expand_state));
        }
    }
}
