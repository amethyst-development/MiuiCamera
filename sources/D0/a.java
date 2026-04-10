package D0;

import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import s0.C3290b;
import s0.C3294f;
import s0.C3295g;
import s0.EnumC3297i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends A0.a {
    @Override // s0.InterfaceC3298j
    public final int A() {
        return (int) ((C3294f.f28101g - i(5).height()) / 2.0f);
    }

    @Override // s0.InterfaceC3298j
    public final int B() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int D() {
        C3295g c3295g = this.f28091a;
        return ((c3295g.f28111a - c3295g.b) / 2) - I();
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int F() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int H(Context context) {
        return androidx.appcompat.widget.a.c(R.dimen.dsy, context, I() + e());
    }

    @Override // s0.InterfaceC3298j
    public final int I() {
        return (int) (this.f28091a.a(R.dimen.dn9) * 1.6666667f);
    }

    @Override // s0.InterfaceC3298j
    public final boolean a() {
        return true;
    }

    @Override // s0.InterfaceC3298j
    public final int[] b(boolean z4) {
        return z4 ? new int[]{R.raw.more_mode_style_tab_night, R.raw.more_mode_style_popup_night} : new int[]{R.raw.more_mode_style_tab_light, R.raw.more_mode_style_popup_light};
    }

    @Override // A0.a, s0.AbstractC3289a, s0.InterfaceC3298j
    public final int c() {
        return i(5).top;
    }

    @Override // s0.InterfaceC3298j
    public final int e() {
        int iHeight = (this.f28091a.b - i(1).height()) / 2;
        int I10 = I();
        return C3290b.a0(0.8333333f, 1, I10, true) ? iHeight : iHeight - I10;
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int k() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int l() {
        return this.f28091a.b;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int m() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int n(int i10) {
        return 3;
    }

    @Override // s0.InterfaceC3298j
    public final EnumC3297i o() {
        return EnumC3297i.b;
    }

    @Override // s0.InterfaceC3298j
    public final int t() {
        return this.f28091a.b - I();
    }

    @Override // s0.InterfaceC3298j
    public final Rect u() {
        int iE = e() + I();
        int I10 = this.f28091a.b - I();
        int iY = y();
        return new Rect(iY, iE, x() + iY, I10);
    }

    @Override // A0.a, s0.InterfaceC3298j
    public final int x() {
        return i(4).width();
    }

    @Override // s0.InterfaceC3298j
    public final int z() {
        return 4;
    }
}
