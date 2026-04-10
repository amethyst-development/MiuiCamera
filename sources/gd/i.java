package gd;

import Bg.l;
import V1.A;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import com.android.camera.features.mode.idcard.IdCardModule;
import com.android.camera.fragment.modeselector.FragmentModeSelector;
import com.android.camera.fragment.settings.camcorder.SoundSettingFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.zoom.ZoomRatioToggleView;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.util.LinkedList;
import java.util.Timer;
import m3.C2949a;
import ob.C3107a;
import ob.r;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22269a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f22269a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22269a) {
            case 0:
                ((View) this.b).sendAccessibilityEvent(128);
                break;
            case 1:
                ((hd.f) this.b).f22447e0.k();
                break;
            case 2:
                LinkedList<Integer> linkedList = FragmentModeSelector.f14432p;
                ((FrameLayout) this.b).setScaleY(1.0f);
                break;
            case 3:
                C2949a c2949a = (C2949a) this.b;
                long currentPosition = c2949a.f24023a.getCurrentPosition();
                Log.d(C2949a.f24022k, A.c(currentPosition, "handleTime position: "), new Object[0]);
                c2949a.d(0 - currentPosition);
                break;
            case 4:
                nd.e eVar = (nd.e) this.b;
                sd.c cVar = eVar.f26764k;
                if (cVar != null) {
                    l.u(CameraSchedulers.sMainThreadScheduler, new i1.f(cVar, 7));
                }
                if (TtmlNode.TAG_BODY.equals(eVar.f26757a.f8617r)) {
                    Avatar avatar = (Avatar) eVar.e.b;
                    FUAnimationBundleData fUAnimationBundleData = (FUAnimationBundleData) eVar.f26763j.get("no_human");
                    sd.c cVar2 = new sd.c();
                    cVar2.f28336c = new Timer();
                    cVar2.f28335a = avatar;
                    cVar2.b = fUAnimationBundleData;
                    eVar.f26764k = cVar2;
                    cVar2.a((FUAnimationBundleData) eVar.f26763j.get("enter"));
                }
                break;
            case 5:
                C3107a.EnumC0371a enumC0371a = C3107a.EnumC0371a.f27164c;
                C3107a c3107a = (C3107a) this.b;
                c3107a.d = enumC0371a;
                r rVar = c3107a.b;
                if (rVar != null) {
                    rVar.f27205c.b();
                    c3107a.b = null;
                }
                c3107a.f27160a.shutdown();
                break;
            case 6:
                int i10 = ZoomRatioToggleView.f17109v0;
                ((ZoomRatioToggleView) this.b).h();
                break;
            case 7:
                IdCardModule.lambda$checkHandleSaveFinish$3((Uri) this.b);
                break;
            default:
                int i11 = SoundSettingFragment.f14588g0;
                SoundSettingFragment soundSettingFragment = (SoundSettingFragment) this.b;
                soundSettingFragment.getClass();
                LogU.i("SoundSettingFragment", "onClick PermissionNotAskDialog allow");
                soundSettingFragment.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + soundSettingFragment.getActivity().getPackageName())));
                soundSettingFragment.ri();
                break;
        }
    }
}
