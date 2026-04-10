package nj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26908a;
    public static final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f26909c;
    public static final a d;
    public static final a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f26910f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f26911g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f26912h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f26913i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f26914j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f26915k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f26916l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f26917m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f26918n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ a[] f26919o;

    static {
        a aVar = new a("MONO", 0);
        f26908a = aVar;
        a aVar2 = new a("STEREO_LEFT", 1);
        b = aVar2;
        a aVar3 = new a("STEREO_RIGHT", 2);
        f26909c = aVar3;
        a aVar4 = new a("LEFT_TOTAL", 3);
        a aVar5 = new a("RIGHT_TOTAL", 4);
        a aVar6 = new a("FRONT_LEFT", 5);
        d = aVar6;
        a aVar7 = new a("FRONT_RIGHT", 6);
        e = aVar7;
        a aVar8 = new a("CENTER", 7);
        f26910f = aVar8;
        a aVar9 = new a("LFE", 8);
        f26911g = aVar9;
        a aVar10 = new a("REAR_LEFT", 9);
        f26912h = aVar10;
        a aVar11 = new a("REAR_RIGHT", 10);
        f26913i = aVar11;
        a aVar12 = new a("FRONT_CENTER_LEFT", 11);
        f26914j = aVar12;
        a aVar13 = new a("FRONT_CENTER_RIGHT", 12);
        f26915k = aVar13;
        a aVar14 = new a("REAR_CENTER", 13);
        f26916l = aVar14;
        a aVar15 = new a("SIDE_LEFT", 14);
        f26917m = aVar15;
        a aVar16 = new a("SIDE_RIGHT", 15);
        f26918n = aVar16;
        f26919o = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16};
    }

    public a() {
        throw null;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f26919o.clone();
    }
}
