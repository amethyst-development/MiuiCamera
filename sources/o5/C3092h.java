package o5;

import Be.n;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.ui.d0;
import com.xiaomi.microfilm.vlog.vv.s;
import java.util.Iterator;

/* JADX INFO: renamed from: o5.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@JacocoIgnore(ignore = false, key = "isSupportRenderEngineV2", type = 0)
public final class C3092h implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3090f f27143a;

    public C3092h(C3090f c3090f) {
        this.f27143a = c3090f;
    }

    @Override // Be.n
    public final void z() {
        synchronized (this.f27143a.f27133q) {
            try {
                Iterator it = this.f27143a.f27139w.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).z();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C3090f c3090f = this.f27143a;
        c3090f.getClass();
        c3090f.t(new s(c3090f, 7));
        d0 d0VarQ = this.f27143a.q();
        if (d0VarQ != null) {
            d0VarQ.onRenderRequested();
        }
    }
}
