package u;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Locale;
import m.C2932d;
import s.C3285b;
import s.j;
import s.k;
import t.InterfaceC3359b;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<InterfaceC3359b> f28624a;
    public final C2932d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28625c;
    public final long d;
    public final a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f28626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final String f28627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<t.g> f28628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f28629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f28630j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f28631k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f28632l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f28633m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f28634n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f28635o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f28636p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public final s.i f28637q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public final j f28638r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public final C3285b f28639s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List<C3731a<Float>> f28640t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f28641u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f28642v;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28643a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f28644c;
        public static final /* synthetic */ a[] d;

        static {
            a aVar = new a("PRE_COMP", 0);
            f28643a = aVar;
            a aVar2 = new a("SOLID", 1);
            a aVar3 = new a("IMAGE", 2);
            b = aVar3;
            a aVar4 = new a("NULL", 3);
            a aVar5 = new a("SHAPE", 4);
            a aVar6 = new a("TEXT", 5);
            a aVar7 = new a("UNKNOWN", 6);
            f28644c = aVar7;
            d = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f28645a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ b[] f28646c;

        static {
            b bVar = new b("NONE", 0);
            f28645a = bVar;
            b bVar2 = new b(com.android.camera.data.data.c.VALUE_SELECT_ADD, 1);
            b bVar3 = new b("INVERT", 2);
            b = bVar3;
            f28646c = new b[]{bVar, bVar2, bVar3, new b("UNKNOWN", 3)};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f28646c.clone();
        }
    }

    public e(List<InterfaceC3359b> list, C2932d c2932d, String str, long j10, a aVar, long j11, @Nullable String str2, List<t.g> list2, k kVar, int i10, int i11, int i12, float f10, float f11, int i13, int i14, @Nullable s.i iVar, @Nullable j jVar, List<C3731a<Float>> list3, b bVar, @Nullable C3285b c3285b, boolean z4) {
        this.f28624a = list;
        this.b = c2932d;
        this.f28625c = str;
        this.d = j10;
        this.e = aVar;
        this.f28626f = j11;
        this.f28627g = str2;
        this.f28628h = list2;
        this.f28629i = kVar;
        this.f28630j = i10;
        this.f28631k = i11;
        this.f28632l = i12;
        this.f28633m = f10;
        this.f28634n = f11;
        this.f28635o = i13;
        this.f28636p = i14;
        this.f28637q = iVar;
        this.f28638r = jVar;
        this.f28640t = list3;
        this.f28641u = bVar;
        this.f28639s = c3285b;
        this.f28642v = z4;
    }

    public final String a(String str) {
        int i10;
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        sbG.append(this.f28625c);
        sbG.append("\n");
        C2932d c2932d = this.b;
        e eVar = c2932d.f23910h.get(this.f28626f);
        if (eVar != null) {
            sbG.append("\t\tParents: ");
            sbG.append(eVar.f28625c);
            for (e eVar2 = c2932d.f23910h.get(eVar.f28626f); eVar2 != null; eVar2 = c2932d.f23910h.get(eVar2.f28626f)) {
                sbG.append("->");
                sbG.append(eVar2.f28625c);
            }
            sbG.append(str);
            sbG.append("\n");
        }
        List<t.g> list = this.f28628h;
        if (!list.isEmpty()) {
            sbG.append(str);
            sbG.append("\tMasks: ");
            sbG.append(list.size());
            sbG.append("\n");
        }
        int i11 = this.f28630j;
        if (i11 != 0 && (i10 = this.f28631k) != 0) {
            sbG.append(str);
            sbG.append("\tBackground: ");
            sbG.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(this.f28632l)));
        }
        List<InterfaceC3359b> list2 = this.f28624a;
        if (!list2.isEmpty()) {
            sbG.append(str);
            sbG.append("\tShapes:\n");
            for (InterfaceC3359b interfaceC3359b : list2) {
                sbG.append(str);
                sbG.append("\t\t");
                sbG.append(interfaceC3359b);
                sbG.append("\n");
            }
        }
        return sbG.toString();
    }

    public final String toString() {
        return a("");
    }
}
