package P9;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f7687k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Method f7688l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Method f7689m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f7690n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static int f7691o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile c f7692p;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f7694c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f7699j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f7693a = null;
    public long d = 0;
    public long e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f7695f = {4194304, ViewCompat.MEASURED_SIZE_MASK, 4194560, ViewCompat.MEASURED_SIZE_MASK, 4194816, ViewCompat.MEASURED_SIZE_MASK, 16777216, 0, 12582912, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f7696g = {1082146816, 4095, 1082147072, 4095, 1082130432, 4095, 1082130688, 4095, 1082130944, 4095, 1082147328, 4095};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f7697h = {1082130432, 4095, 1082146816, 4095, 1082130688, 4095, 1082147072, 4095, 1087242240, 3276810};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f7698i = {1086324736, 1, 1082146816, 4095, 1082130432, 4095, 1082147072, 4095, 1082130688, 4095, 1082130944, 4095, 1082147328, 4095, 1086603264, 7, 1086570496, 248};

    static {
        boolean z4 = C3593b.f29847h;
        f7687k = C3593b.C0436b.f29857a.e.E();
        f7688l = null;
        f7689m = null;
        f7690n = 0;
        f7691o = 0;
        f7692p = null;
    }

    public c() {
        this.b = null;
        this.f7694c = null;
        C3593b c3593b = C3593b.C0436b.f29857a;
        this.f7699j = c3593b.e.C();
        if (!C3594c.f29863i) {
            d("android.util.BoostFramework");
        } else if (!d("android.perf.MTKBoostFramework")) {
            d("android.util.MtkBoostFramework");
        }
        try {
            boolean z4 = C3593b.f29847h;
            if (c3593b.e.q2()) {
                Class<?> cls = Class.forName("miui.process.ProcessManager");
                this.f7694c = cls.getMethod("beginSchedThreads", int[].class, Long.TYPE, Integer.TYPE);
                Constructor<?> constructor = cls.getConstructor(null);
                constructor.setAccessible(true);
                this.b = constructor.newInstance(null);
            }
        } catch (Exception e) {
            Log.e("BoostFrameworkImpl", "BoostFrameworkImpl#initSpeedUI: " + e.getMessage(), e);
        }
    }

    public static c b() {
        if (f7692p == null) {
            synchronized (c.class) {
                try {
                    if (f7692p == null) {
                        f7692p = new c();
                    }
                } finally {
                }
            }
        }
        return f7692p;
    }

    @JacocoIgnore(ignore = false, key = "isNeedSpeedUI", type = 0)
    public static int c(View view) {
        int iIntValue;
        if (f7690n == 0) {
            int i10 = 0;
            try {
                Method method = Class.forName("android.view.View").getMethod("getThreadedRenderer", null);
                method.setAccessible(true);
                Object objInvoke = method.invoke(view, null);
                Class<? super Object> superclass = objInvoke.getClass().getSuperclass();
                Method declaredMethod = superclass.getDeclaredMethod("nGetRenderThreadTid", Long.TYPE);
                declaredMethod.setAccessible(true);
                Field declaredField = superclass.getDeclaredField("mNativeProxy");
                declaredField.setAccessible(true);
                iIntValue = ((Integer) declaredMethod.invoke(objInvoke, Long.valueOf(declaredField.getLong(objInvoke)))).intValue();
            } catch (Exception e) {
                e = e;
            }
            try {
                Log.d("BoostFrameworkImpl", "getRenderThreadId  tid=" + iIntValue, new Object[0]);
            } catch (Exception e2) {
                e = e2;
                i10 = iIntValue;
                Log.d("BoostFrameworkImpl", "getRenderThreadId exception", e);
                iIntValue = i10;
            }
            f7690n = iIntValue;
        }
        return f7690n;
    }

    public static int h(int i10, int i11) {
        String str;
        switch (i11) {
            case 0:
            case 1:
            case 5:
                str = "videoCodec";
                break;
            case 2:
            case 3:
            case 4:
            case 7:
                str = "capture";
                break;
            case 6:
            default:
                str = "launch";
                break;
            case 8:
                str = "switch";
                break;
        }
        long j10 = i10;
        Method method = N9.f.e;
        if (method != null) {
            try {
                return ((Integer) method.invoke(null, str, null, Long.valueOf(j10))).intValue();
            } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NullPointerException | InvocationTargetException e) {
                Log.e("CameraOptManager", "startBoost(int scene, long duration) ", e);
            }
        } else {
            Class<?> cls = N9.f.f5707a;
            if (cls != null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("perfLockAcquire", String.class, String.class, Long.TYPE);
                    N9.f.e = declaredMethod;
                    return ((Integer) declaredMethod.invoke(null, str, null, Long.valueOf(j10))).intValue();
                } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | NullPointerException | SecurityException | InvocationTargetException e2) {
                    Log.e("CameraOptManager", "startBoost(int scene, long duration) ", e2);
                }
            }
        }
        return 0;
    }

    @JacocoIgnore(ignore = false, key = "isNeedSpeedUI", type = 0)
    public final void a(int i10, int... iArr) {
        if (this.f7694c == null || i10 < 0) {
            Log.d("BoostFrameworkImpl", "Do not support schedule threads in " + C3594c.f29858a, new Object[0]);
            return;
        }
        this.d = System.currentTimeMillis();
        this.e = i10;
        try {
            Log.d("BoostFrameworkImpl", " ready to schedule threads in huge cores. duration=" + i10 + ",threads:" + Arrays.toString(iArr), new Object[0]);
            this.f7694c.invoke(this.b, iArr, Integer.valueOf(i10), Integer.valueOf(f7687k));
        } catch (IllegalAccessException | InvocationTargetException e) {
            Log.d("BoostFrameworkImpl", "beginSchedThreads exception", e);
        }
    }

    public final boolean d(String str) {
        try {
            Class<?> cls = Class.forName(str);
            f7688l = cls.getMethod("perfLockAcquire", Integer.TYPE, int[].class);
            f7689m = cls.getMethod("perfLockRelease", null);
            Constructor<?> constructor = cls.getConstructor(null);
            constructor.setAccessible(true);
            this.f7693a = constructor.newInstance(null);
            return true;
        } catch (Exception e) {
            Log.e("BoostFrameworkImpl", "BoostFrameworkImpl#initBoost: " + e.getMessage(), e);
            return false;
        }
    }

    public final int e(int i10, int i11) {
        int[] iArr;
        int iG;
        if (C3594c.f29863i) {
            int[] iArr2 = this.f7699j;
            if (iArr2 == null || iArr2.length == 0) {
                Log.w("BoostFrameworkImpl", "There is no custom cpu perf list for this project. use default.", new Object[0]);
                this.f7699j = this.f7695f;
            }
            iArr = this.f7699j;
        } else if (i11 == 0 || i11 == 1 || i11 == 5) {
            iArr = this.f7697h;
        } else if (i11 == 6 || i11 == 8) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            iArr = this.f7698i;
        } else {
            iArr = this.f7696g;
        }
        synchronized (this) {
            iG = g(i10, iArr);
        }
        return iG;
    }

    public final synchronized int f(int i10, int i11) {
        try {
            Log.d("BoostFrameworkImpl", "startBoost: duration = " + i10 + ", scene = " + i11, new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
        return N9.f.l() ? h(i10, i11) : e(i10, i11);
    }

    public final int g(int i10, int[] iArr) {
        if (this.f7693a != null && f7688l != null) {
            try {
                Log.d("BoostFrameworkImpl", "ready to boost", new Object[0]);
                f7688l.setAccessible(true);
                f7688l.invoke(this.f7693a, Integer.valueOf(i10), iArr);
                return 0;
            } catch (Exception e) {
                Log.e("BoostFrameworkImpl", "start boost exception", e);
            }
        }
        return -1;
    }

    public final synchronized void i(int i10) {
        try {
            Log.d("BoostFrameworkImpl", "stopBoost", new Object[0]);
            if (N9.f.l()) {
                N9.f.k(i10);
            } else if (this.f7693a != null && f7689m != null) {
                try {
                    Log.d("BoostFrameworkImpl", "ready to stop boost", new Object[0]);
                    f7689m.setAccessible(true);
                    f7689m.invoke(this.f7693a, null);
                } catch (Exception e) {
                    Log.e("BoostFrameworkImpl", "stop boost exception", e);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
