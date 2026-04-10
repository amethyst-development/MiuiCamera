package M9;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f5201a;
    public c b;

    public d() {
        c cVar = c.f5193a;
        this.f5201a = cVar;
        this.b = cVar;
    }

    public final void a(c cVar) {
        c cVar2 = this.f5201a;
        if (cVar2 != cVar) {
            this.b = cVar2;
            this.f5201a = cVar;
        }
    }

    public final String toString() {
        return "JumpFlagHolder{ curJumpFlag=" + this.f5201a + ", lastJumpFlag=" + this.b + " }";
    }
}
