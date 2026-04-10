package of;

import kotlin.jvm.internal.l;
import sf.InterfaceC3339k;

/* JADX INFO: renamed from: of.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3110a<V> implements InterfaceC3111b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public V f27258a;

    public AbstractC3110a() {
        throw null;
    }

    public void a(InterfaceC3339k property) {
        l.f(property, "property");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Object obj, InterfaceC3339k property) {
        l.f(property, "property");
        a(property);
        this.f27258a = obj;
    }

    @Override // of.InterfaceC3111b
    public final V getValue(Object obj, InterfaceC3339k<?> property) {
        l.f(property, "property");
        return this.f27258a;
    }

    public final String toString() {
        return "ObservableProperty(value=" + this.f27258a + ')';
    }
}
