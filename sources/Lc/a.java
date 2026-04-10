package Lc;

import A.X;
import Qc.w;
import Tb.i;
import android.graphics.Bitmap;
import com.android.camera.R;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.android.camera.log.Log;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import com.xiaomi.microfilm.ui.FragmentMicroFilm;
import com.xiaomi.milive.data.MusicItem;
import com.xiaomi.milive.music.FragmentMusicLocal;
import com.xiaomi.milive.music.LiveMasterMusicAdapter;
import com.xiaomi.milive.ui.FragmentLiveMasterProcess;
import io.reactivex.functions.Consumer;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4940a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f4940a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        switch (this.f4940a) {
            case 0:
                Log.e(((FragmentMicroFilm) this.b).TAG, X.j((Throwable) obj, new StringBuilder("initResource: ")), new Object[0]);
                break;
            case 1:
                List<MusicItem> list = (List) obj;
                FragmentMusicLocal fragmentMusicLocal = (FragmentMusicLocal) this.b;
                fragmentMusicLocal.getClass();
                if (!list.isEmpty()) {
                    fragmentMusicLocal.d.setVisibility(0);
                    fragmentMusicLocal.b.setVisibility(8);
                    MusicItem musicItemA = w.a();
                    if (list.contains(musicItemA)) {
                        fragmentMusicLocal.d.scrollToPosition(list.indexOf(musicItemA));
                    }
                    LiveMasterMusicAdapter liveMasterMusicAdapter = fragmentMusicLocal.f19192f;
                    if (liveMasterMusicAdapter != null) {
                        liveMasterMusicAdapter.notifyDataSetChanged();
                    } else {
                        fragmentMusicLocal.ud(list);
                        fragmentMusicLocal.d.setAdapter(fragmentMusicLocal.f19192f);
                    }
                } else {
                    fragmentMusicLocal.d.setVisibility(8);
                    fragmentMusicLocal.b.setVisibility(0);
                    fragmentMusicLocal.f19191c.setText(fragmentMusicLocal.getString(R.string.fq3));
                }
                break;
            case 2:
                FragmentLiveMasterProcess fragmentLiveMasterProcess = (FragmentLiveMasterProcess) this.b;
                fragmentLiveMasterProcess.f19267f.setVisibility(8);
                T4.a.c("mi_live_click_continue", "first_page");
                fragmentLiveMasterProcess.b0(true);
                break;
            case 3:
                ((i) this.b).invoke(obj);
                break;
            case 4:
                ((java.util.function.Consumer) this.b).accept(obj);
                break;
            case 5:
                E3.i iVar = (E3.i) obj;
                FragmentTimeBackflowProcess fragmentTimeBackflowProcess = (FragmentTimeBackflowProcess) this.b;
                fragmentTimeBackflowProcess.getClass();
                if (iVar.b()) {
                    fragmentTimeBackflowProcess.f14248g.setImageBitmap((Bitmap) iVar.get());
                }
                break;
            default:
                ((DualVideoRecordModule) this.b).lambda$startVideoRecording$9((Throwable) obj);
                break;
        }
    }
}
