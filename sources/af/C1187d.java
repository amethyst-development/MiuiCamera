package af;

import af.InterfaceC1191h;
import java.io.Serializable;
import kotlin.jvm.internal.l;
import lf.p;

/* JADX INFO: renamed from: af.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1187d implements InterfaceC1191h, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1191h f10855a;
    public final InterfaceC1191h.a b;

    public C1187d(InterfaceC1191h.a element, InterfaceC1191h left) {
        l.f(left, "left");
        l.f(element, "element");
        this.f10855a = left;
        this.b = element;
    }

    public final boolean equals(Object obj) {
        boolean zA;
        if (this != obj) {
            if (!(obj instanceof C1187d)) {
                return false;
            }
            C1187d c1187d = (C1187d) obj;
            c1187d.getClass();
            int i10 = 2;
            C1187d c1187d2 = c1187d;
            int i11 = 2;
            while (true) {
                InterfaceC1191h interfaceC1191h = c1187d2.f10855a;
                c1187d2 = interfaceC1191h instanceof C1187d ? (C1187d) interfaceC1191h : null;
                if (c1187d2 == null) {
                    break;
                }
                i11++;
            }
            C1187d c1187d3 = this;
            while (true) {
                InterfaceC1191h interfaceC1191h2 = c1187d3.f10855a;
                c1187d3 = interfaceC1191h2 instanceof C1187d ? (C1187d) interfaceC1191h2 : null;
                if (c1187d3 == null) {
                    break;
                }
                i10++;
            }
            if (i11 != i10) {
                return false;
            }
            while (true) {
                InterfaceC1191h.a aVar = this.b;
                if (!l.a(c1187d.get(aVar.getKey()), aVar)) {
                    zA = false;
                    break;
                }
                InterfaceC1191h interfaceC1191h3 = this.f10855a;
                if (!(interfaceC1191h3 instanceof C1187d)) {
                    l.d(interfaceC1191h3, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    InterfaceC1191h.a aVar2 = (InterfaceC1191h.a) interfaceC1191h3;
                    zA = l.a(c1187d.get(aVar2.getKey()), aVar2);
                    break;
                }
                this = (C1187d) interfaceC1191h3;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    @Override // af.InterfaceC1191h
    public final <R> R fold(R r10, p<? super R, ? super InterfaceC1191h.a, ? extends R> pVar) {
        return pVar.mo1invoke((Object) this.f10855a.fold(r10, pVar), this.b);
    }

    @Override // af.InterfaceC1191h
    public final <E extends InterfaceC1191h.a> E get(InterfaceC1191h.b<E> key) {
        l.f(key, "key");
        while (true) {
            E e = (E) this.b.get(key);
            if (e != null) {
                return e;
            }
            InterfaceC1191h interfaceC1191h = this.f10855a;
            if (!(interfaceC1191h instanceof C1187d)) {
                return (E) interfaceC1191h.get(key);
            }
            this = (C1187d) interfaceC1191h;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.f10855a.hashCode();
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h minusKey(InterfaceC1191h.b<?> key) {
        l.f(key, "key");
        InterfaceC1191h.a aVar = this.b;
        InterfaceC1191h.a aVar2 = aVar.get(key);
        InterfaceC1191h interfaceC1191h = this.f10855a;
        if (aVar2 != null) {
            return interfaceC1191h;
        }
        InterfaceC1191h interfaceC1191hMinusKey = interfaceC1191h.minusKey(key);
        return interfaceC1191hMinusKey == interfaceC1191h ? this : interfaceC1191hMinusKey == C1192i.f10857a ? aVar : new C1187d(aVar, interfaceC1191hMinusKey);
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h plus(InterfaceC1191h context) {
        l.f(context, "context");
        return context == C1192i.f10857a ? this : (InterfaceC1191h) context.fold(this, new C1190g());
    }

    public final String toString() {
        return androidx.appcompat.widget.a.h(new StringBuilder("["), (String) fold("", new C1186c()), ']');
    }
}
