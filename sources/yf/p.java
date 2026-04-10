package yf;

import ag.C1195b;
import ag.C1199f;
import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;

/* JADX INFO: loaded from: classes6.dex */
public enum p {
    /* JADX INFO: Fake field, exist only in values array */
    UBYTE(C1195b.e("kotlin/UByte", false)),
    /* JADX INFO: Fake field, exist only in values array */
    USHORT(C1195b.e("kotlin/UShort", false)),
    /* JADX INFO: Fake field, exist only in values array */
    UINT(C1195b.e("kotlin/UInt", false)),
    /* JADX INFO: Fake field, exist only in values array */
    ULONG(C1195b.e("kotlin/ULong", false));


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1195b f30511a;
    public final C1199f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1195b f30512c;

    p(C1195b c1195b) {
        this.f30511a = c1195b;
        C1199f c1199fI = c1195b.i();
        kotlin.jvm.internal.l.e(c1199fI, "classId.shortClassName");
        this.b = c1199fI;
        this.f30512c = new C1195b(c1195b.g(), C1199f.f(c1199fI.b() + SoapEncSchemaTypeSystem.SOAP_ARRAY));
    }
}
