package xg;

import of.InterfaceC3111b;
import sf.InterfaceC3339k;
import xg.AbstractC3638a;

/* JADX INFO: loaded from: classes6.dex */
public final class q<K, V, T extends V> extends AbstractC3638a.AbstractC0449a<K, V, T> implements InterfaceC3111b<AbstractC3638a<K, V>, V> {
    @Override // of.InterfaceC3111b
    public final Object getValue(Object obj, InterfaceC3339k property) {
        AbstractC3638a thisRef = (AbstractC3638a) obj;
        kotlin.jvm.internal.l.f(thisRef, "thisRef");
        kotlin.jvm.internal.l.f(property, "property");
        return thisRef.c().get(this.b);
    }
}
