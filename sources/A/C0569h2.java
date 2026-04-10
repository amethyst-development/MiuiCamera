package A;

import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.data.observeable.RxData;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.module.BaseModule;
import com.android.camera.module.VideoModule;
import com.xiaomi.microfilm.ui.FragmentMicroFilm;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;
import com.xiaomi.microfilm.vlogpro.vp.VPItem;
import com.xiaomi.mimoji.gif.FragmentGifEdit;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: A.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0569h2 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f313a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0569h2(Object obj, int i10) {
        this.f313a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        switch (this.f313a) {
            case 0:
                Camera.zj((Camera) this.b, (E3.i) obj);
                break;
            case 1:
                RxData.c cVar = (RxData.c) obj;
                FragmentMicroFilm fragmentMicroFilm = (FragmentMicroFilm) this.b;
                if (fragmentMicroFilm.isAdded()) {
                    for (Map.Entry entry : ((HashMap) cVar.f12835a).entrySet()) {
                        String str = (String) entry.getKey();
                        int iIntValue = ((Integer) entry.getValue()).intValue();
                        if (fragmentMicroFilm.f18832c != null) {
                            int i10 = fragmentMicroFilm.f18845r;
                            while (true) {
                                if (i10 < fragmentMicroFilm.f18832c.getItemCount()) {
                                    if (((VPItem) fragmentMicroFilm.f18832c.f18848a.get(i10)).f15870id.equals(str)) {
                                        if (iIntValue == 4) {
                                            b4.c(fragmentMicroFilm.getContext(), R.string.fqc, false);
                                        }
                                        fragmentMicroFilm.f18832c.notifyItemChanged(i10, Boolean.FALSE);
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                        VPItem vPItem = fragmentMicroFilm.f18842o;
                        if (vPItem != null && str.equals(vPItem.f15870id)) {
                            FragmentMicroFilm.ah(fragmentMicroFilm.f18842o);
                        }
                    }
                    break;
                }
                break;
            case 2:
                FragmentVlogProProcess.wc((FragmentVlogProProcess) this.b, (RxData.c) obj);
                break;
            case 3:
                ((FragmentTopAlert) this.b).lambda$getLiveMasterMusicHintLayout$3((Boolean) obj);
                break;
            case 4:
                ((BaseModule) this.b).updateParameters((int[]) obj);
                break;
            case 5:
                ((VideoModule) this.b).lambda$runContinuesVideoRecording$69((Throwable) obj);
                break;
            default:
                FragmentGifEdit.ud((FragmentGifEdit) this.b, (Boolean) obj);
                break;
        }
    }
}
