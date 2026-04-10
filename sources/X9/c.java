package X9;

import X9.a;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class c<T> implements X9.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap<T, Object> f10097a = new ConcurrentHashMap<>();

    public final class a implements a.InterfaceC0137a<T> {
        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // X9.a.InterfaceC0137a
        public final a.InterfaceC0137a a(Object value, String str) {
            l.f(value, "value");
            c.this.b(str, value);
            return this;
        }

        @Override // X9.a.InterfaceC0137a
        public final void apply() {
        }
    }

    @Override // X9.a
    public final Object a(Object obj, String key) {
        l.f(key, "key");
        Object obj2 = this.f10097a.get(key);
        return obj2 != null ? obj2 : obj;
    }

    @Override // X9.a
    public final void b(String key, Object value) {
        l.f(key, "key");
        l.f(value, "value");
        this.f10097a.put(key, value);
    }

    @Override // X9.a
    public final void clear() {
        this.f10097a.clear();
    }

    @Override // X9.a
    public final boolean contains(String key) {
        l.f(key, "key");
        return this.f10097a.containsKey(key);
    }

    @Override // X9.a
    public final a.InterfaceC0137a<T> edit() {
        return new a();
    }

    @Override // X9.a
    public final void remove(String key) {
        l.f(key, "key");
        this.f10097a.remove(key);
    }
}
