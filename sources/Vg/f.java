package Vg;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ug.b f9431c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o oVar, Ug.b json) {
        super(oVar);
        kotlin.jvm.internal.l.f(json, "json");
        this.f9431c = json;
    }

    @Override // Vg.e
    public final void b() {
        this.f9430a = true;
        this.d++;
    }

    @Override // Vg.e
    public final void d() {
        this.f9430a = false;
        g("\n");
        int i10 = this.d;
        for (int i11 = 0; i11 < i10; i11++) {
            g(this.f9431c.f8817a.f8822g);
        }
    }

    @Override // Vg.e
    public final void e() {
        if (this.f9430a) {
            this.f9430a = false;
        } else {
            d();
        }
    }

    @Override // Vg.e
    public final void h() {
        f(' ');
    }

    @Override // Vg.e
    public final void i() {
        this.d--;
    }
}
