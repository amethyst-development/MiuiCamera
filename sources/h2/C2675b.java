package h2;

import V3.C0;
import V3.InterfaceC1065d0;
import V3.InterfaceC1075i0;
import V3.L;
import android.view.Display;
import com.android.camera.fragment.BaseFragmentPagerAdapter2;
import com.android.camera.ui.zoom.ZoomRatioToggleView;
import java.util.function.Function;

/* JADX INFO: renamed from: h2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2675b implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22305a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.fragment.g.accept(java.lang.Object):void, com.android.camera.fragment.manually.FragmentManually.showOrHideExtra(com.android.camera.data.data.c, int, boolean):void, com.android.camera.fragment.modeselector.FragmentModeSelector.We(int, int):boolean, com.android.camera.fragment.modeselector.FragmentModeSelector.p1():boolean, com.android.camera.fragment.modeselector.FragmentModeSelector.provideAnimateElement(int, java.util.List<io.reactivex.Completable>, int):void, com.xiaomi.microfilm.milive.mode.MiLiveModule.supportScreenOrientation(int):int, s0.f.f(android.app.Activity):int] */
    public /* synthetic */ C2675b(int i10) {
        this.f22305a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f22305a) {
            case 0:
                return ((L) obj).vd();
            case 1:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(7, 254));
            case 2:
                return ((BaseFragmentPagerAdapter2) obj).f13273a;
            case 3:
                return Boolean.valueOf(((Gc.d) obj).isShowing());
            case 4:
                return Boolean.valueOf(((C0) obj).ma());
            case 5:
                return Integer.valueOf(((Display) obj).getRotation());
            case 6:
                int i10 = ZoomRatioToggleView.f17109v0;
                return Boolean.valueOf(((a4.d) obj).isInteractive());
            default:
                return Boolean.valueOf(((InterfaceC1075i0) obj).o4());
        }
    }
}
