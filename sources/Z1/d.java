package Z1;

import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements PagerGridLayoutManager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentDollyZoomProcess f10410a;

    public d(FragmentDollyZoomProcess fragmentDollyZoomProcess) {
        this.f10410a = fragmentDollyZoomProcess;
    }

    @Override // com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager.a
    public final void a(int i10) {
        this.f10410a.f14087y.setSelectedPage(i10);
    }
}
