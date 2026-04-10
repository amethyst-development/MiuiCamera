package z0;

import A.C0542c0;
import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import com.android.camera.log.Log;
import f0.u0;
import s0.C3295g;
import s0.EnumC3297i;
import t0.AbstractC3361a;

/* JADX INFO: renamed from: z0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3732a extends AbstractC3361a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f30552c;

    @Override // s0.InterfaceC3298j
    public final int A() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int B() {
        return ((this.f28091a.b - q()) - this.f28091a.f28111a) - D();
    }

    @Override // s0.InterfaceC3298j
    public final int D() {
        C3295g c3295g = this.f28091a;
        float fQ = (((c3295g.b - (c3295g.f28111a / 0.75f)) - q()) - e()) - I();
        int i10 = this.f28091a.f28111a;
        return (int) C0542c0.d(i10 / 0.75f, i10, 0.5f, fQ);
    }

    @Override // s0.InterfaceC3298j
    public final int H(Context context) {
        return androidx.appcompat.widget.a.c(R.dimen.dsy, context, i(0).top);
    }

    @Override // s0.InterfaceC3298j
    public final int I() {
        return Math.round((((this.f28091a.b - e()) - l()) - s()) * 0.5f);
    }

    @Override // t0.AbstractC3361a, s0.AbstractC3289a
    public final void K(C3295g c3295g) {
        super.K(c3295g);
        this.f30552c = i(1);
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
        int I10;
        int i11;
        Rect rect = this.b.get(i10);
        if (rect == null) {
            C3295g c3295g = this.f28091a;
            int i12 = c3295g.f28111a;
            int i13 = 0;
            if (i10 == 1) {
                I10 = I() + e();
                i11 = (int) ((this.f28091a.f28111a * 16) / 9.0f);
            } else if (i10 == 3) {
                i11 = c3295g.b;
                I10 = 0;
            } else if (i10 == 4) {
                I10 = B();
                i11 = i12;
            } else if (i10 != 5) {
                i11 = (int) ((this.f28091a.f28111a * 4) / 3.0f);
                I10 = I() + e();
            } else {
                int I11 = I() + e();
                int i14 = this.f28091a.f28111a;
                int i15 = (int) ((i14 * 16) / 9.0f);
                int i16 = (int) ((i14 - (i15 / 2.39f)) / 2.0f);
                i12 = i14 - i16;
                i11 = i15;
                i13 = i16;
                I10 = I11;
            }
            Rect rect2 = new Rect(i13, I10, i12, i11 + I10);
            this.b.put(i10, rect2);
            Log.v("DisplayThinPreviewRect", "getDisplayRect:" + rect2 + ",key：" + i10);
            rect = rect2;
        }
        return new Rect(rect);
    }

    @Override // s0.InterfaceC3298j
    public final int l() {
        return Math.round(this.f28091a.b * 0.63f);
    }

    @Override // s0.InterfaceC3298j
    public final int n(int i10) {
        return (i10 == 0 || i10 == 4) ? 4 : 5;
    }

    @Override // s0.InterfaceC3298j
    public final EnumC3297i o() {
        return EnumC3297i.f28121f;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int q() {
        int i10 = this.f28091a.b;
        Rect rect = this.f30552c;
        return (i10 - rect.top) - rect.height();
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int s() {
        return Math.round(this.f28091a.b * 0.205f);
    }

    @Override // s0.InterfaceC3298j
    public final int t() {
        return i(1).height() + I() + e();
    }

    @Override // s0.InterfaceC3298j
    public final Rect u() {
        return i(((u0) Z.a.i().v(u0.class)).b());
    }

    @Override // s0.InterfaceC3298j
    public final int x() {
        return this.f28091a.f28111a;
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
