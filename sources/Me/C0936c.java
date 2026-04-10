package Me;

import android.opengl.GLES20;

/* JADX INFO: renamed from: Me.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0936c extends AbstractC0940g {
    @Override // Me.t
    public final De.d a() {
        return De.d.f1963n;
    }

    @Override // Me.AbstractC0940g
    public final void g(int i10, Ge.h hVar) {
        super.g(i10, hVar);
        GLES20.glUniform1i(this.f5464q, this.f5443G.d ? 1 : 0);
        GLES20.glUniform1i(this.f5465r, 0);
    }
}
