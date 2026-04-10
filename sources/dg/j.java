package dg;

import Bf.InterfaceC0748a;
import Bf.InterfaceC0752e;

/* JADX INFO: loaded from: classes6.dex */
public interface j {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f21527a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f21528c;
        public static final /* synthetic */ a[] d;

        static {
            a aVar = new a("CONFLICTS_ONLY", 0);
            f21527a = aVar;
            a aVar2 = new a("SUCCESS_ONLY", 1);
            b = aVar2;
            a aVar3 = new a("BOTH", 2);
            f21528c = aVar3;
            d = new a[]{aVar, aVar2, aVar3};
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
        public static final b f21529a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f21530c;
        public static final /* synthetic */ b[] d;

        static {
            b bVar = new b("OVERRIDABLE", 0);
            f21529a = bVar;
            b bVar2 = new b("CONFLICT", 1);
            b bVar3 = new b("INCOMPATIBLE", 2);
            b = bVar3;
            b bVar4 = new b("UNKNOWN", 3);
            f21530c = bVar4;
            d = new b[]{bVar, bVar2, bVar3, bVar4};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }
    }

    b a(InterfaceC0748a interfaceC0748a, InterfaceC0748a interfaceC0748a2, InterfaceC0752e interfaceC0752e);

    a b();
}
