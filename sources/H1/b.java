package H1;

import S3.g;
import V3.L;
import android.view.MotionEvent;
import p2.C3132a;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends C3132a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3259a;

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        if (this.f3259a) {
            L l8 = (L) g.a.f8386a.c(L.class);
            if (l8 != null) {
                l8.J1(motionEvent2);
            }
            this.f3259a = false;
        }
        return super.onFling(motionEvent, motionEvent2, f10, f11);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
        if (!this.f3259a) {
            c.a();
            this.f3259a = true;
            return true;
        }
        L l8 = (L) g.a.f8386a.c(L.class);
        if (l8 != null) {
            l8.J1(motionEvent2);
        }
        return super.onScroll(motionEvent, motionEvent2, f10, f10);
    }
}
