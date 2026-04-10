package s2;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.fragment.music.FragmentLiveMusicPager;
import com.android.camera.fragment.music.MusicAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f28138a;
    public final /* synthetic */ CommonRecyclerViewHolder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MusicAdapter f28139c;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public g(MusicAdapter musicAdapter, ImageView imageView, CommonRecyclerViewHolder commonRecyclerViewHolder, ProgressBar progressBar) {
        this.f28139c = musicAdapter;
        this.f28138a = imageView;
        this.b = commonRecyclerViewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int bindingAdapterPosition;
        Hd.c cVar = this.f28139c.f14500f;
        if (cVar == null || (bindingAdapterPosition = this.b.getBindingAdapterPosition()) == -1) {
            return;
        }
        f fVar = (f) ((List) cVar.f3500a).get(bindingAdapterPosition);
        FragmentLiveMusicPager fragmentLiveMusicPager = (FragmentLiveMusicPager) cVar.b;
        fragmentLiveMusicPager.f14491p = fVar;
        if (fragmentLiveMusicPager.d != null) {
            fragmentLiveMusicPager.Ma(fVar);
        }
        ImageView imageView = fragmentLiveMusicPager.d;
        ImageView imageView2 = this.f28138a;
        if (!imageView2.equals(imageView)) {
            fragmentLiveMusicPager.d = imageView2;
        }
        fragmentLiveMusicPager.Db(fragmentLiveMusicPager.f14491p);
    }
}
