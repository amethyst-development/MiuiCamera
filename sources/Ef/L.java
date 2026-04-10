package Ef;

import ag.C1196c;

/* JADX INFO: loaded from: classes6.dex */
public interface L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2273a = a.f2274a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f2274a = new a();
        public static final kotlin.jvm.internal.G b = new kotlin.jvm.internal.G("PackageViewDescriptorFactory");
    }

    public static final class b implements L {
        public static final b b = new b();

        @Override // Ef.L
        public final C a(I module, C1196c fqName, qg.c storageManager) {
            kotlin.jvm.internal.l.f(module, "module");
            kotlin.jvm.internal.l.f(fqName, "fqName");
            kotlin.jvm.internal.l.f(storageManager, "storageManager");
            return new C(module, fqName, storageManager);
        }
    }

    C a(I i10, C1196c c1196c, qg.c cVar);
}
