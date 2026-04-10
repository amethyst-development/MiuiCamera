package x0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.xiaomi.camera.basic.Global;
import s0.C3294f;
import s0.C3295g;
import s0.EnumC3297i;
import t0.AbstractC3361a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: x0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3612a extends AbstractC3361a {
    @Override // s0.InterfaceC3298j
    @JacocoForceIgnore
    public final int A() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int B() {
        return (i(4).top - I()) - e();
    }

    @Override // s0.InterfaceC3298j
    public final int D() {
        return (this.f28091a.b - i(4).bottom) - q();
    }

    @Override // s0.InterfaceC3298j
    public int H(Context context) {
        return androidx.appcompat.widget.a.c(R.dimen.dsy, context, i(0).top);
    }

    @Override // s0.InterfaceC3298j
    public int I() {
        return this.f28091a.a(R.dimen.bpa);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Rect M() {
        int i10;
        int iE;
        int I10;
        int iE2;
        int i11 = (int) ((r0.f28111a * 16) / 9.0f);
        if (w() + ((this.f28091a.b - e()) - q()) >= i11) {
            I10 = (this.f28091a.b - i11) - q();
            iE2 = w();
        } else {
            if (((this.f28091a.b - e()) - I()) - m() >= i11) {
                iE = (this.f28091a.b - m()) - i11;
            } else if ((this.f28091a.b - e()) - I() >= i11) {
                I10 = I();
                iE2 = e();
            } else if (this.f28091a.b - e() >= i11) {
                iE = e();
            } else {
                i10 = this.f28091a.b;
                if (i10 < i11) {
                    iE = 0;
                    if (i11 <= i10) {
                        return new Rect(0, iE, this.f28091a.f28111a, i11 + iE);
                    }
                    int iRound = Math.round((i10 / i11) * this.f28091a.f28111a);
                    int i12 = (this.f28091a.f28111a - iRound) >> 2;
                    return new Rect(i12, iE, iRound + i12, i10 + iE);
                }
                iE = 0;
            }
            i10 = i11;
            if (i11 <= i10) {
            }
        }
        iE = iE2 + I10;
        i10 = i11;
        if (i11 <= i10) {
        }
    }

    public int N() {
        return 0;
    }

    public int O() {
        C3295g c3295g = this.f28091a;
        if (c3295g.b / c3295g.f28111a >= 2.3722222f) {
            return c3295g.a(R.dimen.boq);
        }
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final boolean a() {
        return true;
    }

    @Override // s0.InterfaceC3298j
    public final int[] b(boolean z4) {
        return z4 ? new int[]{R.raw.more_mode_style_tab_night, R.raw.more_mode_style_popup_night} : new int[]{R.raw.more_mode_style_tab_light, R.raw.more_mode_style_popup_light};
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    @JacocoForceIgnore
    public int c() {
        return this.f28091a.b - i(0).bottom;
    }

    @Override // s0.InterfaceC3298j
    @JacocoForceIgnore
    public int e() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        int iA = (C3594c.c() || c3593b.O0()) ? this.f28091a.a(R.dimen.bol) : MiThemeCompat.getImpl().getOperationTop().getTopMargin(Global.getContext());
        int iQ = (q() - w()) + ((int) ((this.f28091a.f28111a * 16) / 9.0f)) + iA;
        int i10 = this.f28091a.b;
        return i10 > iQ ? (iA + i10) - iQ : iA;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int g() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public Rect i(int i10) {
        int i11;
        int I10;
        int iHeight;
        int iE;
        int i12;
        int iL = L(i10);
        Rect rectM = this.b.get(iL);
        if (rectM == null) {
            C3295g c3295g = this.f28091a;
            int i13 = c3295g.f28111a;
            int i14 = 0;
            switch (i10) {
                case 1:
                    rectM = M();
                    i11 = 0;
                    I10 = 0;
                    break;
                case 2:
                    i11 = (int) ((i13 * 3) / 2.0f);
                    I10 = I() + e();
                    break;
                case 3:
                    i11 = c3295g.b;
                    I10 = 0;
                    break;
                case 4:
                    I10 = (c3295g.b - q()) - ((int) ((this.f28091a.f28111a * 4) / 3.0f));
                    i11 = i13;
                    break;
                case 5:
                    Rect rectM2 = M();
                    iHeight = rectM2.height();
                    iE = rectM2.top;
                    i12 = this.f28091a.f28111a;
                    int i15 = (int) ((i12 - (iHeight / 2.39f)) / 2.0f);
                    int i16 = iHeight;
                    i13 = i12 - i15;
                    i11 = i16;
                    int i17 = iE;
                    i14 = i15;
                    I10 = i17;
                    break;
                case 6:
                    iE = e();
                    C3295g c3295g2 = this.f28091a;
                    iHeight = c3295g2.b - (iE * 2);
                    i12 = c3295g2.f28111a;
                    int i152 = (int) ((i12 - (iHeight / 2.39f)) / 2.0f);
                    int i162 = iHeight;
                    i13 = i12 - i152;
                    i11 = i162;
                    int i172 = iE;
                    i14 = i152;
                    I10 = i172;
                    break;
                default:
                    i11 = (int) ((i13 * 4) / 3.0f);
                    I10 = (c3295g.b - q()) - i11;
                    break;
            }
            if (rectM == null) {
                rectM = new Rect(i14, I10, i13, i11 + I10);
            }
            this.b.put(iL, rectM);
            Log.v("DisplayCommonPreviewRect", "getDisplayRect:" + rectM + ",key：" + iL);
        }
        return new Rect(rectM);
    }

    @Override // s0.InterfaceC3298j
    public final int l() {
        return Math.round((this.f28091a.f28111a * 16) / 9.0f);
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int m() {
        return q() - s();
    }

    @Override // s0.InterfaceC3298j
    public final int n(int i10) {
        return 5;
    }

    @Override // s0.InterfaceC3298j
    public EnumC3297i o() {
        return EnumC3297i.f28119a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0038  */
    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int q() {
        int iA;
        int iA2 = this.f28091a.a(R.dimen.bp8) + this.f28091a.a(R.dimen.bp7) + O() + w();
        C3295g c3295g = this.f28091a;
        if (c3295g.b / c3295g.f28111a >= 2.3722222f) {
            iA = this.f28091a.a(R.dimen.boo);
        } else {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.O0()) {
                iA = 0;
            }
        }
        return (int) ((N() + iA2 + iA) * C3294f.f28110p);
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public int s() {
        return (int) ((this.f28091a.a(R.dimen.bp7) + O() + w()) * C3294f.f28110p);
    }

    @Override // s0.InterfaceC3298j
    public int t() {
        return this.f28091a.b - q();
    }

    @Override // s0.InterfaceC3298j
    public Rect u() {
        return i(0);
    }

    @Override // s0.InterfaceC3298j
    public final float[] v(Context context, int i10) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        Resources resources = context.getResources();
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.bvk);
        if (i10 == 1) {
            dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bvf);
            dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.bve);
        } else if (i10 != 3) {
            if (i10 == 4) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bvk);
            } else if (i10 != 5) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bvg);
            } else {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.bvf);
                dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.bve);
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (C3594c.c()) {
                    dimensionPixelSize3 = (int) (dimensionPixelSize3 - ((C3294f.f28104j - (((r8 * 16) / 9.0f) / 2.39f)) / 2.0f));
                } else {
                    dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.bvh);
                }
            }
            dimensionPixelSize2 = dimensionPixelSize;
        } else {
            int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.bvj);
            dimensionPixelSize2 = q();
            dimensionPixelSize = dimensionPixelSize4;
        }
        float f10 = dimensionPixelSize3;
        return new float[]{f10, dimensionPixelSize, f10, dimensionPixelSize2};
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
