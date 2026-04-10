package T0;

import A.C0577j0;
import A.C0589l2;
import Tb.h;
import Xb.F;
import android.opengl.GLES20;
import ce.l;
import com.android.camera.log.Log;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.gl.MIGL;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import f6.C2336a;
import f6.InterfaceC2342g;
import f6.j;
import java.util.Locale;
import zd.e;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8498a = 1;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8499c;
    public Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(InterfaceC2342g interfaceC2342g, j jVar) {
        int[] iArr = new int[1];
        this.b = iArr;
        if (!jVar.e()) {
            jVar.i(interfaceC2342g);
        }
        int iGlGenFramebuffers = MIGL.glGenFramebuffers("FrameBuffer RawTexture");
        iArr[0] = iGlGenFramebuffers;
        MIGL.glBindFramebuffer(iGlGenFramebuffers);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, jVar.f22004a, 0);
        U0.b.a("FrameBuffer", "frame buffer init");
        MIGL.glBindFramebuffer(0);
        this.f8499c = jVar;
        this.d = interfaceC2342g;
        Locale locale = Locale.ENGLISH;
        int i10 = iArr[0];
        int i11 = jVar.f22004a;
        int i12 = jVar.f22005c;
        int i13 = jVar.d;
        long id2 = Thread.currentThread().getId();
        StringBuilder sbB = C0589l2.b(i10, i11, "init@1: fbo=", " tex=", " ");
        androidx.concurrent.futures.a.h(sbB, i12, CloudFilterItem.FILTER_TYPE_ALL, i13, " thread=");
        sbB.append(id2);
        Log.v("FrameBuffer", sbB.toString());
    }

    @Override // T0.d
    public int a() {
        return ((j) this.f8499c).f22004a;
    }

    @Override // T0.d
    public int b() {
        return ((int[]) this.b)[0];
    }

    public void c(e eVar) {
        C0577j0 c0577j0 = ((l) this.b).f11805j;
        if (c0577j0 != null) {
            zd.b bVar = zd.b.f30762c;
            String str = (String) this.f8499c;
            FragmentFu2Edit fragmentFu2Edit = (FragmentFu2Edit) c0577j0.b;
            fragmentFu2Edit.requireActivity().runOnUiThread(new F(fragmentFu2Edit, str, eVar, bVar));
        }
        ((h) this.d).invoke(eVar);
    }

    public void finalize() throws Throwable {
        switch (this.f8498a) {
            case 0:
                if (((InterfaceC2342g) this.d) != null) {
                    Locale locale = Locale.ENGLISH;
                    long id2 = Thread.currentThread().getId();
                    int[] iArr = (int[]) this.b;
                    Log.d("FrameBuffer", "delete fbo thread=" + id2 + " id=" + iArr[0], new Object[0]);
                    ((C2336a) ((InterfaceC2342g) this.d)).d(iArr[0]);
                    this.d = null;
                }
                break;
            default:
                super.finalize();
                break;
        }
    }

    @Override // T0.d
    public int getHeight() {
        return ((j) this.f8499c).d;
    }

    @Override // T0.d
    public int getWidth() {
        return ((j) this.f8499c).f22005c;
    }

    public b(l lVar, String str, h hVar) {
        this.b = lVar;
        this.f8499c = str;
        this.d = hVar;
    }
}
