package De;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f1929a;
    public static final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f1930c;
    public static final a d;
    public static final a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f1931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f1932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f1933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f1934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ a[] f1935j;

    static {
        a aVar = new a("ANIMATION_NONE", 0);
        f1929a = aVar;
        a aVar2 = new a("ANIMATION_MODULE_SWITCH", 1);
        b = aVar2;
        a aVar3 = new a("ANIMATION_NORMAL_CAPTURE", 2);
        f1930c = aVar3;
        a aVar4 = new a("ANIMATION_NIGHT_CAPTURE", 3);
        d = aVar4;
        a aVar5 = new a("ANIMATION_LONG_EXPOSURE_CAPTURE", 4);
        e = aVar5;
        a aVar6 = new a("ANIMATION_LAST_FRAME_BLUR", 5);
        f1931f = aVar6;
        a aVar7 = new a("ANIMATION_REAL_TIME_BLUR", 6);
        f1932g = aVar7;
        a aVar8 = new a("ANIMATION_JUMP_GALLERY", 7);
        f1933h = aVar8;
        a aVar9 = new a("ANIMATION_RECORD_CAPTURE", 8);
        f1934i = aVar9;
        f1935j = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9};
    }

    public a() {
        throw null;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f1935j.clone();
    }
}
