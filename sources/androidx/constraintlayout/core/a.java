package androidx.constraintlayout.core;

import M.i;
import android.os.Bundle;
import android.view.View;
import androidx.arch.core.util.Function;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import androidx.work.impl.model.WorkSpec;
import com.android.camera.R;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.ThumbRating;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.CacheKeyFactory;
import com.google.android.exoplayer2.util.Consumer;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.ArrayList;
import java.util.List;
import r2.C3211a;
import r2.g;
import s0.C3290b;
import s5.C3316a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Interpolator, Function, g.b, Bundleable.Creator, Consumer, CacheKeyFactory, OnFailureListener, C3316a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11005a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [androidx.constraintlayout.core.state.Transition.getInterpolator(int, java.lang.String):androidx.constraintlayout.core.state.Interpolator, androidx.work.impl.model.WorkSpec.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getDolbyVisionItemBuilder():r2.g$a, com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil.getTimerBurstItemBuilder():r2.g$a, com.google.android.exoplayer2.ExoPlaybackException.<clinit>():void, com.google.android.exoplayer2.ThumbRating.<clinit>():void, com.google.android.exoplayer2.trackselection.TrackSelectionParameters.<clinit>():void, com.google.android.exoplayer2.upstream.cache.CacheKeyFactory.<clinit>():void, com.google.firebase.crashlytics.FirebaseCrashlytics.init(com.google.firebase.FirebaseApp, com.google.firebase.installations.FirebaseInstallationsApi, com.google.firebase.inject.Deferred<com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent>, com.google.firebase.inject.Deferred<com.google.firebase.analytics.connector.AnalyticsConnector>, com.google.firebase.inject.Deferred<com.google.firebase.remoteconfig.interop.FirebaseRemoteConfigInterop>, java.util.concurrent.ExecutorService, java.util.concurrent.ExecutorService, java.util.concurrent.ExecutorService):com.google.firebase.crashlytics.FirebaseCrashlytics] */
    public /* synthetic */ a(int i10) {
        this.f11005a = i10;
    }

    public static int d(int i10, int i11, int i12) {
        return (i11 - C3290b.p(i10).height()) / i12;
    }

    public static int e(int i10, int i11, int i12, int i13) {
        return ((i10 / i11) * i12) + i13;
    }

    public static StringBuffer f(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(str2);
        stringBuffer.append(str3);
        return stringBuffer;
    }

    public static StringBuilder g(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        return sb2;
    }

    public static void h(g.a aVar, ArrayList arrayList) {
        arrayList.add(new g(aVar));
    }

    @Override // s5.C3316a.b
    public void a(View view) {
        i.f(view, null);
    }

    @Override // com.google.android.exoplayer2.util.Consumer
    public void accept(Object obj) {
        ((DrmSessionEventListener.EventDispatcher) obj).drmKeysLoaded();
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.work.impl.model.WorkSpec.a(java.util.List):java.util.List */
    @Override // androidx.arch.core.util.Function
    public Object apply(Object obj) {
        return WorkSpec.WORK_INFO_MAPPER$lambda$1((List) obj);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheKeyFactory
    public String buildCacheKey(DataSpec dataSpec) {
        return CacheKeyFactory.lambda$static$0(dataSpec);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.ExoPlaybackException.a(android.os.Bundle):com.google.android.exoplayer2.ExoPlaybackException */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.ThumbRating.b(android.os.Bundle):com.google.android.exoplayer2.ThumbRating */
    @Override // com.google.android.exoplayer2.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        switch (this.f11005a) {
            case 7:
                return ExoPlaybackException.a(bundle);
            case 8:
                return ThumbRating.fromBundle(bundle);
            default:
                return TrackSelectionParameters.fromBundle(bundle);
        }
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f10) {
        return Transition.lambda$getInterpolator$6(f10);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.crashlytics.FirebaseCrashlytics.a(java.lang.Exception):void */
    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        FirebaseCrashlytics.lambda$init$0(exc);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f11005a) {
            case 5:
                return TopConfigItemUtil.getTimerBurstItemBuilder$lambda$422(i10);
            case 6:
                return TopConfigItemUtil.getDolbyVisionItemBuilder$lambda$157(i10);
            default:
                boolean zIsSwitchOn = ((ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class)).isSwitchOn(160);
                int i11 = zIsSwitchOn ? R.raw.extra_anim_tilt_top_mm_open : R.raw.extra_anim_tilt_top_mm_close;
                C3211a c3211a = new C3211a();
                c3211a.f27802a = R.drawable.ic_vector_config_tilt_top_mm;
                c3211a.b = i11;
                c3211a.f27803c = R.string.fdi;
                c3211a.f27804f = null;
                c3211a.f27805g = zIsSwitchOn;
                c3211a.f27806h = true;
                c3211a.f27807i = null;
                c3211a.d = -1;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                return c3211a;
        }
    }
}
