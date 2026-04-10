package y0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import s0.C3290b;
import s0.C3294f;
import s0.C3295g;
import s0.EnumC3297i;

/* JADX INFO: loaded from: classes.dex */
public class c extends C0.c {
    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public int F() {
        return this.f28091a.a(R.dimen.dh9);
    }

    @Override // s0.InterfaceC3298j
    public final int G(Context context) {
        return C3294f.m() + e();
    }

    @Override // C0.c, s0.InterfaceC3298j
    public final int H(Context context) {
        return androidx.appcompat.widget.a.c(R.dimen.dsy, context, I() + e());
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

    @Override // C0.c, s0.InterfaceC3298j
    public final int e() {
        return this.f28091a.a(R.dimen.dhc);
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public int g() {
        return this.f28091a.a(R.dimen.dh5);
    }

    @Override // A0.b, s0.InterfaceC3298j
    public Rect i(int i10) {
        int i11;
        int i12;
        Rect rect = this.b.get(i10);
        if (rect == null) {
            C3295g c3295g = this.f28091a;
            int i13 = c3295g.f28111a;
            int i14 = c3295g.b;
            if (i10 == 0) {
                int i15 = (int) ((i14 * 9) / 16.0f);
                i11 = i13 - i15;
                i12 = i15;
                i14 = (int) ((i15 * 4) / 3.0f);
            } else if (i10 != 1) {
                i12 = i13;
                i11 = 0;
            } else {
                i12 = (int) ((i14 * 9) / 16.0f);
                i11 = i13 - i12;
            }
            Rect rect2 = new Rect(i11, 0, i12 + i11, i14);
            this.b.put(i10, rect2);
            Log.v("DisplaySimplePreviewRect", "getDisplayRect:" + rect2 + ",key：" + i10);
            rect = rect2;
        }
        return new Rect(rect);
    }

    @Override // C0.c, A0.b, t0.AbstractC3361a, s0.InterfaceC3298j
    public final int j(Context context) {
        k3.a aVar = (k3.a) this.f28091a.f28115h;
        if (aVar.f23166g == null) {
            aVar.f23166g = aVar.j();
        }
        return aVar.f23166g.get(1).width();
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public int k() {
        return this.f28091a.a(R.dimen.dh8);
    }

    @Override // C0.c, s0.InterfaceC3298j
    public final int l() {
        return this.f28091a.b;
    }

    @Override // C0.c, s0.AbstractC3289a, s0.InterfaceC3298j
    public int m() {
        return this.f28091a.a(R.dimen.dh7);
    }

    @Override // C0.c, s0.InterfaceC3298j
    public final EnumC3297i o() {
        return EnumC3297i.d;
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
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bwg);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.bwj);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.bwd);
        if (i10 == 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bwf);
            dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.bwi);
            dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.bwc);
        } else if (i10 == 1) {
            dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bwe);
            dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.bwh);
            dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.bwb);
        }
        float f10 = dimensionPixelSize;
        return new float[]{f10, dimensionPixelSize2, f10, dimensionPixelSize3};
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
    public int y() {
        return this.f28091a.a(R.dimen.dh6);
    }
}
