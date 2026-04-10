package Lc;

import android.media.MediaPlayer;
import com.android.camera.ui.TextureVideoView;
import com.xiaomi.microfilm.ui.MicroFilmGalleryAdapter;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4945a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4946c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ d(TextureVideoView textureVideoView, MediaPlayer mediaPlayer, int i10) {
        this.f4946c = textureVideoView;
        this.b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4945a) {
            case 0:
                ((MicroFilmGalleryAdapter) this.f4946c).notifyItemChanged(this.b, Boolean.FALSE);
                break;
            default:
                TextureVideoView.d dVar = ((TextureVideoView) this.f4946c).f16649k;
                if (dVar != null) {
                    dVar.f(this.b);
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ d(MicroFilmGalleryAdapter microFilmGalleryAdapter, int i10) {
        this.f4946c = microFilmGalleryAdapter;
        this.b = i10;
    }
}
