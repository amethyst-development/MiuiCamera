package X6;

import J6.A;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c[] f10062i = new c[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R6.q f10063a;
    public A b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<c> f10064c = Collections.emptyList();
    public c[] d;
    public a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public R6.j f10066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Y6.j f10067h;

    public e(R6.q qVar) {
        this.f10063a = qVar;
    }

    public final d a() {
        c[] cVarArr;
        if (this.f10066g != null && this.b.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
            this.f10066g.g(this.b.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        a aVar = this.e;
        if (aVar != null) {
            aVar.b.g(this.b.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        List<c> list = this.f10064c;
        if (list == null || list.isEmpty()) {
            if (this.e == null && this.f10067h == null) {
                return null;
            }
            cVarArr = f10062i;
        } else {
            List<c> list2 = this.f10064c;
            cVarArr = (c[]) list2.toArray(new c[list2.size()]);
            if (this.b.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                for (c cVar : cVarArr) {
                    A a10 = this.b;
                    cVar.getClass();
                    cVar.f10051h.g(a10.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                }
            }
        }
        c[] cVarArr2 = this.d;
        if (cVarArr2 == null || cVarArr2.length == this.f10064c.size()) {
            return new d(this.f10063a.f3941a, this, cVarArr, this.d);
        }
        throw new IllegalStateException(String.format("Mismatch between `properties` size (%d), `filteredProperties` (%s): should have as many (or `null` for latter)", Integer.valueOf(this.f10064c.size()), Integer.valueOf(this.d.length)));
    }
}
