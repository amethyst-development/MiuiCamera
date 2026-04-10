package vf;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import java.lang.reflect.Type;
import kf.C2850a;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: vf.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3510B extends Lambda implements InterfaceC2906a<Type> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3509A f29452a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3510B(C3509A c3509a) {
        super(0);
        this.f29452a = c3509a;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final Type invoke() {
        C3509A c3509a = this.f29452a;
        Bf.J jE = c3509a.e();
        boolean z4 = jE instanceof Bf.P;
        AbstractC3536f<?> abstractC3536f = c3509a.f29449a;
        if (!z4 || !kotlin.jvm.internal.l.a(X.g(abstractC3536f.l()), jE) || abstractC3536f.l().getKind() != InterfaceC0749b.a.b) {
            return abstractC3536f.i().getParameterTypes().get(c3509a.b);
        }
        InterfaceC0758k interfaceC0758kD = abstractC3536f.l().d();
        kotlin.jvm.internal.l.d(interfaceC0758kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class<?> clsJ = X.j((InterfaceC0752e) interfaceC0758kD);
        if (clsJ != null) {
            return clsJ;
        }
        throw new C2850a("Cannot determine receiver Java type of inherited declaration: " + jE);
    }
}
