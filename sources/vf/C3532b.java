package vf;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Lambda;
import sf.C3345q;
import sf.InterfaceC3343o;
import tf.C3384a;

/* JADX INFO: renamed from: vf.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3532b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5.b f29508a = C3531a.a(d.f29512a);
    public static final C5.b b = C3531a.a(e.f29513a);

    /* JADX INFO: renamed from: vf.b$a */
    public static final class a extends Lambda implements lf.l<Class<?>, InterfaceC3343o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f29509a = new a(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final InterfaceC3343o invoke(Class<?> cls) {
            Class<?> it = cls;
            kotlin.jvm.internal.l.f(it, "it");
            C3541k c3541kA = C3532b.a(it);
            Xe.w wVar = Xe.w.f10168a;
            return C3384a.a(c3541kA, wVar, false, wVar);
        }
    }

    /* JADX INFO: renamed from: vf.b$b, reason: collision with other inner class name */
    public static final class C0424b extends Lambda implements lf.l<Class<?>, ConcurrentHashMap<We.j<? extends List<? extends C3345q>, ? extends Boolean>, InterfaceC3343o>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0424b f29510a = new C0424b(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final ConcurrentHashMap<We.j<? extends List<? extends C3345q>, ? extends Boolean>, InterfaceC3343o> invoke(Class<?> cls) {
            Class<?> it = cls;
            kotlin.jvm.internal.l.f(it, "it");
            return new ConcurrentHashMap<>();
        }
    }

    /* JADX INFO: renamed from: vf.b$c */
    public static final class c extends Lambda implements lf.l<Class<?>, InterfaceC3343o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f29511a = new c(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final InterfaceC3343o invoke(Class<?> cls) {
            Class<?> it = cls;
            kotlin.jvm.internal.l.f(it, "it");
            C3541k c3541kA = C3532b.a(it);
            Xe.w wVar = Xe.w.f10168a;
            return C3384a.a(c3541kA, wVar, true, wVar);
        }
    }

    /* JADX INFO: renamed from: vf.b$d */
    public static final class d extends Lambda implements lf.l<Class<?>, C3541k<? extends Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f29512a = new d(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final C3541k<? extends Object> invoke(Class<?> cls) {
            Class<?> it = cls;
            kotlin.jvm.internal.l.f(it, "it");
            return new C3541k<>(it);
        }
    }

    /* JADX INFO: renamed from: vf.b$e */
    public static final class e extends Lambda implements lf.l<Class<?>, z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f29513a = new e(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final z invoke(Class<?> cls) {
            Class<?> it = cls;
            kotlin.jvm.internal.l.f(it, "it");
            return new z(it);
        }
    }

    static {
        C3531a.a(a.f29509a);
        C3531a.a(c.f29511a);
        C3531a.a(C0424b.f29510a);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.internal.n, lf.l] */
    public static final <T> C3541k<T> a(Class<T> jClass) {
        kotlin.jvm.internal.l.f(jClass, "jClass");
        C5.b bVar = f29508a;
        bVar.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) bVar.b;
        Object obj = concurrentHashMap.get(jClass);
        if (obj == null) {
            Object objInvoke = ((Lambda) bVar.f1660a).invoke(jClass);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(jClass, objInvoke);
            obj = objPutIfAbsent == null ? objInvoke : objPutIfAbsent;
        }
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (C3541k) obj;
    }
}
