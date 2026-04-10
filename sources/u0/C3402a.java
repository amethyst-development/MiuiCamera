package u0;

import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import s0.C3294f;
import s0.C3295g;
import s0.EnumC3297i;
import x0.C3612a;

/* JADX INFO: renamed from: u0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3402a extends C3612a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28669c;

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final Rect E() {
        return this.f28091a.f28115h.d();
    }

    @Override // s0.InterfaceC3298j
    public final int G(Context context) {
        if (this.f28669c) {
            return i(0).top;
        }
        C3295g c3295g = this.f28091a;
        if (c3295g.e) {
            return c3295g.f28113f;
        }
        return 0;
    }

    @Override // x0.C3612a, s0.InterfaceC3298j
    public int H(Context context) {
        return I();
    }

    @Override // x0.C3612a, s0.InterfaceC3298j
    public final int I() {
        return this.f28091a.a(R.dimen.bvr);
    }

    @Override // t0.AbstractC3361a, s0.AbstractC3289a
    public final void K(C3295g c3295g) {
        super.K(c3295g);
        this.f28669c = c3295g.f28115h.c();
    }

    @Override // t0.AbstractC3361a
    public final int L(int i10) {
        return ((this.f28669c ? 1 : 0) * 31) + i10;
    }

    @Override // x0.C3612a
    public final int N() {
        return -this.f28091a.a(R.dimen.bop);
    }

    @Override // x0.C3612a
    public final int O() {
        return 0;
    }

    @Override // x0.C3612a, s0.AbstractC3289a, s0.InterfaceC3298j
    @JacocoForceIgnore
    public final int c() {
        return s() + m();
    }

    @Override // x0.C3612a, s0.InterfaceC3298j
    public final int e() {
        if (this.f28669c) {
            C3295g c3295g = this.f28091a;
            if (c3295g.e) {
                return c3295g.a(R.dimen.bol);
            }
        }
        return this.f28091a.a(R.dimen.bok);
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int f() {
        return (E().height() - m()) - s();
    }

    @Override // x0.C3612a, s0.InterfaceC3298j
    public final Rect i(int i10) {
        int i11;
        int i12;
        int iL = L(i10);
        Rect rect = this.b.get(iL);
        if (rect == null) {
            Rect rectF = this.f28091a.f28115h.f();
            int iWidth = rectF.width();
            int iHeight = rectF.height();
            int iA = 0;
            if (i10 == 1) {
                i11 = (iHeight * 9) / 16;
            } else if (i10 != 3) {
                if (i10 == 4) {
                    iHeight = Math.min(iWidth, iHeight);
                    i12 = (iWidth - iHeight) >> 1;
                    iA = this.f28091a.a(this.f28669c ? R.dimen.bvs : R.dimen.bvt);
                    i11 = iHeight;
                } else if (i10 != 5) {
                    C3295g c3295g = this.f28091a;
                    int i13 = R.dimen.bvv;
                    iHeight = (iHeight - c3295g.a(R.dimen.bvv)) - this.f28091a.a(R.dimen.bvu);
                    i11 = (iHeight * 3) / 4;
                    i12 = (iWidth - i11) >> 1;
                    C3295g c3295g2 = this.f28091a;
                    if (this.f28669c) {
                        i13 = R.dimen.bvu;
                    }
                    iA = c3295g2.a(i13);
                } else {
                    i11 = (int) (iHeight / 2.39f);
                }
                Rect rect2 = new Rect(i12, iA, i11 + i12, iHeight + iA);
                rect2.offset(rectF.left, rectF.top);
                this.b.put(iL, rect2);
                Log.v("DisplayFlipRect", "getDisplayRect:" + rect2 + ", previewRect:" + rectF + ",key：" + iL);
                rect = rect2;
            } else {
                i11 = (C3294f.f28104j * iHeight) / C3294f.f28105k;
            }
            i12 = (iWidth - i11) >> 1;
            Rect rect22 = new Rect(i12, iA, i11 + i12, iHeight + iA);
            rect22.offset(rectF.left, rectF.top);
            this.b.put(iL, rect22);
            Log.v("DisplayFlipRect", "getDisplayRect:" + rect22 + ", previewRect:" + rectF + ",key：" + iL);
            rect = rect22;
        }
        return new Rect(rect);
    }

    @Override // x0.C3612a, s0.InterfaceC3298j
    public final EnumC3297i o() {
        return EnumC3297i.f28119a;
    }

    @Override // x0.C3612a, s0.InterfaceC3298j
    public int t() {
        return E().height() - q();
    }

    @Override // x0.C3612a, s0.InterfaceC3298j
    public Rect u() {
        Rect rectC = C(2);
        return new Rect(0, rectC.top, this.f28091a.f28111a, rectC.bottom);
    }
}
