package L3;

import A.D1;
import A.M;
import A.Q;
import A.S3;
import A.X;
import L3.l;
import L3.p;
import android.os.Process;
import android.os.Trace;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.android.camera.ThermalDetector;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera.log.LogP;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static volatile l f4730q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f4731r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final boolean f4732s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f4733t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String[] f4734u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static long f4735v;
    public boolean d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f4744l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f4745m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4746n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4747o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4736a = 1;
    public final LinkedHashMap<L3.a, b> b = new LinkedHashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap<String, b> f4737c = new LinkedHashMap<>();
    public final Object e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f4738f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n f4739g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4740h = 3000;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap<String, i> f4741i = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile Boolean f4742j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public M3.c f4743k = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final LinkedHashMap f4748p = new LinkedHashMap();

    public interface a {
        void S(L3.a aVar);

        void T();

        String U(int i10);

        long getCaptureExposureTime();
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public L3.a f4749a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f4750c;
        public long d;
        public boolean e;

        public final long a() {
            boolean z4 = this.e;
            L3.a aVar = this.f4749a;
            String strName = this.b;
            if (z4) {
                if (TextUtils.isEmpty(strName)) {
                    strName = aVar.name();
                }
                LogP.i("PerformanceManager", strName + " is not ended");
                return 0L;
            }
            long j10 = this.d - this.f4750c;
            if (j10 >= 0) {
                if (TextUtils.isEmpty(strName)) {
                    LogP.i("PerformanceManager", String.format(Locale.ENGLISH, "Event: %s_%03d_%d takes %d ms", aVar.name(), Integer.valueOf(l.g().f4745m), Integer.valueOf(l.g().f4746n), Long.valueOf(j10)));
                } else {
                    LogP.i("PerformanceManager", String.format(Locale.ENGLISH, "Action: %s_%03d_%d takes %d ms", strName, Integer.valueOf(l.g().f4745m), Integer.valueOf(l.g().f4746n), Long.valueOf(j10)));
                }
                return j10;
            }
            if (!TextUtils.isEmpty(strName)) {
                Locale locale = Locale.ENGLISH;
                LogP.i("PerformanceManager", "Illegal parameters. Action: " + strName + " end time(" + this.d + ") is smaller than start time(" + this.f4750c + ")");
                return 0L;
            }
            Locale locale2 = Locale.ENGLISH;
            LogP.i("PerformanceManager", "Illegal parameters. Event: " + aVar.name() + " end time(" + this.d + ") is smaller than start time(" + this.f4750c + ")");
            return 0L;
        }
    }

    static {
        Wb.f.c("cam.dump.systrace", false);
        f4731r = Wb.f.e("vendor.camera.sensor.logsystem", 0);
        f4732s = Wb.f.c("persist.miui.camera.perfwatcher.enable", false);
        f4733t = Wb.f.b("persist.camera.perf.specialList", "");
        f4734u = new String[]{"ThumbnailUpdaterWork", "CallbackHandleThread", "ParallelDataZipperThread", "CameraRequestLocationThread", "animateThread", "Streaming_1st"};
        f4735v = 0L;
    }

    public static l g() {
        if (f4730q == null) {
            synchronized (l.class) {
                try {
                    if (f4730q == null) {
                        f4730q = new l();
                    }
                } finally {
                }
            }
        }
        return f4730q;
    }

    public static boolean k() {
        Locale locale = Locale.ENGLISH;
        StringBuilder sb2 = new StringBuilder("LOG_SYSTEM_VALUE is ");
        int i10 = f4731r;
        sb2.append(i10);
        LogP.i("PerformanceManager", sb2.toString());
        return i10 == 1 || i10 == 3;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0220 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(L3.a aVar, long j10, String... strArr) {
        boolean z4;
        String strE;
        int iOrdinal;
        a aVar2;
        int i10;
        int i11 = 3;
        int i12 = 1;
        if (aVar == null) {
            return;
        }
        if (aVar == L3.a.f4696p0) {
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new I.g(i12));
        }
        String str = f4733t;
        if (TextUtils.isEmpty(str) || str.contains(aVar.name())) {
            long jH = h(aVar);
            boolean z7 = jH >= 0 && j10 > jH;
            String str2 = z7 ? "more" : "less";
            Locale locale = Locale.ENGLISH;
            String strName = aVar.name();
            StringBuilder sb2 = new StringBuilder("Event: ");
            sb2.append(strName);
            sb2.append(" takes ");
            sb2.append(j10);
            X.n(sb2, " is ", str2, " than ");
            sb2.append(jH);
            LogP.i("PerformanceManager", sb2.toString());
            if (this.f4747o) {
                this.f4743k.d(aVar, z7);
            }
            if (z7) {
                if (h.f4724a) {
                    int iOrdinal2 = aVar.ordinal();
                    if (iOrdinal2 == 41) {
                        i10 = 1;
                    } else if (iOrdinal2 == 42) {
                        i10 = 8;
                    } else if (iOrdinal2 != 44 && iOrdinal2 != 45 && iOrdinal2 != 49 && iOrdinal2 != 67) {
                        switch (iOrdinal2) {
                            case 56:
                            case 57:
                            case 58:
                            case 59:
                            case 60:
                            case 61:
                            case 62:
                            case 63:
                            case 64:
                                i10 = 1;
                                break;
                            default:
                                switch (iOrdinal2) {
                                    case 69:
                                    case 71:
                                    case 72:
                                        i10 = 1;
                                        break;
                                    case 70:
                                        i10 = 4;
                                        break;
                                    default:
                                        i10 = 2;
                                        break;
                                }
                                break;
                        }
                    } else {
                        i10 = 1;
                    }
                    if ((i10 & h.f4725c) == 0) {
                        LogK.i("DFXManager", "this type of issue should be ignore");
                    } else {
                        int iOrdinal3 = aVar.ordinal();
                        StringBuilder sb3 = new StringBuilder("DFX_BLACKLIST=");
                        String str3 = h.d;
                        sb3.append(str3);
                        LogK.d("DFXManager", sb3.toString());
                        if (str3.contains(String.valueOf(iOrdinal3))) {
                            LogK.i("DFXManager", "this issue is in blacklist should be ignore");
                        } else {
                            LogK.i("DFXManager", "createDFXFile for " + aVar);
                            Bg.l.u(Schedulers.io(), new S3(aVar, 6));
                        }
                    }
                } else {
                    LogK.i("DFXManager", "createDFXFile cancel");
                }
                if (L3.b.c() && (iOrdinal = aVar.ordinal()) != 56 && iOrdinal != 57 && (aVar2 = (a) this.f4748p.get(Integer.valueOf(this.f4745m))) != null) {
                    aVar2.S(aVar);
                }
                if (i() || L3.b.b == 2) {
                    HashMap<String, Long> map = j.f4727a;
                    if (TextUtils.isEmpty("performance_issue")) {
                        z4 = true;
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                        HashMap<String, Long> map2 = j.f4727a;
                        synchronized (map2) {
                            try {
                                if (!map2.containsKey("performance_issue") || jCurrentTimeMillis - map2.get("performance_issue").longValue() > j.b.longValue()) {
                                    map2.put("performance_issue", lValueOf);
                                    z4 = false;
                                } else {
                                    z4 = true;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        LogP.i("MqsHelper", "Event :timeout performance_issue repeat occur during " + j.b + " ms. repeat=" + z4);
                    }
                    if (z4) {
                        return;
                    }
                    if (this.f4747o) {
                        Bg.l.u(Schedulers.computation(), new Be.d(i11, this, aVar));
                    } else {
                        LogP.i("PerformanceManager", "not allow traceDump");
                    }
                    if (k()) {
                        a aVar3 = (a) this.f4748p.get(Integer.valueOf(this.f4745m));
                        if (aVar3 != null) {
                            aVar3.T();
                        }
                        int i13 = this.f4745m;
                        a aVar4 = (a) this.f4748p.get(Integer.valueOf(i13));
                        String strU = aVar4 != null ? aVar4.U(i13) : "Unknown";
                        StringBuilder sb4 = new StringBuilder();
                        ThermalDetector thermalDetector = ThermalDetector.b.f12739a;
                        String str4 = "HighTemp";
                        if (!(thermalDetector.b >= 4)) {
                            int iOrdinal4 = aVar.ordinal();
                            if (iOrdinal4 == 41) {
                                str4 = "Stability";
                            } else if (iOrdinal4 != 42) {
                                if (iOrdinal4 != 47 && iOrdinal4 != 49 && iOrdinal4 != 67) {
                                    switch (iOrdinal4) {
                                        default:
                                            switch (iOrdinal4) {
                                                case 69:
                                                case 71:
                                                case 72:
                                                    break;
                                                case 70:
                                                    str4 = "Memory";
                                                    break;
                                                default:
                                                    str4 = "Performance";
                                                    break;
                                            }
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                            break;
                                    }
                                }
                            }
                        } else {
                            LogP.i("PerformanceManager", "[HighTemp] temp value:" + thermalDetector.f12733a);
                        }
                        sb4.append("[" + str4 + "] ");
                        if (aVar != L3.a.f4654K0) {
                            int i14 = this.f4745m;
                            int i15 = this.f4746n;
                            StringBuilder sbH = M.h("CameraApp Mode:", strU, "[", i14, "] CameraId:");
                            sbH.append(i15);
                            sbH.append(" ");
                            sb4.append(sbH.toString());
                        }
                        StringBuilder sb5 = new StringBuilder("[DFX-SOFTWARE][");
                        char[] charArray = String.valueOf(aVar.ordinal() + 110014000).toCharArray();
                        StringBuilder sb6 = new StringBuilder();
                        for (char c6 : charArray) {
                            sb6.append((char) (c6 + '1'));
                        }
                        sb5.append(sb6.toString());
                        sb5.append("] return=");
                        sb5.append(aVar.ordinal() + 110014000);
                        sb5.append(" ");
                        sb4.append(sb5.toString());
                        String string = sb4.toString();
                        int iOrdinal5 = aVar.ordinal();
                        if (iOrdinal5 != 47) {
                            switch (iOrdinal5) {
                                case 35:
                                    Locale locale2 = Locale.ENGLISH;
                                    strE = "Event: " + aVar.name() + " fps drops below threshold " + j10 + " fps";
                                    break;
                                case 36:
                                    Locale locale3 = Locale.ENGLISH;
                                    strE = Q.e("Event: ", aVar.name(), " drop 10 frames continuously");
                                    break;
                                case 37:
                                    Locale locale4 = Locale.ENGLISH;
                                    strE = Q.e("Event: ", aVar.name(), " SAT algo process timeout");
                                    break;
                                case 38:
                                    Locale locale5 = Locale.ENGLISH;
                                    strE = Q.e("Event: ", aVar.name(), " Preview pipeline process timeout");
                                    break;
                                default:
                                    switch (iOrdinal5) {
                                        case 40:
                                            Locale locale6 = Locale.ENGLISH;
                                            strE = Q.e("Event: ", aVar.name(), " destroy node timeout");
                                            break;
                                        case 41:
                                            Locale locale7 = Locale.ENGLISH;
                                            strE = Q.e("Event: ", aVar.name(), " the camera device has encountered a fatal error");
                                            break;
                                        case 42:
                                            Locale locale8 = Locale.ENGLISH;
                                            strE = Q.e("Event: ", aVar.name(), " High temperature is greater than 47°C when using camera");
                                            break;
                                        default:
                                            switch (iOrdinal5) {
                                                case 56:
                                                    Locale locale9 = Locale.ENGLISH;
                                                    strE = Q.e("Event: ", aVar.name(), " BugHunter algo error");
                                                    break;
                                                case 57:
                                                    Locale locale10 = Locale.ENGLISH;
                                                    strE = Q.e("Event: ", aVar.name(), " BugHunter software error");
                                                    break;
                                                case 58:
                                                    Locale locale11 = Locale.ENGLISH;
                                                    strE = Q.e("Event: ", aVar.name(), " hal buffer error");
                                                    break;
                                                case 59:
                                                    Locale locale12 = Locale.ENGLISH;
                                                    strE = Q.e("Event: ", aVar.name(), " camera device being used by a higher-priority camera API client");
                                                    break;
                                                case 60:
                                                    Locale locale13 = Locale.ENGLISH;
                                                    strE = Q.e("Event: ", aVar.name(), " there are too many other open camera devices");
                                                    break;
                                                case 61:
                                                    Locale locale14 = Locale.ENGLISH;
                                                    strE = Q.e("Event: ", aVar.name(), " camera device could not be opened due to a device policy");
                                                    break;
                                                case 62:
                                                    Locale locale15 = Locale.ENGLISH;
                                                    strE = Q.e("Event: ", aVar.name(), " the camera service has encountered a fatal error");
                                                    break;
                                                case 63:
                                                    Locale locale16 = Locale.ENGLISH;
                                                    strE = Q.e("Event: ", aVar.name(), " the plugin install has encountered a fatal error");
                                                    break;
                                                case 64:
                                                    Locale locale17 = Locale.ENGLISH;
                                                    strE = Q.e("Event: ", aVar.name(), " small picture has been created");
                                                    break;
                                                case 65:
                                                    Locale locale18 = Locale.ENGLISH;
                                                    strE = "Event: " + aVar.name() + " com.android.camera PID:" + Process.myPid() + " Application Not Responding";
                                                    break;
                                                case 66:
                                                    Locale locale19 = Locale.ENGLISH;
                                                    strE = "Event: " + aVar.name() + " com.android.camera PID:" + Process.myPid() + " Main Thread Freeze On Touch Event";
                                                    break;
                                                case 67:
                                                    Locale locale20 = Locale.ENGLISH;
                                                    strE = Q.e("Event: ", aVar.name(), " app can not get any camera device from platform");
                                                    break;
                                                default:
                                                    switch (iOrdinal5) {
                                                        case 69:
                                                        case 70:
                                                        case 71:
                                                        case 72:
                                                            Locale locale21 = Locale.ENGLISH;
                                                            strE = Q.e("Event: ", aVar.name(), " occur");
                                                            break;
                                                        default:
                                                            Locale locale22 = Locale.ENGLISH;
                                                            strE = "Event: " + aVar.name() + " takes more than " + h(aVar);
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            Locale locale23 = Locale.ENGLISH;
                            strE = Q.e("Event: ", aVar.name(), " There is no preview buffer still 3 seconds");
                        }
                        String strA = strArr.length > 0 ? j.a(string, strE, strArr[0]) : j.a(string, strE);
                        if (TextUtils.isEmpty(strA)) {
                            return;
                        }
                        Bg.l.v(Schedulers.computation(), new D1(strA, 3), aVar == L3.a.f4659P0 ? 0L : WorkRequest.MIN_BACKOFF_MILLIS);
                    }
                }
            }
        }
    }

    public final void b(L3.a... aVarArr) {
        synchronized (this.f4738f) {
            try {
                for (L3.a aVar : aVarArr) {
                    this.b.remove(aVar);
                    Trace.endAsyncSection(aVar.name(), 1);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final long c(String str) {
        long jA = 0;
        if (str != null) {
            Trace.endAsyncSection(str, 1);
            synchronized (this.e) {
                try {
                    b bVar = this.f4737c.get(str);
                    if (bVar != null) {
                        bVar.d = System.currentTimeMillis();
                        bVar.e = false;
                        jA = bVar.a();
                        this.f4737c.remove(str);
                    } else {
                        Locale locale = Locale.ENGLISH;
                        LogP.i("PerformanceManager", "Action: " + str + " has never call startAction before");
                    }
                } finally {
                }
            }
        }
        return jA;
    }

    public final void d(String... strArr) {
        synchronized (this.e) {
            try {
                for (String str : strArr) {
                    if (str != null) {
                        Trace.endAsyncSection(str, 1);
                        b bVar = this.f4737c.get(str);
                        if (bVar != null) {
                            bVar.d = System.currentTimeMillis();
                            bVar.e = false;
                            long jA = bVar.a();
                            this.f4737c.remove(str);
                            l(jA, str);
                            if (str.equals("algo_image_save_")) {
                                a(L3.a.f4658O0, jA, new String[0]);
                            }
                        } else {
                            Locale locale = Locale.ENGLISH;
                            LogP.i("PerformanceManager", "Action " + str + " has never call startAction before");
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final i e(String str) {
        return this.f4741i.remove(str);
    }

    public final long f() {
        a aVar = (a) this.f4748p.get(Integer.valueOf(this.f4745m));
        if (aVar != null) {
            return Math.max(aVar.getCaptureExposureTime(), 0L);
        }
        return 0L;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a A[PHI: r1
      0x005a: PHI (r1v4 long) = (r1v3 long), (r1v25 long) binds: [B:37:0x00bf, B:16:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h(L3.a aVar) {
        long jF;
        long jF2;
        long jF3;
        long j10 = 5500;
        boolean z4 = false;
        switch (aVar.ordinal()) {
            case 1:
            case 4:
            case 5:
            case 7:
            case 9:
            case 10:
            case 11:
            case 13:
            case 16:
            case 17:
            case 18:
            case 19:
            case 22:
            case 29:
            case 30:
            case 31:
            case 32:
            case 48:
            case 54:
            case 55:
                j10 = 2000;
                z4 = true;
                break;
            case 2:
                j10 = 5000;
                break;
            case 3:
            case 8:
            case 12:
            case 15:
            case 20:
            case 21:
                jF = f();
                j10 = jF == 0 ? 2000L : jF + 1000;
                break;
            case 6:
                j10 = 3500;
                break;
            case 14:
                z4 = true;
                break;
            case 23:
            case 33:
            case 68:
                j10 = 1500;
                z4 = true;
                break;
            case 24:
            case 25:
            case 34:
            case 39:
            case 43:
            default:
                LogP.i("PerformanceManager", "Undefine event !");
                j10 = -1;
                z4 = true;
                break;
            case 26:
            case 27:
            case 28:
                j10 = 1000;
                z4 = true;
                break;
            case 35:
            case 36:
            case 37:
            case 38:
            case 40:
            case 41:
            case 42:
            case 44:
            case 45:
            case 47:
            case 49:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 70:
            case 71:
            case 72:
                j10 = 1;
                break;
            case 46:
                if (j(L3.a.d, L3.a.f4708w, L3.a.f4681i, L3.a.f4689m, L3.a.f4705u, L3.a.f4695p)) {
                    jF = f();
                    if (jF != 0) {
                    }
                } else if (!j(L3.a.f4677g)) {
                    if (!j(L3.a.f4671c, L3.a.f4693o, L3.a.f4714z0)) {
                        L3.a aVar2 = L3.a.f4709w0;
                        L3.a aVar3 = L3.a.f4711x0;
                        if (j(aVar2, aVar3) || j(aVar3)) {
                            jF3 = f();
                            j10 = jF3 + 3500;
                        } else {
                            if (j(L3.a.f4713y0)) {
                                jF2 = f();
                                j10 = jF2 + 1500;
                            }
                            j10 = 2000;
                            z4 = true;
                        }
                    }
                    break;
                }
                break;
            case 50:
                jF3 = f();
                j10 = jF3 + 3500;
                break;
            case 51:
                jF3 = f();
                j10 = jF3 + 3500;
                break;
            case 52:
                jF2 = f();
                j10 = jF2 + 1500;
                break;
            case 53:
                break;
        }
        return z4 ? Math.round(j10 * this.f4744l) : j10;
    }

    public final boolean i() {
        if (this.f4742j == null) {
            this.f4742j = Boolean.valueOf(Pattern.compile("^[0-9\\.]+$").matcher(Global.getVersionName()).matches());
            try {
                boolean z4 = false;
                String str = Global.getApplication().getPackageManager().getApplicationInfo(Global.getApplication().getPackageName(), 0).sourceDir;
                if (this.f4742j.booleanValue() && !str.startsWith("/data/")) {
                    z4 = true;
                }
                this.f4742j = Boolean.valueOf(z4);
            } catch (Exception unused) {
                LogP.i("PerformanceManager", "error occur when check install dir");
            }
            LogP.i("PerformanceManager", "check result: mIsOriginApp = " + this.f4742j);
        }
        return this.f4742j.booleanValue();
    }

    public final boolean j(L3.a... aVarArr) {
        synchronized (this.f4738f) {
            try {
                for (L3.a aVar : aVarArr) {
                    if (aVar != null && this.b.containsKey(aVar) && this.b.get(aVar).e) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void l(final long j10, final String str) {
        if (f4732s) {
            Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new Runnable() { // from class: L3.k
                @Override // java.lang.Runnable
                public final void run() {
                    long j11 = j10;
                    l lVar = this.f4728a;
                    if (j11 <= 1000) {
                        lVar.getClass();
                        return;
                    }
                    int i10 = lVar.f4745m;
                    l.a aVar = (l.a) lVar.f4748p.get(Integer.valueOf(i10));
                    String strU = aVar != null ? aVar.U(i10) : "Unknown";
                    Locale locale = Locale.ENGLISH;
                    String str2 = strU + "_[" + lVar.f4745m + "]_CameraId:" + lVar.f4746n;
                    Method method = N9.f.f5719p;
                    String str3 = str;
                    if (method != null) {
                        try {
                            method.invoke(null, str3, str2, Long.valueOf(j11));
                            return;
                        } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NullPointerException | InvocationTargetException e) {
                            Log.e("CameraOptManager", "notifyCameraPerformanceTime invoke error:", e);
                            return;
                        }
                    }
                    Class<?> cls = N9.f.f5710g;
                    if (cls != null) {
                        try {
                            Method declaredMethod = cls.getDeclaredMethod("notifyCameraPerformanceTime", String.class, String.class, Long.TYPE);
                            N9.f.f5719p = declaredMethod;
                            declaredMethod.invoke(null, str3, str2, Long.valueOf(j11));
                        } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | NullPointerException | SecurityException | InvocationTargetException e2) {
                            Log.e("CameraOptManager", "Failed to notifyCameraPerformanceTime ", e2);
                        }
                    }
                }
            });
        }
    }

    public final void m(String str) {
        if (str == null) {
            return;
        }
        Trace.beginAsyncSection(str, 1);
        synchronized (this.e) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.f4737c.containsKey(str)) {
                    b bVar = this.f4737c.get(str);
                    bVar.f4750c = jCurrentTimeMillis;
                    bVar.e = true;
                } else {
                    LinkedHashMap<String, b> linkedHashMap = this.f4737c;
                    b bVar2 = new b();
                    bVar2.f4749a = L3.a.f4668a;
                    bVar2.d = 0L;
                    bVar2.b = str;
                    bVar2.f4750c = jCurrentTimeMillis;
                    bVar2.e = true;
                    linkedHashMap.put(str, bVar2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void n(L3.a aVar) {
        if (aVar == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.ENGLISH;
        LogP.i("PerformanceManager", "Event: " + aVar.name() + " start");
        Trace.beginAsyncSection(aVar.name(), 1);
        synchronized (this.f4738f) {
            try {
                if (this.b.containsKey(aVar)) {
                    b bVar = this.b.get(aVar);
                    bVar.f4750c = jCurrentTimeMillis;
                    bVar.e = true;
                } else {
                    LinkedHashMap<L3.a, b> linkedHashMap = this.b;
                    b bVar2 = new b();
                    L3.a aVar2 = L3.a.f4668a;
                    bVar2.b = "";
                    bVar2.d = 0L;
                    bVar2.f4749a = aVar;
                    bVar2.f4750c = jCurrentTimeMillis;
                    bVar2.e = true;
                    linkedHashMap.put(aVar, bVar2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void o(p.a aVar) {
        if (this.f4739g == null) {
            n nVar = new n("PreviewWatchDog");
            nVar.b = aVar;
            this.f4739g = nVar;
            this.f4740h = Wb.f.e("persist.camera.previewStuck", 3000);
        }
        this.f4739g.a(this.f4740h);
    }

    public final long p(L3.a... aVarArr) {
        long jA;
        LinkedList<b> linkedList = new LinkedList();
        synchronized (this.f4738f) {
            try {
                jA = 0;
                for (L3.a aVar : aVarArr) {
                    if (aVar != null) {
                        if (this.b.containsKey(aVar) && this.b.get(aVar).e) {
                            Trace.endAsyncSection(aVar.name(), 1);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            b bVar = this.b.get(aVar);
                            bVar.d = jCurrentTimeMillis;
                            bVar.e = false;
                            jA = bVar.a();
                            linkedList.add(bVar);
                        } else {
                            Locale locale = Locale.ENGLISH;
                            LogP.i("PerformanceManager", "Event: " + aVar.name() + " has no start time, ignore this stop event as take 0 ms");
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (b bVar2 : linkedList) {
            a(bVar2.f4749a, jA, new String[0]);
            L3.a aVar2 = bVar2.f4749a;
            if (aVar2 != L3.a.f4702s0) {
                l(jA, aVar2.name());
            }
        }
        return jA;
    }

    public final void q() {
        n nVar = this.f4739g;
        if (nVar != null) {
            nVar.b();
        }
    }
}
