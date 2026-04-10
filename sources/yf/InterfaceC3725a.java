package yf;

import Bf.B;
import Bf.F;
import Xe.u;
import java.util.ServiceLoader;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: yf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC3725a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0455a f30417a = C0455a.f30418a;

    /* JADX INFO: renamed from: yf.a$a, reason: collision with other inner class name */
    public static final class C0455a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ C0455a f30418a = new C0455a();
        public static final Object b = Ag.a.v(We.g.b, C0456a.f30419a);

        /* JADX INFO: renamed from: yf.a$a$a, reason: collision with other inner class name */
        public static final class C0456a extends Lambda implements InterfaceC2906a<InterfaceC3725a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0456a f30419a = new C0456a(0);

            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public final InterfaceC3725a invoke() {
                ServiceLoader implementations = ServiceLoader.load(InterfaceC3725a.class, InterfaceC3725a.class.getClassLoader());
                kotlin.jvm.internal.l.e(implementations, "implementations");
                InterfaceC3725a interfaceC3725a = (InterfaceC3725a) u.V(implementations);
                if (interfaceC3725a != null) {
                    return interfaceC3725a;
                }
                throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            }
        }
    }

    F a(qg.l lVar, B b, Iterable<? extends Df.b> iterable, Df.c cVar, Df.a aVar, boolean z4);
}
