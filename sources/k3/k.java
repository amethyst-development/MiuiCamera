package k3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f23203a;
    public static final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f23204c;
    public static final k d;
    public static final k e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f23205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f23206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f23207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f23208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k f23209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f23210k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f23211l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k f23212m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final k f23213n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ k[] f23214o;

    static {
        k kVar = new k("INVALID_MODE", 0);
        f23203a = kVar;
        k kVar2 = new k("NORMAL_MODE", 1);
        b = kVar2;
        k kVar3 = new k("PAD_MODE", 2);
        f23204c = kVar3;
        k kVar4 = new k("BOOK_MODE", 3);
        d = kVar4;
        k kVar5 = new k("LAPTOP_MODE", 4);
        e = kVar5;
        k kVar6 = new k("REVERSAL_LAPTOP_MODE", 5);
        f23205f = kVar6;
        k kVar7 = new k("VER_GALLERY_MODE", 6);
        f23206g = kVar7;
        k kVar8 = new k("HOR_GALLERY_MODE", 7);
        f23207h = kVar8;
        k kVar9 = new k("FLIP_MODE", 8);
        f23208i = kVar9;
        k kVar10 = new k("REVERSAL_FLIP_MODE", 9);
        f23209j = kVar10;
        k kVar11 = new k("SIMPLE_MODE", 10);
        f23210k = kVar11;
        k kVar12 = new k("REVERSAL_SIMPLE_MODE", 11);
        f23211l = kVar12;
        k kVar13 = new k("WIRELESS_MODE", 12);
        f23212m = kVar13;
        k kVar14 = new k("SECOND_SCREEN_MODE", 13);
        f23213n = kVar14;
        f23214o = new k[]{kVar, kVar2, kVar3, kVar4, kVar5, kVar6, kVar7, kVar8, kVar9, kVar10, kVar11, kVar12, kVar13, kVar14};
    }

    public k() {
        throw null;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) f23214o.clone();
    }
}
