package A;

import aa.C1171b;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultCallerKt;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.cv.ui.BottomMenuTextView;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentDocPreview;
import com.xiaomi.continuity.netbus.d;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Predicate;
import java.util.concurrent.atomic.AtomicBoolean;
import lc.C2901c;
import mc.C2974a;
import miuix.appcompat.internal.app.widget.ActionBarContextView;
import v3.C3477u;
import za.C3770d;

/* JADX INFO: renamed from: A.g2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0564g2 implements BiFunction, ObservableOnSubscribe, Predicate, X0.f, FlowableOnSubscribe, ActivityResultCallback, ListenerSet.Event, FragmentBottomMenuBase.a, d.InterfaceC0269d, ActionBarContextView.e.a, SingleOnSubscribe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f306a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0564g2(Object obj, int i10) {
        this.f306a = i10;
        this.b = obj;
    }

    @Override // miuix.appcompat.internal.app.widget.ActionBarContextView.e.a
    public void a() {
        ActionBarContextView.p((ActionBarContextView) this.b);
    }

    @Override // io.reactivex.functions.BiFunction
    public Object apply(Object obj, Object obj2) {
        E3.i iVar = (E3.i) obj;
        AtomicBoolean atomicBoolean = Camera.f12073b2;
        Camera camera = (Camera) this.b;
        camera.getClass();
        Log.d(camera.f12097W0, "Basic ui loaded, isAsync : " + ((Boolean) obj2), new Object[0]);
        return iVar;
    }

    @Override // com.xiaomi.continuity.netbus.d.InterfaceC0269d
    public void b(Exception exc) {
        C2974a.b("NetBusDeviceManager", exc, exc.getMessage(), new Object[0]);
        ((C2901c) this.b).b(-1, exc.getMessage());
    }

    @Override // X0.f
    public void d(boolean z4) {
        FragmentDocPreview.Cb((FragmentDocPreview) this.b, z4);
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase.a
    public TextView e(ViewGroup viewGroup) {
        BottomMenuTextView bottomMenuTextView = (BottomMenuTextView) LayoutInflater.from(((FragmentCosmeticMirror) this.b).getActivity()).inflate(R.layout.e7k, viewGroup, false);
        bottomMenuTextView.needAlpha(false);
        return bottomMenuTextView;
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onDrmSessionReleased((AnalyticsListener.EventTime) this.b);
    }

    @Override // androidx.view.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        ActivityResultCallerKt.registerForActivityResult$lambda$0((lf.l) this.b, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.FlowableOnSubscribe
    public void subscribe(FlowableEmitter it) {
        C1171b c1171b = (C1171b) this.b;
        kotlin.jvm.internal.l.f(it, "it");
        c1171b.f10827j = it.serialize();
    }

    @Override // io.reactivex.functions.Predicate
    public boolean test(Object obj) {
        return ((FragmentBottomPopupTips) this.b).Cf((p2.c) obj);
    }

    @Override // io.reactivex.SingleOnSubscribe
    public void subscribe(SingleEmitter emitter) {
        kotlin.jvm.internal.l.f(emitter, "emitter");
        LogU.i("MiScannerHelper", "installScanner: start");
        Context context = ((C3770d) this.b).f30672a;
        emitter.onError(new IllegalStateException("Failed to invoke preload app installation!"));
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        switch (this.f306a) {
            case 1:
                ((FragmentLiveReview) this.b).f18777f0 = observableEmitter;
                break;
            default:
                C3477u c3477u = (C3477u) this.b;
                c3477u.getClass();
                c3477u.f29062i = observableEmitter.serialize();
                break;
        }
    }
}
