package Ti;

import A.B2;
import A.C0535a3;
import A.C0644w3;
import A.N2;
import A.P;
import A.Q;
import E2.x;
import Hf.C0873d;
import Hf.C0874e;
import Ig.s;
import Jg.A;
import Th.c;
import Th.d;
import Vg.q;
import We.h;
import Wh.b;
import Xb.D;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import ag.C1196c;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import bf.EnumC1371a;
import cf.AbstractC1444a;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.timepicker.TimeModel;
import java.io.File;
import java.lang.annotation.Annotation;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;
import lf.p;
import miuix.util.Log$Facade;
import n9.C3012E;
import q7.k;
import u7.C3411a;
import v7.C3495a;

/* JADX INFO: loaded from: classes7.dex */
public class b implements S7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile b f8725a;
    public static Log$Facade b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static N2 f8726c;
    public static N2 d;

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b(Context context) {
        String str;
        Bundle bundle;
        int iIntValue;
        boolean z4 = d.f8720a;
        String str2 = Yh.b.f10399a;
        File cacheDir = context.getCacheDir();
        if (cacheDir != null) {
            str = cacheDir.getPath() + "/debug_log/";
        } else {
            Log.e("Config", "Fail to getCacheDir");
            str = null;
        }
        String str3 = Yh.b.f10399a;
        c cVar = new c();
        cVar.f8718a = str3;
        cVar.b = Th.a.f8715a;
        cVar.f8719c = new CopyOnWriteArrayList<>();
        Uh.b bVar = new Uh.b();
        Wh.b bVar2 = new Wh.b();
        bVar2.f9936a = new b.a();
        bVar.f8832a = bVar2;
        Vh.a aVar = new Vh.a();
        aVar.f9457a = 1;
        aVar.b = 1048576L;
        try {
            bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("LoggerFactory", e.getMessage());
            bundle = null;
        }
        if (bundle != null && bundle.containsKey("maxBackup")) {
            Object obj = bundle.get("maxBackup");
            if (obj instanceof Integer) {
                Integer num = (Integer) obj;
                iIntValue = num.intValue() < 20 ? num.intValue() : 4;
            }
            Log.e("LoggerFactory", "Log config error:maxBackup must be int type and smaller than 20");
        }
        int i10 = iIntValue - 1;
        if (i10 < 1) {
            throw new IllegalArgumentException(C0644w3.i("index can't be less than 1: ", i10));
        }
        aVar.f9457a = i10;
        int iIntValue2 = 1048576;
        if (bundle != null && bundle.containsKey("maxFileMbSize")) {
            Object obj2 = bundle.get("maxFileMbSize");
            if (obj2 instanceof Integer) {
                Integer num2 = (Integer) obj2;
                if (num2.intValue() <= 10) {
                    iIntValue2 = 1048576 * num2.intValue();
                } else {
                    Log.e("LoggerFactory", "Log config error:maxFileMbSize must be int type and smaller than 10");
                }
            }
        }
        if (iIntValue2 < 1) {
            throw new IllegalArgumentException(C0644w3.i("size can't be less than 1: ", iIntValue2));
        }
        aVar.b = iIntValue2;
        Vh.b bVar3 = new Vh.b();
        bVar3.f9458a = str;
        bVar3.b = str3;
        synchronized (bVar3) {
            bVar3.f9464j = aVar;
        }
        Vh.b bVar4 = bVar.b;
        if (bVar4 != bVar3) {
            if (bVar4 != null) {
                bVar4.b();
                bVar.b = null;
            }
            bVar.b = bVar3;
        }
        cVar.f8719c.addIfAbsent(bVar);
        if (d.f8720a) {
            cVar.b = Th.a.f8715a;
        } else {
            cVar.b = Th.a.b;
        }
        Log$Facade log$Facade = new Log$Facade();
        log$Facade.f26587a = cVar;
        b = log$Facade;
    }

    public static int c(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static final String d(long j10) {
        return f(j10, false, true, false, 24);
    }

    public static final String e(long j10) {
        return f(j10, false, false, false, 30);
    }

    public static String f(long j10, boolean z4, boolean z7, boolean z10, int i10) {
        if ((i10 & 2) != 0) {
            z4 = false;
        }
        if ((i10 & 4) != 0) {
            z7 = false;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        long j11 = j10 / ((long) 1000);
        long j12 = 60;
        long j13 = j11 / j12;
        long j14 = j13 / j12;
        long j15 = j13 % j12;
        long j16 = j11 % j12;
        String strConcat = j14 > 0 ? String.format(Locale.US, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j14)}, 1)).concat(":") : z4 ? "00:" : "";
        Locale locale = Locale.US;
        String strG = androidx.concurrent.futures.a.g(B2.g(strConcat, String.format(locale, Q.e("%", z7 ? "" : "02", "d"), Arrays.copyOf(new Object[]{Long.valueOf(j15)}, 1)), ":"), String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf(j16)}, 1)));
        return z10 ? B2.g(strG, ":", String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Long.valueOf((j10 / ((long) 10)) % ((long) 100))}, 1))) : strG;
    }

    public static final String g(long j10) {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH).format(new Date(j10));
        l.e(str, "format(...)");
        return str;
    }

    public static final C0874e h(Annotation[] annotationArr, C1196c fqName) {
        Annotation annotation;
        l.f(annotationArr, "<this>");
        l.f(fqName, "fqName");
        int length = annotationArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                annotation = null;
                break;
            }
            annotation = annotationArr[i10];
            if (C0873d.a(C0535a3.m(C0535a3.g(annotation))).b().equals(fqName)) {
                break;
            }
            i10++;
        }
        if (annotation != null) {
            return new C0874e(annotation);
        }
        return null;
    }

    public static final Pg.a i(Tg.b bVar, q qVar, Object value) {
        l.f(bVar, "<this>");
        l.f(value, "value");
        bVar.getClass();
        l.f(value, "value");
        qVar.n().v(null, value);
        throw null;
    }

    public static final double j(long j10, D d10) {
        int iOrdinal = d10.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                j10 /= (long) 1024;
            } else if (iOrdinal == 2) {
                j10 /= (long) 1048576;
            } else {
                if (iOrdinal != 3) {
                    throw new h();
                }
                j10 /= (long) 1073741824;
            }
        }
        String str = new DecimalFormat("#.00").format(j10);
        l.e(str, "format(...)");
        return Double.parseDouble(str);
    }

    public static final ArrayList k(Annotation[] annotationArr) {
        l.f(annotationArr, "<this>");
        ArrayList arrayList = new ArrayList(annotationArr.length);
        for (Annotation annotation : annotationArr) {
            arrayList.add(new C0874e(annotation));
        }
        return arrayList;
    }

    public static final void l() {
        Context context;
        ActivityInfo activityInfo;
        String lowerCase;
        ActivityInfo activityInfo2;
        Context context2 = k.f27645c.get();
        if (context2 == null) {
            return;
        }
        C3495a.b(context2);
        if (!"com.xiaomi.mipicks".equals(k.f27652l)) {
            if (!"com.xiaomi.discover".equals(k.f27652l) || (context = k.f27645c.get()) == null) {
                return;
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.xiaomi.discover", "com.xiaomi.market.ui.UpdateAppsActivityInner"));
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            if (listQueryIntentActivities != null && listQueryIntentActivities.size() == 1 && (activityInfo = listQueryIntentActivities.get(0).activityInfo) != null && activityInfo.exported && activityInfo.enabled) {
                intent.addFlags(268435456);
                context.startActivity(intent);
                return;
            }
            return;
        }
        Context context3 = k.f27645c.get();
        if (context3 == null || k.e == null) {
            return;
        }
        String str = C3411a.f28765a.nextLong() + ":" + ((int) (System.currentTimeMillis() / 60000));
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme("mimarket").authority("details").appendQueryParameter("back", com.xiaomi.onetrack.util.a.f20365i).appendQueryParameter(TtmlNode.ATTR_ID, k.e.f27635a).appendQueryParameter("cardType", String.valueOf(0)).appendQueryParameter("nonce", str).appendQueryParameter("callerPackage", C0535a3.i().getPackageName()).appendQueryParameter("ref", "minicardsdk_direct").appendQueryParameter("callerKey", "618C58B0B48F367062F433B4EB81CE5F").appendQueryParameter("startDownload", Boolean.toString(true));
        StringBuilder sbG = P.g("id=", k.e.f27635a, "&callerPackage=", C0535a3.i().getPackageName(), "&ref=minicardsdk_direct&gaid=&nonce=");
        sbG.append(str);
        String string = sbG.toString();
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec("B9DD91109889A8AA2475642F0EA2BC2C".getBytes(), "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKeySpec);
            mac.update(string.getBytes());
            byte[] bArrDoFinal = mac.doFinal();
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; bArrDoFinal != null && i10 < bArrDoFinal.length; i10++) {
                String hexString = Integer.toHexString(bArrDoFinal[i10] & 255);
                if (hexString.length() == 1) {
                    sb2.append('0');
                }
                sb2.append(hexString);
            }
            lowerCase = sb2.toString().toLowerCase();
        } catch (Exception e) {
            x.f("SigGenerator", "Exception in gen signature " + e);
            lowerCase = "";
        }
        builderAppendQueryParameter.appendQueryParameter("callerToken", lowerCase);
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(builder.toString()));
        intent2.setPackage("com.xiaomi.mipicks");
        List<ResolveInfo> listQueryIntentActivities2 = context3.getPackageManager().queryIntentActivities(intent2, 0);
        if (listQueryIntentActivities2 != null && listQueryIntentActivities2.size() == 1 && (activityInfo2 = listQueryIntentActivities2.get(0).activityInfo) != null && activityInfo2.exported && activityInfo2.enabled) {
            intent2.addFlags(268435456);
            context3.startActivity(intent2);
        }
    }

    public static final boolean m(Context context, String packageName) {
        l.f(context, "<this>");
        l.f(packageName, "packageName");
        return Ag.c.r(context, packageName).contains("7B6DC7079C34739CE81159719FB5EB61D2A03225");
    }

    public static final Object n(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final boolean o() {
        C3012E c3012e = C3012E.f26691a;
        if (!C3012E.f()) {
            return false;
        }
        com.xiaomi.cam.watermark.b bVarA = c3012e.a();
        return bVarA != null ? bVarA.l().f28812c.f30045k.contains("preview") : false;
    }

    public static final Class p(ClassLoader classLoader, String fqName) {
        l.f(fqName, "fqName");
        try {
            return Class.forName(fqName, false, classLoader);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static final Object q(InterfaceC1191h interfaceC1191h, Object obj, Object obj2, p pVar, InterfaceC1188e frame) {
        Object objMo1invoke;
        Object objC = A.c(interfaceC1191h, obj2);
        try {
            s sVar = new s(frame, interfaceC1191h);
            if (pVar instanceof AbstractC1444a) {
                H.d(2, pVar);
                objMo1invoke = pVar.mo1invoke(obj, sVar);
            } else {
                objMo1invoke = Ae.b.t(pVar, obj, sVar);
            }
            A.a(interfaceC1191h, objC);
            if (objMo1invoke == EnumC1371a.f11494a) {
                l.f(frame, "frame");
            }
            return objMo1invoke;
        } catch (Throwable th2) {
            A.a(interfaceC1191h, objC);
            throw th2;
        }
    }

    @Override // S7.a
    public void a(String msg, int i10, Throwable th2) {
        l.f(msg, "msg");
        if (i10 == 0) {
            Log.v("CloudConfig", msg, th2);
            return;
        }
        if (i10 == 1) {
            Log.d("CloudConfig", msg, th2);
            return;
        }
        if (i10 == 2) {
            Log.i("CloudConfig", msg, th2);
        } else if (i10 == 3) {
            Log.w("CloudConfig", msg, th2);
        } else {
            if (i10 != 5) {
                return;
            }
            Log.e("CloudConfig", msg, th2);
        }
    }

    @Override // S7.a
    public void b(int i10, String msg) {
        l.f(msg, "msg");
        a(msg, i10, null);
    }
}
