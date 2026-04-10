package c2;

import com.android.camera.features.mode.cinematic.CinematicModule;
import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.android.camera.module.VideoBase;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements BaseDialogFragment.a, VideoBase.e, ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f11645a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, Object obj2) {
        this.f11645a = obj;
        this.b = obj2;
    }

    @Override // com.android.camera.module.VideoBase.e
    public void a(List list) {
        ((CinematicModule) this.f11645a).lambda$getTagListener$7((VideoBase.e) this.b, list);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onTracksChanged((AnalyticsListener.EventTime) this.f11645a, (Tracks) this.b);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment.a
    public void onDismiss() {
        FragmentTimeBackflowProcess fragmentTimeBackflowProcess = (FragmentTimeBackflowProcess) this.f11645a;
        ((RotatableDialogFragment) this.b).Ma(fragmentTimeBackflowProcess.getParentFragmentManager());
        fragmentTimeBackflowProcess.f14246e0 = false;
    }
}
