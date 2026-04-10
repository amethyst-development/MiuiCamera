package vf;

import A.C0535a3;
import Bf.C0764q;
import Bf.InterfaceC0749b;
import Bf.Z;
import af.InterfaceC1188e;
import ag.C1196c;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kf.C2850a;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;
import sf.C3350v;
import sf.EnumC3347s;
import sf.InterfaceC3331c;
import sf.InterfaceC3338j;
import sf.InterfaceC3343o;
import sf.InterfaceC3344p;
import vf.C3525Q;

/* JADX INFO: renamed from: vf.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3536f<R> implements InterfaceC3331c<R>, InterfaceC3523O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3525Q.a<List<Annotation>> f29527a = C3525Q.a(null, new b(this));
    public final C3525Q.a<ArrayList<InterfaceC3338j>> b = C3525Q.a(null, new c(this));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3525Q.a<C3521M> f29528c = C3525Q.a(null, new d(this));
    public final C3525Q.a<List<C3522N>> d = C3525Q.a(null, new e(this));
    public final C3525Q.a<Object[]> e = C3525Q.a(null, new a(this));

    /* JADX INFO: renamed from: vf.f$a */
    public static final class a extends Lambda implements InterfaceC2906a<Object[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC3536f<R> f29529a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: vf.f<? extends R> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC3536f<? extends R> abstractC3536f) {
            super(0);
            this.f29529a = abstractC3536f;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Object[] invoke() {
            AbstractC3536f<R> abstractC3536f = this.f29529a;
            int size = (abstractC3536f.isSuspend() ? 1 : 0) + abstractC3536f.getParameters().size();
            int size2 = (abstractC3536f.getParameters().size() + 31) / 32;
            Object[] objArr = new Object[size + size2 + 1];
            for (InterfaceC3338j interfaceC3338j : abstractC3536f.getParameters()) {
                if (interfaceC3338j.a()) {
                    C3521M type = interfaceC3338j.getType();
                    C1196c c1196c = X.f29505a;
                    AbstractC3250C abstractC3250C = type.f29489a;
                    if (abstractC3250C == null || !dg.k.c(abstractC3250C)) {
                        int index = interfaceC3338j.getIndex();
                        C3521M type2 = interfaceC3338j.getType();
                        kotlin.jvm.internal.l.f(type2, "<this>");
                        Type typeC = type2.c();
                        if (typeC == null && (!(type2 instanceof kotlin.jvm.internal.m) || (typeC = type2.c()) == null)) {
                            typeC = C3350v.b(type2, false);
                        }
                        objArr[index] = X.e(typeC);
                    }
                }
                if (interfaceC3338j.b()) {
                    objArr[interfaceC3338j.getIndex()] = AbstractC3536f.g(interfaceC3338j.getType());
                }
            }
            for (int i10 = 0; i10 < size2; i10++) {
                objArr[size + i10] = 0;
            }
            return objArr;
        }
    }

    /* JADX INFO: renamed from: vf.f$b */
    public static final class b extends Lambda implements InterfaceC2906a<List<? extends Annotation>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC3536f<R> f29530a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: vf.f<? extends R> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC3536f<? extends R> abstractC3536f) {
            super(0);
            this.f29530a = abstractC3536f;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends Annotation> invoke() {
            return X.d(this.f29530a.l());
        }
    }

    /* JADX INFO: renamed from: vf.f$c */
    public static final class c extends Lambda implements InterfaceC2906a<ArrayList<InterfaceC3338j>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC3536f<R> f29531a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: vf.f<? extends R> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(AbstractC3536f<? extends R> abstractC3536f) {
            super(0);
            this.f29531a = abstractC3536f;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final ArrayList<InterfaceC3338j> invoke() {
            int i10;
            AbstractC3536f<R> abstractC3536f = this.f29531a;
            InterfaceC0749b interfaceC0749bL = abstractC3536f.l();
            ArrayList<InterfaceC3338j> arrayList = new ArrayList<>();
            int i11 = 0;
            if (abstractC3536f.n()) {
                i10 = 0;
            } else {
                Bf.P pG = X.g(interfaceC0749bL);
                if (pG != null) {
                    arrayList.add(new C3509A(abstractC3536f, 0, InterfaceC3338j.a.f28338a, new C3537g(pG)));
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                Bf.P pB0 = interfaceC0749bL.b0();
                if (pB0 != null) {
                    arrayList.add(new C3509A(abstractC3536f, i10, InterfaceC3338j.a.b, new C3538h(pB0)));
                    i10++;
                }
            }
            int size = interfaceC0749bL.e().size();
            while (i11 < size) {
                arrayList.add(new C3509A(abstractC3536f, i10, InterfaceC3338j.a.f28339c, new C3539i(interfaceC0749bL, i11)));
                i11++;
                i10++;
            }
            if (abstractC3536f.m() && (interfaceC0749bL instanceof Mf.a) && arrayList.size() > 1) {
                Xe.q.M(arrayList, new ba.e(1));
            }
            arrayList.trimToSize();
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: vf.f$d */
    public static final class d extends Lambda implements InterfaceC2906a<C3521M> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC3536f<R> f29532a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: vf.f<? extends R> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(AbstractC3536f<? extends R> abstractC3536f) {
            super(0);
            this.f29532a = abstractC3536f;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final C3521M invoke() {
            AbstractC3536f<R> abstractC3536f = this.f29532a;
            AbstractC3250C returnType = abstractC3536f.l().getReturnType();
            kotlin.jvm.internal.l.c(returnType);
            return new C3521M(returnType, new C3540j(abstractC3536f));
        }
    }

    /* JADX INFO: renamed from: vf.f$e */
    public static final class e extends Lambda implements InterfaceC2906a<List<? extends C3522N>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC3536f<R> f29533a;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: vf.f<? extends R> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(AbstractC3536f<? extends R> abstractC3536f) {
            super(0);
            this.f29533a = abstractC3536f;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final List<? extends C3522N> invoke() {
            AbstractC3536f<R> abstractC3536f = this.f29533a;
            List<Z> typeParameters = abstractC3536f.l().getTypeParameters();
            kotlin.jvm.internal.l.e(typeParameters, "descriptor.typeParameters");
            List<Z> list = typeParameters;
            ArrayList arrayList = new ArrayList(Xe.m.y(list, 10));
            for (Z descriptor : list) {
                kotlin.jvm.internal.l.e(descriptor, "descriptor");
                arrayList.add(new C3522N(abstractC3536f, descriptor));
            }
            return arrayList;
        }
    }

    public static Object g(InterfaceC3343o interfaceC3343o) {
        Class clsM = C0535a3.m(Bg.l.n(interfaceC3343o));
        if (clsM.isArray()) {
            Object objNewInstance = Array.newInstance(clsM.getComponentType(), 0);
            kotlin.jvm.internal.l.e(objNewInstance, "type.jvmErasure.java.run…\"\n            )\n        }");
            return objNewInstance;
        }
        throw new C2850a("Cannot instantiate the default empty array of type " + clsM.getSimpleName() + ", because it is not an array type");
    }

    @Override // sf.InterfaceC3331c
    public final R call(Object... args) throws O8.c {
        kotlin.jvm.internal.l.f(args, "args");
        try {
            return (R) i().call(args);
        } catch (IllegalAccessException e2) {
            throw new O8.c(e2);
        }
    }

    @Override // sf.InterfaceC3331c
    public final R callBy(Map<InterfaceC3338j, ? extends Object> args) throws O8.c {
        Object objG;
        kotlin.jvm.internal.l.f(args, "args");
        boolean z4 = false;
        if (m()) {
            List<InterfaceC3338j> parameters = getParameters();
            ArrayList arrayList = new ArrayList(Xe.m.y(parameters, 10));
            for (InterfaceC3338j interfaceC3338j : parameters) {
                if (args.containsKey(interfaceC3338j)) {
                    objG = args.get(interfaceC3338j);
                    if (objG == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + interfaceC3338j + ')');
                    }
                } else if (interfaceC3338j.a()) {
                    objG = null;
                } else {
                    if (!interfaceC3338j.b()) {
                        throw new IllegalArgumentException("No argument provided for a required parameter: " + interfaceC3338j);
                    }
                    objG = g(interfaceC3338j.getType());
                }
                arrayList.add(objG);
            }
            wf.f<?> fVarK = k();
            if (fVarK != null) {
                try {
                    return (R) fVarK.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e2) {
                    throw new O8.c(e2);
                }
            }
            throw new C2850a("This callable does not support a default call: " + l());
        }
        List<InterfaceC3338j> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return (R) i().call(isSuspend() ? new InterfaceC1188e[]{null} : new InterfaceC1188e[0]);
            } catch (IllegalAccessException e4) {
                throw new O8.c(e4);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) this.e.invoke().clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        int i10 = 0;
        for (InterfaceC3338j interfaceC3338j2 : parameters2) {
            if (args.containsKey(interfaceC3338j2)) {
                objArr[interfaceC3338j2.getIndex()] = args.get(interfaceC3338j2);
            } else if (interfaceC3338j2.a()) {
                int i11 = (i10 / 32) + size;
                Object obj = objArr[i11];
                kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Int");
                objArr[i11] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i10 % 32)));
                z4 = true;
            } else if (!interfaceC3338j2.b()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + interfaceC3338j2);
            }
            if (interfaceC3338j2.getKind() == InterfaceC3338j.a.f28339c) {
                i10++;
            }
        }
        if (!z4) {
            try {
                wf.f<?> fVarI = i();
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
                kotlin.jvm.internal.l.e(objArrCopyOf, "copyOf(this, newSize)");
                return (R) fVarI.call(objArrCopyOf);
            } catch (IllegalAccessException e7) {
                throw new O8.c(e7);
            }
        }
        wf.f<?> fVarK2 = k();
        if (fVarK2 != null) {
            try {
                return (R) fVarK2.call(objArr);
            } catch (IllegalAccessException e10) {
                throw new O8.c(e10);
            }
        }
        throw new C2850a("This callable does not support a default call: " + l());
    }

    @Override // sf.InterfaceC3330b
    public final List<Annotation> getAnnotations() {
        List<Annotation> listInvoke = this.f29527a.invoke();
        kotlin.jvm.internal.l.e(listInvoke, "_annotations()");
        return listInvoke;
    }

    @Override // sf.InterfaceC3331c
    public final List<InterfaceC3338j> getParameters() {
        ArrayList<InterfaceC3338j> arrayListInvoke = this.b.invoke();
        kotlin.jvm.internal.l.e(arrayListInvoke, "_parameters()");
        return arrayListInvoke;
    }

    @Override // sf.InterfaceC3331c
    public final InterfaceC3343o getReturnType() {
        C3521M c3521mInvoke = this.f29528c.invoke();
        kotlin.jvm.internal.l.e(c3521mInvoke, "_returnType()");
        return c3521mInvoke;
    }

    @Override // sf.InterfaceC3331c
    public final List<InterfaceC3344p> getTypeParameters() {
        List<C3522N> listInvoke = this.d.invoke();
        kotlin.jvm.internal.l.e(listInvoke, "_typeParameters()");
        return listInvoke;
    }

    @Override // sf.InterfaceC3331c
    public final EnumC3347s getVisibility() {
        Bf.r visibility = l().getVisibility();
        kotlin.jvm.internal.l.e(visibility, "descriptor.visibility");
        C1196c c1196c = X.f29505a;
        if (visibility.equals(C0764q.e)) {
            return EnumC3347s.f28345a;
        }
        if (visibility.equals(C0764q.f1229c)) {
            return EnumC3347s.b;
        }
        if (visibility.equals(C0764q.d)) {
            return EnumC3347s.f28346c;
        }
        if (visibility.equals(C0764q.f1228a) ? true : visibility.equals(C0764q.b)) {
            return EnumC3347s.d;
        }
        return null;
    }

    public abstract wf.f<?> i();

    @Override // sf.InterfaceC3331c
    public final boolean isAbstract() {
        return l().f() == Bf.A.d;
    }

    @Override // sf.InterfaceC3331c
    public final boolean isFinal() {
        return l().f() == Bf.A.f1182a;
    }

    @Override // sf.InterfaceC3331c
    public final boolean isOpen() {
        return l().f() == Bf.A.f1183c;
    }

    public abstract AbstractC3546p j();

    public abstract wf.f<?> k();

    public abstract InterfaceC0749b l();

    public final boolean m() {
        return kotlin.jvm.internal.l.a(getName(), "<init>") && j().e().isAnnotation();
    }

    public abstract boolean n();
}
