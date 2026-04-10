package J;

import Xb.C1115e;
import android.graphics.Rect;
import android.util.Size;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.camera.R;

/* JADX INFO: loaded from: classes.dex */
public final class m extends g {
    @Override // J.e
    public final FrameLayout.LayoutParams b(float f10, int i10, H.m mVar, Rect rect) {
        ImageView imageView = this.f3840a;
        Size sizeD = C1115e.d(imageView.getContext(), mVar.d);
        Size size = new Size((int) (sizeD.getWidth() * f10), (int) (sizeD.getHeight() * f10));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(size.getWidth(), size.getHeight());
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = imageView.getResources().getDimensionPixelOffset(R.dimen.btx);
        imageView.setLayoutParams(layoutParams);
        int iRound = Math.round((rect.width() - size.getWidth()) / 2.0f);
        Rect rect2 = this.b;
        rect2.left = iRound;
        rect2.right = size.getWidth() + iRound;
        int iHeight = rect.height() - layoutParams.bottomMargin;
        rect2.bottom = iHeight;
        rect2.top = iHeight - size.getHeight();
        return layoutParams;
    }

    @Override // J.e
    public final int d() {
        return R.id.watermark_sample_text_image_f;
    }
}
