package Zc;

import Tc.v;
import V3.InterfaceC1064d;
import android.graphics.Rect;
import android.media.Image;
import e0.q;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f10561a;
    public Yc.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f10562c = new int[2];

    public e(h hVar) {
        this.f10561a = hVar;
    }

    @Override // Zc.g
    public final void O(Image image) {
        Yc.b bVar = this.b;
        if (bVar != null) {
            bVar.O(image);
        }
    }

    @Override // Zc.g
    public final boolean a(Rect rect, int i10, int i11, boolean z4, boolean z7) {
        Yc.b bVar = this.b;
        return bVar != null && bVar.Mh(rect, i10, i11, z4, this.f10562c, z7, false);
    }

    @Override // Zc.g
    public final void b() {
        this.b = Yc.b.a();
    }

    @Override // Zc.g
    public final void g0(int i10) {
        int iB = ((v) Z.a.d().a(v.class)).b(i10);
        h hVar = this.f10561a;
        hVar.Y0(iB);
        hVar.m();
        hVar.releaseRender();
        q qVarF = Z.a.f();
        int iB2 = qVarF.B(qVarF.f21573r);
        Y.a.f10219f.getClass();
        Y.a.n(iB2, false, false, false, false);
        InterfaceC1064d.impl().ifPresent(new com.android.camera.features.mode.capture.f(8));
    }
}
