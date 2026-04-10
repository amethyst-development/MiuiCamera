package t;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import m.C2938j;
import o.InterfaceC3066b;
import s.C3284a;
import s.C3285b;
import s.C3287d;

/* JADX INFO: loaded from: classes.dex */
public final class q implements InterfaceC3359b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28428a;

    @Nullable
    public final C3285b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f28429c;
    public final C3284a d;
    public final C3287d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3285b f28430f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f28431g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f28432h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f28433i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f28434j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a[] f28435a = {new a("BUTT", 0), new a("ROUND", 1), new a("UNKNOWN", 2)};

        /* JADX INFO: Fake field, exist only in values array */
        a EF5;

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f28435a.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ b[] f28436a = {new b("MITER", 0), new b("ROUND", 1), new b("BEVEL", 2)};

        /* JADX INFO: Fake field, exist only in values array */
        b EF5;

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f28436a.clone();
        }
    }

    public q(String str, @Nullable C3285b c3285b, ArrayList arrayList, C3284a c3284a, C3287d c3287d, C3285b c3285b2, a aVar, b bVar, float f10, boolean z4) {
        this.f28428a = str;
        this.b = c3285b;
        this.f28429c = arrayList;
        this.d = c3284a;
        this.e = c3287d;
        this.f28430f = c3285b2;
        this.f28431g = aVar;
        this.f28432h = bVar;
        this.f28433i = f10;
        this.f28434j = z4;
    }

    @Override // t.InterfaceC3359b
    public final InterfaceC3066b a(C2938j c2938j, u.b bVar) {
        return new o.q(c2938j, bVar, this);
    }
}
