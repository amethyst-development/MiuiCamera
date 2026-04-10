package Zc;

import Tc.v;
import V3.InterfaceC1064d;
import android.graphics.Rect;
import android.media.Image;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10563a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f10564c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(List list) {
        this.f10564c = list;
        this.f10563a = new ArrayList(list.size());
        this.b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            ((ArrayList) this.f10563a).add(((t.g) list.get(i10)).b.a());
            ((ArrayList) this.b).add(((t.g) list.get(i10)).f28400c.a());
        }
    }

    @Override // Zc.g
    public void O(Image image) {
        Yc.b bVar = (Yc.b) this.b;
        if (bVar != null) {
            bVar.O(image);
        }
    }

    @Override // Zc.g
    public boolean a(Rect rect, int i10, int i11, boolean z4, boolean z7) {
        Yc.b bVar = (Yc.b) this.b;
        return bVar != null && bVar.Mh(rect, i10, i11, z4, (int[]) this.f10564c, z7, false);
    }

    @Override // Zc.g
    public void b() {
        this.b = Yc.b.a();
    }

    @Override // Zc.g
    public void g0(int i10) {
        int iB = ((v) Z.a.d().a(v.class)).b(i10);
        h hVar = (h) this.f10563a;
        hVar.Y0(iB);
        hVar.m();
        InterfaceC1064d.a().c();
    }

    public f(h hVar) {
        this.f10564c = new int[2];
        this.f10563a = hVar;
    }
}
