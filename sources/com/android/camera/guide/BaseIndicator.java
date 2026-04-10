package com.android.camera.guide;

import Xb.I;
import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.android.camera.R;
import com.xiaomi.camera.basic.Global;
import d3.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseIndicator extends View implements Indicator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f15406a;
    public final Paint b;

    public BaseIndicator(Context context) {
        super(context, null, 0);
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        l lVar = new l();
        lVar.f20659f = -1;
        lVar.f20660g = ViewCompat.MEASURED_STATE_MASK;
        lVar.f20661h = I.b(Global.getContext());
        lVar.f20662i = layoutParams;
        if (layoutParams == null) {
            lVar.f20662i = new FrameLayout.LayoutParams(-2, -2);
        }
        FrameLayout.LayoutParams layoutParams2 = lVar.f20662i;
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.bzf);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bzk);
        lVar.f20657a = dimensionPixelSize;
        lVar.b = dimensionPixelSize;
        lVar.e = context.getResources().getDimensionPixelSize(R.dimen.bzi);
        this.f15406a = lVar;
    }

    @Override // com.android.camera.guide.PageChangeListener
    public void H9(int i10, int i11) {
        l lVar = this.f15406a;
        lVar.f20658c = i10;
        lVar.a(i11);
        requestLayout();
    }

    public abstract /* synthetic */ int getType();

    @Override // com.android.camera.guide.Indicator
    public abstract /* synthetic */ View getView();

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i10) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i10, float f10, int i11) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i10) {
        l lVar = this.f15406a;
        if (i10 != lVar.d) {
            lVar.a(i10);
            invalidate();
        }
    }
}
