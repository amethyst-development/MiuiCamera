package Q1;

import A.N;
import Q1.d;
import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public final class d implements f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f7973g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f7974h = -1;
    public CopyOnWriteArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f7976c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7975a = 0;
    public boolean d = false;
    public final Handler e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f7977f = new a();

    public class a implements InterfaceC0089d {
        public a() {
        }

        @Override // Q1.d.InterfaceC0089d
        public final void onFoldStateChange(final int i10, final int i11, final boolean z4) {
            CopyOnWriteArrayList copyOnWriteArrayList = d.this.b;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.forEach(new Consumer() { // from class: Q1.c
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((d.InterfaceC0089d) obj).onFoldStateChange(i10, i11, z4);
                    }
                });
            }
        }
    }

    public static class b implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f7979a;
        public a b;

        public static int a(String str) {
            if (str.length() != 3) {
                return -1;
            }
            try {
                return Integer.parseInt(str.substring(1, 2));
            } catch (NumberFormatException e) {
                Log.e("FoldState", "transState: " + e.getMessage(), new Object[0]);
                return -1;
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name;
            name = method.getName();
            name.getClass();
            switch (name) {
                case "onSupportedStatesChanged":
                    Log.d("FoldState", "onSupportedStatesChanged " + Arrays.toString(objArr), new Object[0]);
                    break;
                case "onStateChanged":
                    int iA = a(Arrays.toString(objArr));
                    StringBuilder sbG = Mf.f.g(iA, "onStateChanged ", ", last state ");
                    sbG.append(d.f7973g);
                    Log.d("FoldState", sbG.toString(), new Object[0]);
                    int i10 = d.f7973g;
                    if (iA != i10) {
                        a aVar = this.b;
                        if (aVar != null) {
                            aVar.onFoldStateChange(iA, i10, iA == i10);
                        }
                        d.f7973g = iA;
                        break;
                    } else {
                        return null;
                    }
                    break;
                case "equals":
                    return Boolean.valueOf(objArr[0] == this.f7979a);
                case "onBaseStateChanged":
                    int iA2 = a(Arrays.toString(objArr));
                    StringBuilder sbG2 = Mf.f.g(iA2, "onBaseStateChanged ", ", last state ");
                    sbG2.append(d.f7974h);
                    Log.d("FoldState", sbG2.toString(), new Object[0]);
                    if (iA2 != d.f7974h) {
                        int i11 = d.f7973g;
                        a aVar2 = this.b;
                        if (aVar2 != null) {
                            aVar2.onFoldStateChange(i11, i11, true);
                        }
                        d.f7974h = iA2;
                        break;
                    } else {
                        return null;
                    }
                    break;
                case "onDeviceStateChanged":
                    Object obj2 = objArr[0];
                    int iIntValue = ((Integer) Ci.a.f(obj2.getClass(), obj2, "getIdentifier", null, new Object[0])).intValue();
                    StringBuilder sbG3 = Mf.f.g(iIntValue, "onDeviceStateChanged ", ", last state ");
                    sbG3.append(d.f7973g);
                    Log.d("FoldState", sbG3.toString(), new Object[0]);
                    int i12 = d.f7973g;
                    if (iIntValue != i12) {
                        a aVar3 = this.b;
                        if (aVar3 != null) {
                            aVar3.onFoldStateChange(iIntValue, i12, iIntValue == i12);
                        }
                        d.f7973g = iIntValue;
                        break;
                    } else {
                        return null;
                    }
                    break;
                default:
                    StringBuilder sbI = N.i(" invoke  ", name, ", args ");
                    sbI.append(Arrays.toString(objArr));
                    Log.d("FoldState", sbI.toString(), new Object[0]);
                    break;
            }
            if (String.class == method.getReturnType()) {
                return "";
            }
            if (Integer.class == method.getReturnType() || Integer.TYPE == method.getReturnType()) {
                return 0;
            }
            if (Boolean.class == method.getReturnType() || Boolean.TYPE == method.getReturnType()) {
                return Boolean.FALSE;
            }
            return null;
        }
    }

    @SuppressLint({"WrongConstant", "PrivateApi", "BlockedPrivateApi"})
    public static class c {
        @SuppressLint({"PrivateApi"})
        public static int a() {
            try {
                return ((Integer) Class.forName("android.hardware.devicestate.DeviceStateManager").getDeclaredMethod("getCurrentState", null).invoke(C3290b.f28093c.getSystemService("device_state"), null)).intValue();
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                Log.w("FoldState", e);
                return 0;
            }
        }

        @SuppressLint({"PrivateApi"})
        public static boolean b(@NonNull Object obj, @Nullable Executor executor, @Nullable Object obj2) {
            Object systemService = C3290b.f28093c.getSystemService("device_state");
            try {
                Class.forName("android.hardware.devicestate.DeviceStateManager").getDeclaredMethod("requestState", Class.forName("android.hardware.devicestate.DeviceStateRequest"), Executor.class, Class.forName("android.hardware.devicestate.DeviceStateRequest$Callback")).invoke(systemService, obj, executor, obj2);
                return true;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                Log.w("FoldState", e);
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: Q1.d$d, reason: collision with other inner class name */
    public interface InterfaceC0089d {
        void onFoldStateChange(int i10, int i11, boolean z4);
    }

    public static class e implements InvocationHandler {
        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name;
            name = method.getName();
            name.getClass();
            switch (name) {
                case "onRequestSuspended":
                    Log.d("FoldState", "onRequestSuspended " + Arrays.toString(objArr), new Object[0]);
                    break;
                case "onRequestCanceled":
                    Log.d("FoldState", "onRequestCanceled " + Arrays.toString(objArr), new Object[0]);
                    break;
                case "onRequestActivated":
                    Log.d("FoldState", "onRequestActivated " + Arrays.toString(objArr), new Object[0]);
                    break;
                default:
                    StringBuilder sbI = N.i(" invoke  ", name, ", args ");
                    sbI.append(Arrays.toString(objArr));
                    Log.d("FoldState", sbI.toString(), new Object[0]);
                    break;
            }
            if (String.class == method.getReturnType()) {
                return "";
            }
            if (Integer.class == method.getReturnType() || Integer.TYPE == method.getReturnType()) {
                return 0;
            }
            if (Boolean.class == method.getReturnType() || Boolean.TYPE == method.getReturnType()) {
                return Boolean.FALSE;
            }
            return null;
        }
    }

    @SuppressLint({"BlockedPrivateApi", "PrivateApi"})
    public static Object a(int i10) {
        try {
            Class<?> cls = Class.forName("android.hardware.devicestate.DeviceStateRequest");
            Class cls2 = Integer.TYPE;
            Object objInvoke = cls.getDeclaredMethod("newBuilder", cls2).invoke(null, Integer.valueOf(i10));
            Class<?> cls3 = Class.forName("android.hardware.devicestate.DeviceStateRequest$Builder");
            cls3.getDeclaredMethod("setFlags", cls2).invoke(objInvoke, 65536);
            return cls3.getDeclaredMethod("build", null).invoke(objInvoke, null);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e2) {
            Log.w("FoldState", e2);
            return null;
        }
    }

    public static String b(int i10) {
        switch (i10) {
            case -1:
                return "STATE_ERROR";
            case 0:
                return "STATE_FOLD_NORMAL";
            case 1:
                return "STATE_TENT";
            case 2:
                return "STATE_HALF_OPENED";
            case 3:
                return "STATE_FLAT_NORMAL";
            case 4:
                return "STATE_FLAT_OUT";
            case 5:
                return "STATE_FLAT_BOTH";
            case 6:
                return "STATE_FLAT_BOTH_REVERSE";
            default:
                return "unknown";
        }
    }

    @MainThread
    public final void c(InterfaceC0089d interfaceC0089d) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (copyOnWriteArrayList == null || interfaceC0089d == null) {
            return;
        }
        copyOnWriteArrayList.add(interfaceC0089d);
    }

    @MainThread
    public final void d(InterfaceC0089d interfaceC0089d) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (copyOnWriteArrayList == null || interfaceC0089d == null) {
            return;
        }
        copyOnWriteArrayList.remove(interfaceC0089d);
    }
}
