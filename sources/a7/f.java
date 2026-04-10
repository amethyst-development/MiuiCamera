package a7;

import androidx.exifinterface.media.ExifInterface;
import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f10716a;
    public static final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f10717c;
    public static final f d;
    public static final f e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f10718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f10719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f10720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f10721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final f f10722j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f10723k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final f f10724l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final f f10725m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ f[] f10726n;

    static {
        f fVar = new f(SoapEncSchemaTypeSystem.SOAP_ARRAY, 0);
        f10716a = fVar;
        f fVar2 = new f("Collection", 1);
        b = fVar2;
        f fVar3 = new f("Map", 2);
        f10717c = fVar3;
        f fVar4 = new f("POJO", 3);
        d = fVar4;
        f fVar5 = new f("Untyped", 4);
        e = fVar5;
        f fVar6 = new f("Integer", 5);
        f10718f = fVar6;
        f fVar7 = new f("Float", 6);
        f10719g = fVar7;
        f fVar8 = new f("Boolean", 7);
        f10720h = fVar8;
        f fVar9 = new f("Enum", 8);
        f10721i = fVar9;
        f fVar10 = new f("Textual", 9);
        f10722j = fVar10;
        f fVar11 = new f("Binary", 10);
        f10723k = fVar11;
        f fVar12 = new f(ExifInterface.TAG_DATETIME, 11);
        f10724l = fVar12;
        f fVar13 = new f("OtherScalar", 12);
        f10725m = fVar13;
        f10726n = new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11, fVar12, fVar13};
    }

    public f() {
        throw null;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f10726n.clone();
    }
}
