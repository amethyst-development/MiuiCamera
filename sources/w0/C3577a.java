package w0;

import A.X;
import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import f0.u0;
import k3.f;
import k3.g;
import k3.q;
import s0.C3294f;
import s0.C3295g;
import s0.EnumC3297i;
import t0.AbstractC3361a;

/* JADX INFO: renamed from: w0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3577a extends AbstractC3361a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29820c;

    @Override // s0.InterfaceC3298j
    @JacocoForceIgnore
    public final int A() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int B() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final int D() {
        return 0;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final Rect E() {
        return this.f28091a.f28115h.d();
    }

    @Override // s0.InterfaceC3298j
    public final int H(Context context) {
        return androidx.appcompat.widget.a.c(R.dimen.dsy, context, i(this.f29820c ? ((u0) Z.a.i().v(u0.class)).b() : 5).top - this.f28091a.f28115h.f().top);
    }

    @Override // s0.InterfaceC3298j
    public final int I() {
        return this.f28091a.a(R.dimen.c2c);
    }

    @Override // t0.AbstractC3361a, s0.AbstractC3289a
    public final void K(C3295g c3295g) {
        super.K(c3295g);
        f fVarM = M();
        fVarM.getClass();
        this.f29820c = fVarM instanceof q;
    }

    @Override // t0.AbstractC3361a
    public final int L(int i10) {
        return ((this.f29820c ? 1 : 0) * 31) + i10;
    }

    public final f M() {
        g gVar = this.f28091a.f28115h;
        if (gVar instanceof f) {
            return (f) gVar;
        }
        throw new RuntimeException("invalid laptop layout for DisplayLaptopPreviewRect.");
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
        return this.f28091a.a(R.dimen.c22);
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int g() {
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r14 > r2) goto L17;
     */
    @Override // s0.InterfaceC3298j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Rect i(int i10) {
        float f10;
        int i11;
        int i12;
        int i13;
        float f11;
        float f12;
        float f13;
        int iL = L(i10);
        Rect rect = this.b.get(iL);
        if (rect == null) {
            Rect rectF = this.f28091a.f28115h.f();
            int iWidth = rectF.width();
            int iHeight = rectF.height();
            int i14 = 0;
            if (this.f29820c) {
                if (i10 != 1) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 == 5 || i10 == 6) {
                                i11 = (int) (iHeight * 2.39f);
                            } else {
                                f12 = iWidth * 3;
                                f13 = 4.0f;
                            }
                        }
                        int i15 = (iWidth - iHeight) >> 1;
                        iWidth = iHeight;
                        i12 = 0;
                        i14 = i15;
                        i13 = i12;
                        Rect rect2 = new Rect(i14, i13, iWidth + i14, iHeight + i13);
                        rect2.offset(rectF.left, rectF.top);
                        this.b.put(iL, rect2);
                        Log.v("DisplayLaptopPreviewRect", "getDisplayRect:" + rect2 + ", previewRect:" + rectF + ",key：" + iL);
                        rect = rect2;
                    } else {
                        i11 = (C3294f.f28105k * iHeight) / C3294f.f28104j;
                    }
                    int i16 = (iWidth - i11) >> 1;
                    iWidth = i11;
                    i13 = 0;
                    i14 = i16;
                    Rect rect22 = new Rect(i14, i13, iWidth + i14, iHeight + i13);
                    rect22.offset(rectF.left, rectF.top);
                    this.b.put(iL, rect22);
                    Log.v("DisplayLaptopPreviewRect", "getDisplayRect:" + rect22 + ", previewRect:" + rectF + ",key：" + iL);
                    rect = rect22;
                } else {
                    f12 = iWidth * 9;
                    f13 = 16.0f;
                }
                f11 = f12 / f13;
                int i17 = (int) f11;
                i12 = (iHeight - i17) >> 1;
                iHeight = i17;
                i13 = i12;
                Rect rect222 = new Rect(i14, i13, iWidth + i14, iHeight + i13);
                rect222.offset(rectF.left, rectF.top);
                this.b.put(iL, rect222);
                Log.v("DisplayLaptopPreviewRect", "getDisplayRect:" + rect222 + ", previewRect:" + rectF + ",key：" + iL);
                rect = rect222;
            } else {
                float f14 = 9.0f;
                if (i10 == 1) {
                    f10 = iHeight * 16;
                } else if (i10 != 3) {
                    if (i10 == 4) {
                        int i152 = (iWidth - iHeight) >> 1;
                        iWidth = iHeight;
                        i12 = 0;
                        i14 = i152;
                    } else if (i10 != 5) {
                        if (i10 != 6) {
                            f10 = iHeight * 4;
                            f14 = 3.0f;
                        }
                        f11 = iWidth / 2.39f;
                        int i172 = (int) f11;
                        i12 = (iHeight - i172) >> 1;
                        iHeight = i172;
                    } else {
                        int i18 = (int) ((iHeight * 16) / 9.0f);
                        int i19 = (int) (i18 / 2.39f);
                        i14 = (iWidth - i18) >> 1;
                        int i20 = (iHeight - i19) >> 1;
                        iHeight = i19;
                        i12 = i20;
                        iWidth = i18;
                    }
                    i13 = i12;
                    Rect rect2222 = new Rect(i14, i13, iWidth + i14, iHeight + i13);
                    rect2222.offset(rectF.left, rectF.top);
                    this.b.put(iL, rect2222);
                    Log.v("DisplayLaptopPreviewRect", "getDisplayRect:" + rect2222 + ", previewRect:" + rectF + ",key：" + iL);
                    rect = rect2222;
                } else {
                    i11 = (C3294f.f28105k * iHeight) / C3294f.f28104j;
                    int i162 = (iWidth - i11) >> 1;
                    iWidth = i11;
                    i13 = 0;
                    i14 = i162;
                    Rect rect22222 = new Rect(i14, i13, iWidth + i14, iHeight + i13);
                    rect22222.offset(rectF.left, rectF.top);
                    this.b.put(iL, rect22222);
                    Log.v("DisplayLaptopPreviewRect", "getDisplayRect:" + rect22222 + ", previewRect:" + rectF + ",key：" + iL);
                    rect = rect22222;
                }
                i11 = (int) (f10 / f14);
                int i1622 = (iWidth - i11) >> 1;
                iWidth = i11;
                i13 = 0;
                i14 = i1622;
                Rect rect222222 = new Rect(i14, i13, iWidth + i14, iHeight + i13);
                rect222222.offset(rectF.left, rectF.top);
                this.b.put(iL, rect222222);
                Log.v("DisplayLaptopPreviewRect", "getDisplayRect:" + rect222222 + ", previewRect:" + rectF + ",key：" + iL);
                rect = rect222222;
            }
        }
        return new Rect(rect);
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int j(Context context) {
        return M().f23190r.width();
    }

    @Override // s0.InterfaceC3298j
    public final int l() {
        return 0;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int m() {
        return this.f28091a.a(R.dimen.c21);
    }

    @Override // s0.InterfaceC3298j
    public final int n(int i10) {
        return 3;
    }

    @Override // s0.InterfaceC3298j
    public final EnumC3297i o() {
        return EnumC3297i.f28120c;
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int q() {
        return s() + m();
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public final int s() {
        return this.f28091a.a(R.dimen.c1e) + this.f28091a.a(R.dimen.c1f);
    }

    @Override // s0.InterfaceC3298j
    public final int t() {
        return 0;
    }

    @Override // s0.InterfaceC3298j
    public final Rect u() {
        int iF = X.f(R.dimen.c24);
        return new Rect(M().f23189q.left, M().f23189q.top + iF, M().f23189q.right, M().f23189q.bottom - iF);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    @Override // s0.InterfaceC3298j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float[] v(Context context, int i10) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        if (this.f29820c) {
            if (i10 == 0) {
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.c2a);
                dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.c2a);
            } else {
                if (i10 != 1) {
                    if (i10 != 3 && i10 != 4) {
                        if (i10 != 5) {
                        }
                    }
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.c2a);
                    dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.c2a);
                }
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.c29);
                dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.c2_);
            }
        } else if (i10 == 0) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.c1v);
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.c1v);
        } else {
            if (i10 != 1) {
                if (i10 != 3 && i10 != 4) {
                    if (i10 != 5) {
                        dimensionPixelSize2 = 0;
                        dimensionPixelSize = 0;
                    }
                }
                dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.c1v);
                dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.c1v);
            }
            dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.c1u);
            dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.c1v);
        }
        float f10 = dimensionPixelSize;
        float f11 = dimensionPixelSize2;
        return new float[]{f10, f11, f10, f11};
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int w() {
        return this.f28091a.a(R.dimen.cvf) + (this.f28091a.a(R.dimen.cve) * 2) + (this.f28091a.a(R.dimen.c25) * 2);
    }

    @Override // s0.InterfaceC3298j
    public final int x() {
        return M().f23189q.width();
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
