package q2;

/* JADX INFO: renamed from: q2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3175c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.android.camera.data.data.c f27594a;
    public final C3173a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f27595c;
    public final boolean d;
    public final int e;

    /* JADX INFO: renamed from: q2.c$a */
    public static class a<T extends a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.android.camera.data.data.c f27596a;
        public C3173a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f27597c;
        public boolean d = true;
        public int e;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: q2.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f27598a;
        public static final /* synthetic */ b[] b;

        static {
            b bVar = new b("TOP", 0);
            f27598a = bVar;
            b = new b[]{bVar, new b("BOTTOM", 1)};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) b.clone();
        }
    }

    public <T extends a> C3175c(a aVar) {
        this.f27594a = aVar.f27596a;
        this.f27595c = aVar.f27597c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.b = aVar.b;
    }
}
