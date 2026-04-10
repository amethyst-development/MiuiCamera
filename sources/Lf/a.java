package Lf;

import Bf.InterfaceC0749b;
import We.s;
import dg.m;
import java.util.Collection;
import java.util.LinkedHashSet;
import lf.l;
import ng.r;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends Wg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f4966a;
    public final /* synthetic */ LinkedHashSet b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f4967c;

    /* JADX INFO: renamed from: Lf.a$a, reason: collision with other inner class name */
    public class C0069a implements l<InterfaceC0749b, s> {
        public C0069a() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final s invoke(InterfaceC0749b interfaceC0749b) {
            InterfaceC0749b interfaceC0749b2 = interfaceC0749b;
            if (interfaceC0749b2 == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'descriptor' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null");
            }
            a.this.f4966a.a(interfaceC0749b2);
            return s.f9920a;
        }
    }

    public a(r rVar, LinkedHashSet linkedHashSet, boolean z4) {
        this.f4966a = rVar;
        this.b = linkedHashSet;
        this.f4967c = z4;
    }

    public static /* synthetic */ void B(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "fromSuper";
        } else if (i10 == 2) {
            objArr[0] = "fromCurrent";
        } else if (i10 == 3) {
            objArr[0] = "member";
        } else if (i10 != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i10 == 1 || i10 == 2) {
            objArr[2] = "conflict";
        } else if (i10 == 3 || i10 == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Wg.b
    public final void h(InterfaceC0749b interfaceC0749b) {
        if (interfaceC0749b == null) {
            B(0);
            throw null;
        }
        m.r(interfaceC0749b, new C0069a());
        this.b.add(interfaceC0749b);
    }

    @Override // Wg.b
    public final void j(InterfaceC0749b interfaceC0749b, InterfaceC0749b interfaceC0749b2) {
        if (interfaceC0749b2 != null) {
            return;
        }
        B(2);
        throw null;
    }

    @Override // Wg.b
    public final void z(InterfaceC0749b interfaceC0749b, Collection<? extends InterfaceC0749b> collection) {
        if (interfaceC0749b == null) {
            B(3);
            throw null;
        }
        if (!this.f4967c || interfaceC0749b.getKind() == InterfaceC0749b.a.b) {
            interfaceC0749b.N(collection);
        }
    }
}
