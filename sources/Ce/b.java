package Ce;

import A.C0589l2;
import Ge.i;
import android.util.Size;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.gl.MIGL;
import com.xiaomi.gl.MIGLUtil;
import com.xiaomi.renderengine.log.LogRE;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1718a;
    public final int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f1719c;
    public final Size d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(int i10, int i11) {
        int[] iArr = new int[1];
        this.b = iArr;
        int[] iArr2 = new int[1];
        this.f1719c = iArr2;
        this.f1718a = true;
        this.d = new Size(i10, i11);
        if (!i.c(i10, i11, iArr2, iArr)) {
            i.c(i10, i11, iArr2, iArr);
        }
        Locale locale = Locale.ENGLISH;
        int i12 = iArr2[0];
        int i13 = iArr[0];
        long id2 = Thread.currentThread().getId();
        StringBuilder sbB = C0589l2.b(i12, i13, "New FrameBuffer: fbo=", " tex=", " ");
        androidx.concurrent.futures.a.h(sbB, i10, CloudFilterItem.FILTER_TYPE_ALL, i11, " tid=");
        sbB.append(id2);
        LogRE.v("FrameBuffer", sbB.toString());
    }

    public int a() {
        return this.f1719c[0];
    }

    public int b() {
        return this.d.getHeight();
    }

    public int c() {
        return this.b[0];
    }

    public int d() {
        return this.d.getWidth();
    }

    public void e() {
        if (this.f1718a) {
            Locale locale = Locale.ENGLISH;
            int[] iArr = this.f1719c;
            int i10 = iArr[0];
            int[] iArr2 = this.b;
            int i11 = iArr2[0];
            int iD = d();
            int iB = b();
            long id2 = Thread.currentThread().getId();
            StringBuilder sbB = C0589l2.b(i10, i11, "Release FrameBuffer: fbo=", " tex=", " ");
            androidx.concurrent.futures.a.h(sbB, iD, CloudFilterItem.FILTER_TYPE_ALL, iB, " tid=");
            sbB.append(id2);
            LogRE.v("FrameBuffer", sbB.toString());
            MIGL.glDeleteFramebuffers(iArr, "FrameBuffer");
            MIGL.glDeleteTextures(iArr2, "FrameBuffer");
            MIGLUtil.resetArray(iArr, iArr2);
        }
    }

    public b() {
        this.b = new int[1];
        this.f1719c = new int[1];
        this.d = null;
    }
}
