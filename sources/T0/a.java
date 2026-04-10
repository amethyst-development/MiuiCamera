package T0;

import android.opengl.GLES20;
import com.android.camera.log.Log;
import f6.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f8497a;
    public c b;

    public static boolean a(c cVar) {
        if (cVar != null && GLES20.glIsFramebuffer(cVar.f8500a[0]) && GLES20.glIsTexture(cVar.b.f22004a)) {
            return true;
        }
        Log.w("DoubleBuffer", "checkBuffer buffer not work", new Object[0]);
        return false;
    }

    public final c b(int i10) {
        if (!a(this.b)) {
            this.b.d();
            j jVar = this.f8497a.b;
            this.b = new c(null, jVar.f22005c, jVar.d, i10);
        }
        return this.b;
    }
}
