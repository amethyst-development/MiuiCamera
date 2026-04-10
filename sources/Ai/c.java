package Ai;

import Mf.f;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.ServiceManager;
import android.util.Log;
import androidx.annotation.RequiresApi;
import ci.C1469a;
import ci.C1470b;
import miuix.core.util.SystemProperties;
import miuix.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(api = 30)
public final class c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f1022l = Boolean.parseBoolean(SystemProperties.get("persist.mimotion.debug", "false"));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f1023a = null;
    public int[] b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f1024c = null;
    public volatile boolean d = false;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1025f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1026g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Handler f1028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Context f1030k;

    public final void a(float f10) {
        if (this.b == null) {
            this.b = new int[this.f1024c.length];
        }
        if (f10 == this.f1029j) {
            return;
        }
        this.f1029j = f10;
        int i10 = 0;
        while (true) {
            int[] iArr = this.b;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = (int) (this.f1024c[i10] * f10);
            i10++;
        }
    }

    public final boolean b(RecyclerView recyclerView) {
        recyclerView.getContext().getPackageName();
        this.f1030k = recyclerView.getContext();
        C1470b.a().getClass();
        if (!C1470b.b()) {
            return false;
        }
        this.f1023a = new int[]{120, 60, 40, 30, 24, 0};
        int[] iArr = null;
        if (C1469a.b == null) {
            C1469a c1469a = new C1469a();
            try {
                c1469a.f11935a = Class.forName("com.xiaomi.mimotion.IMimotionModeService$Stub").getMethod("asInterface", IBinder.class).invoke(null, ServiceManager.getService("MimotionModeService"));
            } catch (Exception unused) {
                Log.e("MiMotionCloudConfig", "M2CloudConfig init failed... ");
            }
            C1469a.b = c1469a;
        }
        Object obj = C1469a.b.f11935a;
        if (obj != null) {
            try {
                iArr = (int[]) obj.getClass().getMethod("getRefreshRateSpeedLimitsDp", null).invoke(obj, null);
            } catch (Exception e) {
                Log.e("MiMotionCloudConfig", "get refresh rate speed limits from cloud failed " + Log.getStackTraceString(e));
            }
        }
        this.f1024c = iArr;
        if (iArr == null) {
            this.f1024c = new int[]{135, 35, 15, 5, 1, 0};
        }
        a(this.f1030k.getResources().getDisplayMetrics().density);
        if (f1022l) {
            Log.d("MiMotionHelper", "===========RefreshRateSpeedLimits===========");
            for (int i10 = 0; i10 < this.b.length; i10++) {
                StringBuilder sbG = f.g(i10, "RefreshRateSpeedLimits[", "] = ");
                sbG.append(this.b[i10]);
                Log.d("MiMotionHelper", sbG.toString());
            }
            Log.d("MiMotionHelper", "===========RefreshRateSpeedLimits===========");
        }
        Handler handler = recyclerView.getHandler();
        if (handler == null) {
            handler = new Handler(Looper.getMainLooper());
        }
        this.f1028i = handler;
        return true;
    }
}
