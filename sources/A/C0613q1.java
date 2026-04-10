package A;

import V3.InterfaceC1104x0;
import android.view.MotionEvent;
import com.android.camera.Camera;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* JADX INFO: renamed from: A.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0613q1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f368a;
    public final /* synthetic */ MotionEvent b;

    public /* synthetic */ C0613q1(MotionEvent motionEvent, int i10) {
        this.f368a = i10;
        this.b = motionEvent;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        MotionEvent motionEvent = this.b;
        switch (this.f368a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                return Boolean.valueOf(((InterfaceC1104x0) obj).onGenericMotionEvent(motionEvent));
            case 1:
                return Boolean.valueOf(((V3.J) obj).P1(motionEvent));
            default:
                ((a4.b) obj).D6(motionEvent);
                return Boolean.TRUE;
        }
    }
}
