package L6;

import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f4767a;
    public static final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f4768c;
    public static final d d;
    public static final d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f4769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d[] f4770g;

    /* JADX INFO: Fake field, exist only in values array */
    d EF0;

    static {
        d dVar = new d(SoapEncSchemaTypeSystem.SOAP_ARRAY, 0);
        d dVar2 = new d("Object", 1);
        d dVar3 = new d("Integer", 2);
        f4767a = dVar3;
        d dVar4 = new d("Float", 3);
        b = dVar4;
        d dVar5 = new d("Boolean", 4);
        f4768c = dVar5;
        d dVar6 = new d("String", 5);
        d = dVar6;
        d dVar7 = new d("Binary", 6);
        d dVar8 = new d("EmptyArray", 7);
        e = dVar8;
        d dVar9 = new d("EmptyObject", 8);
        d dVar10 = new d("EmptyString", 9);
        f4769f = dVar10;
        f4770g = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10};
    }

    public d() {
        throw null;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f4770g.clone();
    }
}
