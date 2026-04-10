package e0;

import android.app.Activity;
import android.view.Display;
import androidx.fragment.app.Fragment;
import b1.InterfaceC1337a;
import e0.p;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21550a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.q3.run():void, Eg.E0.m(androidx.fragment.app.FragmentActivity, c1.l, int):k3.k, com.android.camera.Camera.Hj(c1.l, com.android.camera.module.loader.base.StartControl, A.L0):void, e0.p.g(java.util.concurrent.CopyOnWriteArrayList, java.util.ArrayList, int):int] */
    public /* synthetic */ n(int i10) {
        this.f21550a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f21550a) {
            case 0:
                return Integer.valueOf(((p.a) obj).f21560a);
            case 1:
                return (Fragment) ((List) obj).get(0);
            case 2:
                return X.e.a(((Integer) obj).intValue());
            case 3:
                return Integer.valueOf(((Display) obj).getDisplayId());
            default:
                return (InterfaceC1337a) ((Activity) obj);
        }
    }
}
