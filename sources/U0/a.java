package U0;

import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f8727a;
    public ByteBuffer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f8728c;
    public final float[] d;

    public a() {
        byte[] bArr = {-1, 1, -1, -1, 1, 1, 1, -1};
        float[] fArr = new float[16];
        this.f8728c = fArr;
        float[] fArr2 = new float[16];
        this.d = fArr2;
        if (this.f8727a != null) {
            this.f8727a = null;
        }
        c cVar = new c();
        this.f8727a = cVar;
        cVar.a("#version 310 es\nprecision mediump float;\nuniform sampler2D sTexture;\nin vec2 vTextureCoord;\nout vec4 outColor;\nvoid main() {\nvec2 texCoord = vTextureCoord;\ntexCoord.y = 1.0 - texCoord.y;\nvec4 ret =  texture(sTexture, texCoord);\noutColor = ret;\n}");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(8);
        this.b = byteBufferAllocateDirect;
        byteBufferAllocateDirect.put(bArr).position(0);
        Matrix.setRotateM(fArr, 0, 0.0f, 0.0f, 0.0f, 1.0f);
        Matrix.setIdentityM(fArr2, 0);
    }

    public final void a(int i10) {
        GLES20.glUseProgram(this.f8727a.f8730a);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, i10);
        int iB = this.f8727a.b("uOrientationM");
        int iB2 = this.f8727a.b("uTransformM");
        GLES20.glUniformMatrix4fv(iB, 1, false, this.f8728c, 0);
        GLES20.glUniformMatrix4fv(iB2, 1, false, this.d, 0);
        int iB3 = this.f8727a.b("aPosition");
        GLES20.glVertexAttribPointer(iB3, 2, 5120, false, 0, (Buffer) this.b);
        GLES20.glEnableVertexAttribArray(iB3);
        GLES20.glDrawArrays(5, 0, 4);
        this.f8727a.getClass();
        GLES20.glUseProgram(0);
    }

    public final void b() {
        this.f8727a = null;
        this.b = null;
    }
}
