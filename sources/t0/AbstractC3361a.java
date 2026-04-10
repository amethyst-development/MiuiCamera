package t0;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import com.android.camera.R;
import k3.g;
import s0.AbstractC3289a;
import s0.C3294f;
import s0.C3295g;

/* JADX INFO: renamed from: t0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3361a extends AbstractC3289a {
    public SparseArray<Rect> b;

    @Override // s0.InterfaceC3298j
    public final Rect C(int i10) {
        g gVar = this.f28091a.f28115h;
        if (gVar == null) {
            return new Rect(0, 0, C3294f.f28101g, C3294f.f28100f);
        }
        k3.a aVar = (k3.a) gVar;
        if (aVar.f23166g == null) {
            aVar.f23166g = aVar.j();
        }
        return aVar.f23166g.get(Integer.valueOf(i10));
    }

    @Override // s0.InterfaceC3298j
    public int F() {
        return this.f28091a.a(R.dimen.cv2);
    }

    @Override // s0.AbstractC3289a
    public void K(C3295g c3295g) {
        this.f28091a = c3295g;
        this.b = new SparseArray<>();
    }

    public int L(int i10) {
        return i10;
    }

    @Override // s0.InterfaceC3298j
    public int f() {
        return t();
    }

    @Override // s0.InterfaceC3298j
    public int h(Context context) {
        return (j(context) - F()) - k();
    }

    @Override // s0.InterfaceC3298j
    public int j(Context context) {
        return C3294f.f28101g - (context.getResources().getDimensionPixelSize(R.dimen.dnh) * 2);
    }

    @Override // s0.InterfaceC3298j
    public int k() {
        return this.f28091a.a(R.dimen.cv0);
    }

    @Override // s0.InterfaceC3298j
    public final int p() {
        return this.f28091a.a(R.dimen.bp_);
    }

    @Override // s0.InterfaceC3298j
    public int w() {
        return this.f28091a.a(R.dimen.bp9);
    }
}
