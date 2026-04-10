package H6;

import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f3313a;
    public Class<?> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f3314c = null;
    public String d;
    public a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EnumC3751l f3315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3316g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f3317a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f3318c;
        public static final a d;
        public static final a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ a[] f3319f;

        static {
            a aVar = new a("WRAPPER_ARRAY", 0);
            f3317a = aVar;
            a aVar2 = new a("WRAPPER_OBJECT", 1);
            b = aVar2;
            a aVar3 = new a("METADATA_PROPERTY", 2);
            f3318c = aVar3;
            a aVar4 = new a("PAYLOAD_PROPERTY", 3);
            d = aVar4;
            a aVar5 = new a("PARENT_PROPERTY", 4);
            e = aVar5;
            f3319f = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f3319f.clone();
        }
    }

    public c(Object obj, EnumC3751l enumC3751l) {
        this.f3313a = obj;
        this.f3315f = enumC3751l;
    }
}
