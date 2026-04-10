package Ha;

import android.graphics.Rect;
import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FloatBuffer f3332f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f3333a;
    public final FloatBuffer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3334c;
    public final int d;
    public h e;

    static {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        floatBufferAsFloatBuffer.position(0);
        f3332f = floatBufferAsFloatBuffer;
    }

    public b(h hVar, int i10, int i11) {
        float[] fArr = new float[8];
        this.f3333a = fArr;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(32);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        this.b = floatBufferAsFloatBuffer;
        this.e = hVar;
        this.f3334c = i10;
        this.d = i11;
    }

    public final void a(int i10, float[] fArr, Rect rect) {
        float f10 = rect.left;
        float f11 = this.f3334c;
        float f12 = f10 / f11;
        float[] fArr2 = this.f3333a;
        fArr2[0] = f12;
        float f13 = rect.bottom;
        float f14 = this.d;
        float f15 = 1.0f - (f13 / f14);
        fArr2[1] = f15;
        float f16 = rect.right / f11;
        fArr2[2] = f16;
        fArr2[3] = f15;
        fArr2[4] = f12;
        float f17 = 1.0f - (rect.top / f14);
        fArr2[5] = f17;
        fArr2[6] = f16;
        fArr2[7] = f17;
        FloatBuffer floatBuffer = this.b;
        floatBuffer.put(fArr2);
        floatBuffer.position(0);
        h hVar = this.e;
        float[] fArr3 = h.f3390g;
        hVar.getClass();
        h.a("draw start");
        GLES20.glUseProgram(hVar.f3392a);
        h.a("glUseProgram");
        GLES20.glActiveTexture(33984);
        int i11 = hVar.f3394f;
        GLES20.glBindTexture(i11, i10);
        GLES20.glUniformMatrix4fv(hVar.b, 1, false, fArr3, 0);
        h.a("glUniformMatrix4fv");
        GLES20.glUniformMatrix4fv(hVar.f3393c, 1, false, fArr, 0);
        h.a("glUniformMatrix4fv");
        int i12 = hVar.d;
        GLES20.glEnableVertexAttribArray(i12);
        h.a("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(hVar.d, 2, 5126, false, 8, (Buffer) f3332f);
        h.a("glVertexAttribPointer");
        int i13 = hVar.e;
        GLES20.glEnableVertexAttribArray(i13);
        h.a("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(hVar.e, 2, 5126, false, 8, (Buffer) this.b);
        h.a("glVertexAttribPointer");
        GLES20.glDrawArrays(5, 0, 4);
        h.a("glDrawArrays");
        GLES20.glDisableVertexAttribArray(i12);
        GLES20.glDisableVertexAttribArray(i13);
        GLES20.glBindTexture(i11, 0);
        GLES20.glUseProgram(0);
    }
}
