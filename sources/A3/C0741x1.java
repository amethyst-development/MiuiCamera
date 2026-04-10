package A3;

import A.S3;
import L0.C0920l;
import L0.C0929v;
import La.c;
import O1.C0967a;
import O1.C0968b;
import V3.InterfaceC1070g;
import V3.InterfaceC1087o0;
import V3.InterfaceC1088p;
import V3.InterfaceC1094s0;
import V3.InterfaceC1098u0;
import android.graphics.Rect;
import android.net.Uri;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.view.MutableLiveData;
import com.android.camera.R;
import com.android.camera.features.mode.street.ui.FragmentStreetWorkspace;
import com.android.camera.fragment.FragmentMasterFilter;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.fastmotion.FragmentFastMotionProExtra;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.log.LogU;
import com.android.camera.module.AmbilightModule;
import com.android.camera.module.BaseModule;
import com.android.camera.module.pano.PanoramaModule;
import com.android.camera.module.video.SlowMotionModule;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManuallyExtra;
import com.android.camera2.compat.theme.custom.mm.top.C1614i0;
import com.android.camera2.compat.theme.custom.mm.top.C1618k0;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.IntPredicate;

/* JADX INFO: renamed from: A3.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0741x1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f839a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0741x1(Rect rect, P5.J[] jArr) {
        this.f839a = 1;
        this.b = jArr;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = 0;
        int i11 = 1;
        Object obj2 = this.b;
        switch (this.f839a) {
            case 0:
                b0.U0 u02 = (b0.U0) obj2;
                u02.getClass();
                ((X3.c) obj).showOrHideExtra(u02, O9.f.pref_camera_whitebalance_title_abbr, true);
                break;
            case 1:
                Rect rect = ((P5.J[]) obj2)[0].f6777a;
                ((V3.J) obj).hd();
                break;
            case 2:
                M0.i iVar = (M0.i) obj;
                C0929v c0929v = (C0929v) obj2;
                c0929v.f4617a.stream().filter(new G1.g(iVar, i11)).forEach(new C0920l(i10, c0929v, iVar));
                break;
            case 3:
                ((La.d) obj2).B((c.d) obj);
                break;
            case 4:
                ((C0967a) obj2).invoke(obj);
                break;
            case 5:
                ((Bg.t) obj2).invoke(obj);
                break;
            case 6:
                FragmentStreetWorkspace.Ni((FragmentStreetWorkspace) obj2, (InterfaceC1098u0) obj);
                break;
            case 7:
                FragmentLiveBaseMusic fragmentLiveBaseMusic = (FragmentLiveBaseMusic) obj2;
                fragmentLiveBaseMusic.getClass();
                if (!((Rc.h) obj).isShowing()) {
                    fragmentLiveBaseMusic.rf();
                } else {
                    LogU.i(fragmentLiveBaseMusic.Zc(), "pauseMusic");
                    Qc.x xVar = fragmentLiveBaseMusic.f19197k;
                    if (xVar != null) {
                        fragmentLiveBaseMusic.e.removeCallbacksAndMessages(null);
                        xVar.f8094j = 10;
                        xVar.f8092h.obtainMessage(2).sendToTarget();
                        fragmentLiveBaseMusic.sf(fragmentLiveBaseMusic.f19194h, 2);
                    }
                }
                break;
            case 8:
                ((Rc.a) obj).j5(((FragmentLiveMasterReview) obj2).f19299p.getSurfaceTexture());
                break;
            case 9:
                FragmentBottomAction.wc((FragmentBottomAction) obj2, (InterfaceC1088p) obj);
                break;
            case 10:
                ((Tb.g) obj2).invoke(obj);
                break;
            case 11:
                ((Bg.t) obj2).invoke(obj);
                break;
            case 12:
                ((FragmentActivity) obj).runOnUiThread(new S3((V3.c1) obj2, 17));
                break;
            case 13:
                ((Ng.c) obj2).invoke(obj);
                break;
            case 14:
                FragmentFastMotionProExtra fragmentFastMotionProExtra = (FragmentFastMotionProExtra) obj2;
                fragmentFastMotionProExtra.getClass();
                final com.android.camera.data.data.c selectComponentData = ((X3.c) obj).getSelectComponentData();
                fragmentFastMotionProExtra.f14167a = selectComponentData;
                if (selectComponentData != null && selectComponentData.getItems() != null && selectComponentData.getItems().size() > 0 && Arrays.stream(new int[]{R.string.gd6, R.string.gf7, R.string.geb, R.string.g5x, R.string.g_d, R.string.g_w}).anyMatch(new IntPredicate() { // from class: b2.g
                    @Override // java.util.function.IntPredicate
                    public final boolean test(int i12) {
                        return i12 == selectComponentData.getDisplayTitleString();
                    }
                })) {
                    fragmentFastMotionProExtra.initAdapter(fragmentFastMotionProExtra.f14167a);
                    fragmentFastMotionProExtra.f14167a.getDisplayTitleString();
                    break;
                }
                break;
            case 15:
                ((FragmentFilmDreamProcess) obj2).f14182a0.updateState(5);
                ((V3.N) obj).q();
                break;
            case 16:
                ((InterfaceC1094s0) obj).importFileContent((Uri) obj2);
                break;
            case 17:
                ((FragmentMasterFilter) obj2).f13398n.add(new MutableLiveData());
                break;
            case 18:
                ((FragmentTopAlert) obj2).lambda$provideRotateItem$31((com.android.camera.fragment.top.L) obj);
                break;
            case 19:
                ((AmbilightModule) obj2).lambda$updateAutoHibernationFirstRecordingTime$13((InterfaceC1070g) obj);
                break;
            case 20:
                ((BaseModule) obj2).lambda$notifyFirstFrameArrived$20((InterfaceC1087o0) obj);
                break;
            case 21:
                V3.H0 h02 = (V3.H0) obj;
                PanoramaModule panoramaModule = PanoramaModule.this;
                if (panoramaModule.mDispPreviewImage != null) {
                    h02.Ec(panoramaModule.mDispPreviewImage);
                }
                break;
            case 22:
                ((SlowMotionModule) obj2).lambda$useBackUpdateMotionRect$2((V3.c1) obj);
                break;
            case 23:
                ((FragmentCineManuallyExtra) obj2).lambda$initLandscapeCineExtraListLayout$3((FrameLayout.LayoutParams) obj);
                break;
            case 24:
                ((Ng.c) obj2).invoke(obj);
                break;
            case 25:
                ((C0968b) obj2).invoke(obj);
                break;
            case 26:
                ((C1614i0) obj2).invoke(obj);
                break;
            case 27:
                ((C1618k0) obj2).invoke(obj);
                break;
            case 28:
                ((com.android.camera2.compat.theme.custom.mm.top.B0) obj2).invoke(obj);
                break;
            default:
                ((com.android.camera2.compat.theme.custom.mm.top.A0) obj2).invoke(obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0741x1(Object obj, int i10) {
        this.f839a = i10;
        this.b = obj;
    }
}
