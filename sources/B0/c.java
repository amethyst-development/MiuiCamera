package B0;

import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import s0.C3295g;
import s0.EnumC3297i;

/* JADX INFO: loaded from: classes.dex */
public final class c extends A0.b {
    @Override // s0.InterfaceC3298j
    public final int A() {
        C3295g c3295g = this.f28091a;
        int iMax = Math.max(c3295g.b, c3295g.f28111a);
        C3295g c3295g2 = this.f28091a;
        return (iMax - Math.min(c3295g2.b, c3295g2.f28111a)) / 2;
    }

    @Override // s0.InterfaceC3298j
    public final int B() {
        C3295g c3295g = this.f28091a;
        return (c3295g.b - c3295g.f28111a) / 2;
    }

    @Override // s0.InterfaceC3298j
    public final int D() {
        C3295g c3295g = this.f28091a;
        return ((c3295g.b - c3295g.f28111a) / 2) - s();
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int F() {
        return this.f28091a.a(R.dimen.dn_);
    }

    @Override // s0.InterfaceC3298j
    public final int H(Context context) {
        return androidx.appcompat.widget.a.c(R.dimen.dsy, context, I());
    }

    @Override // s0.InterfaceC3298j
    public final int I() {
        C3295g c3295g = this.f28091a;
        int iMax = Math.max(c3295g.b, c3295g.f28111a);
        C3295g c3295g2 = this.f28091a;
        return (iMax - Math.min(c3295g2.b, c3295g2.f28111a)) / 2;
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
        return 0;
    }

    @Override // A0.b, t0.AbstractC3361a, s0.InterfaceC3298j
    public final int j(Context context) {
        return i(1).width() - (context.getResources().getDimensionPixelSize(R.dimen.dn_) * 2);
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int k() {
        return this.f28091a.a(R.dimen.dn_);
    }

    @Override // s0.InterfaceC3298j
    public final int l() {
        return Math.round((this.f28091a.f28111a * 4) / 3.0f);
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
        return EnumC3297i.f28122g;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int s() {
        C3295g c3295g = this.f28091a;
        int iMax = Math.max(c3295g.b, c3295g.f28111a);
        C3295g c3295g2 = this.f28091a;
        return (iMax - Math.min(c3295g2.b, c3295g2.f28111a)) / 2;
    }

    @Override // s0.InterfaceC3298j
    public final int t() {
        return this.f28091a.b - s();
    }

    @Override // s0.InterfaceC3298j
    public final Rect u() {
        return new Rect(y(), I(), this.f28091a.f28111a - y(), this.f28091a.b - s());
    }

    @Override // s0.InterfaceC3298j
    public final int z() {
        return 4;
    }
}
