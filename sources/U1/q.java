package U1;

import android.view.View;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends i {
    @Override // U1.i, U1.n
    public final int a() {
        View view = this.f8762j;
        if (view == null) {
            return 0;
        }
        return this.f8762j.getResources().getDimensionPixelSize(R.dimen.bp9) + view.getResources().getDimensionPixelSize(R.dimen.cco);
    }
}
