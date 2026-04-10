package sf;

/* JADX INFO: renamed from: sf.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC3339k<V> extends InterfaceC3331c<V> {

    /* JADX INFO: renamed from: sf.k$a */
    public interface a<V> {
        InterfaceC3339k<V> e();
    }

    /* JADX INFO: renamed from: sf.k$b */
    public interface b<V> extends a<V>, InterfaceC3335g<V> {
    }

    b<V> getGetter();

    boolean isConst();

    boolean isLateinit();
}
