package Ka;

import A.C0644w3;
import A3.W;
import android.opengl.EGLContext;
import android.util.Size;
import com.android.camera.R;
import com.android.camera.effect.EffectController;
import com.android.camera.fragment.zoomring.FragmentZoomRing;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import s3.C3305a;
import v3.C3479w;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4304a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4305c;

    public /* synthetic */ m(Object obj, boolean z4, int i10) {
        this.f4304a = i10;
        this.f4305c = obj;
        this.b = z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        switch (this.f4304a) {
            case 0:
                r rVar = (r) this.f4305c;
                boolean z4 = this.b;
                rVar.getClass();
                Log.v("LiveShotManager", "[KTP]updateLiveShot: E");
                if (z4) {
                    StringBuilder sb2 = new StringBuilder("startLiveShot E: mSupportEis = ");
                    sb2.append(rVar.f4339z);
                    sb2.append(",isSupportLiveShotV2_5 = ");
                    boolean z7 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    c3593b.getClass();
                    sb2.append(C3593b.x0());
                    Log.d("LiveShotManager", sb2.toString(), new Object[0]);
                    synchronized (rVar.b) {
                        try {
                            if (rVar.f4317a.get().getModuleState().isDeparted()) {
                                Log.w("LiveShotManager", "startLiveShot Failed: mModule isDeparted", new Object[0]);
                            } else {
                                boolean zW0 = c3593b.w0();
                                if (!rVar.f4339z && zW0 && !C3593b.x0()) {
                                    rVar.n();
                                    rVar.h();
                                }
                                if (rVar.f4318c == null) {
                                    EGLContext eGLContext = rVar.f4317a.get().getModuleCallback().Cf().f27132p.f1146h;
                                    Ge.a aVar = rVar.f4317a.get().getColorSpaceDescription().f3103a;
                                    if (aVar == Ge.a.b) {
                                        boolean zC = Wb.f.c("debug.config.video.p3.encode.support", false);
                                        Log.d("LiveShotManager", "isDisplayP3VideoEncodingEnabled: " + zC, new Object[0]);
                                        Ge.a aVar2 = !zC ? Ge.a.f3097a : aVar;
                                        String str = r.p() ? MimeTypes.VIDEO_H265 : MimeTypes.VIDEO_H264;
                                        if (zW0 || C3593b.x0()) {
                                            Size sizeM = rVar.m();
                                            d dVar = new d(sizeM, str, eGLContext, !rVar.f4339z, aVar, aVar2, rVar.d, rVar.f4337x);
                                            Log.d("CircularMediaRecorderV2", C0644w3.j("CircularMediaRecorder videoSize ", sizeM), new Object[0]);
                                            rVar.f4318c = dVar;
                                        } else {
                                            rVar.f4318c = new b(rVar.m(), str, eGLContext, !rVar.f4339z, aVar, aVar2, rVar.d, rVar.f4337x);
                                        }
                                    }
                                }
                                b bVar = rVar.f4318c;
                                int i10 = ((C3305a) rVar.f4317a.get().getAppStateMgr()).f28147c;
                                bVar.getClass();
                                Log.d("CircularMediaRecorder", "setOrientationHint(): " + i10, new Object[0]);
                                bVar.e = i10;
                                rVar.f4318c.m();
                                rVar.f4320g = true;
                                EffectController.q().a(rVar);
                                if (c3593b.v0()) {
                                    rVar.x(rVar.f4320g);
                                } else {
                                    rVar.j(true);
                                }
                                Log.d("LiveShotManager", "startLiveShot X", new Object[0]);
                            }
                        } catch (Exception e) {
                            Log.w("LiveShotManager", "startLiveShot: " + e.getMessage(), new Object[0]);
                        }
                    }
                } else {
                    rVar.v(false);
                }
                if (rVar.f4317a.get() != null && rVar.f4317a.get().getCameraManager() != null) {
                    rVar.f4317a.get().getCameraManager().N().c().ifPresent(new W(z4, 3));
                }
                Log.v("LiveShotManager", "[KTP]updateLiveShot: X");
                return;
            case 1:
                FragmentZoomRing fragmentZoomRing = (FragmentZoomRing) this.f4305c;
                if (!fragmentZoomRing.isAdded() || this.b) {
                    return;
                }
                fragmentZoomRing.b.announceForAccessibility(fragmentZoomRing.getString(R.string.et1, fragmentZoomRing.getString(R.string.ex4, String.valueOf(fragmentZoomRing.f15365f))));
                return;
            default:
                ((C3479w) this.f4305c).a(this.b);
                return;
        }
    }
}
