package com.xiaomi.engine;

import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class Log {
    private static final String METHOD_D_T_M = "method_d_t_m";
    private static final String METHOD_D_T_M_T = "method_d_t_m_t";
    private static final String METHOD_E_T_M = "method_e_t_m";
    private static final String METHOD_E_T_M_T = "method_e_t_m_t";
    private static final String METHOD_I_T_M = "method_i_t_m";
    private static final String METHOD_I_T_M_T = "method_i_t_m_t";
    private static final String METHOD_V_T_M = "method_v_t_m";
    private static final String METHOD_V_T_M_T = "method_v_t_m_t";
    private static final String METHOD_WTF_T_M = "method_wtf_t_m";
    private static final String METHOD_WTF_T_M_T = "method_wtf_t_m_t";
    private static final String METHOD_WTF_T_T = "method_wtf_t_t";
    private static final String METHOD_W_T_M = "method_w_t_m";
    private static final String METHOD_W_T_M_T = "method_w_t_m_t";
    private static final String METHOD_W_T_T = "method_w_t_t";
    private static final String TAG = "com.xiaomi.algoup-Log";
    private static final HashMap<String, Method> MIUI_CAMERA_LOG_METHODS = new HashMap<>();
    private static final Class<?> MIUI_CAMERA_LOG = getMiuiCameraLogClass();

    private Log() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int d(String str, String str2) {
        try {
            Method method = getMethod(METHOD_D_T_M);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.d(str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int e(String str, String str2) {
        try {
            Method method = getMethod(METHOD_E_T_M);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.e(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final Method getMethod(String str) {
        Class<?> cls = MIUI_CAMERA_LOG;
        if (cls == null) {
            return null;
        }
        HashMap<String, Method> map = MIUI_CAMERA_LOG_METHODS;
        Method method = map.get(str);
        if (method != null) {
            return method;
        }
        try {
            switch (str) {
                case "method_v_t_m":
                    method = cls.getMethod("v", String.class, String.class);
                    break;
                case "method_d_t_m":
                    method = cls.getMethod("d", String.class, String.class);
                    break;
                case "method_w_t_m":
                    method = cls.getMethod("w", String.class, String.class);
                    break;
                case "method_i_t_m":
                    method = cls.getMethod("i", String.class, String.class);
                    break;
                case "method_e_t_m":
                    method = cls.getMethod("e", String.class, String.class);
                    break;
                case "method_wtf_t_m":
                    method = cls.getMethod("wtf", String.class, String.class);
                    break;
                case "method_v_t_m_t":
                    method = cls.getMethod("v", String.class, String.class, Throwable.class);
                    break;
                case "method_d_t_m_t":
                    method = cls.getMethod("d", String.class, String.class, Throwable.class);
                    break;
                case "method_w_t_m_t":
                    method = cls.getMethod("w", String.class, String.class, Throwable.class);
                    break;
                case "method_i_t_m_t":
                    method = cls.getMethod("i", String.class, String.class, Throwable.class);
                    break;
                case "method_e_t_m_t":
                    method = cls.getMethod("e", String.class, String.class, Throwable.class);
                    break;
                case "method_wtf_t_m_t":
                    method = cls.getMethod("wtf", String.class, String.class, Throwable.class);
                    break;
                case "method_w_t_t":
                    method = cls.getMethod("w", String.class, Throwable.class);
                    break;
                case "method_wtf_t_t":
                    method = cls.getMethod("wtf", String.class, Throwable.class);
                    break;
            }
            map.put(str, method);
        } catch (Exception unused) {
        }
        return method;
    }

    private static Class<?> getMiuiCameraLogClass() {
        return com.android.camera.log.Log.class;
    }

    public static String getStackTraceString(Throwable th2) {
        return android.util.Log.getStackTraceString(th2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int i(String str, String str2) {
        try {
            Method method = getMethod(METHOD_I_T_M);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.i(str, str2);
    }

    public static int println(int i10, String str, String str2) {
        return android.util.Log.println(i10, str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int v(String str, String str2) {
        try {
            Method method = getMethod(METHOD_V_T_M);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.v(str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int w(String str, String str2) {
        try {
            Method method = getMethod(METHOD_W_T_M);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.w(str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int wtf(String str, String str2) {
        try {
            Method method = getMethod(METHOD_WTF_T_M);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.wtf(str, str2);
    }

    public static int d(String str, String str2, Throwable th2) {
        try {
            Method method = getMethod(METHOD_D_T_M_T);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2, th2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.d(str, str2, th2);
    }

    public static int e(String str, String str2, Throwable th2) {
        try {
            Method method = getMethod(METHOD_E_T_M_T);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2, th2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.e(str, str2, th2);
    }

    public static int i(String str, String str2, Throwable th2) {
        try {
            Method method = getMethod(METHOD_I_T_M_T);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2, th2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.i(str, str2, th2);
    }

    public static int v(String str, String str2, Throwable th2) {
        try {
            Method method = getMethod(METHOD_V_T_M_T);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2, th2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.v(str, str2, th2);
    }

    public static int w(String str, Throwable th2) {
        try {
            Method method = getMethod(METHOD_W_T_T);
            if (method != null) {
                return ((Integer) method.invoke(null, str, th2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.w(str, th2);
    }

    public static int wtf(String str, Throwable th2) {
        try {
            Method method = getMethod(METHOD_WTF_T_T);
            if (method != null) {
                return ((Integer) method.invoke(null, str, th2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.wtf(str, th2);
    }

    public static int w(String str, String str2, Throwable th2) {
        try {
            Method method = getMethod(METHOD_W_T_M_T);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2, th2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.w(str, str2, th2);
    }

    public static int wtf(String str, String str2, Throwable th2) {
        try {
            Method method = getMethod(METHOD_WTF_T_M_T);
            if (method != null) {
                return ((Integer) method.invoke(null, str, str2, th2)).intValue();
            }
        } catch (Exception unused) {
        }
        return android.util.Log.wtf(str, str2, th2);
    }
}
