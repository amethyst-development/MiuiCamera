package t;

import m.C2938j;
import o.InterfaceC3066b;
import s.C3285b;

/* JADX INFO: loaded from: classes.dex */
public final class r implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f28437a;
    public final C3285b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3285b f28438c;
    public final C3285b d;
    public final boolean e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28439a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ a[] f28440c;

        static {
            a aVar = new a("SIMULTANEOUSLY", 0);
            f28439a = aVar;
            a aVar2 = new a("INDIVIDUALLY", 1);
            b = aVar2;
            f28440c = new a[]{aVar, aVar2};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f28440c.clone();
        }
    }

    public r(String str, a aVar, C3285b c3285b, C3285b c3285b2, C3285b c3285b3, boolean z4) {
        this.f28437a = aVar;
        this.b = c3285b;
        this.f28438c = c3285b2;
        this.d = c3285b3;
        this.e = z4;
    }

    @Override // t.InterfaceC3359b
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        return new o.r(bVar, this);
    }

    public final String toString() {
        return "Trim Path: {start: " + this.b + ", end: " + this.f28438c + ", offset: " + this.d + "}";
    }
}
