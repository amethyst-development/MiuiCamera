package S6;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8396a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Comparable f8397c;

    public /* synthetic */ b(Object obj, Comparable comparable, int i10) {
        this.f8396a = i10;
        this.b = obj;
        this.f8397c = comparable;
    }

    @Override // l.b
    public String getValue() {
        Object obj = this.b;
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public String toString() {
        switch (this.f8396a) {
            case 1:
                return this.b.toString();
            default:
                return super.toString();
        }
    }
}
