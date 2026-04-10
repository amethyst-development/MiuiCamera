package y0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import s0.C3290b;
import s0.C3295g;
import s0.EnumC3297i;

/* JADX INFO: renamed from: y0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3652b extends C0.c {
    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int F() {
        return this.f28091a.a(R.dimen.df_);
    }

    @Override // s0.InterfaceC3298j
    public final int G(Context context) {
        return e();
    }

    @Override // C0.c, s0.InterfaceC3298j
    public final int H(Context context) {
        return context.getResources().getDimensionPixelSize(R.dimen.dg5);
    }

    @Override // C0.c, s0.InterfaceC3298j
    public final int I() {
        return this.f28091a.a(R.dimen.dhb);
    }

    @Override // C0.c, A0.b, s0.AbstractC3289a, s0.InterfaceC3298j
    public final int J() {
        return q();
    }

    @Override // A0.b, s0.AbstractC3289a, s0.InterfaceC3298j
    @JacocoForceIgnore
    public final int c() {
        return m();
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final Rect d() {
        return this.f28091a.f28115h.a();
    }

    @Override // C0.c, s0.InterfaceC3298j
    public final int e() {
        return this.f28091a.a(R.dimen.dg1);
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int g() {
        return this.f28091a.a(R.dimen.dh5);
    }

    @Override // C0.c, t0.AbstractC3361a, s0.InterfaceC3298j
    public final int h(Context context) {
        return i(1).width();
    }

    @Override // A0.b, s0.InterfaceC3298j
    public final Rect i(int i10) {
        int iA;
        int i11;
        Rect rect = this.b.get(i10);
        if (rect == null) {
            C3295g c3295g = this.f28091a;
            int i12 = c3295g.f28111a;
            int i13 = c3295g.b;
            C3290b.y();
            if (i10 == 0) {
                int i14 = (i13 * 3) / 4;
                iA = (i12 - i14) - this.f28091a.a(R.dimen.dfj);
                i11 = i14;
            } else if (i10 == 1) {
                i11 = (i13 * 9) / 16;
                iA = (i12 - i11) - this.f28091a.a(R.dimen.dfi);
            } else if (i10 == 3 || i10 != 4) {
                i11 = i12;
                iA = 0;
            } else {
                iA = i12 - i13;
                i11 = i13;
            }
            Rect rect2 = new Rect(iA, 0, i11 + iA, i13);
            this.b.put(i10, rect2);
            Log.v("DisplaySecondScreenPreviewRect ", "getDisplayRect:" + rect2 + ",key：" + i10);
            rect = rect2;
        }
        return new Rect(rect);
    }

    @Override // C0.c, A0.b, t0.AbstractC3361a, s0.InterfaceC3298j
    public final int j(Context context) {
        return i(0).width();
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int k() {
        return this.f28091a.a(R.dimen.df9);
    }

    @Override // C0.c, s0.InterfaceC3298j
    public final int l() {
        return this.f28091a.b;
    }

    @Override // C0.c, s0.AbstractC3289a, s0.InterfaceC3298j
    public final int m() {
        return this.f28091a.a(R.dimen.df8);
    }

    @Override // C0.c, s0.InterfaceC3298j
    public final EnumC3297i o() {
        return EnumC3297i.e;
    }

    @Override // C0.c, s0.AbstractC3289a, s0.InterfaceC3298j
    public final int q() {
        return w() + m();
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int s() {
        return w();
    }

    @Override // C0.c, s0.InterfaceC3298j
    public final int t() {
        return (this.f28091a.b - w()) - C3290b.j();
    }

    @Override // C0.c, s0.InterfaceC3298j
    public final float[] v(Context context, int i10) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.dex);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.dey);
        float dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.dez);
        return new float[]{dimensionPixelSize, dimensionPixelSize3, dimensionPixelSize2, dimensionPixelSize3};
    }

    @Override // A0.b, t0.AbstractC3361a, s0.InterfaceC3298j
    public final int w() {
        return this.f28091a.a(R.dimen.bp9);
    }

    @Override // A0.b, s0.InterfaceC3298j
    public final int x() {
        return this.f28091a.f28111a;
    }

    @Override // A0.b, s0.InterfaceC3298j
    public final int y() {
        return this.f28091a.a(R.dimen.dh6);
    }
}
