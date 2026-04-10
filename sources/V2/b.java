package V2;

import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.module.VideoBase;
import com.android.camera.module.video.ProVideoModule;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.ListenerSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements BaseDialogFragment.a, VideoBase.e, ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8950a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, Object obj2) {
        this.f8950a = obj;
        this.b = obj2;
    }

    @Override // com.android.camera.module.VideoBase.e
    public void a(List list) {
        ((ProVideoModule) this.f8950a).lambda$getTagsListener$0((VideoBase.e) this.b, list);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onCues((AnalyticsListener.EventTime) this.f8950a, (List<Cue>) this.b);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment.a
    public void onDismiss() {
        FragmentFilmDreamProcess fragmentFilmDreamProcess = (FragmentFilmDreamProcess) this.f8950a;
        ((RotatableDialogFragment) this.b).Ma(fragmentFilmDreamProcess.getParentFragmentManager());
        fragmentFilmDreamProcess.f14193h0 = false;
    }
}
