package Ra;

import Ej.a;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import org.apache.poi.openxml4j.opc.ContentTypes;
import vendor.xiaomi.hardware.misys.common.FileInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Ej.a f8262a;

    public static boolean a(String str, String str2) {
        if (f8262a == null) {
            d();
        }
        if (f8262a == null) {
            Log.e("MiSysProxyV2", "Unable to load IMiSysImpl!");
            return false;
        }
        try {
            f8262a.t0(str, str2);
            return true;
        } catch (Exception e) {
            Log.w("MiSysProxyV2", e);
            return false;
        }
    }

    public static boolean b(String str, String str2) {
        if (f8262a == null) {
            d();
        }
        if (f8262a == null) {
            Log.e("MiSysProxyV2", "Unable to load IMiSysImpl!");
            return false;
        }
        try {
            return f8262a.R(str, str2);
        } catch (Exception e) {
            Log.w("MiSysProxyV2", e);
            return false;
        }
    }

    public static boolean c(String str, String str2, byte[] bArr) {
        if (f8262a == null) {
            d();
        }
        if (f8262a == null) {
            Log.e("MiSysProxyV2", "Unable to load IMiSysImpl!");
            return false;
        }
        try {
            f8262a.d0(str, str2, bArr, bArr.length);
            return true;
        } catch (RemoteException e) {
            Log.w("MiSysProxyV2", e);
            return false;
        } catch (Exception unused) {
            if (f8262a == null) {
                d();
            }
            if (f8262a == null) {
                Log.e("MiSysProxyV2", "Unable to load IMiSysImpl!");
            } else {
                try {
                    FileInfo[] fileInfoArrX = f8262a.X();
                    if (fileInfoArrX == null) {
                        Log.d("MiSysProxyV2", "Unable to get file list in: /mnt/vendor/persist/camera/");
                    } else {
                        for (FileInfo fileInfo : fileInfoArrX) {
                            if (fileInfo.f29444a.endsWith(ContentTypes.EXTENSION_PNG) || fileInfo.f29444a.endsWith("webp")) {
                                f8262a.t0("/mnt/vendor/persist/camera/", fileInfo.f29444a);
                            }
                        }
                        Log.d("MiSysProxyV2", "Clear png and webp files in /mnt/vendor/persist/camera/");
                    }
                } catch (Exception e2) {
                    Log.w("MiSysProxyV2", "MiSys erase failed, please check permissions: \n" + e2);
                }
            }
            try {
                f8262a.d0(str, str2, bArr, bArr.length);
                return true;
            } catch (Exception e4) {
                Log.w("MiSysProxyV2", "MiSys write failed, please check permissions or whether there is still space in the /mnt/vendor/persist directory: \n" + e4);
                return false;
            }
        }
    }

    public static void d() {
        if (f8262a == null) {
            synchronized (Ej.a.class) {
                if (f8262a == null) {
                    try {
                        Class<?> cls = Class.forName("android.os.ServiceManager");
                        f8262a = a.AbstractBinderC0034a.u0((IBinder) cls.getMethod("waitForDeclaredService", String.class).invoke(cls, "vendor.xiaomi.hardware.misys.common.IMiSysImpl/default"));
                    } catch (Exception e) {
                        Log.w("MiSysProxyV2", e);
                    }
                }
            }
        }
    }
}
