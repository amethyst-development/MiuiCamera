package vi;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29665a;
    public final /* synthetic */ k b;

    public p(k kVar, int i10) {
        this.b = kVar;
        this.f29665a = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
        super.onScrollStateChanged(recyclerView, i10);
        if (i10 == 0) {
            k kVar = this.b;
            kVar.f29643i = this.f29665a;
            RecyclerView recyclerView2 = kVar.e;
            if (recyclerView2 != null) {
                kVar.f29640f = recyclerView2.getItemAnimator();
                kVar.e.setItemAnimator(null);
            }
            kVar.notifyItemChanged(kVar.f29643i);
            recyclerView.removeOnScrollListener(this);
        }
    }
}
