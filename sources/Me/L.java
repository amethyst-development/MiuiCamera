package Me;

import android.opengl.GLES20;

/* JADX INFO: loaded from: classes6.dex */
public final class L extends C0935b {
    @Override // Me.C0935b, Me.t
    public final De.d a() {
        return De.d.f1949c;
    }

    @Override // Me.C0935b
    public final void g(int i10, Ge.h hVar, int i11, int i12) {
        super.g(i10, hVar, i11, i12);
        GLES20.glUniform2f(this.f5399k, 0.0f, 1.0f / i12);
    }
}
