package micamx.compat.ui.widget.recyclerview.listener;

import androidx.recyclerview.widget.LinearSmoothScroller;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lmicamx/compat/ui/widget/recyclerview/listener/SnapLinearSmoothScroller;", "Landroidx/recyclerview/widget/LinearSmoothScroller;", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapLinearSmoothScroller extends LinearSmoothScroller {
    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int getVerticalSnapPreference() {
        return -1;
    }
}
