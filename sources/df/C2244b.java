package df;

import Xe.AbstractC1123c;
import Xe.k;
import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: df.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2244b<T extends Enum<T>> extends AbstractC1123c<T> implements InterfaceC2243a<T>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T[] f21519a;

    public C2244b(T[] entries) {
        l.f(entries, "entries");
        this.f21519a = entries;
    }

    @Override // Xe.AbstractC1121a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum element = (Enum) obj;
        l.f(element, "element");
        return ((Enum) k.J(element.ordinal(), this.f21519a)) == element;
    }

    @Override // Xe.AbstractC1123c, java.util.List
    public final Object get(int i10) {
        AbstractC1123c.Companion aVar = AbstractC1123c.INSTANCE;
        T[] tArr = this.f21519a;
        int length = tArr.length;
        aVar.getClass();
        AbstractC1123c.Companion.a(i10, length);
        return tArr[i10];
    }

    @Override // Xe.AbstractC1123c, Xe.AbstractC1121a
    public final int getSize() {
        return this.f21519a.length;
    }

    @Override // Xe.AbstractC1123c, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        l.f(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) k.J(iOrdinal, this.f21519a)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // Xe.AbstractC1123c, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum element = (Enum) obj;
        l.f(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) k.J(iOrdinal, this.f21519a)) == element) {
            return iOrdinal;
        }
        return -1;
    }
}
