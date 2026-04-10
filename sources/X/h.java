package X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f9972a;
    public static final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f9973c;
    public static final h d;
    public static final h e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f9974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f9975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f9976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f9977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f9978j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final h f9979k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final h f9980l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ h[] f9981m;

    static {
        h hVar = new h("PREPARE", 0);
        f9972a = hVar;
        h hVar2 = new h("START", 1);
        b = hVar2;
        h hVar3 = new h("PAUSE", 2);
        f9973c = hVar3;
        h hVar4 = new h("RESUME", 3);
        d = hVar4;
        h hVar5 = new h("FINISH", 4);
        e = hVar5;
        h hVar6 = new h("POST_SAVING_START", 5);
        f9974f = hVar6;
        h hVar7 = new h("POST_SAVING_FINISH", 6);
        f9975g = hVar7;
        h hVar8 = new h("FAILED", 7);
        f9976h = hVar8;
        h hVar9 = new h("POST_PREVIEW", 8);
        f9977i = hVar9;
        h hVar10 = new h("LONG_EXPOSE_PREPARE", 9);
        f9978j = hVar10;
        h hVar11 = new h("LONG_EXPOSE_START", 10);
        f9979k = hVar11;
        h hVar12 = new h("LONG_EXPOSE_CAPTURE_COMPLETED", 11);
        f9980l = hVar12;
        f9981m = new h[]{hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, hVar10, hVar11, hVar12};
    }

    public h() {
        throw null;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f9981m.clone();
    }
}
