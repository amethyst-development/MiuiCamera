package af;

import af.InterfaceC1191h;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.p;

/* JADX INFO: renamed from: af.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlin/coroutines/CoroutineContext$Element;", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "<init>", "(Lkotlin/coroutines/CoroutineContext$Key;)V", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractC1184a implements InterfaceC1191h.a {
    private final InterfaceC1191h.b<?> key;

    public AbstractC1184a(InterfaceC1191h.b<?> key) {
        l.f(key, "key");
        this.key = key;
    }

    @Override // af.InterfaceC1191h
    public <R> R fold(R r10, p<? super R, ? super InterfaceC1191h.a, ? extends R> pVar) {
        return (R) InterfaceC1191h.a.C0167a.a(this, r10, pVar);
    }

    @Override // af.InterfaceC1191h
    public <E extends InterfaceC1191h.a> E get(InterfaceC1191h.b<E> bVar) {
        return (E) InterfaceC1191h.a.C0167a.b(this, bVar);
    }

    @Override // af.InterfaceC1191h.a
    public InterfaceC1191h.b<?> getKey() {
        return this.key;
    }

    @Override // af.InterfaceC1191h
    public InterfaceC1191h minusKey(InterfaceC1191h.b<?> bVar) {
        return InterfaceC1191h.a.C0167a.c(this, bVar);
    }

    @Override // af.InterfaceC1191h
    public InterfaceC1191h plus(InterfaceC1191h interfaceC1191h) {
        return InterfaceC1191h.a.C0167a.d(this, interfaceC1191h);
    }
}
