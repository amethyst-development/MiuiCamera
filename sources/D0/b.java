package D0;

import V1.C1056g;
import android.content.Context;
import android.graphics.Rect;
import android.widget.FrameLayout;
import com.android.camera.R;
import com.xiaomi.camera.basic.Global;
import s0.C3290b;
import s0.C3294f;
import s0.C3295g;
import s0.EnumC3297i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends A0.b {
    @Override // s0.InterfaceC3298j
    public final int A() {
        return (int) ((C3294f.f28101g - i(5).width()) / 1.9f);
    }

    @Override // s0.InterfaceC3298j
    public final int B() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int D() {
        C3295g c3295g = this.f28091a;
        return ((c3295g.b - c3295g.f28111a) / 2) - I();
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

    @Override // A0.b, s0.AbstractC3289a, s0.InterfaceC3298j
    public final int J() {
        return I();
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
        int iHeight = (this.f28091a.b - i(0).height()) / 2;
        int I10 = I();
        return C3290b.a0(0.8333333f, 0, I10, true) ? iHeight : iHeight - I10;
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int k() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int l() {
        return Math.round((this.f28091a.f28111a * 10.0f) / 9.0f);
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int m() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int n(int i10) {
        return 4;
    }

    @Override // s0.InterfaceC3298j
    public final EnumC3297i o() {
        return EnumC3297i.b;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int q() {
        return I();
    }

    @Override // s0.InterfaceC3298j
    public final int t() {
        return this.f28091a.b - I();
    }

    @Override // s0.InterfaceC3298j
    public final Rect u() {
        int iE = e() + I();
        int I10 = this.f28091a.b - I();
        FrameLayout.LayoutParams layoutParamsA = C1056g.a(Global.getApplication(), 2, C3294f.f28108n);
        int i10 = layoutParamsA.width + layoutParamsA.rightMargin;
        return new Rect(i10, iE, this.f28091a.f28111a - i10, I10);
    }

    @Override // s0.InterfaceC3298j
    public final int z() {
        return 4;
    }
}
