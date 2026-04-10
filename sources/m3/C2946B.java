package m3;

import com.android.camera.litegallery.RecyclerImage2ItemHolder;
import com.android.camera.ui.TextureVideoView;

/* JADX INFO: renamed from: m3.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2946B extends TextureVideoView.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerImage2ItemHolder f24019a;

    public C2946B(RecyclerImage2ItemHolder recyclerImage2ItemHolder) {
        this.f24019a = recyclerImage2ItemHolder;
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void a(int i10, int i11) {
        if (i10 == 3) {
            this.f24019a.f15517g.setVisibility(4);
        }
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void g() {
        int i10 = RecyclerImage2ItemHolder.f15515j;
        this.f24019a.f();
    }

    @Override // com.android.camera.ui.TextureVideoView.c, com.android.camera.ui.TextureVideoView.d
    public final void onError(int i10, int i11) {
    }
}
