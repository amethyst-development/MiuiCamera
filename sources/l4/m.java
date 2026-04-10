package l4;

import A.N;
import android.view.WindowManager;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f23579a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f23580c;
    public final AtomicInteger d = new AtomicInteger(0);
    public final Runtime e = Runtime.getRuntime();

    public final void a() {
        this.f23580c = this.e.maxMemory();
        this.d.set(0);
        long j10 = this.f23580c;
        WindowManager windowManager = (WindowManager) Global.getApplication().getSystemService("window");
        int iWidth = windowManager != null ? windowManager.getCurrentWindowMetrics().getBounds().width() : 1080;
        long j11 = j10 - (iWidth <= 720 ? 20971520L : iWidth <= 1080 ? 41943040L : iWidth <= 1440 ? 62914560L : 83886080L);
        if (C.f23450a.equals(C.e)) {
            this.f23579a = (int) (j11 * 0.6f);
        } else {
            int i10 = (int) (j11 * 0.5f);
            this.f23579a = i10;
            if (62914560 < i10) {
                this.f23579a = 62914560;
            }
        }
        this.b = (int) (this.f23579a * 1.3f);
        StringBuilder sbJ = N.j("MemoryManager", "initLimit: mSavedQueueMemoryLimit = " + this.b, new Object[0], "initMemory: maxMemory=");
        sbJ.append(this.f23580c);
        Log.d("MemoryManager", sbJ.toString(), new Object[0]);
    }
}
