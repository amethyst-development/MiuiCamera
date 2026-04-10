package y0;

import android.graphics.Rect;
import com.android.camera.R;
import com.android.camera.log.Log;
import s0.C3295g;

/* JADX INFO: renamed from: y0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3651a extends c {
    @Override // y0.c, t0.AbstractC3361a, s0.InterfaceC3298j
    public final int F() {
        return this.f28091a.a(R.dimen.dh8);
    }

    @Override // y0.c, s0.AbstractC3289a, s0.InterfaceC3298j
    public final int g() {
        return this.f28091a.a(R.dimen.dh5);
    }

    @Override // y0.c, A0.b, s0.InterfaceC3298j
    public final Rect i(int i10) {
        Rect rect = this.b.get(i10);
        if (rect == null) {
            C3295g c3295g = this.f28091a;
            int i11 = c3295g.f28111a;
            int i12 = c3295g.b;
            if (i10 == 0) {
                i11 = (int) ((i12 * 9) / 16.0f);
                i12 = (int) ((i11 * 4) / 3.0f);
            } else if (i10 == 1) {
                i11 = (int) ((i12 * 9) / 16.0f);
            }
            Rect rect2 = new Rect(0, 0, i11, i12);
            this.b.put(i10, rect2);
            Log.v("ReverseSimpleRect", "getDisplayRect:" + rect2 + ",key：" + i10);
            rect = rect2;
        }
        return new Rect(rect);
    }

    @Override // y0.c, t0.AbstractC3361a, s0.InterfaceC3298j
    public final int k() {
        return this.f28091a.a(R.dimen.dh9);
    }

    @Override // y0.c, C0.c, s0.AbstractC3289a, s0.InterfaceC3298j
    public final int m() {
        return this.f28091a.a(R.dimen.dh7);
    }

    @Override // y0.c, A0.b, s0.InterfaceC3298j
    public final int y() {
        return this.f28091a.a(R.dimen.dh6);
    }
}
