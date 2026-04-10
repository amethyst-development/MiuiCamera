package Df;

import Bf.InterfaceC0752e;
import kotlin.jvm.internal.l;
import pg.o;

/* JADX INFO: loaded from: classes6.dex */
public interface c {

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1980a = new a();

        @Override // Df.c
        public final boolean d(InterfaceC0752e classDescriptor, o oVar) {
            l.f(classDescriptor, "classDescriptor");
            return true;
        }
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f1981a = new b();

        @Override // Df.c
        public final boolean d(InterfaceC0752e classDescriptor, o oVar) {
            l.f(classDescriptor, "classDescriptor");
            return !oVar.getAnnotations().e(d.f1982a);
        }
    }

    boolean d(InterfaceC0752e interfaceC0752e, o oVar);
}
