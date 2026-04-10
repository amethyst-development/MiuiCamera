package M3;

import A.RunnableC0616r0;
import Bg.l;
import P5.W0;
import android.app.Application;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.Trace;
import android.view.View;
import android.view.WindowInsets;
import bi.g;
import com.android.camera.fragment.dual.FragmentZoomPanel;
import com.android.camera.log.LogP;
import com.android.camera.module.Camera2Module;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.offline.DownloadHelper;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.util.Iterator;
import java.util.Locale;
import kc.d;
import ob.k;
import ob.q;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5088a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5089c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f5088a = i10;
        this.b = obj;
        this.f5089c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService.a(com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService, android.app.job.JobParameters):void */
    @Override // java.lang.Runnable
    public final void run() {
        IllegalStateException illegalStateException;
        switch (this.f5088a) {
            case 0:
                b bVar = (b) this.b;
                L3.a aVar = (L3.a) this.f5089c;
                bVar.b = true;
                LogP.i("AppTrace", "auto dump trace 2.0 version start perfetto trace");
                String strName = aVar.name();
                Trace.beginSection(strName + "_TIMEOUT");
                Locale locale = Locale.ENGLISH;
                LogP.i("AppTrace", "dumpTrace for event = " + strName);
                Intent intent = b.f5090c;
                intent.setPackage("com.android.traceur");
                intent.putExtra("ACTION", "traceutil_dump");
                intent.putExtra("FILE_PREFIX", "MiCam-" + strName + "-");
                Application application = bVar.f5092a;
                if (application != null) {
                    application.sendBroadcast(intent, "android.permission.DUMP");
                }
                Trace.endSection();
                l.v(Schedulers.computation(), new RunnableC0616r0(bVar, 6), C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
                break;
            case 1:
                FragmentZoomPanel.this.Zh((FragmentZoomPanel.c) this.f5089c);
                break;
            case 2:
                g gVar = (g) this.b;
                gVar.getClass();
                WindowInsets rootWindowInsets = ((View) this.f5089c).getRootWindowInsets();
                if (rootWindowInsets != null) {
                    gVar.f11587a.f(rootWindowInsets);
                }
                break;
            case 3:
                ((Camera2Module) this.b).lambda$onShutter$31((W0) this.f5089c);
                break;
            case 4:
                ((MainTopBar) this.b).lambda$onVideoFpsClick$32((View) this.f5089c);
                break;
            case 5:
                ((JobInfoSchedulerService) this.b).lambda$onStartJob$0((JobParameters) this.f5089c);
                break;
            case 6:
                ((DownloadHelper) this.b).lambda$onMediaPreparationFailed$5((IOException) this.f5089c);
                break;
            case 7:
                kc.d dVar = (kc.d) this.b;
                dVar.f23307c.removeCallbacks(dVar.e);
                boolean z4 = dVar.f23315m;
                d.a aVar2 = (d.a) this.f5089c;
                if (z4) {
                    illegalStateException = new IllegalStateException("Service is unbinding. Ignoring " + aVar2);
                } else if (!dVar.f23306a.offer(aVar2)) {
                    illegalStateException = new IllegalStateException("Failed to add to queue: " + aVar2);
                } else if (dVar.f23313k != null) {
                    dVar.l();
                } else if (!dVar.f23314l) {
                    kc.d dVar2 = dVar.d;
                    kc.c cVar = dVar.f23311i;
                    Context context = dVar.f23308f;
                    Intent intent2 = dVar.f23309g;
                    if (!context.bindService(intent2, 1, cVar, dVar2)) {
                        kc.d.b(aVar2, new IllegalStateException("Failed to bind to service " + intent2));
                    } else {
                        dVar.f23314l = true;
                    }
                }
                kc.d.b(aVar2, illegalStateException);
                break;
            default:
                Iterator it = ((q) this.b).b.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).onClientRejectAck((String) this.f5089c);
                }
                break;
        }
    }
}
