package A0;

import A.M;
import android.content.Context;
import android.graphics.Rect;
import com.android.camera.R;
import com.android.camera.log.Log;
import s0.C3294f;
import s0.C3295g;
import t0.AbstractC3361a;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends AbstractC3361a {
    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public int J() {
        return I();
    }

    public final Rect M(float f10) {
        int iRound = Math.round(this.f28091a.f28111a * f10);
        int iRound2 = Math.round(this.f28091a.b / f10);
        int iMin = Math.min(iRound, this.f28091a.b);
        int iMin2 = Math.min(iRound2, this.f28091a.f28111a);
        C3295g c3295g = this.f28091a;
        int i10 = (c3295g.f28111a - iMin2) / 2;
        int i11 = (c3295g.b - iMin) / 2;
        return new Rect(i10, i11, iMin2 + i10, iMin + i11);
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public int c() {
        return q();
    }

    @Override // s0.InterfaceC3298j
    public final Rect i(int i10) {
        Rect rectM = this.b.get(i10);
        if (rectM == null) {
            if (i10 == 0) {
                rectM = M(0.75f);
            } else if (i10 == 1) {
                rectM = M(0.5625f);
            } else if (i10 == 3) {
                C3295g c3295g = this.f28091a;
                rectM = M(c3295g.b / c3295g.f28111a);
            } else if (i10 == 4) {
                rectM = M(1.0f);
            } else if (i10 == 5 || i10 == 6) {
                rectM = M(0.41841003f);
            }
            this.b.put(i10, rectM);
            StringBuilder sb2 = new StringBuilder("getDisplayRect:");
            sb2.append(rectM);
            Log.d("DisplayBasePortPad", M.g(sb2, ",uiStyle:", i10), new Object[0]);
        }
        return new Rect(rectM);
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public int j(Context context) {
        return (context.getResources().getDimensionPixelSize(R.dimen.dq5) * 2) + androidx.appcompat.widget.a.c(R.dimen.dn9, context, ((C3294f.h(0).width() - C3294f.h(4).width()) / 2) + C3294f.h(4).width());
    }

    @Override // s0.AbstractC3289a, s0.InterfaceC3298j
    public int q() {
        return I();
    }

    @Override // t0.AbstractC3361a, s0.InterfaceC3298j
    public final int w() {
        return this.f28091a.a(R.dimen.boy);
    }

    @Override // s0.InterfaceC3298j
    public int x() {
        return i(1).height();
    }

    @Override // s0.InterfaceC3298j
    public int y() {
        return (this.f28091a.f28111a - i(1).height()) / 2;
    }
}
