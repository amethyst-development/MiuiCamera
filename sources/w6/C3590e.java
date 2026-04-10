package w6;

import A.Q;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import w6.C3586a;

/* JADX INFO: renamed from: w6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3590e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3586a f29844c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f29843a = new HashMap();
    public final CopyOnWriteArraySet b = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet d = new CopyOnWriteArraySet();
    public boolean e = true;

    public C3590e(C3586a c3586a) {
        this.f29844c = c3586a;
        c3586a.b = this;
    }

    public final void a(String str) {
        C3587b c3587b = (C3587b) this.f29843a.get(str);
        if (c3587b == null) {
            throw new IllegalArgumentException(Q.e("springId ", str, " does not reference a registered spring"));
        }
        this.b.add(c3587b);
        if (this.e) {
            this.e = false;
            C3586a c3586a = this.f29844c;
            if (c3586a.e) {
                return;
            }
            c3586a.e = true;
            c3586a.f29830f = SystemClock.uptimeMillis();
            C3586a.ChoreographerFrameCallbackC0435a choreographerFrameCallbackC0435a = c3586a.d;
            Choreographer choreographer = c3586a.f29829c;
            choreographer.removeFrameCallback(choreographerFrameCallbackC0435a);
            choreographer.postFrameCallback(choreographerFrameCallbackC0435a);
        }
    }
}
