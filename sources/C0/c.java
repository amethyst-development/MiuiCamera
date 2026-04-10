package C0;

import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import s0.C3290b;
import s0.C3294f;
import s0.C3295g;
import s0.EnumC3297i;

/* JADX INFO: loaded from: classes.dex */
public class c extends A0.b {
    @Override // s0.InterfaceC3298j
    public final int A() {
        C3295g c3295g = this.f28091a;
        return ((Math.min(c3295g.b, c3295g.f28111a) - i(1).width()) / 2) + 20;
    }

    @Override // s0.InterfaceC3298j
    public final int B() {
        C3295g c3295g = this.f28091a;
        return (c3295g.b - c3295g.f28111a) / 2;
    }

    @Override // s0.InterfaceC3298j
    public final int D() {
        C3295g c3295g = this.f28091a;
        return ((c3295g.b - c3295g.f28111a) / 2) - q();
    }

    @Override // s0.InterfaceC3298j
    public int H(Context context) {
        return androidx.appcompat.widget.a.c(R.dimen.dsy, context, I() + e());
    }

    @Override // s0.InterfaceC3298j
    public int I() {
        return (i(0).width() - i(1).width()) / 2;
    }

    @Override // A0.b, s0.AbstractC3289a, s0.InterfaceC3298j
    public int J() {
        return m() + s();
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
    public int e() {
        return (C3294f.f28100f - i(4).height()) / 2;
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public int h(Context context) {
        return (x() - F()) - k();
    }

    @Override // A0.b, t0.AbstractC3361a, s0.InterfaceC3298j
    public int j(Context context) {
        return (context.getResources().getDimensionPixelSize(R.dimen.dq5) * 2) + androidx.appcompat.widget.a.c(R.dimen.dn9, context, ((C3294f.h(0).width() - C3294f.h(1).width()) / 2) + C3294f.h(1).width());
    }

    @Override // s0.InterfaceC3298j
    public int l() {
        return this.f28091a.b;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public int m() {
        return (C3294f.f28100f - i(4).height()) / 2;
    }

    @Override // s0.InterfaceC3298j
    public final int n(int i10) {
        return 4;
    }

    @Override // s0.InterfaceC3298j
    public EnumC3297i o() {
        return EnumC3297i.f28120c;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public int q() {
        return s() + m();
    }

    @Override // s0.InterfaceC3298j
    public int t() {
        return (this.f28091a.b - s()) - (C3290b.b() ? C3290b.j() : 0);
    }

    @Override // s0.InterfaceC3298j
    public final Rect u() {
        int iWidth = (this.f28091a.b - i(1).width()) / 2;
        int iWidth2 = i(1).width() + iWidth;
        int iY = y();
        return new Rect(iY, iWidth, i(1).width() + iY, iWidth2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    @Override // s0.InterfaceC3298j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float[] v(Context context, int i10) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        if (i10 == 0) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.d52);
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.d51);
        } else if (i10 == 1) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.d4y);
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.d51);
        } else if (i10 == 3) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.d50);
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.d51);
        } else if (i10 == 4) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.d50);
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.d4z);
        } else if (i10 != 5) {
            dimensionPixelSize2 = 0;
            dimensionPixelSize = 0;
        }
        float f10 = dimensionPixelSize;
        float f11 = dimensionPixelSize2;
        return new float[]{f10, f11, f10, f11};
    }

    @Override // s0.InterfaceC3298j
    public final int z() {
        return 4;
    }
}
