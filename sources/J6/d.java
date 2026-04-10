package J6;

import A.B2;
import A.N2;
import A.Q;
import b7.k;
import com.android.camera.module.LongExposureModule;
import y6.AbstractC3670K;
import y6.InterfaceC3673N;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static String a(String str, String str2) {
        return str2 == null ? str : B2.g(str, ": ", str2);
    }

    public static String b(String str) {
        if (str == null) {
            return "[N/A]";
        }
        if (str.length() > 500) {
            str = str.substring(0, LongExposureModule.NEXT_UPDATE_DELAY) + "]...[" + str.substring(str.length() - LongExposureModule.NEXT_UPDATE_DELAY);
        }
        return Q.e("\"", str, "\"");
    }

    public final b7.k c(Object obj) throws k {
        if (obj instanceof b7.k) {
            return (b7.k) obj;
        }
        if (!(obj instanceof Class)) {
            throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
        }
        Class cls = (Class) obj;
        if (cls == k.a.class || b7.i.t(cls)) {
            return null;
        }
        if (!b7.k.class.isAssignableFrom(cls)) {
            throw new IllegalStateException(N2.f(cls, new StringBuilder("AnnotationIntrospector returned Class "), "; expected Class<Converter>"));
        }
        L6.n<?> nVarD = d();
        nVarD.h();
        return (b7.k) b7.i.h(cls, nVarD.k(p.CAN_OVERRIDE_ACCESS_MODIFIERS));
    }

    public abstract L6.n<?> d();

    public abstract a7.o e();

    public final AbstractC3670K f(R6.B b) throws k {
        Class<? extends AbstractC3670K<?>> cls = b.b;
        L6.n<?> nVarD = d();
        nVarD.h();
        return ((AbstractC3670K) b7.i.h(cls, nVarD.k(p.CAN_OVERRIDE_ACCESS_MODIFIERS))).b(b.d);
    }

    public final InterfaceC3673N g(R6.B b) {
        Class<? extends InterfaceC3673N> cls = b.f8168c;
        L6.n<?> nVarD = d();
        nVarD.h();
        return (InterfaceC3673N) b7.i.h(cls, nVarD.k(p.CAN_OVERRIDE_ACCESS_MODIFIERS));
    }

    public final <T> T h(Class<?> cls, String str) throws k {
        if (cls != null) {
            e().k(cls);
        }
        i(str);
        throw null;
    }

    public abstract Object i(String str) throws k;
}
