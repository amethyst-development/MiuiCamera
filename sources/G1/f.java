package G1;

import com.android.camera.data.observeable.RxData;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.module.FilmDreamModule;
import com.xiaomi.microfilm.ui.FragmentMicroFilm;
import com.xiaomi.microfilm.vlog.vv.FragmentVVFeature;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2981a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f2981a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.microfilm.ui.FragmentMicroFilm.Cf(com.xiaomi.microfilm.ui.FragmentMicroFilm):void */
    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        switch (this.f2981a) {
            case 0:
                RxData.c cVar = (RxData.c) obj;
                FragmentPolaroidReview fragmentPolaroidReview = (FragmentPolaroidReview) this.b;
                fragmentPolaroidReview.getClass();
                if (cVar.f12835a != null && fragmentPolaroidReview.isAdded()) {
                    Integer num = (Integer) cVar.f12835a;
                    if (num.intValue() <= 16) {
                        if (num.intValue() != 2 && num.intValue() == 1) {
                            fragmentPolaroidReview.mf();
                        }
                        break;
                    } else {
                        int iIntValue = num.intValue() & 65520;
                        if (iIntValue != 96 && iIntValue != 160 && iIntValue != 32) {
                            fragmentPolaroidReview.mf();
                            break;
                        }
                    }
                }
                break;
            case 1:
                FragmentMicroFilm.Cf((FragmentMicroFilm) this.b);
                break;
            case 2:
                ((FilmDreamModule) this.b).lambda$setFrameAvailable$0((RxData.c) obj);
                break;
            default:
                FragmentVVFeature fragmentVVFeature = (FragmentVVFeature) this.b;
                fragmentVVFeature.getClass();
                fragmentVVFeature.ud((HashMap) ((RxData.c) obj).f12835a);
                break;
        }
    }
}
