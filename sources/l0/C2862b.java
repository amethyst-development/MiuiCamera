package l0;

import com.android.camera.jacoco.JacocoForceIgnore;
import o0.C3073a;
import o0.C3074b;
import p0.C3130a;

/* JADX INFO: renamed from: l0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2862b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3130a f23424a;

    /* JADX INFO: renamed from: l0.b$a */
    @JacocoForceIgnore
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C2862b f23425a;

        static {
            C2862b c2862b = new C2862b();
            C3130a c3130a = new C3130a();
            C3130a.C0376a c0376a = new C3130a.C0376a();
            c0376a.f27375a = new C3074b();
            c0376a.b = new C3073a();
            c3130a.f27374a = c0376a;
            c2862b.f23424a = c3130a;
            f23425a = c2862b;
        }
    }

    public static C3073a a() {
        return a.f23425a.f23424a.f27374a.b;
    }

    public static C3074b b() {
        return a.f23425a.f23424a.f27374a.f27375a;
    }
}
