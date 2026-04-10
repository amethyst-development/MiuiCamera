package f6;

import com.xiaomi.gl.MIGL;

/* JADX INFO: renamed from: f6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2337b implements l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadLocal<Object> f22003f = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22004a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22005c;
    public int d;
    public InterfaceC2342g e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC2337b(int i10) {
        this.f22005c = -1;
        this.d = -1;
        this.e = null;
        this.f22004a = 0;
        this.b = 0;
    }

    public int a() {
        return this.d;
    }

    public int b() {
        return this.f22004a;
    }

    public abstract int c();

    public int d() {
        return this.f22005c;
    }

    public final boolean e() {
        return this.b == 1;
    }

    public abstract boolean f(InterfaceC2342g interfaceC2342g);

    public final void finalize() {
        ThreadLocal<Object> threadLocal = f22003f;
        threadLocal.set(AbstractC2337b.class);
        g();
        threadLocal.set(null);
    }

    public void g() {
        InterfaceC2342g interfaceC2342g = this.e;
        if (interfaceC2342g != null && e()) {
            C2336a c2336a = (C2336a) interfaceC2342g;
            synchronized (c2336a.d) {
                try {
                    if (e()) {
                        c2336a.d.a(b());
                    }
                } finally {
                }
            }
            this.b = 0;
        }
        this.e = null;
    }

    public void h() {
        MIGL.glDeleteTexture(this.f22004a, "BasicTexture");
    }

    public AbstractC2337b() {
        this(0);
    }
}
