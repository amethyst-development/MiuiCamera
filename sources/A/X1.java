package A;

import V3.c1;
import Xb.C1116f;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.BaseModule;
import com.android.camera.module.VideoBase;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceActivity;
import com.xiaomi.microfilm.vlogpro.vp.VPWorkspaceAdapter;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f209a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f210c;

    public /* synthetic */ X1(Object obj, int i10, int i11) {
        this.f209a = i11;
        this.f210c = obj;
        this.b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 0;
        switch (this.f209a) {
            case 0:
                Camera camera = (Camera) this.f210c;
                int i11 = this.b;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                BaseModule baseModule = (BaseModule) camera.Si().f18266i;
                try {
                    V3.B.impl().ifPresent(new C0579j2(i11, i10));
                    Y.a aVar = Y.a.f10219f;
                    int moduleIndex = baseModule.getModuleIndex();
                    aVar.getClass();
                    Y.a.n(moduleIndex, false, false, false, false);
                } catch (Exception e) {
                    Log.w(camera.f12097W0, "onLowBatteryFlashNotification error", e);
                }
                if (!(camera.Si().f18266i instanceof VideoBase)) {
                    Log.v(camera.f12097W0, "updateBattery currentModule not VideoBase");
                } else {
                    VideoBase videoBase = (VideoBase) baseModule;
                    Log.v("ActivityBase", "hasShownRecordAlertOnBatteryLow = " + camera.f11958G0);
                    if (camera.f11958G0 || C1116f.t(camera.Zb().f10117a) || (i11 & 4) == 0 || videoBase == null) {
                        Log.v(camera.f12097W0, "checkRecordAlert isVideoCaptureIntent" + C1116f.t(camera.Zb().f10117a));
                    } else {
                        int moduleIndex2 = videoBase.getModuleIndex();
                        if (moduleIndex2 == 162 || moduleIndex2 == 180 || moduleIndex2 == 164 || moduleIndex2 == 214 || moduleIndex2 == 172 || moduleIndex2 == 169 || moduleIndex2 == 204 || moduleIndex2 == 207 || moduleIndex2 == 208 || moduleIndex2 == 227) {
                            videoBase.showRecordDialogOnLowBattery();
                        }
                    }
                }
                break;
            case 1:
                int i12 = VPWorkspaceActivity.f19146k;
                VPWorkspaceActivity vPWorkspaceActivity = (VPWorkspaceActivity) this.f210c;
                vPWorkspaceActivity.getClass();
                LogU.i("VPWorkspaceActivity", "mDeleteDialog onClick positive");
                VPWorkspaceActivity.Li("workspace_delete_confirm");
                VPWorkspaceAdapter vPWorkspaceAdapter = vPWorkspaceActivity.f19147f;
                List<com.xiaomi.microfilm.vlogpro.vp.a> list = vPWorkspaceAdapter.b;
                int i13 = this.b;
                list.get(i13).i();
                list.remove(i13);
                vPWorkspaceAdapter.notifyDataSetChanged();
                vPWorkspaceActivity.Ki();
                break;
            case 2:
                int i14 = FragmentBottomAction.f13776r0;
                FragmentBottomAction fragmentBottomAction = (FragmentBottomAction) this.f210c;
                if (fragmentBottomAction.isAdded()) {
                    fragmentBottomAction.e.announceForAccessibility(fragmentBottomAction.getString(this.b));
                }
                break;
            default:
                boolean zEquals = TtmlNode.TAG_BODY.equals(((Zc.j) this.f210c).f10580c.f8617r);
                final int i15 = this.b;
                final int i16 = zEquals ? i15 == 1 ? R.string.fwy : R.string.fu_ : R.string.fuw;
                V3.c1.impl().ifPresent(new Consumer() { // from class: Zc.i
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((c1) obj).alertFaceDetect(i15 != 0, i16);
                    }
                });
                break;
        }
    }
}
