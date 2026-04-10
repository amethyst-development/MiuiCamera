package m;

import m.C2938j;

/* JADX INFO: loaded from: classes.dex */
public final class l implements C2938j.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f23962a;
    public final /* synthetic */ C2938j b;

    public l(C2938j c2938j, float f10) {
        this.b = c2938j;
        this.f23962a = f10;
    }

    @Override // m.C2938j.o
    public final void run() {
        C2938j c2938j = this.b;
        C2932d c2932d = c2938j.b;
        float f10 = this.f23962a;
        if (c2932d == null) {
            c2938j.f23930g.add(new l(c2938j, f10));
        } else {
            c2938j.k((int) y.f.d(c2932d.f23913k, c2932d.f23914l, f10));
        }
    }
}
