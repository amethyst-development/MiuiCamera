package Lc;

import Tc.l;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera.module.VideoBase;
import com.android.camera.module.video.SlowMotionModule;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.d;
import com.xiaomi.microfilm.ui.FragmentMicroFilm;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;
import com.xiaomi.microfilm.vlogpro.vp.VPItem;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import lc.C2901c;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements ObservableOnSubscribe, CompletableOnSubscribe, BaseDialogFragment.a, VideoBase.e, ListenerSet.IterationFinishedEvent, ListenerSet.Event, d.InterfaceC0269d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4941a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4942c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f4941a = i10;
        this.b = obj;
        this.f4942c = obj2;
    }

    @Override // com.android.camera.module.VideoBase.e
    public void a(List list) {
        ((SlowMotionModule) this.b).lambda$getTagsListener$10((VideoBase.e) this.f4942c, list);
    }

    @Override // com.xiaomi.continuity.netbus.d.InterfaceC0269d
    public void b(Exception exc) {
        C2901c c2901c = (C2901c) this.f4942c;
        ((NetBusManager) this.b).getClass();
        NetBusManager.b(exc, c2901c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f4941a) {
            case 7:
                analyticsListener.onAudioDecoderReleased((AnalyticsListener.EventTime) this.b, (String) this.f4942c);
                break;
            default:
                analyticsListener.onDeviceInfoChanged((AnalyticsListener.EventTime) this.b, (DeviceInfo) this.f4942c);
                break;
        }
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment.a
    public void onDismiss() {
        switch (this.f4941a) {
            case 3:
                FragmentCloneProcess fragmentCloneProcess = (FragmentCloneProcess) this.b;
                ((RotatableDialogFragment) this.f4942c).Ma(fragmentCloneProcess.getParentFragmentManager());
                fragmentCloneProcess.f13891m0 = false;
                break;
            default:
                FragmentDollyZoomProcess fragmentDollyZoomProcess = (FragmentDollyZoomProcess) this.b;
                ((RotatableDialogFragment) this.f4942c).Ma(fragmentDollyZoomProcess.getParentFragmentManager());
                fragmentDollyZoomProcess.f14071h0 = false;
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.CompletableOnSubscribe
    public void subscribe(CompletableEmitter completableEmitter) {
        FragmentVlogProProcess.Ac((FragmentVlogProProcess) this.b, (String) this.f4942c, completableEmitter);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // com.google.android.exoplayer2.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        ((DefaultAnalyticsCollector) this.b).lambda$setPlayer$1((Player) this.f4942c, (AnalyticsListener) obj, flagSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        switch (this.f4941a) {
            case 0:
                FragmentMicroFilm fragmentMicroFilm = (FragmentMicroFilm) this.b;
                fragmentMicroFilm.f18843p.startAndGetDownloadDisposable((VPItem) this.f4942c, (FragmentActivity) fragmentMicroFilm.f18839l.get(), observableEmitter, false);
                break;
            default:
                l lVar = (l) this.b;
                lVar.e.startAndGetDownloadDisposable((AvatarItem) this.f4942c, (FragmentActivity) lVar.b.get(), observableEmitter, true);
                break;
        }
    }
}
