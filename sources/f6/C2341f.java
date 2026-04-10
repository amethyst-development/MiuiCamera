package f6;

import com.xiaomi.gl.MIGL;

/* JADX INFO: renamed from: f6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2341f extends AbstractC2337b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Oe.b f22022g;

    public C2341f(int i10) {
        this.f22004a = i10;
        this.b = 1;
    }

    @Override // f6.AbstractC2337b
    public final int b() {
        Oe.b bVar = this.f22022g;
        return bVar != null ? bVar.b : this.f22004a;
    }

    @Override // f6.AbstractC2337b
    public final int c() {
        return 36197;
    }

    @Override // f6.AbstractC2337b
    public final boolean f(InterfaceC2342g interfaceC2342g) {
        return true;
    }

    @Override // f6.AbstractC2337b
    public final void h() {
        MIGL.glDeleteTexture(this.f22004a, "ExtTexture");
    }

    @Override // f6.l
    public final boolean isOpaque() {
        return true;
    }
}
