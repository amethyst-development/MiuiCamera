package X0;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.guide.DualScreenManager;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.Disposable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements ListenerSet.Event, BaseDialogFragment.a, DualScreenManager.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f10008a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, Object obj2) {
        this.f10008a = obj;
        this.b = obj2;
    }

    public void a(String str, boolean z4) {
        ((SingleEmitter) this.f10008a).onSuccess(Boolean.valueOf(TextUtils.equals(str, "com.miui.mediaeditor") && z4));
        ((File) this.b).delete();
    }

    @Override // com.android.camera.guide.DualScreenManager.a
    public void b() {
        DualScreenManager dualScreenManager = (DualScreenManager) this.f10008a;
        Disposable disposable = dualScreenManager.d;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = dualScreenManager.d;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            dualScreenManager.d = null;
        }
        ((Activity) this.b).finish();
        G0.b.b.a().a("mainScreen_finish", false);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        DefaultAnalyticsCollector.lambda$onAudioDisabled$9((AnalyticsListener.EventTime) this.f10008a, (DecoderCounters) this.b, (AnalyticsListener) obj);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment.a
    public void onDismiss() {
        FragmentVVProcess fragmentVVProcess = (FragmentVVProcess) this.f10008a;
        ((RotatableDialogFragment) this.b).Ma(fragmentVVProcess.getParentFragmentManager());
        fragmentVVProcess.animateViews(1, true, (View) fragmentVVProcess.f18917i);
        fragmentVVProcess.f18919j.setVisibility(0);
        fragmentVVProcess.f18940t0 = false;
    }
}
