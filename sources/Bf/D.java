package Bf;

import Bf.C0764q;
import Cf.h;
import Ef.AbstractC0810m;
import ag.C1195b;
import ag.C1196c;
import ag.C1199f;
import androidx.exifinterface.media.ExifInterface;
import hg.C2718b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kg.i;
import kotlin.jvm.internal.Lambda;
import qg.c;
import rf.C3245c;
import rf.C3246d;
import rf.C3247e;
import rg.C3266m;

/* JADX INFO: loaded from: classes6.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qg.l f1185a;
    public final B b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final qg.g<C1196c, E> f1186c;
    public final qg.g<a, InterfaceC0752e> d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1195b f1187a;
        public final List<Integer> b;

        public a(C1195b classId, List<Integer> list) {
            kotlin.jvm.internal.l.f(classId, "classId");
            this.f1187a = classId;
            this.b = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.a(this.f1187a, aVar.f1187a) && kotlin.jvm.internal.l.a(this.b, aVar.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f1187a.hashCode() * 31);
        }

        public final String toString() {
            return "ClassRequest(classId=" + this.f1187a + ", typeParametersCount=" + this.b + ')';
        }
    }

    public static final class b extends AbstractC0810m {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f1188g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ArrayList f1189h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final C3266m f1190i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(qg.l storageManager, InterfaceC0754g container, C1199f c1199f, boolean z4, int i10) {
            super(storageManager, container, c1199f, U.f1202v);
            kotlin.jvm.internal.l.f(storageManager, "storageManager");
            kotlin.jvm.internal.l.f(container, "container");
            this.f1188g = z4;
            C3246d c3246dV = C3247e.v(0, i10);
            ArrayList arrayList = new ArrayList(Xe.m.y(c3246dV, 10));
            Iterator<Integer> it = c3246dV.iterator();
            while (((C3245c) it).f27966c) {
                int iNextInt = ((Xe.C) it).nextInt();
                arrayList.add(Ef.X.F0(this, 1, C1199f.f(ExifInterface.GPS_DIRECTION_TRUE + iNextInt), iNextInt, storageManager));
            }
            this.f1189h = arrayList;
            this.f1190i = new C3266m(this, a0.b(this), Jg.i.z(C2718b.j(this).j().e()), storageManager);
        }

        @Override // Bf.InterfaceC0752e
        public final boolean A0() {
            return false;
        }

        @Override // Bf.InterfaceC0752e
        public final Collection<InterfaceC0752e> T() {
            return Xe.w.f10168a;
        }

        @Override // Bf.InterfaceC0752e
        public final b0<rg.J> c0() {
            return null;
        }

        @Override // Bf.InterfaceC0772z
        public final boolean e0() {
            return false;
        }

        @Override // Bf.InterfaceC0752e, Bf.InterfaceC0772z
        public final A f() {
            return A.f1182a;
        }

        @Override // Bf.InterfaceC0752e
        public final boolean g0() {
            return false;
        }

        @Override // Cf.a
        public final Cf.h getAnnotations() {
            return h.a.f1738a;
        }

        @Override // Bf.InterfaceC0752e
        public final Collection<InterfaceC0751d> getConstructors() {
            return Xe.y.f10170a;
        }

        @Override // Bf.InterfaceC0752e
        public final EnumC0753f getKind() {
            return EnumC0753f.f1212a;
        }

        @Override // Bf.InterfaceC0752e, Bf.InterfaceC0762o, Bf.InterfaceC0772z
        public final r getVisibility() {
            C0764q.h PUBLIC = C0764q.e;
            kotlin.jvm.internal.l.e(PUBLIC, "PUBLIC");
            return PUBLIC;
        }

        @Override // Bf.InterfaceC0755h
        public final rg.a0 i() {
            return this.f1190i;
        }

        @Override // Bf.InterfaceC0752e
        public final boolean i0() {
            return false;
        }

        @Override // Ef.AbstractC0810m, Bf.InterfaceC0772z
        public final boolean isExternal() {
            return false;
        }

        @Override // Bf.InterfaceC0752e
        public final boolean isInline() {
            return false;
        }

        @Override // Ef.E
        public final kg.i k0(sg.g kotlinTypeRefiner) {
            kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
            return i.b.b;
        }

        @Override // Bf.InterfaceC0752e
        public final boolean l0() {
            return false;
        }

        @Override // Bf.InterfaceC0772z
        public final boolean m0() {
            return false;
        }

        @Override // Bf.InterfaceC0752e, Bf.InterfaceC0756i
        public final List<Z> n() {
            return this.f1189h;
        }

        @Override // Bf.InterfaceC0752e
        public final kg.i o0() {
            return i.b.b;
        }

        @Override // Bf.InterfaceC0752e
        public final InterfaceC0752e p0() {
            return null;
        }

        @Override // Bf.InterfaceC0756i
        public final boolean q() {
            return this.f1188g;
        }

        public final String toString() {
            return "class " + getName() + " (not found)";
        }

        @Override // Bf.InterfaceC0752e
        public final InterfaceC0751d u() {
            return null;
        }
    }

    public static final class c extends Lambda implements lf.l<a, InterfaceC0752e> {
        public c() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final InterfaceC0752e invoke(a aVar) {
            InterfaceC0754g interfaceC0754gA;
            a aVar2 = aVar;
            kotlin.jvm.internal.l.f(aVar2, "<name for destructuring parameter 0>");
            C1195b c1195b = aVar2.f1187a;
            if (c1195b.f10862c) {
                throw new UnsupportedOperationException("Unresolved local class: " + c1195b);
            }
            C1195b c1195bF = c1195b.f();
            List<Integer> list = aVar2.b;
            D d = D.this;
            if (c1195bF != null) {
                interfaceC0754gA = d.a(c1195bF, Xe.u.P(list, 1));
            } else {
                qg.g<C1196c, E> gVar = d.f1186c;
                C1196c c1196cG = c1195b.g();
                kotlin.jvm.internal.l.e(c1196cG, "classId.packageFqName");
                interfaceC0754gA = (InterfaceC0754g) ((c.k) gVar).invoke(c1196cG);
            }
            InterfaceC0754g interfaceC0754g = interfaceC0754gA;
            boolean z4 = !c1195b.b.e().d();
            qg.l lVar = d.f1185a;
            C1199f c1199fI = c1195b.i();
            kotlin.jvm.internal.l.e(c1199fI, "classId.shortClassName");
            Integer num = (Integer) Xe.u.W(list);
            return new b(lVar, interfaceC0754g, c1199fI, z4, num != null ? num.intValue() : 0);
        }
    }

    public static final class d extends Lambda implements lf.l<C1196c, E> {
        public d() {
            super(1);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final E invoke(C1196c c1196c) {
            C1196c fqName = c1196c;
            kotlin.jvm.internal.l.f(fqName, "fqName");
            return new Ef.r(D.this.b, fqName);
        }
    }

    public D(qg.l storageManager, B module) {
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        kotlin.jvm.internal.l.f(module, "module");
        this.f1185a = storageManager;
        this.b = module;
        this.f1186c = storageManager.c(new d());
        this.d = storageManager.c(new c());
    }

    public final InterfaceC0752e a(C1195b classId, List<Integer> list) {
        kotlin.jvm.internal.l.f(classId, "classId");
        return (InterfaceC0752e) ((c.k) this.d).invoke(new a(classId, list));
    }
}
