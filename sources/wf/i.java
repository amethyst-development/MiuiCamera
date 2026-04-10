package wf;

import Xe.w;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.l;
import wf.f;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i implements f<Method> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f29940a;
    public final List<Type> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f29941c;

    public static final class a extends i implements e {
        public final Object d;

        public a(Method method, Object obj) {
            super(method, w.f10168a);
            this.d = obj;
        }

        @Override // wf.f
        public final Object call(Object[] args) {
            l.f(args, "args");
            f.a.a(this, args);
            return this.f29940a.invoke(this.d, Arrays.copyOf(args, args.length));
        }
    }

    public static final class b extends i {
        @Override // wf.f
        public final Object call(Object[] args) {
            l.f(args, "args");
            f.a.a(this, args);
            Object obj = args[0];
            Object[] objArrH = args.length <= 1 ? new Object[0] : Jg.i.h(1, args.length, args);
            return this.f29940a.invoke(obj, Arrays.copyOf(objArrH, objArrH.length));
        }
    }

    public i(Method method, List list) {
        this.f29940a = method;
        this.b = list;
        Class<?> returnType = method.getReturnType();
        l.e(returnType, "unboxMethod.returnType");
        this.f29941c = returnType;
    }

    @Override // wf.f
    public final /* bridge */ /* synthetic */ Member a() {
        return null;
    }

    @Override // wf.f
    public final List<Type> getParameterTypes() {
        return this.b;
    }

    @Override // wf.f
    public final Type getReturnType() {
        return this.f29941c;
    }
}
