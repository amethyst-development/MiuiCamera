package Fc;

import A.C0628t2;
import V3.B;
import V3.InterfaceC1084n;
import V3.L;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import ce.o;
import com.android.camera.R;
import com.android.camera.features.mode.cinematic.FragmentCinematicDollyPanel;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import com.android.camera2.compat.theme.custom.mm.manually.WorkSpaceDetailManager;
import com.faceunity.core.listener.OnExecuteListener;
import com.faceunity.toolbox.utils.FULogger;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.Utils;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import e0.q;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import md.C2975a;
import sa.C3323c;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements ObservableOnSubscribe, FragmentBottomMenuBase.a, BaseImageTextAdapter.a, OnExecuteListener, c8.e, Continuation, FlowableOnSubscribe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2847a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f2847a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.manually.WorkSpaceDetailManager.WorkSpaceDetailAdapter.e(com.android.camera.fragment.CommonRecyclerViewHolder, java.lang.String):void */
    @Override // c8.e
    public void b(String str) {
        WorkSpaceDetailManager.WorkSpaceDetailAdapter.lambda$bindAddOrDetailItemLayout$0((CommonRecyclerViewHolder) this.b, str);
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public void d1(int i10, boolean z4, View view) {
        Object obj = this.b;
        switch (this.f2847a) {
            case 3:
                FragmentMimojiBottomList.Fh((FragmentMimojiBottomList) obj, i10);
                break;
            case 4:
            default:
                d2.d dVar = (d2.d) obj;
                CvLensAdapter cvLensAdapter = dVar.b;
                if (cvLensAdapter != null) {
                    cvLensAdapter.setClickEnable(dVar.f20628g);
                }
                if (!dVar.f20628g) {
                    Log.d("CinematicFlareStateContainer", "ignore click due to disabled", new Object[0]);
                } else if (dVar.e != i10) {
                    StringBuilder sbG = Mf.f.g(i10, "onItemSelected: index = ", ", DataRepository.dataItemGlobal().getCurrentMode() = ");
                    q qVarF = Z.a.f();
                    sbG.append(qVarF.B(qVarF.f21573r));
                    LogU.i("CinematicFlareStateContainer", sbG.toString());
                    B bA = B.a();
                    if (bA == null) {
                        Log.e("CinematicFlareStateContainer", "onItemSelected: configChanges = null", new Object[0]);
                    } else {
                        try {
                            com.android.camera.data.data.d dVar2 = dVar.f20625a.getItems().get(i10);
                            String str = dVar2.f12804p;
                            int i11 = dVar2.f12799k;
                            if (i11 > 0) {
                                LogU.i("CinematicFlareStateContainer", "onItemSelected: beautyLensValue = " + str + " displayNameRes = " + Global.getApplication().getString(i11));
                            }
                            str.getClass();
                            G4.a.e("attr_flare", !str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? !str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? "close" : "widescreen" : "normal", "click", "none");
                            dVar.a(i10);
                            L.impl().ifPresent(new com.android.camera.features.mode.pro.rec.b(dVar, i10, 1));
                            bA.Yg(Integer.parseInt(str), i10, dVar.f20627f);
                            InterfaceC1084n.impl().ifPresent(new com.android.camera.features.mode.capture.i(dVar2));
                        } catch (IndexOutOfBoundsException e) {
                            Log.e("CinematicFlareStateContainer", "invalid filter id: " + e.getMessage(), new Object[0]);
                            return;
                        } catch (NumberFormatException e2) {
                            Log.e("CinematicFlareStateContainer", "invalid filter id: " + e2.getMessage(), new Object[0]);
                        }
                    }
                } else if (C0628t2.f402f.d) {
                    view.sendAccessibilityEvent(32768);
                }
                break;
            case 5:
                FragmentCinematicDollyPanel.Cf((FragmentCinematicDollyPanel) obj, view, i10);
                break;
        }
    }

    @Override // com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase.a
    public TextView e(ViewGroup viewGroup) {
        return (TextView) LayoutInflater.from(((U1.a) this.b).f8731a).inflate(R.layout.e7_, viewGroup, false);
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public void onCompleted() {
        ce.n nVar = (ce.n) this.b;
        nVar.getClass();
        Log.d("MIMOJI_EmoticonPresenterImpl", "onCreateSurface: start gif", new Object[0]);
        ce.q qVar = nVar.f11823a;
        qVar.f11830h = 0;
        qVar.d.processorConfig.setEnableDynamicBone(false, false);
        androidx.profileinstaller.c cVar = new androidx.profileinstaller.c(qVar, qVar.f11830h, 1, new o(qVar));
        C2975a c2975a = qVar.b;
        if (c2975a.f24140c) {
            FULogger.d("OffLineRenderHandler", "queueEvent");
            ((ExecutorService) c2975a.f24139a.getValue()).execute(cVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.FlowableOnSubscribe
    public void subscribe(FlowableEmitter it) {
        switch (this.f2847a) {
            case 9:
                ((m3.n) this.b).d = it;
                break;
            default:
                C3323c c3323c = (C3323c) this.b;
                kotlin.jvm.internal.l.f(it, "it");
                c3323c.f28302k = it.serialize();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return Utils.lambda$awaitEvenIfOnMainThread$0((CountDownLatch) this.b, task);
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public void subscribe(ObservableEmitter observableEmitter) {
        ((FragmentLiveReview) this.b).f18789l0 = observableEmitter;
    }
}
