package N9;

import A.N2;
import A.W;
import Bg.l;
import android.os.Build;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.PlaybackException;
import com.xiaomi.camera.rx.CameraSchedulers;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import t.i;
import w7.C3594c;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Class<?> f5707a;
    public static Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f5708c;
    public static final Method d;
    public static Method e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Method f5709f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Class<?> f5710g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Method f5711h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f5712i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Method f5713j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Method f5714k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Method f5715l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Class<?> f5716m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static Method f5717n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Method f5718o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static Method f5719p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static Method f5720q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static Method f5721r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static Method f5722s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Method f5723t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static Method f5724u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final AtomicInteger f5725v = new AtomicInteger(-1);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final AtomicBoolean f5726w = new AtomicBoolean(false);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static volatile f f5727x;

    static {
        ClassLoader classLoader = f.class.getClassLoader();
        try {
            f5707a = Class.forName("com.miui.cameraopt.CameraOptManager", false, classLoader);
            b = Boolean.TRUE;
            if (h.f5729a.booleanValue() || g.f5728a.booleanValue()) {
                d = f5707a.getDeclaredMethod("sendEvent", Integer.TYPE, String.class);
            }
        } catch (ClassNotFoundException | NoSuchMethodException | SecurityException e2) {
            Locale locale = Locale.ENGLISH;
            Log.e("CameraOptManager", N2.g("CameraOptManager absent ", e2.getLocalizedMessage()), new Object[0]);
            if (h.f5729a.booleanValue()) {
                try {
                    Class<?> cls = Class.forName("com.miui.cameraopt.quickcamera.QuickCameraManager", false, classLoader);
                    f5707a = cls;
                    d = cls.getDeclaredMethod("sendEvent", Integer.TYPE, String.class);
                } catch (ClassNotFoundException | NoSuchMethodException | SecurityException e4) {
                    Locale locale2 = Locale.ENGLISH;
                    Log.w("CameraOptManager", N2.g("load com.miui.cameraopt.quickcamera.QuickCameraManager failed:", e4.getLocalizedMessage()), new Object[0]);
                }
            }
        }
        try {
            try {
                f5710g = Class.forName("com.miui.cameraopt.CameraOptManager", false, classLoader);
            } catch (Exception unused) {
                Log.w("CameraOptManager", "CAMERA_OPT_CLASSNAME and PROCESS_MANAGER_CLASSNAME do not support.", new Object[0]);
            }
        } catch (Exception unused2) {
            f5710g = Class.forName("miui.process.ProcessManager", false, classLoader);
        }
        try {
            f5716m = Class.forName("android.os.UserHandle", false, classLoader);
        } catch (Exception unused3) {
            Log.w("CameraOptManager", "USER_HANDLE does not support.", new Object[0]);
        }
        f5727x = null;
    }

    public static void a(int i10, int i11) {
        Log.d("CameraOptManager", "boostAdj: [%d, %d]", Integer.valueOf(i10), Integer.valueOf(i11));
        Method method = f5717n;
        if (method != null) {
            l.u(CameraSchedulers.sCameraWorkScheduler, new a(method, i10, i11, 0));
            return;
        }
        Class<?> cls = f5710g;
        if (cls != null) {
            try {
                Class cls2 = Integer.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("adjBoost", String.class, cls2, Long.TYPE, cls2);
                f5717n = declaredMethod;
                l.u(CameraSchedulers.sCameraWorkScheduler, new a(declaredMethod, i10, i11, 0));
            } catch (Exception e2) {
                Log.e("CameraOptManager", "Failed to adjBoost ", e2);
            }
        }
    }

    @JacocoForceIgnore
    public static void b(long j10) {
        if (j10 <= 0) {
            return;
        }
        Method method = f5715l;
        if (method != null) {
            try {
                method.invoke(null, Long.valueOf(j10));
                return;
            } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NullPointerException | InvocationTargetException e2) {
                Log.e("CameraOptManager", "boostCameraByThreshold invoke error:", e2);
                return;
            }
        }
        Class<?> cls = f5710g;
        if (cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod("boostCameraByThreshold", Long.TYPE);
                f5715l = declaredMethod;
                declaredMethod.invoke(null, Long.valueOf(j10));
            } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | NullPointerException | SecurityException | InvocationTargetException e4) {
                Log.e("CameraOptManager", "Failed to boostCameraByThreshold ", e4);
            }
        }
    }

    public static f c() {
        if (f5727x == null) {
            synchronized (f.class) {
                try {
                    if (f5727x == null) {
                        f5727x = new f();
                    }
                } finally {
                }
            }
        }
        return f5727x;
    }

    public static int d() {
        Method method = f5718o;
        if (method != null) {
            try {
                return ((Integer) method.invoke(null, null)).intValue();
            } catch (Exception e2) {
                Log.e("CameraOptManager", "getUserId invoke error:", e2);
            }
        } else {
            Class<?> cls = f5716m;
            if (cls != null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("myUserId", null);
                    f5718o = declaredMethod;
                    return ((Integer) declaredMethod.invoke(null, null)).intValue();
                } catch (Exception e4) {
                    Log.e("CameraOptManager", "Failed to getUserId ", e4);
                }
            }
        }
        return -1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.concurrent.atomic.AtomicInteger */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    public static boolean e() {
        AtomicInteger atomicInteger = f5725v;
        try {
            ?? r52 = 1;
            if (atomicInteger.get() != -1) {
                return atomicInteger.get() == 1;
            }
            if (f5724u == null) {
                f5724u = f5710g.getMethod("isSupportFileLock", null);
            }
            Object objInvoke = f5724u.invoke(null, null);
            if (!(objInvoke instanceof Boolean) || !((Boolean) objInvoke).booleanValue()) {
                r52 = 0;
            }
            Log.d("CameraOptManager", "isSupportFileLock isSupport %s", Boolean.valueOf((boolean) r52));
            atomicInteger.compareAndSet(-1, r52);
            return r52;
        } catch (Exception e2) {
            Log.w("CameraOptManager", "isSupportFileLock %s", e2.getMessage());
            atomicInteger.compareAndSet(-1, 0);
            return false;
        }
    }

    @JacocoForceIgnore
    public static void f() {
        Method method = f5714k;
        if (method != null) {
            try {
                method.invoke(null, null);
                return;
            } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NullPointerException | InvocationTargetException e2) {
                Log.e("CameraOptManager", "NotifyCameraPostProcessState invoke error:", e2);
                return;
            }
        }
        Class<?> cls = f5710g;
        if (cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod("notifyCameraPostProcessState", null);
                f5714k = declaredMethod;
                declaredMethod.invoke(null, null);
            } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | NullPointerException | SecurityException | InvocationTargetException e4) {
                Log.e("CameraOptManager", "Failed to NotifyCameraPostProcessState ", e4);
            }
        }
    }

    @JacocoForceIgnore
    public static void g(long j10) {
        Method method = f5712i;
        if (method != null) {
            try {
                method.invoke(null, Long.valueOf(j10));
                return;
            } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NullPointerException | InvocationTargetException e2) {
                Log.e("CameraOptManager", "reclaimMemoryForCamera invoke error:", e2);
                return;
            }
        }
        Class<?> cls = f5710g;
        if (cls != null) {
            try {
                Method declaredMethod = cls.getDeclaredMethod("reclaimMemoryForCamera", Long.TYPE);
                f5712i = declaredMethod;
                declaredMethod.invoke(null, Long.valueOf(j10));
            } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | NullPointerException | SecurityException | InvocationTargetException e4) {
                Log.e("CameraOptManager", "Failed to reclaimMemoryForCamera ", e4);
            }
        }
    }

    public static void h(final Surface surface) {
        if (surface == null) {
            Log.w("CameraOptManager", "registerFPSCallback surface is null", new Object[0]);
            return;
        }
        try {
            Class<?> cls = Class.forName("com.miui.cameraopt.intentaware.client.CamOptClient");
            Object objInvoke = cls.getDeclaredMethod("getInstance", null).invoke(null, null);
            Class<?> cls2 = Class.forName("com.miui.cameraopt.intentaware.client.CamOptClient$SocketListener");
            cls.getDeclaredMethod("setListener", cls2).invoke(objInvoke, Proxy.newProxyInstance(f.class.getClassLoader(), new Class[]{cls2}, new InvocationHandler() { // from class: N9.e
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    Surface surface2;
                    Log.d("CameraOptManager", "registerFPSCallback callback args=" + objArr, new Object[0]);
                    try {
                        try {
                            if (!"onReceivedEvent".equals(method.getName()) || objArr == null) {
                                return null;
                            }
                            String string = objArr.length > 0 ? objArr[0].toString() : "";
                            Log.d("CameraOptManager", "registerFPSCallback callback args[0]=" + string, new Object[0]);
                            JSONObject jSONObject = new JSONObject(string);
                            if (jSONObject.getInt("what") != 2025) {
                                return null;
                            }
                            float f10 = Float.parseFloat(jSONObject.getJSONObject("data").get("voteFps").toString());
                            if (Build.VERSION.SDK_INT <= 30 || (surface2 = surface) == null || !surface2.isValid()) {
                                Log.d("CameraOptManager", "registerFPSCallback surface is null or inValid", new Object[0]);
                                return null;
                            }
                            Log.d("CameraOptManager", "registerFPSCallback callback voteFps=" + f10, new Object[0]);
                            surface2.setFrameRate(f10, 1);
                            return null;
                        } catch (Exception e2) {
                            Log.e("CameraOptManager", "registerFPSCallback CamOptClient callback parser error = " + e2, new Object[0]);
                            return null;
                        }
                    } catch (Throwable unused) {
                        return null;
                    }
                }
            }));
            Log.i("CameraOptManager", "registerFPSCallback setListener success", new Object[0]);
        } catch (Exception e2) {
            Log.e("CameraOptManager", W.d(e2, "registerFPSCallback CamOptClient reflect error "), new Object[0]);
        }
    }

    public static void i(int i10, Object... objArr) {
        switch (i.a(i10)) {
            case 0:
                if (h.f5729a.booleanValue() || g.f5728a.booleanValue()) {
                    l.u(CameraSchedulers.sCameraWorkScheduler, new b(i10, objArr));
                }
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                if (h.f5729a.booleanValue()) {
                    l.u(CameraSchedulers.sCameraWorkScheduler, new c(i10, objArr));
                }
                break;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                if (g.f5728a.booleanValue()) {
                    l.u(CameraSchedulers.sCameraWorkScheduler, new d(i10, objArr));
                }
                break;
            default:
                Log.w("CameraOptManager", "event is invalid.", new Object[0]);
                break;
        }
    }

    public static void j(int i10, Object... objArr) {
        String str;
        int i11;
        try {
            JSONObject jSONObject = new JSONObject();
            int iA = i.a(i10);
            switch (i10) {
                case 1:
                    i11 = 0;
                    break;
                case 2:
                    i11 = 3;
                    break;
                case 3:
                    i11 = 4;
                    break;
                case 4:
                    i11 = 5;
                    break;
                case 5:
                    i11 = 6;
                    break;
                case 6:
                    i11 = 7;
                    break;
                case 7:
                    i11 = 8;
                    break;
                case 8:
                    i11 = 65546;
                    break;
                case 9:
                    i11 = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED;
                    break;
                case 10:
                    i11 = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT;
                    break;
                case 11:
                    i11 = PlaybackException.ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE;
                    break;
                case 12:
                    i11 = PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS;
                    break;
                case 13:
                    i11 = PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND;
                    break;
                case 14:
                    i11 = PlaybackException.ERROR_CODE_IO_NO_PERMISSION;
                    break;
                case 15:
                    i11 = PlaybackException.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED;
                    break;
                case 16:
                    i11 = 2008;
                    break;
                case 17:
                    i11 = 2009;
                    break;
                case 18:
                    i11 = 2010;
                    break;
                case 19:
                    i11 = 2011;
                    break;
                case 20:
                    i11 = 2012;
                    break;
                case 21:
                    i11 = 2013;
                    break;
                case 22:
                    i11 = 2014;
                    break;
                case 23:
                    i11 = 2015;
                    break;
                case 24:
                    i11 = 2016;
                    break;
                case 25:
                    i11 = 2017;
                    break;
                case 26:
                    i11 = 2018;
                    break;
                case 27:
                    i11 = 2019;
                    break;
                default:
                    throw null;
            }
            boolean z4 = true;
            switch (iA) {
                case 0:
                    Log.d("CameraOptManager", "send event TEST_CONNECTION to establish android binder pool.", new Object[0]);
                    break;
                case 1:
                    if (objArr.length == 2) {
                        jSONObject.put("cameraId", objArr[0]);
                        jSONObject.put("facing", objArr[1]);
                    } else if (objArr.length < 5) {
                        Log.w("CameraOptManager", "quick camera open warning", new Object[0]);
                    } else {
                        jSONObject.put(TypedValues.TransitionType.S_FROM, objArr[0]);
                        jSONObject.put(TypedValues.TransitionType.S_TO, objArr[1]);
                        jSONObject.put("facing", objArr[2]);
                        jSONObject.put("cameraId", objArr[3]);
                        jSONObject.put("coldLaunch", objArr[4]);
                    }
                    break;
                case 2:
                    jSONObject.put("cameraId", objArr[0]);
                    jSONObject.put("facing", objArr[1]);
                    break;
                case 3:
                    jSONObject.put(TypedValues.TransitionType.S_FROM, objArr[0]);
                    jSONObject.put(TypedValues.TransitionType.S_TO, objArr[1]);
                    jSONObject.put("facing", objArr[2]);
                    if (Integer.parseInt(objArr[3].toString()) >= 0) {
                        jSONObject.put("cameraId", objArr[3]);
                    }
                    String str2 = objArr[4].toString().startsWith("6") ? "1080P" : "4K";
                    Log.e("CameraOptManager", "hidl nightVideo is " + str2 + ",value is " + objArr[4], new Object[0]);
                    jSONObject.put("nightVideo", str2);
                    break;
                case 4:
                case 5:
                    jSONObject.put(TypedValues.TransitionType.S_FROM, objArr[0]);
                    jSONObject.put(TypedValues.TransitionType.S_TO, objArr[1]);
                    jSONObject.put("cameraId", objArr[2]);
                    jSONObject.put("operatingMode", objArr[3]);
                    break;
                case 6:
                    jSONObject.put("zoomRatio", objArr[0]);
                    jSONObject.put("modeIndex", objArr[1]);
                    break;
                case 7:
                    jSONObject = new JSONObject(objArr[0].toString());
                    break;
                case 8:
                case 11:
                case 12:
                case 13:
                case 14:
                case 21:
                    jSONObject.put("cameraMode", objArr[0]);
                    jSONObject.put("cameraId", objArr[1]);
                    jSONObject.put("timestamp", objArr[2]);
                    jSONObject.put("affairId", i11);
                    break;
                case 9:
                    jSONObject.put("switchModeFrom", objArr[0]);
                    jSONObject.put("switchModeTo", objArr[1]);
                    jSONObject.put("timestamp", objArr[2]);
                    jSONObject.put("affairId", i11);
                    break;
                case 10:
                    jSONObject.put("switchCamFrom", objArr[0]);
                    jSONObject.put("switchCamTo", objArr[1]);
                    jSONObject.put("cameraMode", objArr[2]);
                    jSONObject.put("cameraId", objArr[3]);
                    jSONObject.put("timestamp", objArr[4]);
                    jSONObject.put("affairId", i11);
                    break;
                case 15:
                case 16:
                    jSONObject.put("microModeEnable", objArr[0]);
                    jSONObject.put("cameraMode", objArr[1]);
                    jSONObject.put("cameraId", objArr[2]);
                    jSONObject.put("timestamp", objArr[3]);
                    jSONObject.put("affairId", i11);
                    break;
                case 17:
                case 18:
                    jSONObject.put("imageUniqueName", objArr[0]);
                    jSONObject.put("cameraMode", objArr[1]);
                    jSONObject.put("cameraId", objArr[2]);
                    jSONObject.put("timestamp", objArr[3]);
                    jSONObject.put("affairId", i11);
                    break;
                case 19:
                    jSONObject.put("imageUniqueName", objArr[0]);
                    jSONObject.put("timestamp", objArr[1]);
                    jSONObject.put("affairId", i11);
                    break;
                case 20:
                    jSONObject.put("cameraMode", objArr[0]);
                    jSONObject.put("timestamp", objArr[1]);
                    jSONObject.put("videoResolution", objArr[2]);
                    jSONObject.put("videoFps", objArr[3]);
                    jSONObject.put("affairId", i11);
                    break;
                case 22:
                    jSONObject.put("cameraMode", objArr[0]);
                    jSONObject.put("cameraId", objArr[1]);
                    jSONObject.put("timestamp", objArr[2]);
                    jSONObject.put("captureTrack", objArr[3]);
                    jSONObject.put("videoTrack", objArr[4]);
                    jSONObject.put("videoDynamicFrameRate", objArr[5]);
                    jSONObject.put("heif", objArr[6]);
                    jSONObject.put("affairId", i11);
                    break;
                case 23:
                    jSONObject.put("captureTrack", objArr[0]);
                    jSONObject.put("timestamp", objArr[1]);
                    jSONObject.put("affairId", i11);
                    break;
                case 24:
                    jSONObject.put("videoTrack", objArr[0]);
                    jSONObject.put("timestamp", objArr[1]);
                    jSONObject.put("affairId", i11);
                    break;
                case 25:
                    jSONObject.put("videoDynamicFrameRate", objArr[0]);
                    jSONObject.put("timestamp", objArr[1]);
                    jSONObject.put("affairId", i11);
                    break;
                case 26:
                    jSONObject.put("heif", objArr[0]);
                    jSONObject.put("timestamp", objArr[1]);
                    jSONObject.put("affairId", i11);
                    break;
                default:
                    Log.w("CameraOptManager", "event is invalid.", new Object[0]);
                    z4 = false;
                    break;
            }
            if (z4) {
                String string = jSONObject.toString();
                Method method = d;
                if (method != null) {
                    try {
                        method.invoke(null, Integer.valueOf(i11), string);
                    } catch (Exception e2) {
                        Log.e("CameraOptManager", "sendQuickCameraEvent error.", e2);
                    }
                }
            }
        } catch (Exception unused) {
            switch (i10) {
                case 1:
                    str = "TEST_CONNECTION";
                    break;
                case 2:
                    str = "OPEN_CAMERA";
                    break;
                case 3:
                    str = "CLOSE_CAMERA";
                    break;
                case 4:
                    str = "Q_SWITCH_MODE";
                    break;
                case 5:
                    str = "SWITCH_MODE_BEGIN";
                    break;
                case 6:
                    str = "SWITCH_MODE_END";
                    break;
                case 7:
                    str = "PREVIEW_ZOOM_RATIO_CHANGED";
                    break;
                case 8:
                    str = "HAL_CLOUD";
                    break;
                case 9:
                    str = "FIRST_FRAME_ARRIVE";
                    break;
                case 10:
                    str = "I_SWITCH_MODE";
                    break;
                case 11:
                    str = "SWITCH_CAMERA";
                    break;
                case 12:
                    str = "START_VIDEO_RECORD_BEGIN";
                    break;
                case 13:
                    str = "START_VIDEO_RECORD_END";
                    break;
                case 14:
                    str = "STOP_VIDEO_RECORD_BEGIN";
                    break;
                case 15:
                    str = "THUMBNAIL_UPDATE";
                    break;
                case 16:
                    str = "ON_SNAP_CLICK";
                    break;
                case 17:
                    str = "CLICK_ACTION_DOWN";
                    break;
                case 18:
                    str = "PREVIEW_IMAGE_SAVE";
                    break;
                case 19:
                    str = "FULL_IMAGE_SAVE";
                    break;
                case 20:
                    str = "IMAGE_UNIQUE_TITLE";
                    break;
                case 21:
                    str = "VIDEO_MODE_STATUS";
                    break;
                case 22:
                    str = "THUMBNAIL_CLICK";
                    break;
                case 23:
                    str = "CAMERA_SETTING";
                    break;
                case 24:
                    str = "CAMERA_SETTING_CAPTURE_TRACK";
                    break;
                case 25:
                    str = "CAMERA_SETTING_VIDEO_TRACK";
                    break;
                case 26:
                    str = "CAMERA_SETTING_VIDEO_DYNAMIC_FRAME_RATE";
                    break;
                case 27:
                    str = "CAMERA_SETTING_HEIF";
                    break;
                default:
                    throw null;
            }
            Log.w("CameraOptManager", " %s occur error", str);
        }
    }

    public static int k(int i10) {
        Method method = f5709f;
        if (method != null) {
            try {
                return ((Integer) method.invoke(null, Integer.valueOf(i10))).intValue();
            } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NullPointerException | InvocationTargetException e2) {
                Log.e("CameraOptManager", "stopBoost(int scene) invoke error:", e2);
            }
        } else {
            Class<?> cls = f5707a;
            if (cls != null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("perfLockRelease", Integer.TYPE);
                    f5709f = declaredMethod;
                    return ((Integer) declaredMethod.invoke(null, Integer.valueOf(i10))).intValue();
                } catch (ClassCastException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | NullPointerException | SecurityException | InvocationTargetException e4) {
                    Log.e("CameraOptManager", "stopBoost(int scene) invoke method error: ", e4);
                }
            }
        }
        return 0;
    }

    public static boolean l() {
        Boolean bool = f5708c;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (C3594c.f29863i) {
            Boolean bool2 = Boolean.FALSE;
            f5708c = bool2;
            return bool2.booleanValue();
        }
        if (b == null) {
            try {
                f5707a = Class.forName("com.miui.cameraopt.CameraOptManager", false, f.class.getClassLoader());
                b = Boolean.TRUE;
            } catch (Exception e2) {
                Log.w("CameraOptManager", "CameraOpt is not support ", e2);
                b = Boolean.FALSE;
            }
        }
        if (!b.booleanValue()) {
            Boolean bool3 = Boolean.FALSE;
            f5708c = bool3;
            return bool3.booleanValue();
        }
        if (e == null) {
            try {
                e = f5707a.getDeclaredMethod("perfLockAcquire", String.class, String.class, Long.TYPE);
                f5708c = Boolean.TRUE;
            } catch (Exception e4) {
                f5708c = Boolean.FALSE;
                Log.w("CameraOptManager", "CameraOptBoost is not support ", e4);
            }
        } else {
            f5708c = Boolean.TRUE;
        }
        return f5708c.booleanValue();
    }

    public static boolean m(@NonNull String str) {
        Class<?> cls = f5710g;
        if (!e()) {
            return true;
        }
        try {
            if (f5720q == null) {
                f5720q = cls.getMethod("initFileLock", null);
            }
            if (f5726w.compareAndSet(false, true)) {
                f5720q.invoke(null, null);
                Log.d("CameraOptManager", "initFileLock", new Object[0]);
            }
        } catch (Exception e2) {
            Log.w("CameraOptManager", "initFileLock", e2);
        }
        try {
            if (f5722s == null) {
                f5722s = cls.getMethod("tryLockFile", String.class);
            }
            Object objInvoke = f5722s.invoke(null, str);
            Log.d("CameraOptManager", "tryLockFile %s, result %s", str, objInvoke);
            if (objInvoke instanceof Boolean) {
                if (((Boolean) objInvoke).booleanValue()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e4) {
            Log.w("CameraOptManager", "tryLockFile", e4);
            return false;
        }
    }

    public static void n(@NonNull String str) {
        if (e()) {
            try {
                if (f5723t == null) {
                    f5723t = f5710g.getMethod("unlockFile", String.class);
                }
                Log.d("CameraOptManager", "unLockFile %s", str);
                f5723t.invoke(null, str);
            } catch (Exception e2) {
                Log.w("CameraOptManager", "unLockFile", e2);
            }
        }
    }
}
