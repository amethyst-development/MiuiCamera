package s2;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.android.camera.fragment.music.FragmentLiveMusicCut;

/* JADX INFO: renamed from: s2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3302a extends LinearLayoutManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentLiveMusicCut f28125a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3302a(FragmentLiveMusicCut fragmentLiveMusicCut, Context context) {
        super(context, 0, false);
        this.f28125a = fragmentLiveMusicCut;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return this.f28125a.f14469i.e > 1.0f;
    }
}
