package M3;

import Bg.l;
import Wb.f;
import android.app.Application;
import android.content.Intent;
import com.android.camera.log.LogP;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Intent f5090c = new Intent("com.android.traceur.AppReceiver");
    public static final int d = f.e("max.file.size.mb", 30);
    public static final int e = f.e("max.duration.min", 1440);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5091f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f5092a;
    public volatile boolean b = false;

    static {
        f5091f = f.e("max.trace.count", L3.b.b == 2 ? 50 : 3);
    }

    public b(Application application) {
        this.f5092a = application;
    }

    @Override // M3.c
    public final void a(L3.a aVar) {
        if (this.b) {
            LogP.i("AppTrace", "already dump Perfetto Trace, ignore this action");
        } else {
            l.u(Schedulers.computation(), new a(0, this, aVar));
        }
    }

    @Override // M3.c
    public final void b() {
        Intent intent = f5090c;
        intent.setPackage("com.android.traceur");
        intent.putExtra("ACTION", "traceutil_stop");
        Application application = this.f5092a;
        if (application != null) {
            application.sendBroadcast(intent, "android.permission.DUMP");
        }
    }

    @Override // M3.c
    public final void c() {
        this.b = false;
        Intent intent = f5090c;
        intent.setPackage("com.android.traceur");
        intent.putExtra("ACTION", "traceutil_start");
        intent.putExtra("TAGS", "freq,sched,gfx,camera,input,hal,binder_driver,camera_memory");
        intent.putExtra("SINGLE_CPU_BUFFER", 4096);
        intent.putExtra("MAX_FILE_SIZE_MB", d);
        intent.putExtra("ATRACE_APPS", true);
        intent.putExtra("LONG_TRACE", false);
        intent.putExtra("DURATION_MIN", e);
        intent.putExtra("INTENT_MAX_COUNT", f5091f);
        Application application = this.f5092a;
        if (application != null) {
            application.sendBroadcast(intent, "android.permission.DUMP");
        }
    }

    @Override // M3.c
    public final void d(L3.a aVar, boolean z4) {
    }
}
