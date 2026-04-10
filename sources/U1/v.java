package U1;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.log.Log;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends n {
    public static int c(FrameLayout frameLayout, int i10, int i11) {
        for (int i12 = 0; i12 < frameLayout.getChildCount(); i12++) {
            View childAt = frameLayout.getChildAt(i12);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.bottomMargin = i10 * i11;
            if (C3290b.X()) {
                layoutParams.gravity = 80;
            } else {
                layoutParams.gravity = 8388693;
            }
            childAt.setLayoutParams(layoutParams);
            if (childAt.getVisibility() == 0) {
                i11++;
            }
        }
        return i11;
    }

    @Override // U1.n, U1.g
    public final void updateLayout() {
        if (this.f8762j == null) {
            return;
        }
        Log.d("SimpleModeBottomTipsLayout", "update layout", new Object[0]);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f8762j.getLayoutParams();
        layoutParams.bottomMargin = (C3294f.f28100f - C3290b.p(0).bottom) - this.f8762j.getResources().getDimensionPixelSize(R.dimen.beb);
        layoutParams.width = C3290b.g(6).width();
        layoutParams.gravity = 80;
        this.f8762j.setLayoutParams(layoutParams);
        this.f8762j.setMinimumHeight(this.f8762j.getResources().getDimensionPixelSize(R.dimen.cd1) * 2);
        int dimensionPixelSize = this.f8756a.getResources().getDimensionPixelSize(C3290b.X() ? R.dimen.d8c : R.dimen.d8b);
        this.f8756a.setPadding(dimensionPixelSize, 0, dimensionPixelSize, this.f8756a.getResources().getDimensionPixelSize(R.dimen.d8f));
        ImageView[] imageViewArr = {this.f8758f, this.d, this.e, this.b, this.f8757c};
        int dimensionPixelSize2 = this.f8762j.getResources().getDimensionPixelSize(R.dimen.be5);
        FrameLayout frameLayout = this.f8760h;
        int iC = frameLayout != null ? c(frameLayout, dimensionPixelSize2, 0) : 0;
        for (int i10 = 0; i10 < 5; i10++) {
            ImageView imageView = imageViewArr[i10];
            if (imageView.getVisibility() == 0) {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
                if (C3290b.X()) {
                    layoutParams2.gravity = 80;
                } else {
                    layoutParams2.gravity = 85;
                }
                layoutParams2.bottomMargin = dimensionPixelSize2 * iC;
                iC++;
            }
        }
        FrameLayout frameLayout2 = this.f8761i;
        if (frameLayout2 == null) {
            return;
        }
        c(frameLayout2, dimensionPixelSize2, iC + 1);
    }
}
