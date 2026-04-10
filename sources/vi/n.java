package vi;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final class n implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f29660a;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            n.this.f29660a.h();
        }
    }

    public n(k kVar) {
        this.f29660a = kVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && action != 2 && action != 3) {
            return false;
        }
        k kVar = this.f29660a;
        if (kVar.f29644j == null || kVar.f29645k) {
            return false;
        }
        kVar.f29645k = true;
        view.post(new a());
        return true;
    }
}
