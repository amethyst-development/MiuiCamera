package fd;

import Q0.j;
import Td.b;
import Td.c;
import android.opengl.GLES20;
import com.android.camera.effect.renders.r;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import java.nio.Buffer;

/* JADX INFO: renamed from: fd.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2589a extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f22147a;
    public c b;

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public final void destroy() {
        if (this.f22147a != null) {
            Log.d("MimojiRender", "destroy: delete program ", new Object[0]);
            this.f22147a.c();
            this.f22147a = null;
            this.mProgram = 0;
        }
        c cVar = this.b;
        if (cVar != null) {
            cVar.c();
            this.b = null;
        }
        super.destroy();
    }

    @Override // com.android.camera.effect.renders.r, com.android.camera.effect.renders.n
    public final boolean draw(Q0.b bVar) {
        if (!isAttriSupported(bVar.f7951a)) {
            Log.w("MimojiRender", "unsupported target " + bVar.f7951a, new Object[0]);
            return false;
        }
        if (bVar.f7951a == 13) {
            j jVar = (j) bVar;
            if (jVar.f7965g) {
                int i10 = jVar.d;
                float[] fArr = jVar.e;
                float[] fArr2 = jVar.f7964f;
                c cVar = this.b;
                if (cVar != null) {
                    cVar.d(i10, fArr, fArr2);
                }
            } else {
                int i11 = jVar.d;
                float[] fArr3 = jVar.e;
                float[] fArr4 = jVar.f7964f;
                b bVar2 = this.f22147a;
                if (bVar2 != null) {
                    MIGL.checkGlError("draw start");
                    GLES20.glUseProgram(bVar2.f8792a);
                    MIGL.checkGlError("glUseProgram");
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, i11);
                    GLES20.glUniformMatrix4fv(bVar2.f8624c, 1, false, fArr4, 0);
                    MIGL.checkGlError("glUniformMatrix4fv");
                    GLES20.glUniformMatrix4fv(bVar2.d, 1, false, fArr3, 0);
                    MIGL.checkGlError("glUniformMatrix4fv");
                    GLES20.glEnableVertexAttribArray(bVar2.e);
                    MIGL.checkGlError("glEnableVertexAttribArray");
                    int i12 = bVar2.e;
                    Td.a aVar = (Td.a) bVar2.b;
                    GLES20.glVertexAttribPointer(i12, 2, 5126, false, 8, (Buffer) aVar.b);
                    MIGL.checkGlError("glVertexAttribPointer");
                    GLES20.glEnableVertexAttribArray(bVar2.f8625f);
                    MIGL.checkGlError("glEnableVertexAttribArray");
                    GLES20.glVertexAttribPointer(bVar2.f8625f, 2, 5126, false, 8, (Buffer) aVar.f8622a);
                    MIGL.checkGlError("glVertexAttribPointer");
                    GLES20.glDrawArrays(5, 0, aVar.f8623c);
                    MIGL.checkGlError("glDrawArrays");
                    GLES20.glDisableVertexAttribArray(bVar2.e);
                    GLES20.glDisableVertexAttribArray(bVar2.f8625f);
                    GLES20.glBindTexture(3553, 0);
                    GLES20.glUseProgram(0);
                }
            }
        }
        return true;
    }

    @Override // com.android.camera.effect.renders.r
    public final String getFragShaderString() {
        return null;
    }

    @Override // com.android.camera.effect.renders.r
    public final void initShader() {
        if (this.f22147a == null) {
            this.f22147a = new b("#version 310 es\nprecision mediump float;\nin vec2 vTextureCoord;\nout vec4 outColor;\nuniform sampler2D sTexture;\nvoid main() {\n    outColor = texture(sTexture, vTextureCoord);\n}\n");
        }
        if (this.b == null) {
            this.b = new c();
        }
        b bVar = this.f22147a;
        this.mProgram = bVar.f8792a;
        bVar.b();
    }

    @Override // com.android.camera.effect.renders.r
    public final void initSupportAttriList() {
        this.mAttriSupportedList.add(13);
    }

    @Override // com.android.camera.effect.renders.r
    public final void initVertexData() {
        Log.d("MimojiRender", "initVertexData: ", new Object[0]);
    }
}
