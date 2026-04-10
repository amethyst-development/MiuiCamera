package t;

import s.C3287d;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f28399a;
    public final s.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3287d f28400c;
    public final boolean d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28401a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f28402c;
        public static final a d;
        public static final /* synthetic */ a[] e;

        static {
            a aVar = new a("MASK_MODE_ADD", 0);
            f28401a = aVar;
            a aVar2 = new a("MASK_MODE_SUBTRACT", 1);
            b = aVar2;
            a aVar3 = new a("MASK_MODE_INTERSECT", 2);
            f28402c = aVar3;
            a aVar4 = new a("MASK_MODE_NONE", 3);
            d = aVar4;
            e = new a[]{aVar, aVar2, aVar3, aVar4};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    public g(a aVar, s.g gVar, C3287d c3287d, boolean z4) {
        this.f28399a = aVar;
        this.b = gVar;
        this.f28400c = c3287d;
        this.d = z4;
    }
}
