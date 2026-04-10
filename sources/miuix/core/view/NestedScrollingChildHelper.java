package miuix.core.view;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
public class NestedScrollingChildHelper extends androidx.core.view.NestedScrollingChildHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25630a;

    @Override // androidx.core.view.NestedScrollingChildHelper
    public final boolean dispatchNestedFling(float f10, float f11, boolean z4) {
        return false;
    }

    @Override // androidx.core.view.NestedScrollingChildHelper
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChildHelper
    public final boolean dispatchNestedPreScroll(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChildHelper
    public final void dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14, @Nullable int[] iArr2) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChildHelper
    public final boolean hasNestedScrollingParent() {
        return false;
    }

    @Override // androidx.core.view.NestedScrollingChildHelper
    public final boolean isNestedScrollingEnabled() {
        return this.f25630a;
    }

    @Override // androidx.core.view.NestedScrollingChildHelper
    public final void onDetachedFromWindow() {
        ViewCompat.stopNestedScroll(null);
    }

    @Override // androidx.core.view.NestedScrollingChildHelper
    public final void onStopNestedScroll(@NonNull View view) {
        ViewCompat.stopNestedScroll(null);
    }

    @Override // androidx.core.view.NestedScrollingChildHelper
    public final void setNestedScrollingEnabled(boolean z4) {
        if (this.f25630a) {
            ViewCompat.stopNestedScroll(null);
        }
        this.f25630a = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChildHelper
    public final boolean startNestedScroll(int i10, int i11) {
        if (this.f25630a) {
            throw null;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.view.NestedScrollingChildHelper
    public final void stopNestedScroll() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingChildHelper
    public final boolean dispatchNestedPreScroll(int i10, int i11, @Nullable int[] iArr, @Nullable int[] iArr2, int i12) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingChildHelper
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingChildHelper
    public final boolean hasNestedScrollingParent(int i10) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.view.NestedScrollingChildHelper
    public final void stopNestedScroll(int i10) {
    }

    @Override // androidx.core.view.NestedScrollingChildHelper
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, @Nullable int[] iArr, int i14) {
        return false;
    }

    @Override // androidx.core.view.NestedScrollingChildHelper
    public final boolean startNestedScroll(int i10) {
        startNestedScroll(i10, 0);
        return false;
    }
}
