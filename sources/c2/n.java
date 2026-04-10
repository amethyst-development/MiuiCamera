package c2;

import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements PagerGridLayoutManager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentTimeBackflowProcess f11648a;

    public n(FragmentTimeBackflowProcess fragmentTimeBackflowProcess) {
        this.f11648a = fragmentTimeBackflowProcess;
    }

    @Override // com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager.a
    public final void a(int i10) {
        this.f11648a.f14244c0.setSelectedPage(i10);
    }
}
