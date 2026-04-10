package I;

import A.L0;
import A.N0;
import A.T1;
import P5.AbstractC0985a0;
import Te.a;
import V3.InterfaceC1060b;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.view.View;
import androidx.constraintlayout.motion.widget.ViewTransition;
import com.android.camera.Camera;
import com.android.camera.features.mode.idcard.IdCardModule;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardFragment;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.xiaomi.camera.mivi.qcom.bean.ResultOutputData;
import com.xiaomi.idm.api.IDMService;
import com.xiaomi.idm.constant.ResponseCode;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import io.reactivex.CompletableEmitter;
import java.util.concurrent.atomic.AtomicBoolean;
import ob.C3107a;
import ob.r;
import p4.C3134a;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3623a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3624c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f3623a = i10;
        this.b = obj;
        this.f3624c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.constraintlayout.motion.widget.ViewTransition.a(androidx.constraintlayout.motion.widget.ViewTransition, android.view.View[]):void */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = 0;
        Object obj = this.f3624c;
        Object obj2 = this.b;
        switch (this.f3623a) {
            case 0:
                ((b) obj2).a(((InterfaceC1060b) obj).J4());
                break;
            case 1:
                ((O.c) obj2).b();
                ((CompletableEmitter) obj).onComplete();
                break;
            case 2:
                Oc.c cVar = (Oc.c) obj2;
                cVar.getClass();
                Te.a aVar = a.C0103a.f8632a;
                XmsTimeline xmsTimeline = aVar.e;
                if (xmsTimeline != null) {
                    cVar.b.updateState(13);
                    if (!aVar.c(xmsTimeline)) {
                        cVar.m();
                    }
                    cVar.n(2);
                    cVar.d = ((C3134a) obj).e();
                    String str = cVar.f6199a;
                    Log.d(str, "startCompose E ", new Object[0]);
                    ParcelFileDescriptor parcelFileDescriptor = cVar.d;
                    if (parcelFileDescriptor != null) {
                        Log.d(str, "fileDescriptor.valid = " + parcelFileDescriptor.getFileDescriptor().valid(), new Object[0]);
                        xmsTimeline.resetInAndOut();
                        XmsContext.getInstance().exportTimeline(xmsTimeline, cVar.d.getFd(), cVar.f6202g, cVar.f6201f, 30, cVar.f6203h * cVar.f6204i * 10, 1, cVar.f6207l, cVar.f6208m, cVar.f6209n, cVar.f6210o, false, 2);
                    }
                    Log.d(str, "startCompose X", new Object[0]);
                    break;
                }
                break;
            case 3:
                AbstractC0985a0.this.L((ResultOutputData) obj);
                break;
            case 4:
                ((ViewTransition) obj2).lambda$applyTransition$0((View[]) obj);
                break;
            case 5:
                ((FriendWizardFragment) obj2).lambda$onConnectivityStateChanged$2((I0.c) obj);
                break;
            case 6:
                ((MainTopBar) obj2).lambda$onVideoQualityClick$11((View) obj);
                break;
            case 7:
                ((DrmSessionEventListener.EventDispatcher) obj2).lambda$drmKeysLoaded$1((DrmSessionEventListener) obj);
                break;
            case 8:
                ((IDMService) obj2).onAdvertisingResult((ResponseCode.AdvertisingCode) obj);
                break;
            case 9:
                ((View) obj2).announceForAccessibility((String) obj);
                break;
            case 10:
                T1 t1 = ((o3.l) obj2).f27090h;
                if (t1 != null) {
                    o3.p pVar = o3.p.b;
                    AtomicBoolean atomicBoolean = Camera.f12073b2;
                    ((Camera) t1.f154a).Ti().ifPresent(new N0(pVar, i10));
                }
                L0 l02 = (L0) obj;
                if (l02 != null) {
                    l02.run();
                }
                break;
            case 11:
                C3107a c3107a = (C3107a) obj2;
                c3107a.d = C3107a.EnumC0371a.f27163a;
                c3107a.b = new r(c3107a.f27160a, c3107a, (String) obj);
                break;
            default:
                IdCardModule.lambda$clearPrevPictures$1((Uri) obj2, (Uri) obj);
                break;
        }
    }
}
