package Qc;

import A.X;
import android.graphics.Bitmap;
import androidx.fragment.app.Fragment;
import com.android.camera.data.observeable.RxData;
import com.android.camera.fragment.BaseFragmentPagerAdapter;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera.fragment.settings.CameraCommonPreferenceFragment;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.android.camera2.compat.theme.custom.mm.top.M0;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.vlog.vv.FragmentVVPreview;
import com.xiaomi.microfilm.vlog.vv.FragmentVVPreviewItem;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.microfilm.vlogpro.mode.VlogProModule;
import com.xiaomi.milive.music.FragmentMusicRecommend;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import io.reactivex.functions.Consumer;
import j6.C2802g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8072a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f8072a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        N3.a aVarRf;
        Object obj2 = this.b;
        switch (this.f8072a) {
            case 0:
                Log.e(((FragmentMusicRecommend) obj2).TAG, X.j((Throwable) obj, new StringBuilder("downloadItem error: ")), new Object[0]);
                break;
            case 1:
                FragmentLiveMasterReview fragmentLiveMasterReview = (FragmentLiveMasterReview) obj2;
                fragmentLiveMasterReview.getClass();
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new M2.a(fragmentLiveMasterReview, ((Integer) ((RxData.c) obj).f12835a).intValue(), 1));
                break;
            case 2:
                ((Tb.f) obj2).invoke(obj);
                break;
            case 3:
                ((O1.v) obj2).invoke(obj);
                break;
            case 4:
                E3.i iVar = (E3.i) obj;
                FragmentDollyZoomProcess fragmentDollyZoomProcess = (FragmentDollyZoomProcess) obj2;
                fragmentDollyZoomProcess.getClass();
                if (iVar != null && iVar.b()) {
                    fragmentDollyZoomProcess.f14058Z.setImageBitmap((Bitmap) iVar.get());
                    break;
                }
                break;
            case 5:
                BaseWorkspaceFragment.lambda$dismissLockScreen$17((String) obj2, (Throwable) obj);
                break;
            case 6:
                FragmentVVPreview fragmentVVPreview = (FragmentVVPreview) obj2;
                fragmentVVPreview.getClass();
                HashMap map = (HashMap) ((RxData.c) obj).f12835a;
                if (fragmentVVPreview.isAdded()) {
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        String str = (String) ((Map.Entry) it.next()).getKey();
                        if (str.startsWith("vv")) {
                            BaseFragmentPagerAdapter baseFragmentPagerAdapter = fragmentVVPreview.f18882c;
                            if (baseFragmentPagerAdapter == null) {
                                break;
                            } else {
                                Iterator it2 = baseFragmentPagerAdapter.f13272a.iterator();
                                while (it2.hasNext()) {
                                    FragmentVVPreviewItem fragmentVVPreviewItem = (FragmentVVPreviewItem) ((Fragment) it2.next());
                                    if (fragmentVVPreviewItem.b.f15870id.equals(str)) {
                                        fragmentVVPreviewItem.Cf(false);
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 7:
                E3.i iVar2 = (E3.i) obj;
                FragmentVVProcess fragmentVVProcess = (FragmentVVProcess) obj2;
                fragmentVVProcess.getClass();
                if (iVar2.b()) {
                    fragmentVVProcess.f18919j.setImageBitmap((Bitmap) iVar2.get());
                }
                break;
            case 8:
                ((VlogProModule) obj2).lambda$setFrameAvailable$0((RxData.c) obj);
                break;
            case 9:
                ((M0) obj2).invoke(obj);
                break;
            default:
                int i10 = CameraCommonPreferenceFragment.f14565i0;
                CameraCommonPreferenceFragment cameraCommonPreferenceFragment = (CameraCommonPreferenceFragment) obj2;
                cameraCommonPreferenceFragment.getClass();
                if ((((Boolean) obj).booleanValue() || !C2802g.d()) && (aVarRf = cameraCommonPreferenceFragment.rf()) != null) {
                    N3.d.m(aVarRf.G6(cameraCommonPreferenceFragment), cameraCommonPreferenceFragment);
                }
                break;
        }
    }
}
