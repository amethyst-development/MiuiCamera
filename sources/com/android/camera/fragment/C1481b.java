package com.android.camera.fragment;

import android.os.IInterface;
import android.os.ResultReceiver;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.fragment.BaseFilterItemAdapter;
import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.d;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;

/* JADX INFO: renamed from: com.android.camera.fragment.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1481b implements c8.e, BaseFilterItemAdapter.b, ListenerSet.Event, CompletableOnSubscribe, BaseDialogFragment.a, d.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f13529a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1481b(Object obj, Object obj2) {
        this.f13529a = obj;
        this.b = obj2;
    }

    @Override // com.xiaomi.continuity.netbus.d.e
    public void a(IInterface iInterface) {
        NetBusManager netBusManager = (NetBusManager) this.f13529a;
        ((com.xiaomi.continuity.netbus.c) iInterface).k0(netBusManager.f18635c, netBusManager.d, (ResultReceiver) this.b);
    }

    @Override // c8.e
    public void b(String str) {
        BaseFilterItemAdapter.lambda$setCloudItemStringRes$2((BaseFilterItemAdapter.b) this.f13529a, (com.android.camera.data.data.b) this.b, str);
    }

    @Override // com.android.camera.fragment.BaseFilterItemAdapter.b
    public void c(String str) {
        ((BaseFilterFragment) this.f13529a).lambda$notifyItemChanged$2((RecyclerView.ViewHolder) this.b, str);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onAudioCodecError((AnalyticsListener.EventTime) this.f13529a, (Exception) this.b);
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment.a
    public void onDismiss() {
        FragmentVVProcess fragmentVVProcess = (FragmentVVProcess) this.f13529a;
        ((RotatableDialogFragment) this.b).Ma(fragmentVVProcess.getParentFragmentManager());
        fragmentVVProcess.f18940t0 = false;
    }

    @Override // io.reactivex.CompletableOnSubscribe
    public void subscribe(CompletableEmitter completableEmitter) throws Exception {
        ((DualVideoModuleBase) this.f13529a).lambda$onConnectivityStateChanged$64((String) this.b, completableEmitter);
    }
}
