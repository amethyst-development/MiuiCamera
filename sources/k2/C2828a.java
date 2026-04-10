package k2;

import android.content.res.Resources;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.mode.more.EditDragLayout;

/* JADX INFO: renamed from: k2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2828a extends View.AccessibilityDelegate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditDragLayout f23125a;
    public final /* synthetic */ com.android.camera.data.data.d b;

    public C2828a(EditDragLayout editDragLayout, com.android.camera.data.data.d dVar) {
        this.f23125a = editDragLayout;
        this.b = dVar;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Resources resources = this.f23125a.getResources();
        accessibilityNodeInfo.setText(resources.getString(this.b.f12799k) + resources.getString(R.string.fy7));
    }
}
