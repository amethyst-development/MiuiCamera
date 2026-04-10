package A;

import android.view.View;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import com.faceunity.core.listener.OnExecuteListener;
import com.google.android.datatransport.Transformer;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.firebase.sessions.EventGDTLogger;
import com.google.firebase.sessions.SessionEvent;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import f0.C2309k;
import f0.C2310l;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* JADX INFO: renamed from: A.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0577j0 implements ObservableOnSubscribe, FlowableOnSubscribe, ListenerSet.Event, Transformer, BaseImageTextAdapter.a, OnExecuteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f322a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0577j0(Object obj, int i10) {
        this.f322a = i10;
        this.b = obj;
    }

    @Override // com.google.android.datatransport.Transformer
    public Object apply(Object obj) {
        return ((EventGDTLogger) this.b).encode((SessionEvent) obj);
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public void d1(int i10, boolean z4, View view) {
        d2.b bVar = (d2.b) this.b;
        C2310l c2310l = bVar.b;
        CvLensAdapter cvLensAdapter = bVar.f20619c;
        if (cvLensAdapter != null) {
            cvLensAdapter.setClickEnable(bVar.f20623i);
        }
        if (!bVar.f20623i) {
            Log.d("BeautyLensStateContainer", "ignore click due to disabled", new Object[0]);
            return;
        }
        StringBuilder sbG = Mf.f.g(i10, "onItemSelected: index = ", ", DataRepository.dataItemGlobal().getCurrentMode() = ");
        e0.q qVarF = Z.a.f();
        sbG.append(qVarF.B(qVarF.f21573r));
        LogU.i("BeautyLensStateContainer", sbG.toString());
        if (bVar.f20621g == i10) {
            if (C0628t2.f402f.d) {
                view.sendAccessibilityEvent(32768);
                return;
            }
            return;
        }
        StringBuilder sbG2 = Mf.f.g(i10, "onItemSelected: index = ", ", DataRepository.dataItemGlobal().getCurrentMode() = ");
        e0.q qVarF2 = Z.a.f();
        sbG2.append(qVarF2.B(qVarF2.f21573r));
        LogU.i("BeautyLensStateContainer", sbG2.toString());
        V3.B bA = V3.B.a();
        if (bA == null) {
            Log.e("BeautyLensStateContainer", "onItemSelected: configChanges = null", new Object[0]);
            return;
        }
        try {
            String str = c2310l.getItems().get(i10).f12804p;
            int i11 = c2310l.getItems().get(i10).f12799k;
            if (i11 > 0) {
                LogU.i("BeautyLensStateContainer", "onItemSelected: beautyLensValue = " + str + " displayNameRes = " + Global.getApplication().getString(i11));
            }
            G4.a.f("attr_beauty_lens_id", str, "click", "none");
            bA.D9(str);
            bVar.a(i10);
        } catch (IndexOutOfBoundsException e) {
            Log.e("BeautyLensStateContainer", "invalid filter id: " + e.getMessage(), new Object[0]);
        } catch (NumberFormatException e2) {
            Log.e("BeautyLensStateContainer", "invalid filter id: " + e2.getMessage(), new Object[0]);
        }
    }

    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onSeekProcessed((AnalyticsListener.EventTime) this.b);
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public void onCompleted() {
        hd.f fVar = (hd.f) this.b;
        fVar.G();
        C2309k c2309k = (C2309k) Z.a.i().v(C2309k.class);
        String str = fVar.f22474s.f8617r;
        AvatarItem avatarItem = (AvatarItem) fVar.f22447e0.e.f3500a;
        AvatarItem avatarItem2 = (AvatarItem) fVar.f22474s.a(1);
        if (avatarItem2 != null) {
            if (avatarItem2.equals(avatarItem) || avatarItem2.getCurrentState() < 5) {
                return;
            }
            fVar.f22447e0.a(Gd.d.f3091h.g().indexOf(avatarItem2));
            return;
        }
        c2309k.reset(184);
        Z.a.g().f20615r = false;
        fVar.f22447e0.c();
        if (TtmlNode.TAG_BODY.equals(str)) {
            fVar.f22447e0.e();
        }
        fVar.f22447e0.a(Gd.d.f3091h.h());
        fVar.f22447e0.n(-1);
        fVar.f22476t.post(new gd.h(fVar, 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        switch (this.f322a) {
            case 0:
                ((C0602o0) this.b).e = observableEmitter;
                break;
            case 1:
            default:
                ((o3.l) this.b).d = observableEmitter;
                break;
            case 2:
                ((Tc.l) this.b).f8557k = observableEmitter;
                break;
        }
    }

    @Override // io.reactivex.FlowableOnSubscribe
    public void subscribe(FlowableEmitter flowableEmitter) {
        ((B3.b) this.b).f1063c = flowableEmitter;
    }
}
