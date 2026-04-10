package i2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.math.MathUtils;
import b0.A0;
import b0.C1311m0;
import b0.D0;
import b0.F0;
import com.android.camera.R;

/* JADX INFO: renamed from: i2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2745a extends com.android.camera.fragment.manually.adapter.a {
    @Override // com.android.camera.fragment.manually.adapter.a
    public final void d() {
        this.f14340f = this.b.getComponentValue(this.f14339c);
        this.f14341g = 20.0f;
        this.f14342h = a();
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final void drawScaleValue(Canvas canvas, int i10) {
        Drawable drawable;
        if (i10 == 0 && ((C1311m0) Z.a.a().v(C1311m0.class)).f21876n0 && ((A0) Z.a.a().v(A0.class)).e && ((F0) Z.a.a().v(F0.class)).e && (drawable = this.f14338a.getDrawable(R.drawable.ic_manually_extra_scale_auto)) != null && !this.mIsVerType) {
            int iC = androidx.appcompat.widget.a.c(R.dimen.btj, this.f14338a, ((int) this.mScaleLineRect.bottom) + this.mScaleLineToScaleValueGap);
            int i11 = this.mDrawableHeight + iC;
            int i12 = (int) this.mScaleLineRect.left;
            int i13 = this.mDrawableWidth;
            int i14 = i12 - (i13 / 2);
            drawable.setBounds(i14, iC, i13 + i14, i11);
            canvas.save();
            canvas.rotate(this.mDegree, (i14 + r4) / 2.0f, (iC + i11) / 2.0f);
            drawable.draw(canvas);
            canvas.restore();
        }
        super.drawScaleValue(canvas, i10);
    }

    @Override // com.android.camera.fragment.manually.adapter.a
    public final String e(float f10) {
        float fAbs = Math.abs(f10);
        int iClamp = MathUtils.clamp(fAbs <= 10.0f ? 0 : (10.0f >= fAbs || fAbs > (this.f14341g / 2.0f) + 20.0f) ? 2 : 1, 0, getItemCount() - 1);
        this.f14342h = iClamp;
        return this.f14343i.get(iClamp).f12804p;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getCurrentAngle() {
        return this.e;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Drawable getDrawable(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Rect getDrawableDestRect(int i10) {
        return new Rect(0, 0, 20, 20);
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Rect getDrawableSrcRect(int i10) {
        return new Rect(0, 0, 20, 20);
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final Bitmap getDrawableView(int i10) {
        return null;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final int getItemCount() {
        com.android.camera.data.data.c cVar = this.b;
        if (cVar instanceof D0) {
            return cVar.getItems().size();
        }
        return 0;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final int getItemType(int i10) {
        return i10 == 0 ? 0 : 1;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float getMinRotateAngle() {
        return -(this.f14341g + 20.0f);
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final String getScaleTextValue(int i10) {
        return this.b.getItems().get(i10).f12802n;
    }

    @Override // com.android.camera.fragment.manually.adapter.a, com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final float[] getTranslate(int i10) {
        return new float[]{0.0f, this.mScaleRingWidth / 2};
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isEnable() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.zoom.BaseScaleZoomView.BaseScaleZoomDrawAdapter
    public final boolean isStopPoint(int i10) {
        return true;
    }
}
