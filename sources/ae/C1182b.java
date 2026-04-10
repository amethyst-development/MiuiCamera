package ae;

import android.opengl.GLES20;
import androidx.work.Data;
import com.faceunity.pta_helper.gles.ProgramTexture2d;
import com.xiaomi.gl.MIGL;
import fd.C2589a;

/* JADX INFO: renamed from: ae.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1182b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Td.c f10844a;
    public ProgramTexture2d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f10845c;
    public int[] d;
    public C2589a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f10846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f10847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f10848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10850j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10851k;

    public final void a(int i10, int i11) {
        if (this.f10847g != null && (this.f10849i != i10 || this.f10850j != i11)) {
            b();
        }
        this.f10849i = i10;
        this.f10850j = i11;
        if (this.f10847g == null) {
            int i12 = this.f10851k;
            this.f10848h = new int[i12];
            this.f10846f = MIGL.glGenFramebuffers(i12, "FBOUtils");
            this.f10847g = MIGL.glGenTextures(i12, "FBOUtils");
            this.f10848h = MIGL.glGenRenderbuffers(i12, "FBOUtils");
            for (int i13 = 0; i13 < i12; i13++) {
                MIGL.glBindFramebuffer(this.f10846f[i13]);
                GLES20.glBindTexture(3553, this.f10847g[i13]);
                GLES20.glTexImage2D(3553, 0, 6408, i10, i11, 0, 6408, 5121, null);
                GLES20.glTexParameteri(3553, 10242, 33071);
                GLES20.glTexParameteri(3553, 10243, 33071);
                GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, 9729);
                GLES20.glTexParameteri(3553, 10241, 9729);
                GLES20.glBindRenderbuffer(36161, this.f10848h[i13]);
                GLES20.glRenderbufferStorage(36161, 33189, i10, i11);
                GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.f10847g[i13], 0);
                GLES20.glFramebufferRenderbuffer(36160, 36096, 36161, this.f10848h[i13]);
                GLES20.glBindTexture(3553, 0);
                GLES20.glBindRenderbuffer(36161, 0);
                MIGL.glBindFramebuffer(0);
            }
        }
    }

    public final void b() {
        int[] iArr = this.f10846f;
        if (iArr == null || this.f10847g == null || this.f10848h == null) {
            return;
        }
        MIGL.glDeleteFramebuffers(iArr, "FBOUtils");
        MIGL.glDeleteTextures(this.f10847g, "FBOUtils");
        MIGL.glDeleteRenderbuffers(this.f10848h, "FBOUtils");
        this.f10846f = null;
        this.f10847g = null;
        this.f10848h = null;
    }
}
