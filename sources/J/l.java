package J;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.camera.R;

/* JADX INFO: loaded from: classes.dex */
public final class l extends g {
    @Override // J.e
    public final FrameLayout.LayoutParams b(float f10, int i10, H.m mVar, Rect rect) {
        ImageView imageView = this.f3840a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = ((View) imageView.getParent()).getLayoutParams();
        layoutParams.width = layoutParams2.width;
        layoutParams.height = layoutParams2.height;
        imageView.setLayoutParams(layoutParams);
        int i11 = layoutParams2.width;
        Rect rect2 = this.b;
        rect2.right = i11;
        rect2.bottom = layoutParams2.height;
        return layoutParams;
    }

    @Override // J.e
    public final int d() {
        return R.id.watermark_sample_image_f;
    }
}
