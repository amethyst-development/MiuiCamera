package A3;

import android.view.MotionEvent;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f460a;
    public final /* synthetic */ MotionEvent b;

    public /* synthetic */ E1(MotionEvent motionEvent, int i10) {
        this.f460a = i10;
        this.b = motionEvent;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f460a) {
            case 0:
                return Boolean.valueOf(((V3.J) obj).V1(this.b));
            default:
                return Boolean.valueOf(((a4.b) obj).J6(this.b));
        }
    }
}
