package L0;

import M0.f;
import V3.InterfaceC1061b0;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import b1.InterfaceC1337a;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4528a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.q3.run():void, L0.X.f():boolean, L0.d0.a(float[], L0.A):void, p3.s.a.onAnimationEnd(android.animation.Animator):void] */
    public /* synthetic */ W(int i10) {
        this.f4528a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4528a) {
            case 0:
                return ((InterfaceC0915g) obj).q() == A.MINI;
            case 1:
                return ((f.a) obj).f5073a == A.PATCH_0;
            case 2:
                return ((List) obj).size() > 1;
            case 3:
                return ((Fragment) obj) instanceof InterfaceC1061b0;
            default:
                return ((Activity) obj) instanceof InterfaceC1337a;
        }
    }
}
