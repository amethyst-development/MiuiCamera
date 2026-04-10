package og;

import A.N2;
import Bf.B;
import Bf.F;
import Bf.G;
import Eg.V;
import ag.C1196c;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.j;
import lf.l;
import ng.C3054e;
import ng.r;
import ng.s;
import og.c;
import sf.InterfaceC3334f;
import yf.InterfaceC3725a;
import yf.m;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements InterfaceC3725a {
    public final d b = new d();

    public /* synthetic */ class a extends j implements l<String, InputStream> {
        @Override // kotlin.jvm.internal.AbstractC2856d, sf.InterfaceC3331c
        public final String getName() {
            return "loadResource";
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final InterfaceC3334f getOwner() {
            return D.f23411a.b(d.class);
        }

        @Override // kotlin.jvm.internal.AbstractC2856d
        public final String getSignature() {
            return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final InputStream invoke(String str) {
            String p02 = str;
            kotlin.jvm.internal.l.f(p02, "p0");
            ((d) this.receiver).getClass();
            return d.a(p02);
        }
    }

    @Override // yf.InterfaceC3725a
    public F a(qg.l storageManager, B builtInsModule, Iterable<? extends Df.b> classDescriptorFactories, Df.c platformDependentDeclarationFilter, Df.a additionalClassPartsProvider, boolean z4) {
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        kotlin.jvm.internal.l.f(builtInsModule, "builtInsModule");
        kotlin.jvm.internal.l.f(classDescriptorFactories, "classDescriptorFactories");
        kotlin.jvm.internal.l.f(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.l.f(additionalClassPartsProvider, "additionalClassPartsProvider");
        Set<C1196c> packageFqNames = m.f30455p;
        a aVar = new a(1, this.b);
        kotlin.jvm.internal.l.f(packageFqNames, "packageFqNames");
        ArrayList arrayList = new ArrayList(Xe.m.y(packageFqNames, 10));
        for (C1196c c1196c : packageFqNames) {
            C3112a.f27259m.getClass();
            String strA = C3112a.a(c1196c);
            InputStream inputStream = (InputStream) aVar.invoke(strA);
            if (inputStream == null) {
                throw new IllegalStateException(N2.g("Resource not found in classpath: ", strA));
            }
            arrayList.add(c.a.a(c1196c, storageManager, builtInsModule, inputStream));
        }
        G g2 = new G(arrayList);
        Bf.D d = new Bf.D(storageManager, builtInsModule);
        Ad.b bVar = new Ad.b(g2);
        C3112a c3112a = C3112a.f27259m;
        ng.l lVar = new ng.l(storageManager, builtInsModule, bVar, new C3054e(builtInsModule, d, c3112a), g2, r.f26885a, s.a.f26886a, classDescriptorFactories, d, additionalClassPartsProvider, platformDependentDeclarationFilter, c3112a.f24156a, null, new V(storageManager), null, 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((c) it.next()).C0(lVar);
        }
        return g2;
    }
}
