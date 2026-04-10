package he;

import A.C0594m2;
import A.N;
import A.N2;
import com.android.camera.log.Log;
import com.xiaomi.ocr.sdk.imgprocess.DocumentProcessJNI;

/* JADX INFO: renamed from: he.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2702a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f22483a;
    public final Object b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: he.a$a, reason: collision with other inner class name */
    public static final class EnumC0309a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final EnumC0309a f22484a;
        public static final /* synthetic */ EnumC0309a[] b;

        static {
            EnumC0309a enumC0309a = new EnumC0309a("RAW", 0);
            f22484a = enumC0309a;
            b = new EnumC0309a[]{enumC0309a, new EnumC0309a("COLOR", 1), new EnumC0309a("BIN", 2), new EnumC0309a("GRAY", 3), new EnumC0309a("FILTER_ID_CARD", 4), new EnumC0309a("DEMOIRE", 5)};
        }

        public EnumC0309a() {
            throw null;
        }

        public static EnumC0309a valueOf(String str) {
            return (EnumC0309a) Enum.valueOf(EnumC0309a.class, str);
        }

        public static EnumC0309a[] values() {
            return (EnumC0309a[]) b.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: he.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f22485a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ b[] f22486c;

        static {
            b bVar = new b("QUAD_NOSHOW", 0);
            f22485a = bVar;
            b bVar2 = new b("QUAD_KEEP", 1);
            b bVar3 = new b("QUAD_UPDATE", 2);
            b = bVar3;
            f22486c = new b[]{bVar, bVar2, bVar3};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f22486c.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: he.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f22487a;
        public static final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f22488c;
        public static final c d;
        public static final /* synthetic */ c[] e;

        static {
            c cVar = new c("ROTATE_0", 0);
            f22487a = cVar;
            c cVar2 = new c("ROTATE_90", 1);
            b = cVar2;
            c cVar3 = new c("ROTATE_180", 2);
            f22488c = cVar3;
            c cVar4 = new c("ROTATE_270", 3);
            d = cVar4;
            e = new c[]{cVar, cVar2, cVar3, cVar4};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) e.clone();
        }
    }

    public C2702a(String str) {
        Object obj = new Object();
        this.b = obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d("DocumentProcess", N2.g("cachePath:", str), new Object[0]);
        synchronized (obj) {
            this.f22483a = DocumentProcessJNI.nativeInit(str, null);
        }
        Log.d("DocumentProcess", C0594m2.d(jCurrentTimeMillis, N.i("cachePath:", str, ", init time:")), new Object[0]);
    }

    public final void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.b) {
            DocumentProcessJNI.nativeRelease(this.f22483a);
            this.f22483a = 0L;
        }
        Log.d("DocumentProcess", C0594m2.d(jCurrentTimeMillis, new StringBuilder("release time:")), new Object[0]);
    }
}
