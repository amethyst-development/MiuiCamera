package U1;

import com.android.camera.R;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends d {
    @Override // U1.n
    public final int a() {
        if (this.f8762j == null) {
            return 0;
        }
        if (com.android.camera.data.data.j.V() && (Z3.a.i() || Z3.a.f())) {
            return 0;
        }
        return this.f8762j.getResources().getDimensionPixelSize(R.dimen.cco);
    }

    @Override // U1.d, U1.n, U1.g
    public final void updateLayout() {
        if (this.f8762j == null) {
            return;
        }
        super.updateLayout();
        Log.d("ProModuleFlipModeBottomTipsLayout", "ProModuleFlipModeBottomTipsLayout update layout", new Object[0]);
    }
}
