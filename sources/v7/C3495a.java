package v7;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.content.pm.FeatureInfo;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.market.sdk.utils.Constants$Properties;
import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import com.xiaomi.idm.api.IDMServer;
import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: renamed from: v7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3495a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f29110a = false;
    public static String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f29111c;
    public static String d;
    public static AtomicBoolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static AtomicBoolean f29112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f29113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f29114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f29115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f29116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f29117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f29118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static ArrayList<String> f29119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static ArrayList<String> f29120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static ArrayList<String> f29121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static int f29122p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f29123q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static String f29124r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Object f29125s = new Object();

    public static String a() {
        if (b == null) {
            if (Ec.a.j() > 0) {
                b = q7.h.a(Constants$Properties.RO_MI_OS_VERSION_CODE, "");
            } else {
                b = q7.h.a(Constants$Properties.RO_MIUI_UI_VERSION_CODE, "");
            }
        }
        return b;
    }

    public static void b(Context context) {
        int i10;
        if (f29110a) {
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        f29114h = displayMetrics.heightPixels;
        f29113g = displayMetrics.widthPixels;
        f29115i = f29114h + CloudFilterItem.FILTER_TYPE_ALL + f29113g;
        f29116j = displayMetrics.densityDpi;
        ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) context.getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY)).getDeviceConfigurationInfo();
        f29117k = deviceConfigurationInfo.reqTouchScreen;
        f29118l = deviceConfigurationInfo.getGlEsVersion();
        FeatureInfo[] systemAvailableFeatures = context.getPackageManager().getSystemAvailableFeatures();
        synchronized (f29125s) {
            try {
                f29119m = new ArrayList<>();
                if (systemAvailableFeatures != null) {
                    for (FeatureInfo featureInfo : systemAvailableFeatures) {
                        if (!TextUtils.isEmpty(featureInfo.name)) {
                            f29119m.add(featureInfo.name);
                        }
                    }
                }
                Collections.sort(f29119m);
            } finally {
            }
        }
        String[] systemSharedLibraryNames = context.getPackageManager().getSystemSharedLibraryNames();
        synchronized (f29125s) {
            try {
                f29120n = new ArrayList<>();
                if (systemSharedLibraryNames != null) {
                    for (String str : systemSharedLibraryNames) {
                        if (!TextUtils.isEmpty(str)) {
                            f29120n.add(str);
                        }
                    }
                }
                Collections.sort(f29120n);
            } finally {
            }
        }
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        String strTrim = null;
        if (eGLDisplayEglGetDisplay != EGL10.EGL_NO_DISPLAY && egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            int[] iArr = new int[1];
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344}, eGLConfigArr, 1, iArr)) {
                EGLConfig eGLConfig = iArr[0] > 0 ? eGLConfigArr[0] : null;
                EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, null);
                EGLSurface eGLSurfaceEglCreatePbufferSurface = egl10.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, 480, 12374, 800, 12344});
                if (eGLSurfaceEglCreatePbufferSurface != null && eGLSurfaceEglCreatePbufferSurface != EGL10.EGL_NO_SURFACE) {
                    egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
                    if (egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
                        String strGlGetString = ((GL10) eGLContextEglCreateContext.getGL()).glGetString(7939);
                        egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                        egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                        egl10.eglTerminate(eGLDisplayEglGetDisplay);
                        if (strGlGetString != null) {
                            strTrim = strGlGetString.trim();
                        }
                    }
                }
            }
        }
        synchronized (f29125s) {
            try {
                f29121o = new ArrayList<>();
                if (!TextUtils.isEmpty(strTrim)) {
                    for (String str2 : TextUtils.split(strTrim, " ")) {
                        if (!TextUtils.isEmpty(str2)) {
                            f29121o.add(str2);
                        }
                    }
                }
                Collections.sort(f29121o);
            } finally {
            }
        }
        f29124r = Build.VERSION.RELEASE;
        f29123q = Build.VERSION.INCREMENTAL;
        f29122p = Build.VERSION.SDK_INT;
        Settings.Secure.getString(context.getContentResolver(), al.f19765D);
        f29110a = true;
    }
}
