package sf;

import sf.InterfaceC3339k;

/* JADX INFO: renamed from: sf.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC3341m<T, V> extends InterfaceC3339k<V>, lf.l<T, V> {

    /* JADX INFO: renamed from: sf.m$a */
    public interface a<T, V> extends InterfaceC3339k.b<V>, lf.l<T, V> {
    }

    V get(T t10);

    Object getDelegate(T t10);

    @Override // sf.InterfaceC3339k
    a<T, V> getGetter();
}
