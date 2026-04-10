package B0;

import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import s0.C3295g;
import s0.EnumC3297i;

/* JADX INFO: loaded from: classes.dex */
public final class b extends A0.a {
    @Override // s0.InterfaceC3298j
    public final int A() {
        return ((this.f28091a.f28111a - i(1).height()) / 2) + 20;
    }

    @Override // s0.InterfaceC3298j
    public final int B() {
        C3295g c3295g = this.f28091a;
        return (c3295g.b - c3295g.f28111a) / 2;
    }

    @Override // s0.InterfaceC3298j
    public final int D() {
        C3295g c3295g = this.f28091a;
        return ((c3295g.b - c3295g.f28111a) / 2) - I();
    }

    @Override // s0.InterfaceC3298j
    public final int H(Context context) {
        return androidx.appcompat.widget.a.c(R.dimen.dsy, context, I());
    }

    @Override // s0.InterfaceC3298j
    public final int I() {
        return (i(0).height() - i(1).height()) / 2;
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

    @Override // A0.a, t0.AbstractC3361a, s0.InterfaceC3298j
    public final int j(Context context) {
        return x();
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
        return EnumC3297i.f28122g;
    }

    @Override // s0.InterfaceC3298j
    public final int t() {
        return this.f28091a.b - I();
    }

    @Override // s0.InterfaceC3298j
    public final Rect u() {
        return new Rect(y(), I(), this.f28091a.f28111a - y(), this.f28091a.b - I());
    }

    @Override // A0.a, s0.InterfaceC3298j
    public final int y() {
        C3295g c3295g = this.f28091a;
        return (c3295g.f28111a - c3295g.b) / 2;
    }

    @Override // s0.InterfaceC3298j
    public final int z() {
        return 4;
    }
}
