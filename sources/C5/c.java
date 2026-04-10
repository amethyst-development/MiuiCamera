package C5;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A5.a f1661a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1662c;
    public a d = null;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1663a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ a[] f1664c;

        static {
            a aVar = new a(com.android.camera.data.data.c.VALUE_SELECT_UP, 0);
            f1663a = aVar;
            a aVar2 = new a(com.android.camera.data.data.c.VALUE_SELECT_DOWN, 1);
            b = aVar2;
            f1664c = new a[]{aVar, aVar2};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f1664c.clone();
        }
    }

    public c(A5.a aVar) {
        this.f1661a = aVar;
    }
}
