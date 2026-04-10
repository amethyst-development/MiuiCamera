package T0;

import A.C0589l2;
import A.C0644w3;
import android.opengl.GLES20;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import f6.C2336a;
import f6.InterfaceC2342g;
import f6.j;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f8500a;
    public j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC2342g f8501c;

    public c(InterfaceC2342g interfaceC2342g, int i10, int i11, int i12) {
        int[] iArr = new int[1];
        this.f8500a = iArr;
        j jVar = new j(i10, i11);
        this.b = jVar;
        jVar.i(interfaceC2342g);
        int i13 = this.b.f22004a;
        if (!GLES20.glIsTexture(i13)) {
            Log.e("FrameBuffer", C0644w3.i("texture is not available, id:", i13), new Object[0]);
        }
        int iGlGenFramebuffers = MIGL.glGenFramebuffers("FrameBuffer");
        iArr[0] = iGlGenFramebuffers;
        MIGL.glBindFramebuffer(iGlGenFramebuffers);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i13, 0);
        U0.b.a("FrameBuffer", "frame buffer init");
        MIGL.glBindFramebuffer(i12);
        this.f8501c = interfaceC2342g;
        Locale locale = Locale.ENGLISH;
        int i14 = iArr[0];
        long id2 = Thread.currentThread().getId();
        StringBuilder sbB = C0589l2.b(i14, i13, "init@2: fbo=", " tex=", " ");
        androidx.concurrent.futures.a.h(sbB, i10, CloudFilterItem.FILTER_TYPE_ALL, i11, " thread=");
        sbB.append(id2);
        Log.v("FrameBuffer", sbB.toString());
    }

    @Override // T0.d
    public final int a() {
        return this.b.f22004a;
    }

    @Override // T0.d
    public final int b() {
        return this.f8500a[0];
    }

    public final void c() {
        if (this.f8501c != null) {
            Locale locale = Locale.ENGLISH;
            long id2 = Thread.currentThread().getId();
            int[] iArr = this.f8500a;
            Log.d("FrameBuffer", "delete framebuffer thread=" + id2 + " id=" + iArr[0], new Object[0]);
            ((C2336a) this.f8501c).d(iArr[0]);
            this.f8501c = null;
        }
        j jVar = this.b;
        if (jVar != null) {
            jVar.g();
        }
    }

    public final void d() {
        this.f8501c = null;
        int[] iArr = this.f8500a;
        MIGL.glDeleteFramebuffers(iArr, "FrameBuffer");
        MIGLUtil.resetArray(iArr);
        j jVar = this.b;
        if (jVar.e()) {
            MIGL.glDeleteTexture(jVar.b(), "BasicTexture");
            jVar.b = 0;
        }
        jVar.e = null;
        this.b = null;
    }

    public final void finalize() {
        if (this.f8501c != null) {
            Locale locale = Locale.ENGLISH;
            long id2 = Thread.currentThread().getId();
            int[] iArr = this.f8500a;
            Log.d("FrameBuffer", "delete fbo thread=" + id2 + " id=" + iArr[0], new Object[0]);
            ((C2336a) this.f8501c).d(iArr[0]);
            this.f8501c = null;
        }
    }

    @Override // T0.d
    public final int getHeight() {
        return this.b.d;
    }

    @Override // T0.d
    public final int getWidth() {
        return this.b.f22005c;
    }
}
