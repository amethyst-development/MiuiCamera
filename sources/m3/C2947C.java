package m3;

import com.android.camera.litegallery.RecyclerBaseItemHolder;
import com.android.camera.litegallery.RecyclerVideo2ItemHolder;
import com.android.camera.log.Log;
import com.android.camera.ui.TextureVideoView;

/* JADX INFO: renamed from: m3.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2947C extends TextureVideoView.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerVideo2ItemHolder f24020a;

    public C2947C(RecyclerVideo2ItemHolder recyclerVideo2ItemHolder) {
        this.f24020a = recyclerVideo2ItemHolder;
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void a(int i10, int i11) {
        if (i10 == 3) {
            int i12 = RecyclerVideo2ItemHolder.f15522o;
            RecyclerVideo2ItemHolder recyclerVideo2ItemHolder = this.f24020a;
            recyclerVideo2ItemHolder.getClass();
            Log.d(RecyclerBaseItemHolder.d, "onPlayerStateReady", new Object[0]);
            recyclerVideo2ItemHolder.f15525h.setVisibility(4);
            recyclerVideo2ItemHolder.f15524g.setVisibility(4);
            recyclerVideo2ItemHolder.f15526i.setVisibility(0);
            recyclerVideo2ItemHolder.f15527j.setVisibility(0);
            recyclerVideo2ItemHolder.f15528k.setVisibility(0);
        }
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void g() {
        int i10 = RecyclerVideo2ItemHolder.f15522o;
        this.f24020a.f();
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void onError(int i10, int i11) {
        int i12 = RecyclerVideo2ItemHolder.f15522o;
        this.f24020a.f();
    }
}
