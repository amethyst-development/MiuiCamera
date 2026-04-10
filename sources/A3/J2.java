package A3;

import A.C0542c0;
import Nc.o;
import com.android.camera.fragment.manually.FragmentManually;
import com.android.camera.log.Log;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milab.videosdk.XmsVideoClip;
import java.util.ArrayList;
import vb.AbstractC3502a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f509a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f510c;

    public /* synthetic */ J2(Object obj, int i10, int i11) {
        this.f509a = i11;
        this.f510c = obj;
        this.b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f509a) {
            case 0:
                K2 k22 = (K2) this.f510c;
                k22.getClass();
                StringBuilder sb2 = new StringBuilder("recordMessage msg: ");
                int i10 = this.b;
                Log.d("VlogProRecorder", C0542c0.k(sb2, " X", i10), new Object[0]);
                switch (i10) {
                    case 1:
                        k22.i();
                        k22.f538t = 0;
                        Nc.o oVar = (Nc.o) k22.f530l.f19141l.get(k22.f531m);
                        Log.d("VlogProRecorder", "prepareRecording " + oVar.toString(), new Object[0]);
                        long j10 = oVar.b + 60;
                        k22.f537s = j10;
                        int iLongValue = 0;
                        for (int i11 = 0; i11 < k22.f531m; i11++) {
                            iLongValue = (int) (((Long) k22.f530l.f19139j.get(i11)).longValue() + ((long) iLongValue));
                        }
                        XmsVideoClip videoClip = k22.f527i.getVideoClip(0);
                        videoClip.removeAllEffect();
                        ArrayList<o.a> arrayList = oVar.f5783c;
                        for (int i12 = 0; i12 < arrayList.size(); i12++) {
                            videoClip.appendVideoEffect(arrayList.get(i12).f5785c, arrayList.get(i12).b);
                        }
                        videoClip.setInAndOut(0L, j10);
                        long j11 = iLongValue;
                        k22.f528j.getAudioClip(0).setInAndOut(j11, j10 + j11);
                        XmsContext.getInstance().seekTimeline(k22.f526h, 0L, 0);
                        k22.h();
                        break;
                    case 2:
                        Log.d("VlogProRecorder", "startRecording index: " + k22.f531m, new Object[0]);
                        k22.f539u = System.currentTimeMillis();
                        XmsTimeline xmsTimeline = k22.f526h;
                        String str = k22.f542y;
                        int i13 = k22.f534p;
                        int i14 = k22.f535q;
                        xmsTimeline.startRecordPreview(str, i13, i14, 30, i13 * i14 * 10, 1, 44100, 2, 96000, -k22.f536r);
                        k22.g(3);
                        break;
                    case 3:
                        k22.g(4);
                        break;
                    case 4:
                        k22.g(3);
                        k22.f539u = System.currentTimeMillis();
                        break;
                    case 5:
                        k22.g(6);
                        break;
                    case 6:
                        k22.f538t = 0;
                        K2.b(k22.f542y);
                        k22.i();
                        k22.h();
                        k22.g(2);
                        break;
                }
                Log.d("VlogProRecorder", K2.j.g(i10, "recordMessage msg: ", " E"), new Object[0]);
                break;
            case 1:
                FragmentManually fragmentManually = (FragmentManually) this.f510c;
                if (fragmentManually.f14312c.getAdapter() != null) {
                    fragmentManually.f14312c.getAdapter().notifyItemChanged(this.b);
                }
                break;
            default:
                AbstractC3502a.InterfaceC0418a interfaceC0418a = ((AbstractC3502a) this.f510c).f29252a;
                if (interfaceC0418a != null) {
                    interfaceC0418a.onError(this.b);
                }
                break;
        }
    }
}
