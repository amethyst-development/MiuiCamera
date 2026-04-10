package Ib;

import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f3740a;
    public c b;

    public final void a(f<?> convert) {
        l.f(convert, "convert");
        c cVar = new c();
        cVar.b = convert;
        if (this.f3740a == null) {
            this.f3740a = cVar;
            this.b = cVar;
        } else {
            c cVar2 = this.b;
            if (cVar2 != null) {
                cVar2.f3741a = cVar;
            }
        }
        this.b = cVar;
    }
}
