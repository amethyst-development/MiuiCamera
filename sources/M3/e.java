package M3;

import A.W;
import Bg.l;
import android.app.Application;
import android.content.Intent;
import com.android.camera.log.Log;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements c {
    public static final Intent e = new Intent("com.android.traceur.CamReceiver");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f5095a;
    public final ProcessBuilder b = new ProcessBuilder("/system/bin/trigger_perfetto", "cam_open");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ProcessBuilder f5096c = new ProcessBuilder("/system/bin/trigger_perfetto", "cam_close");
    public final ProcessBuilder d = new ProcessBuilder("/system/bin/trigger_perfetto", "cam_lag");

    public e(Application application) {
        this.f5095a = application;
    }

    @Override // M3.c
    public final void a(L3.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal != 55) {
            switch (iOrdinal) {
                case 31:
                case 32:
                case 33:
                    break;
                default:
                    f("cam_lag");
                    break;
            }
        }
    }

    @Override // M3.c
    public final void b() {
        f("cam_close");
    }

    @Override // M3.c
    public final void c() {
        f("cam_open");
    }

    @Override // M3.c
    public final void d(final L3.a aVar, final boolean z4) {
        l.u(Schedulers.computation(), new Runnable() { // from class: M3.d
            @Override // java.lang.Runnable
            public final void run() {
                e eVar = this.f5093a;
                eVar.getClass();
                L3.a aVar2 = aVar;
                int iOrdinal = aVar2.ordinal();
                boolean z7 = z4;
                if (iOrdinal == 31 || iOrdinal == 33) {
                    eVar.e(0, z7, aVar2);
                } else if (iOrdinal == 55) {
                    eVar.e(1, z7, aVar2);
                } else if (z7) {
                    eVar.e(2, true, aVar2);
                }
            }
        });
    }

    public final void e(int i10, boolean z4, L3.a aVar) {
        Intent intent = e;
        intent.setPackage("com.android.traceur");
        intent.putExtra("camera_status", i10);
        intent.putExtra("timeout", z4);
        intent.putExtra("event", aVar.name());
        Application application = this.f5095a;
        if (application != null) {
            application.sendBroadcast(intent, "android.permission.DUMP");
        }
        Log.d("TriggerTrace", "[notifyTraceur] status=" + i10 + "; timeout=" + z4, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(String str) {
        byte b;
        try {
            int iHashCode = str.hashCode();
            if (iHashCode != -527275640) {
                if (iHashCode != -155195206) {
                    b = (iHashCode == 549179682 && str.equals("cam_lag")) ? (byte) 2 : (byte) -1;
                } else if (str.equals("cam_open")) {
                    b = 0;
                }
            } else if (str.equals("cam_close")) {
                b = 1;
            }
            ProcessBuilder processBuilder = b != 0 ? b != 1 ? b != 2 ? null : this.d : this.f5096c : this.b;
            if (processBuilder != null) {
                processBuilder.start();
                Log.d("TriggerTrace", "[traceStart] trigger starting.", new Object[0]);
            }
        } catch (Exception e2) {
            Log.e("TriggerTrace", W.d(e2, "[trigger] IOException "), new Object[0]);
        }
    }
}
