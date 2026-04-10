package Z0;

import A.N2;
import Mf.f;
import android.os.HwBinder;
import android.os.HwParcel;
import android.os.IHwBinder;
import android.os.RemoteException;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.camera.basic.Global;
import e0.q;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void a(q qVar, String str, String str2) {
        qVar.f();
        qVar.q(str, str2);
        try {
            qVar.b();
        } catch (RuntimeException unused) {
            Log.w("MIVIHelper", "applyPreference error", new Object[0]);
        }
    }

    public static String b(String str) {
        File file = new File(Global.getApplication().getCacheDir(), str);
        Log.d("MIVIHelper", f.e(file, new StringBuilder("getStringFromLocalFile E >> ")), new Object[0]);
        if (!file.exists()) {
            Log.d("MIVIHelper", "getStringFromLocalFile: X return null", new Object[0]);
            return null;
        }
        String strB = Y0.b.b(file.getAbsolutePath());
        Log.d("MIVIHelper", N2.g("getStringFromLocalFile >", strB), new Object[0]);
        return strB;
    }

    public static boolean c() {
        return new File("/odm/etc/camera/xiaomi/", "EcoInfo.json").exists() || new File("/odm/etc/camera/xiaomi/", "EcoInfoDynamic.json").exists() || new File("/odm/etc/camera/xiaomi/", "EcoInfoGesture.json").exists();
    }

    public static boolean d(q qVar, String str) {
        String string;
        if (qVar == null) {
            return true;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b : bArrDigest) {
                sb2.append(String.format("%02x", Integer.valueOf(b & 255)));
            }
            string = sb2.toString();
        } catch (NoSuchAlgorithmException unused) {
            Log.w("MIVIHelper", "getMD5 error", new Object[0]);
            string = null;
        }
        if (qVar.l("pref_miviinfo_for_hal_gesture_last", "").equals(string)) {
            LogC.v("MIVIHelper", "gesture info is unchanged", new Object[0]);
            return false;
        }
        a(qVar, "pref_miviinfo_for_hal_gesture_last", string);
        return true;
    }

    public static void e(String str) throws RemoteException {
        IHwBinder service = HwBinder.getService("vendor.xiaomi.hardware.campostproc@1.0::IMiPostProcService", "default", true);
        HwParcel hwParcel = new HwParcel();
        hwParcel.writeInterfaceToken("vendor.xiaomi.hardware.campostproc@1.0::IMiPostProcService");
        hwParcel.writeString(str);
        HwParcel hwParcel2 = new HwParcel();
        try {
            service.transact(4, hwParcel, hwParcel2, 0);
            hwParcel2.verifySuccess();
            hwParcel.releaseTemporaryStorage();
        } finally {
            hwParcel2.release();
        }
    }
}
