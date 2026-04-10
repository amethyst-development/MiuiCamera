package O6;

import A.N2;
import J6.k;
import b7.EnumC1355a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: O6.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0978i<T> extends B<T> {
    public final J6.i d;
    public final M6.r e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6082f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Boolean f6083g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC0978i(J6.i iVar, M6.r rVar, Boolean bool) {
        super(iVar);
        this.d = iVar;
        this.f6083g = bool;
        this.e = rVar;
        this.f6082f = N6.q.a(rVar);
    }

    public static void m0(J6.g gVar, Exception exc, Object obj, String str) throws IOException {
        Throwable cause = exc;
        while ((cause instanceof InvocationTargetException) && cause.getCause() != null) {
            cause = cause.getCause();
        }
        b7.i.C(cause);
        if (gVar != null && !gVar.K(J6.h.WRAP_EXCEPTIONS)) {
            b7.i.E(cause);
        }
        if ((cause instanceof IOException) && !(cause instanceof J6.k)) {
            throw ((IOException) cause);
        }
        if (str == null) {
            str = "N/A";
        }
        int i10 = J6.k.d;
        throw J6.k.i(cause, new k.a(obj, str));
    }

    @Override // J6.j
    public final M6.u h(String str) {
        J6.j<Object> jVarL0 = l0();
        if (jVarL0 != null) {
            return jVarL0.h(str);
        }
        throw new IllegalArgumentException(N2.h("Cannot handle managed/back reference '", str, "': type: container deserializer of type ", getClass().getName(), " returned null for 'getContentDeserializer()'"));
    }

    @Override // O6.B
    public J6.i h0() {
        return this.d;
    }

    @Override // J6.j
    public EnumC1355a i() {
        return EnumC1355a.f11423c;
    }

    @Override // J6.j
    public Object j(J6.g gVar) throws J6.k {
        M6.x xVarG0 = g0();
        if (xVarG0 == null || !xVarG0.j()) {
            gVar.i(String.format("Cannot create empty instance of %s, no default Creator", h0()));
            throw null;
        }
        try {
            return xVarG0.v(gVar);
        } catch (IOException e) {
            b7.i.B(gVar, e);
            throw null;
        }
    }

    public abstract J6.j<Object> l0();

    @Override // J6.j
    public final Boolean o(J6.f fVar) {
        return Boolean.TRUE;
    }

    public AbstractC0978i(AbstractC0978i<?> abstractC0978i, M6.r rVar, Boolean bool) {
        super(abstractC0978i.d);
        this.d = abstractC0978i.d;
        this.e = rVar;
        this.f6083g = bool;
        this.f6082f = N6.q.a(rVar);
    }
}
