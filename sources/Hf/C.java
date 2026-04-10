package Hf;

import Rf.InterfaceC1047a;
import ig.EnumC2777c;
import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class C extends E implements Rf.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f3530a;
    public final Xe.w b = Xe.w.f10168a;

    public C(Class<?> cls) {
        this.f3530a = cls;
    }

    @Override // Hf.E
    public final Type C() {
        return this.f3530a;
    }

    @Override // Rf.d
    public final Collection<InterfaceC1047a> getAnnotations() {
        return this.b;
    }

    @Override // Rf.u
    public final yf.k getType() {
        Class cls = Void.TYPE;
        Class<?> cls2 = this.f3530a;
        if (kotlin.jvm.internal.l.a(cls2, cls)) {
            return null;
        }
        return EnumC2777c.b(cls2.getName()).e();
    }
}
