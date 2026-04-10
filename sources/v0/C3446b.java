package v0;

import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import s0.C3294f;
import s0.C3295g;
import s0.EnumC3297i;
import t0.AbstractC3361a;

/* JADX INFO: renamed from: v0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3446b extends AbstractC3361a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28928c;

    @Override // s0.InterfaceC3298j
    @JacocoForceIgnore
    public final int A() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int B() {
        return ((E().height() - q()) - E().width()) - D();
    }

    @Override // s0.InterfaceC3298j
    public final int D() {
        return (int) (((E().width() / 0.75f) - E().width()) * 0.5f);
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final Rect E() {
        return this.f28091a.f28115h.d();
    }

    @Override // s0.InterfaceC3298j
    public final int H(Context context) {
        return androidx.appcompat.widget.a.c(R.dimen.dsy, context, i(0).top);
    }

    @Override // s0.InterfaceC3298j
    public final int I() {
        return Math.round(((E().height() - e()) - l()) * 0.5f);
    }

    @Override // t0.AbstractC3361a, s0.AbstractC3289a
    public final void K(C3295g c3295g) {
        super.K(c3295g);
        this.f28928c = this.f28091a.f28115h.f().hashCode();
    }

    @Override // t0.AbstractC3361a
    public final int L(int i10) {
        throw null;
    }

    @Override // s0.InterfaceC3298j
    public final boolean a() {
        return true;
    }

    @Override // s0.InterfaceC3298j
    public final int[] b(boolean z4) {
        return z4 ? new int[]{R.raw.more_mode_style_tab_night, R.raw.more_mode_style_popup_night} : new int[]{R.raw.more_mode_style_tab_light, R.raw.more_mode_style_popup_light};
    }

    @Override // s0.InterfaceC3298j
    public final int e() {
        C3295g c3295g = this.f28091a;
        if (c3295g.e) {
            return c3295g.f28113f;
        }
        return 0;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int g() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final Rect i(int i10) {
        float f10;
        int i11;
        int i12 = this.f28928c + i10;
        Rect rect = this.b.get(i12);
        if (rect == null) {
            Rect rectF = this.f28091a.f28115h.f();
            int iWidth = rectF.width();
            int iHeight = rectF.height();
            int I10 = I() + e();
            int i13 = 0;
            if (i10 != 1) {
                if (i10 == 3) {
                    i11 = (C3294f.f28105k * iWidth) / C3294f.f28104j;
                    I10 += ((iWidth * 4) / 3) - i11;
                } else if (i10 == 4) {
                    I10 += D();
                    i11 = iWidth;
                } else if (i10 == 5) {
                    i11 = (int) ((iWidth * 16) / 9.0f);
                    int i14 = (int) (i11 / 2.39f);
                    i13 = (iWidth - i14) / 2;
                    iWidth = i14;
                } else if (i10 != 6) {
                    f10 = (iWidth * 4) / 3.0f;
                } else {
                    int i15 = (int) (iHeight / 2.39f);
                    I10 = 0;
                    i13 = (iWidth - i15) / 2;
                    iWidth = i15;
                    i11 = iHeight;
                }
                Rect rect2 = new Rect(i13, I10, iWidth + i13, i11 + I10);
                rect2.offset(rectF.left, rectF.top);
                this.b.put(i12, rect2);
                Log.v("DisplayGalleryPortrait", "getDisplayRect:" + rect2 + ", previewRect:" + rectF + ",key：" + i12);
                rect = rect2;
            } else {
                f10 = (iWidth * 16) / 9.0f;
            }
            i11 = (int) f10;
            Rect rect22 = new Rect(i13, I10, iWidth + i13, i11 + I10);
            rect22.offset(rectF.left, rectF.top);
            this.b.put(i12, rect22);
            Log.v("DisplayGalleryPortrait", "getDisplayRect:" + rect22 + ", previewRect:" + rectF + ",key：" + i12);
            rect = rect22;
        }
        return new Rect(rect);
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int j(Context context) {
        return E().width();
    }

    @Override // s0.InterfaceC3298j
    public final int l() {
        return Math.round((E().width() * 16) / 9.0f);
    }

    @Override // s0.InterfaceC3298j
    public final int n(int i10) {
        return 5;
    }

    @Override // s0.InterfaceC3298j
    public final EnumC3297i o() {
        return EnumC3297i.f28120c;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int q() {
        return s() + I();
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int s() {
        return l() - Math.round((E().width() * 4) / 3.0f);
    }

    @Override // s0.InterfaceC3298j
    public final int t() {
        return i(0).bottom;
    }

    @Override // s0.InterfaceC3298j
    public final Rect u() {
        return new Rect(0, I() + e(), E().width(), E().height() - q());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    @Override // s0.InterfaceC3298j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float[] v(Context context, int i10) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        int dimensionPixelSize4;
        if (i10 == 0) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.byk);
            dimensionPixelSize2 = dimensionPixelSize;
            dimensionPixelSize3 = dimensionPixelSize2;
            dimensionPixelSize4 = dimensionPixelSize3;
        } else if (i10 != 1) {
            if (i10 != 3 && i10 != 4) {
                if (i10 != 5) {
                    dimensionPixelSize2 = 0;
                    dimensionPixelSize = 0;
                    dimensionPixelSize3 = 0;
                } else {
                    int dimensionPixelSize5 = context.getResources().getDimensionPixelSize(R.dimen.byj);
                    dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.byi);
                    dimensionPixelSize2 = (int) (context.getResources().getDimensionPixelSize(R.dimen.byk) - (((C3294f.f28104j / 2) - (((r4 * 16) / 9) / 2.39f)) / 2.0f));
                    dimensionPixelSize3 = dimensionPixelSize5;
                    dimensionPixelSize = dimensionPixelSize2;
                }
            }
            dimensionPixelSize4 = dimensionPixelSize3;
        } else {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.byk);
            dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.byj);
            dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.byi);
            dimensionPixelSize2 = dimensionPixelSize;
        }
        return new float[]{dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize, dimensionPixelSize4};
    }

    @Override // s0.InterfaceC3298j
    public final int x() {
        return E().width();
    }

    @Override // s0.InterfaceC3298j
    public final int y() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int z() {
        return 3;
    }
}
