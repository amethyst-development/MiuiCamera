package Ge;

import androidx.annotation.NonNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0042a f3097a;
    public static final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f3098c;
    public static final f d;
    public static final g e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final h f3099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f3100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ a[] f3101h;

    /* JADX INFO: renamed from: Ge.a$a, reason: collision with other inner class name */
    public enum C0042a extends a {
        public C0042a() {
            super("SRGB", 0);
        }

        @Override // Ge.a
        public final int a() {
            return 12425;
        }

        @Override // Ge.a
        @NonNull
        public final String[] b() {
            return new String[]{"EGL_KHR_gl_colorspace"};
        }
    }

    public enum c extends a {
        public c() {
            super("DISPLAY_P3", 2);
        }

        @Override // Ge.a
        public final int a() {
            return 13155;
        }

        @Override // Ge.a
        @NonNull
        public final String[] b() {
            return new String[]{"EGL_KHR_gl_colorspace", "EGL_EXT_gl_colorspace_display_p3"};
        }
    }

    public enum e extends a {
        public e() {
            super("DISPLAY_P3_PASSTHROUGH", 4);
        }

        @Override // Ge.a
        public final int a() {
            return 13456;
        }

        @Override // Ge.a
        @NonNull
        public final String[] b() {
            return new String[]{"EGL_KHR_gl_colorspace", "EGL_EXT_gl_colorspace_display_p3_passthrough"};
        }
    }

    public enum f extends a {
        public f() {
            super("BT2020", 5);
        }

        @Override // Ge.a
        public final int a() {
            throw new UnsupportedOperationException("Undefined eglColorSpace: BT2020");
        }

        @Override // Ge.a
        @NonNull
        public final String[] b() {
            throw new UnsupportedOperationException("Undefined eglColorSpace: BT2020");
        }
    }

    public enum g extends a {
        public g() {
            super("BT2020_HLG", 6);
        }

        @Override // Ge.a
        public final int a() {
            return 13632;
        }

        @Override // Ge.a
        @NonNull
        public final String[] b() {
            return new String[]{"EGL_KHR_gl_colorspace", "EGL_EXT_gl_colorspace_bt2020_hlg"};
        }
    }

    public enum h extends a {
        public h() {
            super("BT2020_PQ", 7);
        }

        @Override // Ge.a
        public final int a() {
            return 13120;
        }

        @Override // Ge.a
        @NonNull
        public final String[] b() {
            return new String[]{"EGL_KHR_gl_colorspace", "EGL_EXT_gl_colorspace_bt2020_pq"};
        }
    }

    public enum i extends a {
        public i() {
            super("BT2020_LINEAR", 8);
        }

        @Override // Ge.a
        public final int a() {
            return 13119;
        }

        @Override // Ge.a
        @NonNull
        public final String[] b() {
            return new String[]{"EGL_KHR_gl_colorspace", "EGL_EXT_gl_colorspace_bt2020_linear"};
        }
    }

    static {
        C0042a c0042a = new C0042a();
        f3097a = c0042a;
        a aVar = new a() { // from class: Ge.a.b
            @Override // Ge.a
            public final int a() {
                return 12426;
            }

            @Override // Ge.a
            @NonNull
            public final String[] b() {
                return new String[]{"EGL_KHR_gl_colorspace"};
            }
        };
        c cVar = new c();
        b = cVar;
        a aVar2 = new a() { // from class: Ge.a.d
            @Override // Ge.a
            public final int a() {
                return 13154;
            }

            @Override // Ge.a
            @NonNull
            public final String[] b() {
                return new String[]{"EGL_KHR_gl_colorspace", "EGL_EXT_gl_colorspace_display_p3_linear"};
            }
        };
        e eVar = new e();
        f3098c = eVar;
        f fVar = new f();
        d = fVar;
        g gVar = new g();
        e = gVar;
        h hVar = new h();
        f3099f = hVar;
        i iVar = new i();
        f3100g = iVar;
        f3101h = new a[]{c0042a, aVar, cVar, aVar2, eVar, fVar, gVar, hVar, iVar};
    }

    public a() {
        throw null;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f3101h.clone();
    }

    public abstract int a();

    @NonNull
    public abstract String[] b();

    public static class j {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final j f3102c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final a f3103a;

        @NonNull
        public final a b;

        static {
            C0042a c0042a = a.f3097a;
            f3102c = new j(c0042a, c0042a);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public j(@NonNull a aVar, @NonNull a aVar2) {
            this.f3103a = aVar;
            this.b = aVar2;
        }

        @NonNull
        public final String toString() {
            return "ColorSpace.Description(tex: " + this.f3103a + ", dpy: " + this.b + ")";
        }

        public j(int i10, int i11) {
            this.f3103a = a.values()[i10];
            this.b = a.values()[i11];
        }
    }
}
