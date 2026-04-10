package De;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f1938a;
    public static final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f1939c;
    public static final c d;
    public static final c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f1940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c[] f1941g;

    static {
        c cVar = new c("READ_PIXELS_TYPE_DEFAULT", 0);
        f1938a = cVar;
        c cVar2 = new c("READ_PIXELS_TYPE_FILM", 1);
        b = cVar2;
        c cVar3 = new c("READ_PIXELS_TYPE_AF_SALIENCY", 2);
        f1939c = cVar3;
        c cVar4 = new c("READ_PIXELS_TYPE_AF_SALIENCY_SEPARATION", 3);
        d = cVar4;
        c cVar5 = new c("READ_PIXELS_TYPE_FULL", 4);
        e = cVar5;
        c cVar6 = new c("READ_PIXES_TYPE_NO_EFFECT", 5);
        f1940f = cVar6;
        f1941g = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6};
    }

    public c() {
        throw null;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f1941g.clone();
    }
}
