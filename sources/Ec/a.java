package Ec;

import Bf.InterfaceC0752e;
import E2.x;
import P9.B;
import Xe.u;
import ag.C1195b;
import android.graphics.Rect;
import android.os.HwBinder;
import android.os.HwParcel;
import android.os.IHwBinder;
import android.text.TextUtils;
import android.util.Log;
import com.market.sdk.utils.Constants$Properties;
import dg.i;
import hg.C2718b;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import k9.C2841a;
import kotlin.jvm.internal.l;
import miuix.core.util.SystemProperties;
import w7.C3593b;
import yf.c;

/* JADX INFO: loaded from: classes6.dex */
public class a implements F7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f2221a = -1;
    public static int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile IHwBinder f2222c;

    public static boolean a(String str, String str2, byte[] bArr) {
        boolean z4 = true;
        if (f2222c == null && f2222c == null) {
            synchronized (IHwBinder.class) {
                if (f2222c == null) {
                    try {
                        f2222c = HwBinder.getService("vendor.xiaomi.hardware.misys@2.0::IMiSys", "default", true);
                    } catch (Exception e) {
                        Log.w("MiSysHidlProxyV2", e);
                    }
                }
            }
        }
        if (f2222c == null) {
            Log.e("MiSysHidlProxyV2", "Unable to load MiSysHidl!");
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (byte b4 : bArr) {
            arrayList.add(Byte.valueOf(b4));
        }
        HwParcel hwParcel = new HwParcel();
        hwParcel.writeInterfaceToken("vendor.xiaomi.hardware.misys@2.0::IMiSys");
        hwParcel.writeString(str);
        hwParcel.writeString(str2);
        hwParcel.writeInt8Vector(arrayList);
        hwParcel.writeInt64(arrayList.size());
        HwParcel hwParcel2 = new HwParcel();
        try {
            try {
                f2222c.transact(2, hwParcel, hwParcel2, 0);
                hwParcel2.verifySuccess();
                hwParcel.releaseTemporaryStorage();
                if (hwParcel2.readInt32() == 0) {
                    try {
                        Log.w("MiSysHidlProxyV2", "MiSysHidl write true");
                    } catch (Exception e2) {
                        e = e2;
                        Log.w("MiSysHidlProxyV2", "MiSysHidl write failed, " + e);
                        hwParcel2.release();
                        return z4;
                    }
                } else {
                    z4 = false;
                }
                hwParcel2.release();
                return z4;
            } catch (Throwable unused) {
                hwParcel2.release();
                return z4;
            }
        } catch (Exception e4) {
            e = e4;
            z4 = false;
        } catch (Throwable unused2) {
            z4 = false;
            hwParcel2.release();
            return z4;
        }
    }

    public static String b(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
                byte[] bArr2 = new byte[256];
                while (true) {
                    int i10 = gZIPInputStream.read(bArr2);
                    if (i10 < 0) {
                        return byteArrayOutputStream.toString("utf-8");
                    }
                    byteArrayOutputStream.write(bArr2, 0, i10);
                }
            } catch (IOException e) {
                C2841a.d("CommonUtils", "gzip uncompress error." + e.getMessage());
            }
        }
        return null;
    }

    public static byte[] c(String str) {
        if (str == null || str.length() == 0) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes("utf-8"));
            gZIPOutputStream.close();
        } catch (IOException e) {
            C2841a.d("CommonUtils", "gzipOutputStream compress error." + e.getMessage());
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static Object d(Object obj, String str, Class[] clsArr, Object... objArr) {
        if (obj == null) {
            return null;
        }
        try {
            return obj.getClass().getDeclaredMethod(str, clsArr).invoke(obj, objArr);
        } catch (Exception e) {
            Log.e("ReflectUtil", "Failed to call method:".concat(str), e);
            return null;
        }
    }

    public static Object f(Class cls, String str, Class[] clsArr, Object... objArr) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, objArr);
        } catch (Exception e) {
            Log.e("ReflectUtil", "Failed to call static method:".concat(str), e);
            return null;
        }
    }

    public static Rect g(int i10, int i11) {
        return new Rect(0, 0, i10, i11);
    }

    public static Rect h(int i10, int i11, int i12, int i13) {
        return new Rect(i10, i11, i12 + i10, i13 + i11);
    }

    public static Rect i(int[] iArr) {
        if (iArr.length < 4) {
            return null;
        }
        return h(iArr[0], iArr[1], iArr[2], iArr[3]);
    }

    public static int j() {
        if (b == -1) {
            b = SystemProperties.getInt(Constants$Properties.RO_MI_OS_VERSION_CODE, 0);
        }
        return b;
    }

    public static int k(int i10, int i11) {
        return (i10 << 12) | i11;
    }

    public static void l(String str) {
        B.g(-1898253120, str);
    }

    public static void m() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.n0();
    }

    public static final boolean n(InterfaceC0752e interfaceC0752e) {
        LinkedHashSet linkedHashSet = c.f30420a;
        if (i.l(interfaceC0752e)) {
            LinkedHashSet linkedHashSet2 = c.f30420a;
            C1195b c1195bF = C2718b.f(interfaceC0752e);
            if (u.O(linkedHashSet2, c1195bF != null ? c1195bF.f() : null)) {
                return true;
            }
        }
        return false;
    }

    public static boolean o() {
        return (TextUtils.isEmpty(SystemProperties.get(Constants$Properties.RO_MI_OS_VERSION_CODE, "")) && TextUtils.isEmpty(SystemProperties.get(Constants$Properties.RO_MIUI_UI_VERSION_CODE, ""))) ? false : true;
    }

    public static Rect p(Rect rect, float f10) {
        return (rect == null || Math.abs(f10 - 1.0f) <= 1.0E-5f) ? rect : new Rect((int) ((rect.left * f10) + 0.5f), (int) ((rect.top * f10) + 0.5f), (int) ((rect.right * f10) + 0.5f), (int) ((rect.bottom * f10) + 0.5f));
    }

    @Override // F7.a
    public boolean e(String str, String cloudValue) {
        l.f(cloudValue, "cloudValue");
        return x.d(str, cloudValue) < 0;
    }
}
