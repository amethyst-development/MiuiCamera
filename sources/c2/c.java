package c2;

import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.fragment.film.FragmentFilmDreamProcess;
import com.android.camera.fragment.film.FragmentTimeBackflowProcess;
import com.faceunity.core.avatar.avatar.TransForm;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUCoordinate3DData;
import com.faceunity.core.listener.OnExecuteListener;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.continuity.netbus.NetBusManager;
import com.xiaomi.continuity.netbus.d;
import lc.C2901c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements BaseDialogFragment.a, ListenerSet.Event, d.InterfaceC0269d, OnExecuteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11635a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11636c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f11635a = i10;
        this.f11636c = obj;
        this.b = obj2;
    }

    @Override // com.xiaomi.continuity.netbus.d.InterfaceC0269d
    public void b(Exception exc) {
        C2901c c2901c = (C2901c) this.b;
        ((NetBusManager) this.f11636c).getClass();
        NetBusManager.b(exc, c2901c);
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        AnalyticsListener analyticsListener = (AnalyticsListener) obj;
        switch (this.f11635a) {
            case 2:
                analyticsListener.onDownstreamFormatChanged((AnalyticsListener.EventTime) this.f11636c, (MediaLoadData) this.b);
                break;
            default:
                analyticsListener.onMetadata((AnalyticsListener.EventTime) this.f11636c, (Metadata) this.b);
                break;
        }
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public void onCompleted() {
        nd.e eVar = (nd.e) this.f11636c;
        String str = (String) this.b;
        FUCoordinate3DData position = eVar.b.getAvatars().get(0).transForm.getPosition();
        if (!TtmlNode.TAG_BODY.equals(str) || position == null) {
            return;
        }
        TransForm transForm = ((Avatar) eVar.e.b).transForm;
        if (position.getZ() == 0.0f) {
            position = eVar.g();
        }
        transForm.setPosition(position, false);
        eVar.h();
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment.a
    public void onDismiss() {
        switch (this.f11635a) {
            case 0:
                FragmentFilmDreamProcess fragmentFilmDreamProcess = (FragmentFilmDreamProcess) this.f11636c;
                ((RotatableDialogFragment) this.b).Ma(fragmentFilmDreamProcess.getParentFragmentManager());
                fragmentFilmDreamProcess.f14193h0 = false;
                break;
            default:
                FragmentTimeBackflowProcess fragmentTimeBackflowProcess = (FragmentTimeBackflowProcess) this.f11636c;
                ((RotatableDialogFragment) this.b).Ma(fragmentTimeBackflowProcess.getParentFragmentManager());
                fragmentTimeBackflowProcess.f14246e0 = false;
                break;
        }
    }
}
