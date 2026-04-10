package Uc;

import android.view.View;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera2.compat.theme.custom.mm.mimoji.MimojiFilterAdapterMM;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.DefaultAnalyticsCollector;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements BaseImageTextAdapter.a, BaseDialogFragment.a, ListenerSet.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8786a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8787c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f8786a = i10;
        this.b = obj;
        this.f8787c = obj2;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public void d1(int i10, boolean z4, View view) {
        FragmentMimojiBottomList.Cf((FragmentMimojiBottomList) this.b, (MimojiFilterAdapterMM) this.f8787c, i10);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f8786a) {
            case 2:
                analyticsListener.onPlaylistMetadataChanged((AnalyticsListener.EventTime) this.b, (MediaMetadata) this.f8787c);
                break;
            default:
                DefaultAnalyticsCollector.lambda$onVideoDisabled$18((AnalyticsListener.EventTime) this.b, (DecoderCounters) this.f8787c, analyticsListener);
                break;
        }
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment.a
    public void onDismiss() {
        switch (this.f8786a) {
            case 1:
                FragmentDollyZoomProcess fragmentDollyZoomProcess = (FragmentDollyZoomProcess) this.b;
                ((RotatableDialogFragment) this.f8787c).Ma(fragmentDollyZoomProcess.getParentFragmentManager());
                fragmentDollyZoomProcess.f14071h0 = false;
                break;
            default:
                FragmentVVProcess fragmentVVProcess = (FragmentVVProcess) this.b;
                ((RotatableDialogFragment) this.f8787c).Ma(fragmentVVProcess.getParentFragmentManager());
                fragmentVVProcess.f18940t0 = false;
                break;
        }
    }
}
