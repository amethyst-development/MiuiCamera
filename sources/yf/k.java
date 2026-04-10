package yf;

import ag.C1196c;
import ag.C1199f;
import java.util.Set;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;

/* JADX INFO: loaded from: classes6.dex */
public enum k {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1199f f30437a;
    public final C1199f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f30438c;
    public final Object d;
    public static final Set<k> e = Xe.k.V(new k[]{CHAR, BYTE, SHORT, INT, FLOAT, LONG, DOUBLE});

    public static final class a extends Lambda implements InterfaceC2906a<C1196c> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final C1196c invoke() {
            return m.f30450k.c(k.this.b);
        }
    }

    public static final class b extends Lambda implements InterfaceC2906a<C1196c> {
        public b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final C1196c invoke() {
            return m.f30450k.c(k.this.f30437a);
        }
    }

    k(String str) {
        this.f30437a = C1199f.f(str);
        this.b = C1199f.f(str.concat(SoapEncSchemaTypeSystem.SOAP_ARRAY));
        We.g gVar = We.g.b;
        this.f30438c = Ag.a.v(gVar, new b());
        this.d = Ag.a.v(gVar, new a());
    }
}
