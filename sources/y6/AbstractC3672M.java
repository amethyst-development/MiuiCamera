package y6;

/* JADX INFO: renamed from: y6.M, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3672M extends AbstractC3670K<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f30258a;

    public AbstractC3672M() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC3672M(Class<?> cls) {
        this.f30258a = cls;
    }

    @Override // y6.AbstractC3670K
    public boolean a(AbstractC3670K<?> abstractC3670K) {
        return abstractC3670K.getClass() == getClass() && abstractC3670K.d() == this.f30258a;
    }

    @Override // y6.AbstractC3670K
    public final Class<?> d() {
        return this.f30258a;
    }
}
