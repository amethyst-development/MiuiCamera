package A;

import I2.InterfaceC0884a;
import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmBorderLocationPreference;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.cv.cvlens.FragmentCvLens;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.search.SearchView;
import com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener;
import com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentIDCard;
import f0.C2297J;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import lc.C2901c;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import p5.InterfaceC3138d;
import rb.b;
import xc.C3634a;

/* JADX INFO: renamed from: A.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0600n3 implements FlowableOnSubscribe, VisualCheckGroup.b, X0.f, InterfaceC3138d, S3.h, BaseImageTextAdapter.a, SynchronizationGuard.CriticalSection, ListenerSet.Event, ViewUtils.OnApplyWindowInsetsListener, Deferred.DeferredHandler, C2901c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f345a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.s3.<init>():void, A3.z.accept(java.lang.Object):void, com.android.camera.module.FriendModule.<init>():void, com.android.camera2.compat.theme.custom.cv.cvlens.FragmentCvLens.initView(android.view.View):void, com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer.lambda$ensureContextsScheduled$1():void, com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector.onDrmKeysRestored(int, com.google.android.exoplayer2.source.MediaSource$MediaPeriodId):void, com.google.android.material.search.SearchView.setUpToolbarInsetListener():void, com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy.setupListener(com.google.firebase.crashlytics.internal.metadata.UserMetadata):void] */
    public /* synthetic */ C0600n3(Object obj) {
        this.f345a = obj;
    }

    @Override // p5.InterfaceC3138d
    public String a(int i10) {
        return ((C2297J) this.f345a).i(i10).f12802n.replace("X", "×");
    }

    @Override // lc.C2901c.a
    public void b(int i10, String str) {
        ((b.c) this.f345a).b(i10, str);
    }

    @Override // miuix.visual.check.VisualCheckGroup.b
    public void c(VisualCheckGroup visualCheckGroup, int i10) {
        C3634a c3634a;
        WmBorderLocationPreference wmBorderLocationPreference = (WmBorderLocationPreference) this.f345a;
        Set<Map.Entry<Integer, VisualCheckBox>> setEntrySet = wmBorderLocationPreference.b.entrySet();
        kotlin.jvm.internal.l.e(setEntrySet, "<get-entries>(...)");
        Iterator it = Xe.u.x0(Xe.u.s0(setEntrySet)).iterator();
        while (true) {
            Xe.B b = (Xe.B) it;
            if (!b.f10149a.hasNext()) {
                return;
            }
            Xe.z zVar = (Xe.z) b.next();
            T t10 = zVar.b;
            kotlin.jvm.internal.l.e(t10, "component2(...)");
            Map.Entry entry = (Map.Entry) t10;
            if (((VisualCheckBox) entry.getValue()).getId() == i10) {
                ((VisualCheckBox) entry.getValue()).setChecked(true);
                C3012E c3012e = C3012E.f26691a;
                com.xiaomi.cam.watermark.b bVarA = c3012e.a();
                int i11 = zVar.f10171a;
                if (bVarA != null) {
                    bVarA.O(wmBorderLocationPreference.f15225c.get(i11));
                }
                com.xiaomi.cam.watermark.b bVarA2 = c3012e.a();
                if (bVarA2 != null && (c3634a = bVarA2.l().f28812c) != null) {
                    G4.a.h(wmBorderLocationPreference.f15225c.get(i11), c3634a.a());
                }
                Log.d("WmBorderLocationPreference", C0594m2.e(wmBorderLocationPreference.f15225c.get(i11), "checkBorderLocationGroup->borderLocationList:"), new Object[0]);
                InterfaceC0884a interfaceC0884a = wmBorderLocationPreference.f15226f;
                if (interfaceC0884a != null) {
                    interfaceC0884a.T4(true);
                }
            } else {
                ((VisualCheckBox) entry.getValue()).setChecked(false);
            }
        }
    }

    @Override // X0.f
    public void d(boolean z4) {
        FragmentIDCard.Cb((FragmentIDCard) this.f345a, z4);
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public void d1(int i10, boolean z4, View view) {
        ((FragmentCvLens) this.f345a).lambda$initView$0(view, i10, z4);
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object execute() {
        return ((WorkInitializer) this.f345a).lambda$ensureContextsScheduled$0();
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy.a(com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener, com.google.firebase.inject.Provider):void */
    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void handle(Provider provider) {
        RemoteConfigDeferredProxy.lambda$setupListener$0((CrashlyticsRemoteConfigListener) this.f345a, provider);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onDrmKeysRestored((AnalyticsListener.EventTime) this.f345a);
    }

    @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
        return ((SearchView) this.f345a).lambda$setUpToolbarInsetListener$4(view, windowInsetsCompat, relativePadding);
    }

    @Override // io.reactivex.FlowableOnSubscribe
    public void subscribe(FlowableEmitter flowableEmitter) {
        ((C0624s3) this.f345a).f393h = flowableEmitter;
    }
}
