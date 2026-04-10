package A;

import A3.C0680f;
import Dh.n;
import android.net.Uri;
import android.view.MenuItem;
import androidx.view.result.ActivityResult;
import androidx.view.result.ActivityResultCallback;
import com.android.camera.R;
import com.android.camera.fragment.top.FragmentTopConfig;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.google.android.exoplayer2.extractor.BinarySearchSeeker;
import com.google.android.exoplayer2.extractor.FlacStreamMetadata;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponentDeferredProxy;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import lc.C2901c;
import p5.InterfaceC3138d;
import rb.h;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N1 implements CompletableOnSubscribe, ActivityResultCallback, n.b, InterfaceC3138d, BinarySearchSeeker.SeekTimestampConverter, Deferred.DeferredHandler, C2901c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f112a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.Camera.Pi(android.os.Bundle):void, com.android.camera.Camera.i.run():void, com.android.camera.fragment.subtitle.FragmentSubtitle.V7(com.android.camera.module.video.z):void, com.android.camera.fragment.top.FragmentTopConfig.onClick(android.view.View):void, com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment.<init>():void, com.google.android.exoplayer2.extractor.flac.FlacBinarySearchSeeker.<init>(com.google.android.exoplayer2.extractor.FlacStreamMetadata, int, long, long):void, com.google.firebase.crashlytics.internal.CrashlyticsNativeComponentDeferredProxy.<init>(com.google.firebase.inject.Deferred<com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent>):void] */
    public /* synthetic */ N1(Object obj) {
        this.f112a = obj;
    }

    @Override // p5.InterfaceC3138d
    public String a(int i10) {
        return ((FragmentTopConfig) this.f112a).getResources().getQuantityString(R.plurals.ep6, i10, Integer.valueOf(i10));
    }

    @Override // lc.C2901c.a
    public void b(int i10, String str) {
        ((h.c) this.f112a).b(i10, str);
    }

    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void handle(Provider provider) {
        ((CrashlyticsNativeComponentDeferredProxy) this.f112a).lambda$new$0(provider);
    }

    @Override // androidx.view.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        Uri data;
        ActivityResult activityResult = (ActivityResult) obj;
        int i10 = WmSettingFragment.f15131B0;
        WmSettingFragment wmSettingFragment = (WmSettingFragment) this.f112a;
        wmSettingFragment.getClass();
        if (activityResult.getData() == null || (data = activityResult.getData().getData()) == null) {
            return;
        }
        wmSettingFragment.f15138i0.i(data);
        G4.a.h("signature_write_save", wmSettingFragment.f15145p0.l().f28812c.a());
    }

    @Override // Dh.n.b
    public void onMenuItemClick(MenuItem menuItem) {
        FragmentLiveMasterReview fragmentLiveMasterReview = (FragmentLiveMasterReview) this.f112a;
        fragmentLiveMasterReview.getClass();
        int itemId = menuItem.getItemId();
        Rc.a.impl().ifPresent(new B(27));
        if (itemId == R.id.fp_) {
            fragmentLiveMasterReview.getBaseModule().ifPresent(new C0680f(18));
            fragmentLiveMasterReview.mf(true, true);
        } else {
            if (itemId != R.id.fqu) {
                return;
            }
            fragmentLiveMasterReview.getBaseModule().ifPresent(new C0558f1(29));
            fragmentLiveMasterReview.mf(false, false);
        }
    }

    @Override // io.reactivex.CompletableOnSubscribe
    public void subscribe(CompletableEmitter completableEmitter) {
        ((B2.b) this.f112a).f1055u = completableEmitter;
    }

    @Override // com.google.android.exoplayer2.extractor.BinarySearchSeeker.SeekTimestampConverter
    public long timeUsToTargetTime(long j10) {
        return ((FlacStreamMetadata) this.f112a).getSampleNumber(j10);
    }
}
