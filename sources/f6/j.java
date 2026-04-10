package f6;

import android.opengl.GLES20;
import androidx.work.Data;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends AbstractC2337b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22025g = true;

    public j(int i10, int i11) {
        this.f22005c = i10;
        this.d = i11;
    }

    @Override // f6.AbstractC2337b
    public final int c() {
        return 3553;
    }

    @Override // f6.AbstractC2337b
    public final boolean f(InterfaceC2342g interfaceC2342g) {
        if (e()) {
            return true;
        }
        Log.w("RawTexture", "lost the content due to context change", new Object[0]);
        return false;
    }

    public final void i(InterfaceC2342g interfaceC2342g) {
        int iGlGenTextures = MIGL.glGenTextures("RawTexture");
        GLES20.glBindTexture(3553, iGlGenTextures);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexImage2D(3553, 0, 6408, this.f22005c, this.d, 0, 6408, 5121, null);
        Log.v("RawTexture", "prepare textureSize=" + this.f22005c + "x" + this.d + " id=" + iGlGenTextures);
        this.f22004a = iGlGenTextures;
        this.b = 1;
        this.e = interfaceC2342g;
    }

    @Override // f6.l
    public final boolean isOpaque() {
        return this.f22025g;
    }
}
