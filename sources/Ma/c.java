package Ma;

import Mf.f;
import V1.A;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends a {
    public static final int[] d = {12339, 4, 12352, 0, 12351, 13056, 13057, 13058, 13073, 2, 13074, 13075, 13079, 13081, 13066, 13067, 13082, 13084, 12344};
    public static final int[] e = {12339, 4, 12352, 0, 12351, 13056, 13057, 13059, 13073, 3, 13074, 13075, 13079, 13081, 13066, 13067, 13082, 13084, 12344};

    @Override // Ma.a
    public final EGLConfig b(int i10, int i11) {
        int i12 = i11 >= 3 ? 68 : 4;
        EGLConfig eGLConfigD = d(i12, d);
        return eGLConfigD == null ? d(i12, e) : eGLConfigD;
    }

    public final EGLConfig d(int i10, int[] iArr) {
        iArr[3] = i10;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.f5203a, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            Log.w("YuvEglCore", A.b(iArr[7], f.g(i10, "Unable to find YUV420. EGLConfig with renderableType = ", "order = ")), new Object[0]);
            return null;
        }
        int[] iArr2 = new int[1];
        EGL14.eglGetConfigAttrib(this.f5203a, eGLConfigArr[0], 12351, iArr2, 0);
        if (iArr2[0] == 13056) {
            Log.d("YuvEglCore", A.b(iArr[7], new StringBuilder("try config YUV420 successful with order = ")), new Object[0]);
            return eGLConfigArr[0];
        }
        StringBuilder sb2 = new StringBuilder("Unable to match EGL_YUV_BUFFER_EXT. Found: ");
        A.j(sb2, " with order = ", iArr2[0]);
        Log.w("YuvEglCore", A.b(iArr[7], sb2), new Object[0]);
        return null;
    }
}
