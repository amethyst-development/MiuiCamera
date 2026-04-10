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

/* JADX INFO: renamed from: v0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3445a extends AbstractC3361a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28927c;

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
        return this.f28091a.a(R.dimen.c0b);
    }

    @Override // t0.AbstractC3361a, s0.AbstractC3289a
    public final void K(C3295g c3295g) {
        super.K(c3295g);
        this.f28927c = this.f28091a.f28115h.d().width();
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
        float f11;
        Rect rect = this.b.get(i10);
        if (rect == null) {
            Rect rectF = this.f28091a.f28115h.f();
            int iWidth = rectF.width();
            int i11 = (iWidth * 3) / 4;
            int I10 = I() + e();
            int i12 = 0;
            if (i10 != 1) {
                if (i10 == 3) {
                    int i13 = (C3294f.f28105k * i11) / C3294f.f28104j;
                    i12 = (iWidth - i13) >> 1;
                    iWidth = i13;
                } else if (i10 == 4) {
                    i12 = (iWidth - i11) >> 1;
                    iWidth = i11;
                } else if (i10 == 5 || i10 == 6) {
                    f10 = iWidth;
                    f11 = 2.39f;
                } else {
                    i11 = (int) ((iWidth * 3.0f) / 4.0f);
                }
                Rect rect2 = new Rect(i12, I10, iWidth + i12, i11 + I10);
                rect2.offset(rectF.left, rectF.top);
                this.b.put(i10, rect2);
                Log.v("DisplayGalleryLandscape", "getDisplayRect:" + rect2 + ", previewRect:" + rectF + ",key：" + i10);
                rect = rect2;
            } else {
                f10 = iWidth * 9.0f;
                f11 = 16.0f;
            }
            int i14 = (int) (f10 / f11);
            I10 += i11 - i14;
            i11 = i14;
            Rect rect22 = new Rect(i12, I10, iWidth + i12, i11 + I10);
            rect22.offset(rectF.left, rectF.top);
            this.b.put(i10, rect22);
            Log.v("DisplayGalleryLandscape", "getDisplayRect:" + rect22 + ", previewRect:" + rectF + ",key：" + i10);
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
        return Math.round((this.f28091a.f28115h.f().width() * 3) / 4.0f);
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int m() {
        return C3294f.i();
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
        return s() + C3294f.i();
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int s() {
        return (((E().height() - l()) - I()) - e()) - C3294f.i();
    }

    @Override // s0.InterfaceC3298j
    public final int t() {
        return i(0).bottom;
    }

    @Override // s0.InterfaceC3298j
    public final Rect u() {
        return new Rect(0, I() + e(), E().width(), E().height() - q());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    @Override // s0.InterfaceC3298j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float[] v(Context context, int i10) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        if (i10 == 0) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.by8);
            dimensionPixelSize2 = dimensionPixelSize;
        } else if (i10 == 1) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.by8);
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.by7);
        } else if (i10 != 3 && i10 != 4) {
            if (i10 != 5) {
                dimensionPixelSize2 = 0;
                dimensionPixelSize = 0;
            }
        }
        float f10 = dimensionPixelSize;
        float f11 = dimensionPixelSize2;
        return new float[]{f10, f11, f10, f11};
    }

    @Override // s0.InterfaceC3298j
    public final int x() {
        return this.f28927c;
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
