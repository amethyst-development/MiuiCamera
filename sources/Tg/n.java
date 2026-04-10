package Tg;

/* JADX INFO: loaded from: classes6.dex */
public final class n<T> implements Pg.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pg.a<T> f8696a;
    public final w b;

    public n(Pg.a<T> serializer) {
        kotlin.jvm.internal.l.f(serializer, "serializer");
        this.f8696a = serializer;
        this.b = new w(serializer.getDescriptor());
    }

    @Override // Pg.a
    public final T deserialize(Sg.b bVar) {
        if (bVar.h()) {
            return (T) bVar.f(this.f8696a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && n.class == obj.getClass() && kotlin.jvm.internal.l.a(this.f8696a, ((n) obj).f8696a);
    }

    @Override // Pg.a
    public final Rg.d getDescriptor() {
        return this.b;
    }

    public final int hashCode() {
        return this.f8696a.hashCode();
    }

    @Override // Pg.a
    public final void serialize(Sg.c cVar, T t10) {
        if (t10 != null) {
            cVar.o(this.f8696a, t10);
        } else {
            cVar.m();
        }
    }
}
