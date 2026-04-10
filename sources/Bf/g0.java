package Bf;

import com.google.android.gms.common.internal.ImagesContract;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ye.c f1216a;

    public static final class a extends h0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f1217c = new a("inherited", false);
    }

    public static final class b extends h0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f1218c = new b("internal", false);
    }

    public static final class c extends h0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f1219c = new c("invisible_fake", false);
    }

    public static final class d extends h0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final d f1220c = new d(ImagesContract.LOCAL, false);
    }

    public static final class e extends h0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f1221c = new e("private", false);
    }

    public static final class f extends h0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final f f1222c = new f("private_to_this", false);

        @Override // Bf.h0
        public final String b() {
            return "private/*private to this*/";
        }
    }

    public static final class g extends h0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g f1223c = new g("protected", true);
    }

    public static final class h extends h0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final h f1224c = new h("public", true);
    }

    public static final class i extends h0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final i f1225c = new i("unknown", false);
    }

    static {
        Ye.c cVar = new Ye.c();
        cVar.put(f.f1222c, 0);
        cVar.put(e.f1221c, 0);
        cVar.put(b.f1218c, 1);
        cVar.put(g.f1223c, 1);
        cVar.put(h.f1224c, 2);
        f1216a = cVar.d();
    }
}
