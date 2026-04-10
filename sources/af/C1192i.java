package af;

import af.InterfaceC1191h;
import java.io.Serializable;
import kotlin.jvm.internal.l;
import lf.p;

/* JADX INFO: renamed from: af.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1192i implements InterfaceC1191h, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1192i f10857a = new C1192i();

    @Override // af.InterfaceC1191h
    public final <R> R fold(R r10, p<? super R, ? super InterfaceC1191h.a, ? extends R> pVar) {
        return r10;
    }

    @Override // af.InterfaceC1191h
    public final <E extends InterfaceC1191h.a> E get(InterfaceC1191h.b<E> key) {
        l.f(key, "key");
        return null;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h minusKey(InterfaceC1191h.b<?> key) {
        l.f(key, "key");
        return this;
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h plus(InterfaceC1191h context) {
        l.f(context, "context");
        return context;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
