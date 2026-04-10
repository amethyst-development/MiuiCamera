package aa;

import K4.p;
import V1.A;
import We.n;
import We.s;
import Xb.C;
import android.os.SystemClock;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.perftools.memory.loader.CamLibLoader;
import e3.C2253a;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2253a f10832a = new C2253a();
    public static final n b = Ag.a.w(new J9.c(4));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicInteger f10833c = new AtomicInteger();
    public static final File d = new File(Global.getContext().getFilesDir(), "hand_gesture_model");
    public static final a e = new a();

    public static final class a implements C.a {
        @Override // Xb.C.a
        public final void a() {
            p pVar = new p(3);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            pVar.invoke();
            Log.d("HandGestureManager", A.c(SystemClock.elapsedRealtime() - jElapsedRealtime, "onInitProcess: costTime="), new Object[0]);
        }

        @Override // Xb.C.a
        public final void b() {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C2253a c2253a = e.f10832a;
            synchronized (c2253a) {
                if (c2253a.b) {
                    c2253a.f21582a.unInit();
                    CamLibLoader.unloadLibrary("camera_mi_handgesture");
                    c2253a.b = false;
                }
            }
            s sVar = s.f9920a;
            Log.d("HandGestureManager", A.c(SystemClock.elapsedRealtime() - jElapsedRealtime, "onReleaseProcess: costTime="), new Object[0]);
        }
    }
}
