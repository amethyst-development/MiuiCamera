package C0;

import V1.C1056g;
import android.content.Context;
import android.graphics.Rect;
import android.widget.FrameLayout;
import com.android.camera.R;
import s0.C3294f;
import s0.C3295g;
import s0.EnumC3297i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends A0.a {
    @Override // s0.InterfaceC3298j
    public final int A() {
        return ((this.f28091a.b - i(1).height()) / 2) + 20;
    }

    @Override // s0.InterfaceC3298j
    public final int B() {
        C3295g c3295g = this.f28091a;
        return (c3295g.f28111a - c3295g.b) / 2;
    }

    @Override // s0.InterfaceC3298j
    public final int D() {
        C3295g c3295g = this.f28091a;
        return ((c3295g.b - c3295g.f28111a) / 2) - q();
    }

    @Override // s0.InterfaceC3298j
    public final int H(Context context) {
        return androidx.appcompat.widget.a.c(R.dimen.dsy, context, I() + e());
    }

    @Override // s0.InterfaceC3298j
    public final int I() {
        return (i(0).height() - i(1).height()) / 2;
    }

    @Override // A0.a, s0.AbstractC3289a, s0.InterfaceC3298j
    public final int J() {
        return q();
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
        return (this.f28091a.b - i(0).height()) / 2;
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int h(Context context) {
        return (x() - F()) - k();
    }

    @Override // A0.a, t0.AbstractC3361a, s0.InterfaceC3298j
    public final int j(Context context) {
        FrameLayout.LayoutParams layoutParamsA = C1056g.a(context, 4, true);
        return (context.getResources().getDimensionPixelSize(R.dimen.dq5) * 2) + ((C3294f.f28101g - (layoutParamsA.getMarginEnd() * 2)) - (layoutParamsA.width - context.getResources().getDimensionPixelSize(R.dimen.dn9)));
    }

    @Override // s0.InterfaceC3298j
    public final int l() {
        return this.f28091a.b;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int m() {
        return (this.f28091a.b - i(0).height()) / 2;
    }

    @Override // s0.InterfaceC3298j
    public final int n(int i10) {
        return 4;
    }

    @Override // s0.InterfaceC3298j
    public final EnumC3297i o() {
        return EnumC3297i.f28120c;
    }

    @Override // A0.a, s0.AbstractC3289a, s0.InterfaceC3298j
    public final int q() {
        return (this.f28091a.b - i(1).height()) / 2;
    }

    @Override // s0.InterfaceC3298j
    public final int t() {
        return (this.f28091a.b - I()) - m();
    }

    @Override // s0.InterfaceC3298j
    public final Rect u() {
        int iHeight = (this.f28091a.b - i(1).height()) / 2;
        return new Rect(y(), iHeight, this.f28091a.f28111a - y(), i(1).height() + iHeight);
    }

    @Override // s0.InterfaceC3298j
    public final float[] v(Context context, int i10) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        if (i10 == 0) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.d51);
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.d52);
        } else if (i10 == 1) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.d51);
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.d4y);
        } else if (i10 == 3) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.d51);
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.d50);
        } else if (i10 != 4) {
            dimensionPixelSize2 = 0;
            dimensionPixelSize = 0;
        } else {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.d4z);
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.d50);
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
