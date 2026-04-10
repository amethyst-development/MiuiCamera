package Be;

import A.RunnableC0616r0;
import Me.t;
import V3.F;
import com.android.camera.log.Log;
import com.android.camera.module.DollyZoomModule;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milab.videosdk.XmsAudioClip;
import com.xiaomi.milab.videosdk.XmsAudioFilter;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1105a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1106c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ c(Object obj, boolean z4, int i10) {
        this.f1105a = i10;
        this.f1106c = obj;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1105a) {
            case 0:
                ((t) this.f1106c).f5555a = this.b;
                break;
            case 1:
                Oc.c cVar = (Oc.c) this.f1106c;
                if (cVar.f6212q != null && cVar.f6214s) {
                    boolean z4 = this.b;
                    cVar.f6217v = z4;
                    Log.d(cVar.f6199a, "setMuteVideo: ", new Object[0]);
                    if (!z4) {
                        Bg.l.u(CameraSchedulers.sSDKScheduler, new RunnableC0616r0(cVar, 7));
                    }
                    XmsAudioClip audioClip = cVar.f6212q.getAudioClip(0);
                    if (audioClip != null) {
                        XmsAudioFilter xmsAudioFilterAppendEffect = audioClip.appendEffect("audio.volume", "");
                        if (!z4) {
                            xmsAudioFilterAppendEffect.setDoubleParam("volume.percent", 1.0d);
                        } else {
                            xmsAudioFilterAppendEffect.setDoubleParam("volume.percent", 0.0d);
                        }
                        break;
                    }
                }
                break;
            default:
                DollyZoomModule.lambda$checkLastVideoValid$4(this.b, (F) this.f1106c);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ c(boolean z4, F f10) {
        this.f1105a = 2;
        this.b = z4;
        this.f1106c = f10;
    }
}
