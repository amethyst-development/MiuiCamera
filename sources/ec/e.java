package ec;

import Jg.i;
import kotlin.jvm.internal.l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f21671c;
    public static final e d;
    public static final e e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f21672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f21673g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final e f21674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ e[] f21675i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21676a;

    public static final class a {
        public static e a(String value) {
            l.f(value, "value");
            for (e eVar : e.values()) {
                if (eVar.f21676a.equals(value)) {
                    return eVar;
                }
            }
            return e.f21672f;
        }
    }

    static {
        e eVar = new e("TOP", 0, "TOP");
        f21671c = eVar;
        e eVar2 = new e("BOTTOM", 1, "BOTTOM");
        d = eVar2;
        e eVar3 = new e("LEFT_TOP", 2, "LEFT_TOP");
        e = eVar3;
        e eVar4 = new e("LEFT_BOTTOM", 3, "LEFT_BOTTOM");
        f21672f = eVar4;
        e eVar5 = new e("RIGHT_TOP", 4, "RIGHT_TOP");
        f21673g = eVar5;
        e eVar6 = new e("RIGHT_BOTTOM", 5, "RIGHT_BOTTOM");
        f21674h = eVar6;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, new e("CENTER_TOP", 6, "CENTER_TOP"), new e("CENTER_CENTER", 7, "CENTER_CENTER"), new e("CENTER_BOTTOM", 8, "CENTER_BOTTOM")};
        f21675i = eVarArr;
        i.l(eVarArr);
        b = new a();
    }

    public e(String str, int i10, String str2) {
        this.f21676a = str2;
    }

    public static final e a(e eVar) {
        b.getClass();
        int iOrdinal = eVar.ordinal();
        return iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? iOrdinal != 5 ? eVar : f21672f : e : f21674h : f21673g;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f21675i.clone();
    }
}
