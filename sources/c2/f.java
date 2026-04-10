package c2;

import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements PagerGridLayoutManager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentFilmDreamProcess f11639a;

    public f(FragmentFilmDreamProcess fragmentFilmDreamProcess) {
        this.f11639a = fragmentFilmDreamProcess;
    }

    @Override // com.xiaomi.microfilm.vlog.vv.page.PagerGridLayoutManager.a
    public final void a(int i10) {
        this.f11639a.f14187e0.setSelectedPage(i10);
    }
}
