package sg;

import Bf.B;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import ag.C1195b;
import java.util.Collection;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g extends Cc.b {

    public static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28358a = new a();

        @Override // sg.g
        public final void d(C1195b c1195b) {
        }

        @Override // sg.g
        public final void e(B b) {
        }

        @Override // sg.g
        public final void f(InterfaceC0758k descriptor) {
            kotlin.jvm.internal.l.f(descriptor, "descriptor");
        }

        @Override // sg.g
        public final Collection<AbstractC3250C> g(InterfaceC0752e classDescriptor) {
            kotlin.jvm.internal.l.f(classDescriptor, "classDescriptor");
            Collection<AbstractC3250C> collectionG = classDescriptor.i().g();
            kotlin.jvm.internal.l.e(collectionG, "classDescriptor.typeConstructor.supertypes");
            return collectionG;
        }

        @Override // sg.g
        /* JADX INFO: renamed from: h */
        public final AbstractC3250C c(ug.g type) {
            kotlin.jvm.internal.l.f(type, "type");
            return (AbstractC3250C) type;
        }
    }

    public abstract void d(C1195b c1195b);

    public abstract void e(B b);

    public abstract void f(InterfaceC0758k interfaceC0758k);

    public abstract Collection<AbstractC3250C> g(InterfaceC0752e interfaceC0752e);

    /* JADX DEBUG: Method merged with bridge method: c(Lug/g;)Lrg/C; */
    @Override // Cc.b
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC3250C c(ug.g gVar);
}
