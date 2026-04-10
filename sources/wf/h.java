package wf;

import A.C0535a3;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0757j;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.P;
import Bf.d0;
import dg.k;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kf.C2850a;
import kotlin.jvm.internal.l;
import rf.C3246d;
import rf.C3247e;
import rg.AbstractC3250C;
import vf.X;
import wf.g;

/* JADX INFO: loaded from: classes6.dex */
public final class h<M extends Member> implements f<M> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f<M> f29936a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f29937c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C3246d f29938a;
        public final Method[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f29939c;

        public a(C3246d argumentRange, Method[] methodArr, Method method) {
            l.f(argumentRange, "argumentRange");
            this.f29938a = argumentRange;
            this.b = methodArr;
            this.f29939c = method;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h(InterfaceC0767u descriptor, f fVar, boolean z4) {
        Method declaredMethod;
        a aVar;
        Class clsT;
        l.f(descriptor, "descriptor");
        this.f29936a = fVar;
        this.b = z4;
        AbstractC3250C returnType = descriptor.getReturnType();
        l.c(returnType);
        Class clsT2 = bc.f.t(returnType);
        if (clsT2 != null) {
            try {
                declaredMethod = clsT2.getDeclaredMethod("box-impl", bc.f.m(clsT2, descriptor).getReturnType());
                l.e(declaredMethod, "{\n        getDeclaredMet…riptor).returnType)\n    }");
            } catch (NoSuchMethodException unused) {
                throw new C2850a("No box method found in inline class: " + clsT2 + " (calling " + descriptor + ')');
            }
        } else {
            declaredMethod = null;
        }
        int i10 = 0;
        if (k.a(descriptor)) {
            aVar = new a(C3246d.d, new Method[0], declaredMethod);
        } else {
            int i11 = -1;
            if (!(fVar instanceof g.AbstractC0440g.c)) {
                if (descriptor instanceof InterfaceC0757j) {
                    if (!(fVar instanceof e)) {
                        i11 = 0;
                    }
                } else if (descriptor.Z() != null && !(fVar instanceof e)) {
                    InterfaceC0758k interfaceC0758kD = descriptor.d();
                    l.e(interfaceC0758kD, "descriptor.containingDeclaration");
                    if (!k.b(interfaceC0758kD)) {
                        i11 = 1;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            P pB0 = descriptor.b0();
            AbstractC3250C type = pB0 != null ? pB0.getType() : null;
            if (type != null) {
                arrayList.add(type);
            } else if (descriptor instanceof InterfaceC0757j) {
                InterfaceC0752e interfaceC0752eE = ((InterfaceC0757j) descriptor).E();
                l.e(interfaceC0752eE, "descriptor.constructedClass");
                if (interfaceC0752eE.q()) {
                    InterfaceC0758k interfaceC0758kD2 = interfaceC0752eE.d();
                    l.d(interfaceC0758kD2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    arrayList.add(((InterfaceC0752e) interfaceC0758kD2).m());
                }
            } else {
                InterfaceC0758k interfaceC0758kD3 = descriptor.d();
                l.e(interfaceC0758kD3, "descriptor.containingDeclaration");
                if ((interfaceC0758kD3 instanceof InterfaceC0752e) && k.b(interfaceC0758kD3)) {
                    arrayList.add(((InterfaceC0752e) interfaceC0758kD3).m());
                }
            }
            List<d0> listE = descriptor.e();
            l.e(listE, "descriptor.valueParameters");
            Iterator<T> it = listE.iterator();
            while (it.hasNext()) {
                arrayList.add(((d0) it.next()).getType());
            }
            int size = arrayList.size() + i11 + (descriptor.isSuspend() ? 1 : 0) + (this.b ? ((arrayList.size() + 31) / 32) + 1 : 0);
            if (C0535a3.h(this) != size) {
                throw new C2850a("Inconsistent number of parameters in the descriptor and Java reflection object: " + C0535a3.h(this) + " != " + size + "\nCalling: " + descriptor + "\nParameter types: " + this.f29936a.getParameterTypes() + ")\nDefault: " + this.b);
            }
            C3246d c3246dV = C3247e.v(Math.max(i11, 0), arrayList.size() + i11);
            Method[] methodArr = new Method[size];
            while (i10 < size) {
                methodArr[i10] = (i10 > c3246dV.b || c3246dV.f27963a > i10 || (clsT = bc.f.t((AbstractC3250C) arrayList.get(i10 - i11))) == null) ? null : bc.f.m(clsT, descriptor);
                i10++;
            }
            aVar = new a(c3246dV, methodArr, declaredMethod);
        }
        this.f29937c = aVar;
    }

    @Override // wf.f
    public final M a() {
        return (M) this.f29936a.a();
    }

    @Override // wf.f
    public final Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        l.f(args, "args");
        a aVar = this.f29937c;
        C3246d c3246d = aVar.f29938a;
        Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
        l.e(objArrCopyOf, "copyOf(this, size)");
        int i10 = c3246d.f27963a;
        int i11 = c3246d.b;
        if (i10 <= i11) {
            while (true) {
                Method method = aVar.b[i10];
                Object objE = args[i10];
                if (method != null) {
                    if (objE != null) {
                        objE = method.invoke(objE, null);
                    } else {
                        Class<?> returnType = method.getReturnType();
                        l.e(returnType, "method.returnType");
                        objE = X.e(returnType);
                    }
                }
                objArrCopyOf[i10] = objE;
                if (i10 == i11) {
                    break;
                }
                i10++;
            }
        }
        Object objCall = this.f29936a.call(objArrCopyOf);
        Method method2 = aVar.f29939c;
        return (method2 == null || (objInvoke = method2.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    @Override // wf.f
    public final List<Type> getParameterTypes() {
        return this.f29936a.getParameterTypes();
    }

    @Override // wf.f
    public final Type getReturnType() {
        return this.f29936a.getReturnType();
    }
}
