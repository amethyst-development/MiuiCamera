package Ai;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.RequiresApi;
import ci.C1470b;
import com.xiaomi.onetrack.util.ab;
import miuix.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(api = 30)
public final class a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f1005o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int[] f1006p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int[] f1007q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f1008r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1009a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Display f1010c;
    public final Window d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1013h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RecyclerView f1018m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c f1019n;
    public volatile boolean b = false;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1011f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1012g = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1014i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1015j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1016k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1017l = -1;

    /* JADX WARN: Removed duplicated region for block: B:30:0x0089 A[PHI: r2
      0x0089: PHI (r2v23 java.lang.StringBuilder) = (r2v18 java.lang.StringBuilder), (r2v19 java.lang.StringBuilder), (r2v24 java.lang.StringBuilder) binds: [B:47:0x00ce, B:39:0x00af, B:29:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008b A[PHI: r2
      0x008b: PHI (r2v20 java.lang.StringBuilder) = 
      (r2v18 java.lang.StringBuilder)
      (r2v18 java.lang.StringBuilder)
      (r2v19 java.lang.StringBuilder)
      (r2v19 java.lang.StringBuilder)
      (r2v24 java.lang.StringBuilder)
      (r2v24 java.lang.StringBuilder)
     binds: [B:45:0x00ca, B:47:0x00ce, B:37:0x00ab, B:39:0x00af, B:27:0x0083, B:29:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a(RecyclerView recyclerView) {
        Activity activity;
        String str;
        StringBuilder sb2;
        boolean z4;
        boolean z7 = true;
        boolean z10 = false;
        this.f1018m = recyclerView;
        Context context = recyclerView.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                activity = null;
                break;
            } else {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
        }
        this.f1010c = activity != null ? activity.getDisplay() : null;
        this.d = activity != null ? activity.getWindow() : null;
        try {
            if (!f1005o) {
                try {
                    str = (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, "ro.vendor.display.dynamic_refresh_rate");
                } catch (Exception e) {
                    e.printStackTrace();
                    StringBuilder sb3 = new StringBuilder("dynamic params is ");
                    sb3.append((f1006p == null || f1007q == null) ? false : true);
                    Log.i("DynamicRefreshRate recy", sb3.toString());
                    f1005o = true;
                    f1006p = null;
                    f1007q = null;
                }
                if (str == null) {
                    sb2 = new StringBuilder("dynamic params is ");
                    z4 = (f1006p == null || f1007q == null) ? false : true;
                } else {
                    String[] strArrSplit = str.split(":");
                    if (strArrSplit.length != 2) {
                        sb2 = new StringBuilder("dynamic params is ");
                        if (f1006p == null || f1007q == null) {
                        }
                    } else {
                        String[] strArrSplit2 = strArrSplit[0].split(ab.b);
                        String[] strArrSplit3 = strArrSplit[1].split(ab.b);
                        if (strArrSplit3.length != strArrSplit2.length - 1) {
                            sb2 = new StringBuilder("dynamic params is ");
                            if (f1006p == null || f1007q == null) {
                            }
                        } else {
                            f1006p = new int[strArrSplit2.length];
                            for (int i10 = 0; i10 < strArrSplit2.length; i10++) {
                                f1006p[i10] = Integer.parseInt(strArrSplit2[i10]);
                            }
                            f1007q = new int[strArrSplit3.length];
                            for (int i11 = 0; i11 < strArrSplit3.length; i11++) {
                                f1007q[i11] = Integer.parseInt(strArrSplit3[i11]);
                            }
                            StringBuilder sb4 = new StringBuilder("dynamic params is ");
                            sb4.append((f1006p == null || f1007q == null) ? false : true);
                            Log.i("DynamicRefreshRate recy", sb4.toString());
                            f1005o = true;
                            if (this.f1010c != null) {
                            }
                        }
                        z7 = false;
                    }
                }
                sb2.append(z4);
                Log.i("DynamicRefreshRate recy", sb2.toString());
                f1005o = true;
                z7 = false;
            } else if (f1006p == null || f1007q == null) {
                z7 = false;
            } else if (this.f1010c != null || this.d == null) {
            }
            this.f1009a = z7;
            if (!z7) {
                Log.e("DynamicRefreshRate recy", "dynamic is not enable");
            }
            if (this.f1010c == null || this.d == null) {
                return;
            }
            if (C1470b.f11936a) {
                c cVar = new c();
                this.f1019n = cVar;
                if (!cVar.b(recyclerView)) {
                    this.f1019n = null;
                }
            }
            int[] iArr = f1006p;
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            this.f1013h = iArr[0];
        } catch (Throwable th2) {
            StringBuilder sb5 = new StringBuilder("dynamic params is ");
            if (f1006p != null && f1007q != null) {
                z10 = true;
            }
            sb5.append(z10);
            Log.i("DynamicRefreshRate recy", sb5.toString());
            f1005o = true;
            throw th2;
        }
    }

    public final void a(int i10, boolean z4) {
        Display.Mode[] supportedModes = this.f1010c.getSupportedModes();
        Window window = this.d;
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (i10 == this.f1017l || supportedModes == null) {
            return;
        }
        this.f1017l = i10;
        for (Display.Mode mode : supportedModes) {
            if (Math.abs(mode.getRefreshRate() - i10) <= 1.0f) {
                if (z4 || hashCode() == f1008r || mode.getRefreshRate() > this.f1017l) {
                    f1008r = hashCode();
                    StringBuilder sb2 = new StringBuilder();
                    androidx.concurrent.futures.a.h(sb2, f1008r, " set Refresh rate to: ", i10, ", mode is: ");
                    sb2.append(mode.getModeId());
                    Log.i("DynamicRefreshRate recy", sb2.toString());
                    attributes.preferredDisplayModeId = mode.getModeId();
                    window.setAttributes(attributes);
                    return;
                }
                return;
            }
        }
    }
}
