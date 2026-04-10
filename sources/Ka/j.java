package Ka;

import L0.A;
import L0.InterfaceC0915g;
import V3.InterfaceC1065d0;
import com.android.camera.fragment.BasePanelFragment;
import java.lang.ref.WeakReference;
import java.util.function.Predicate;
import q3.b;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4301a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f4301a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4301a) {
            case 0:
                return ((De.f) obj).f1978a.equals((String) this.b);
            case 1:
                return ((M0.i) obj).f5080c == ((M0.h) this.b);
            case 2:
                return ((InterfaceC0915g) obj).o() == ((A) this.b);
            case 3:
                return BasePanelFragment.lambda$needsContainerShowAnimation$6((InterfaceC1065d0) this.b, (Integer) obj);
            default:
                return ((WeakReference) obj).get() == ((b.a) this.b);
        }
    }
}
