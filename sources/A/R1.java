package A;

import L0.InterfaceC0915g;
import android.app.Activity;
import com.android.camera.Camera;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class R1 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f143a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f143a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                return ((Activity) obj) instanceof Camera;
            default:
                return ((InterfaceC0915g) obj).q() == L0.A.MINI;
        }
    }
}
