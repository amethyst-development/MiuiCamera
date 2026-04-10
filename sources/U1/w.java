package U1;

import Xb.I;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.log.Log;
import java.util.HashMap;
import p2.C3132a;

/* JADX INFO: loaded from: classes2.dex */
public class w extends n {
    @Override // U1.n, U1.g
    public final void updateLayout() {
        if (this.f8762j == null) {
            return;
        }
        for (int i10 = 0; i10 < this.f8761i.getChildCount(); i10++) {
            View childAt = this.f8761i.getChildAt(i10);
            if (childAt != null && childAt.getTag() != null && (childAt.getTag() instanceof C3132a)) {
                ((FrameLayout.LayoutParams) childAt.getLayoutParams()).gravity = 8388691;
            }
        }
        super.updateLayout();
        Log.d("SplitInnerModeBottomTipsLayout", "SplitInnerModeBottomTipsLayout update layout", new Object[0]);
        ((FrameLayout.LayoutParams) this.f8756a.getLayoutParams()).width = -1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f8760h.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.gravity = 80;
        if (I.b(this.f8762j.getContext())) {
            layoutParams.gravity = 8388691;
        }
        int dimensionPixelSize = this.f8762j.getResources().getDimensionPixelSize(R.dimen.bei);
        HashMap map = new HashMap();
        map.put(this.b, new int[]{8388691, 0});
        map.put(this.f8757c, new int[]{8388691, dimensionPixelSize});
        int dimensionPixelSize2 = this.f8762j.getResources().getDimensionPixelSize(R.dimen.bei);
        int i11 = this.d.getTag() != null ? dimensionPixelSize2 : 0;
        if (this.e.getTag() != null) {
            i11 = dimensionPixelSize2 * 2;
        }
        map.put(this.f8759g, new int[]{8388693, i11});
        map.put(this.d, new int[]{8388693, 0});
        map.put(this.e, new int[]{8388693, dimensionPixelSize});
        map.put(this.f8758f, new int[]{81, 0});
        for (ImageView imageView : map.keySet()) {
            int[] iArr = (int[]) map.get(imageView);
            if (iArr != null) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                layoutParams2.gravity = iArr[0];
                layoutParams2.bottomMargin = iArr[1];
            }
        }
    }
}
