package f7;

import android.view.View;
import com.github.penfeizhou.animation.FrameAnimationDrawable;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22042a = 1;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(View view) {
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22042a) {
            case 0:
                throw null;
            default:
                qh.c.b((View) this.b);
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public b(f fVar, FrameAnimationDrawable frameAnimationDrawable) {
        this.b = frameAnimationDrawable;
    }
}
