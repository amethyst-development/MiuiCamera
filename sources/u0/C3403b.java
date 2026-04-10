package u0;

import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import k3.p;

/* JADX INFO: renamed from: u0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3403b extends C3402a {
    @Override // u0.C3402a, x0.C3612a, s0.InterfaceC3298j
    public final int H(Context context) {
        return this.f28091a.a(R.dimen.dsy) + this.f28091a.f28115h.f().top;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int J() {
        return this.f28091a.a(R.dimen.bl3) + w();
    }

    @Override // x0.C3612a, s0.AbstractC3289a, s0.InterfaceC3298j
    public final int q() {
        return super.q() - w();
    }

    @Override // x0.C3612a, s0.AbstractC3289a, s0.InterfaceC3298j
    public final int s() {
        return super.s() - w();
    }

    @Override // u0.C3402a, x0.C3612a, s0.InterfaceC3298j
    public final int t() {
        return (((p) this.f28091a.f28115h).f23232p.height() - w()) - this.f28091a.a(R.dimen.bl3);
    }

    @Override // u0.C3402a, x0.C3612a, s0.InterfaceC3298j
    public final Rect u() {
        Rect rectI = i(0);
        return new Rect(0, rectI.top - rectI.height(), this.f28091a.f28111a, rectI.top);
    }
}
