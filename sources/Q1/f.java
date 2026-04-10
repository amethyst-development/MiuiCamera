package Q1;

/* JADX INFO: loaded from: classes2.dex */
public interface f {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f7981a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f7982c;
        public static final a d;
        public static final a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f7983f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ a[] f7984g;

        static {
            a aVar = new a("CAM_STATE_UNSUPPORTED", 0);
            f7981a = aVar;
            a aVar2 = new a("CAM_STATE_UNKNOWN", 1);
            b = aVar2;
            a aVar3 = new a("CAM_STATE_UNFOLDED", 2);
            f7982c = aVar3;
            a aVar4 = new a("CAM_STATE_FOLDED", 3);
            d = aVar4;
            a aVar5 = new a("CAM_STATE_FLAT_SELFIE", 4);
            e = aVar5;
            a aVar6 = new a("CAM_STATE_HALF_OPENED", 5);
            f7983f = aVar6;
            f7984g = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f7984g.clone();
        }
    }
}
