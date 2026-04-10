package A;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Parcelable;
import android.os.Trace;
import com.android.camera.Camera;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment;
import com.faceunity.core.listener.OnExecuteListener;
import com.google.android.exoplayer2.offline.DownloadManager;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.RandomTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import com.google.firebase.crashlytics.AnalyticsDeferredProxy;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.xiaomi.camera.cta.requester.c;
import com.xiaomi.continuity.netbus.DiscoveryResultData;
import f0.C2309k;
import hd.f;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import lc.C2901c;
import rb.b;
import u4.C3409a;

/* JADX INFO: renamed from: A.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0642w1 implements com.xiaomi.camera.cta.requester.a, ObservableOnSubscribe, BaseFilterItemAdapter.b, RequirementsWatcher.Listener, TrackSelectionUtil.AdaptiveTrackSelectionFactory, Deferred.DeferredHandler, OnExecuteListener, C2901c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f417a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.C2.run():void, Tc.l.b(Tc.u):void, com.android.camera.Camera.Cj(boolean, boolean):void, com.android.camera.module.WideSelfieModule.startSaveTask(byte[], int, int, int):void, com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment.setCombineViewContentDescription(java.lang.String):void, com.google.android.exoplayer2.offline.DownloadManager.<init>(android.content.Context, com.google.android.exoplayer2.offline.WritableDownloadIndex, com.google.android.exoplayer2.offline.DownloaderFactory):void, com.google.android.exoplayer2.trackselection.RandomTrackSelection.Factory.createTrackSelections(com.google.android.exoplayer2.trackselection.ExoTrackSelection$Definition[], com.google.android.exoplayer2.upstream.BandwidthMeter, com.google.android.exoplayer2.source.MediaSource$MediaPeriodId, com.google.android.exoplayer2.Timeline):com.google.android.exoplayer2.trackselection.ExoTrackSelection[], com.google.firebase.crashlytics.AnalyticsDeferredProxy.init():void, rb.b.s():void] */
    public /* synthetic */ C0642w1(Object obj) {
        this.f417a = obj;
    }

    public void a(c.a aVar) {
        Camera camera = (Camera) this.f417a;
        AtomicBoolean atomicBoolean = Camera.f12073b2;
        camera.f12004s0 = false;
        if (aVar != c.a.f18358c) {
            List<ResolveInfo> listQueryIntentActivities = camera.getPackageManager().queryIntentActivities(new Intent("miui.intent.action.SYSTEM_PERMISSION_DECLARE_NEW"), 65536);
            if ((aVar == c.a.f18357a && listQueryIntentActivities.isEmpty()) || aVar == c.a.b) {
                G4.a.e("attr_cta_disagree", null, "click", "none");
                camera.finish();
                return;
            }
            return;
        }
        L3.l lVarG = L3.l.g();
        synchronized (lVarG.e) {
            lVarG.f4737c.remove("1:createActivity2openCamera");
            Trace.endAsyncSection("1:createActivity2openCamera", 1);
        }
        Log.d(camera.f12097W0, "Track init start", new Object[0]);
        Fb.a.a();
        C3409a.a();
        G4.a.e("attr_cta_agree", null, "click", "none");
        if (N3.d.c()) {
            com.android.camera.data.data.o.F0(true);
        }
        if (!N3.d.b()) {
            camera.Pj(false);
        } else {
            if (!com.android.camera.data.data.o.c0(camera.f12010w) || N3.d.c()) {
                return;
            }
            camera.Qj();
        }
    }

    @Override // com.android.camera.fragment.BaseFilterItemAdapter.b
    public void c(String str) {
        ((BaseFilterFragment) this.f417a).lambda$setCombineViewContentDescription$9(str);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.trackselection.RandomTrackSelection.Factory.a(com.google.android.exoplayer2.trackselection.RandomTrackSelection$Factory, com.google.android.exoplayer2.trackselection.ExoTrackSelection$Definition):com.google.android.exoplayer2.trackselection.ExoTrackSelection */
    @Override // com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public ExoTrackSelection createAdaptiveTrackSelection(ExoTrackSelection.Definition definition) {
        return ((RandomTrackSelection.Factory) this.f417a).lambda$createTrackSelections$0(definition);
    }

    @Override // lc.C2901c.b
    public void e(Parcelable parcelable) {
        ((b.d) this.f417a).onSuccess((DiscoveryResultData) parcelable);
    }

    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void handle(Provider provider) {
        ((AnalyticsDeferredProxy) this.f417a).lambda$init$2(provider);
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public void onCompleted() {
        f.a aVar = (f.a) this.f417a;
        aVar.getClass();
        C2309k c2309k = (C2309k) Z.a.i().v(C2309k.class);
        Z.a.g().f20615r = false;
        hd.f fVar = hd.f.this;
        fVar.G();
        Tc.v vVar = fVar.f22474s;
        synchronized (vVar) {
            vVar.d = false;
        }
        vVar.f8603a = true;
        c2309k.reset(184);
        fVar.f22476t.post(new gd.h(fVar, 1));
    }

    @Override // com.google.android.exoplayer2.scheduler.RequirementsWatcher.Listener
    public void onRequirementsStateChanged(RequirementsWatcher requirementsWatcher, int i10) {
        ((DownloadManager) this.f417a).onRequirementsStateChanged(requirementsWatcher, i10);
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        ((Tc.l) this.f417a).f8556j = observableEmitter;
    }
}
