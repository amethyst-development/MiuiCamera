package A;

import A3.C0699j2;
import F1.C0862a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1094s0;
import V3.InterfaceC1096t0;
import a4.InterfaceC1160a;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import b0.C1308l;
import b0.C1323t;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.features.mode.doc.DocModule;
import com.android.camera.fragment.FragmentViewPagerContainer;
import com.android.camera.fragment.dialog.TrackFocusGuideNewbieDialogFragment;
import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.VideoModule;
import com.android.camera.module.pano.PanoramaModule;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import com.android.camera2.compat.theme.custom.mm.manually.FragmentManualWorkspace;
import com.android.camera2.compat.theme.custom.mm.top.C1600c0;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.FragmentExtraTopConfig;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0591m implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f336a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0591m(Object obj, int i10) {
        this.f336a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f336a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                ((com.android.camera.module.J) obj).onOriginJpegReceived((byte[]) this.b);
                break;
            case 1:
                ((InterfaceC1096t0) obj).updateExposureModeAssociateParam(((C0699j2) this.b).b.getModuleIndex());
                break;
            case 2:
                S3.j jVar = (S3.j) obj;
                Camera camera = ((A3.v2) this.b).f832a.get();
                if (camera != null) {
                    jVar.Y1(camera.f11991m);
                }
                break;
            case 3:
                InterfaceC1086o interfaceC1086o = (InterfaceC1086o) obj;
                C3.V v2 = (C3.V) this.b;
                interfaceC1086o.ib(36, true, v2.f1413k.byteValue() == 1 && com.android.camera.data.data.h.F0(((Camera2Module) v2.f1067a).getModuleIndex()), new Object[0]);
                break;
            case 4:
                C3.w0 w0Var = (C3.w0) this.b;
                Rect rect = w0Var.f1611h;
                Rect rect2 = w0Var.f1610g.f20683a;
                ((V3.J) obj).hd();
                break;
            case 5:
                ((C0862a) this.b).invoke(obj);
                break;
            case 6:
                ((InterfaceC1160a) obj).Ig(((N5.I) this.b).f5111j, true);
                break;
            case 7:
                ((R3.q) this.b).b.getClass();
                ((InterfaceC1094s0) obj).refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, O9.f.pref_camera_whitebalance_title_abbr);
                break;
            case 8:
                ((FragmentFriendHost) this.b).lambda$removeFragment$11((InterfaceC1065d0) obj);
                break;
            case 9:
                View view = (View) obj;
                TrackFocusGuideNewbieDialogFragment trackFocusGuideNewbieDialogFragment = (TrackFocusGuideNewbieDialogFragment) this.b;
                trackFocusGuideNewbieDialogFragment.getClass();
                view.setOnClickListener(trackFocusGuideNewbieDialogFragment);
                M.i.h(view);
                break;
            case 10:
                ((FragmentZoomPanel) this.b).getClass();
                ((InterfaceC1065d0) obj).U3(7, 184, 4);
                break;
            case 11:
                ((C1308l) this.b).invoke(obj);
                break;
            case 12:
                ((C1323t) this.b).invoke(obj);
                break;
            case 13:
                ((V2.d) this.b).invoke(obj);
                break;
            case 14:
                ((FragmentViewPagerContainer) this.b).lambda$setPagerFragmentContainer$0((Fragment) obj);
                break;
            case 15:
                ((V3.A) obj).U((Uri) this.b);
                break;
            case 16:
                ((VideoModule) this.b).lambda$prepareRecordingUI$18((S3.e) obj);
                break;
            case 17:
                ((PanoramaModule) this.b).lambda$startShooting$0((V3.O0) obj);
                break;
            case 18:
                FragmentManualWorkspace.lambda$onClick$2((b0.T) this.b, (InterfaceC1094s0) obj);
                break;
            case 19:
                ((C1600c0) this.b).invoke(obj);
                break;
            case 20:
                ((J2.c) this.b).invoke(obj);
                break;
            case 21:
                ((C1323t) this.b).invoke(obj);
                break;
            case 22:
                ((Tb.i) this.b).invoke(obj);
                break;
            case 23:
                ((FragmentExtraTopConfig) this.b).lambda$showExtraTopConfig$1((View) obj);
                break;
            case 24:
                ((MimojiVideoModule) this.b).lambda$stopVideoRecording$15((S3.e) obj);
                break;
            case 25:
                DocModule.lambda$savePreview$14((P9.o) this.b, (com.android.camera.module.K) obj);
                break;
            case 26:
                ((V3.B) obj).n4((com.android.camera.data.data.d) this.b);
                break;
            case 27:
                ((C0862a) this.b).invoke(obj);
                break;
            default:
                ((C0862a) this.b).invoke(obj);
                break;
        }
    }
}
