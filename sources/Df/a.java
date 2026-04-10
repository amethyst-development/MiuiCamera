package Df;

import Bf.InterfaceC0751d;
import Bf.InterfaceC0752e;
import Bf.T;
import Xe.w;
import ag.C1199f;
import java.util.Collection;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: Df.a$a, reason: collision with other inner class name */
    public static final class C0024a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0024a f1979a = new C0024a();

        @Override // Df.a
        public final Collection<T> a(C1199f name, InterfaceC0752e classDescriptor) {
            l.f(name, "name");
            l.f(classDescriptor, "classDescriptor");
            return w.f10168a;
        }

        @Override // Df.a
        public final Collection<AbstractC3250C> b(InterfaceC0752e classDescriptor) {
            l.f(classDescriptor, "classDescriptor");
            return w.f10168a;
        }

        @Override // Df.a
        public final Collection<InterfaceC0751d> c(InterfaceC0752e classDescriptor) {
            l.f(classDescriptor, "classDescriptor");
            return w.f10168a;
        }

        @Override // Df.a
        public final Collection<C1199f> e(InterfaceC0752e classDescriptor) {
            l.f(classDescriptor, "classDescriptor");
            return w.f10168a;
        }
    }

    Collection<T> a(C1199f c1199f, InterfaceC0752e interfaceC0752e);

    Collection<AbstractC3250C> b(InterfaceC0752e interfaceC0752e);

    Collection<InterfaceC0751d> c(InterfaceC0752e interfaceC0752e);

    Collection<C1199f> e(InterfaceC0752e interfaceC0752e);
}
