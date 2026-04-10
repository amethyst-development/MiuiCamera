package A;

import Bf.InterfaceC0752e;
import Eg.C0825b;
import Eg.C0843k;
import Eg.C0855t;
import Eg.p0;
import Jg.C0899f;
import ac.C1178a;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import ag.C1195b;
import ag.C1197d;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Looper;
import com.android.camera.log.Log;
import com.android.camera.storage.PriorityStorageBroadcastReceiver;
import com.xiaomi.camera.basic.Global;
import hg.C2718b;
import ig.C2776b;
import java.lang.annotation.Annotation;
import java.nio.ByteOrder;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.InterfaceC2857e;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.impl.common.NameUtil;
import q4.C3177a;
import q4.C3178b;
import sf.InterfaceC3332d;

/* JADX INFO: renamed from: A.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0535a3 implements F7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f245a;

    public static final Nf.e A(Nf.g gVar, Rf.d annotationsOwner) {
        kotlin.jvm.internal.l.f(gVar, "<this>");
        kotlin.jvm.internal.l.f(annotationsOwner, "annotationsOwner");
        return new Nf.e(gVar, annotationsOwner, false);
    }

    public static void B(ContextWrapper contextWrapper) {
        f245a = contextWrapper.getApplicationContext();
        if (i().getSharedPreferences("com.xiaomi.market.sdk_pref", 0).getLong("sdkBeginTime", 0L) == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SharedPreferences.Editor editorEdit = i().getSharedPreferences("com.xiaomi.market.sdk_pref", 0).edit();
            editorEdit.putLong("sdkBeginTime", jCurrentTimeMillis);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                editorEdit.apply();
            } else {
                editorEdit.commit();
            }
        }
    }

    public static byte[] C(int i10, ByteOrder byteOrder) {
        byte[] bArr = new byte[2];
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            bArr[0] = (byte) (i10 & 255);
            bArr[1] = (byte) ((i10 >> 8) & 255);
        } else {
            bArr[0] = (byte) ((i10 >> 8) & 255);
            bArr[1] = (byte) (i10 & 255);
        }
        return bArr;
    }

    public static final String D(InterfaceC0752e classDescriptor, String str) {
        String internalName;
        kotlin.jvm.internal.l.f(classDescriptor, "classDescriptor");
        String str2 = Af.c.f923a;
        C1197d c1197dI = C2718b.g(classDescriptor).i();
        kotlin.jvm.internal.l.e(c1197dI, "fqNameSafe.toUnsafe()");
        C1195b c1195bF = Af.c.f(c1197dI);
        if (c1195bF != null) {
            internalName = C2776b.b(c1195bF).e();
            kotlin.jvm.internal.l.e(internalName, "byClassId(it).internalName");
        } else {
            internalName = Ag.a.i(classDescriptor, Tf.y.f8678a);
        }
        kotlin.jvm.internal.l.f(internalName, "internalName");
        return internalName + NameUtil.PERIOD + str;
    }

    public static PointF[] E(float... fArr) {
        b(fArr);
        int length = fArr.length;
        PointF[] pointFArr = new PointF[length / 2];
        for (int i10 = 0; i10 < length; i10 += 2) {
            pointFArr[i10 / 2] = new PointF(fArr[i10], fArr[i10 + 1]);
        }
        return pointFArr;
    }

    public static void F() {
        int iB = ((f0.u0) Z.a.i().v(f0.u0.class)).b();
        if (Z.a.f().K() && (iB == 3 || Y.a.f10219f.b)) {
            try {
                Log.d("FrontCamCoverUtils", "showCoveredBlackView", new Object[0]);
                Class.forName("android.cameracovered.MiuiCameraCoveredManager").getMethod("addCoveredBlackView", null).invoke(null, null);
                return;
            } catch (Exception e) {
                Log.e("FrontCamCoverUtils", S.h(e, new StringBuilder("call showCoveredBlackView failed! ")), new Object[0]);
                return;
            }
        }
        try {
            Log.d("FrontCamCoverUtils", "hideCoveredBlackView", new Object[0]);
            Class.forName("android.cameracovered.MiuiCameraCoveredManager").getMethod("removeCoveredBlackView", null).invoke(null, null);
        } catch (Exception e2) {
            Log.e("FrontCamCoverUtils", S.h(e2, new StringBuilder("call hideCoveredBlackView failed! ")), new Object[0]);
        }
    }

    public static void G(Context context) {
        boolean z4;
        String str = l4.C.f23450a;
        C3177a.f27613a.b();
        String strC = C3178b.c(context);
        Log.v("Storage", "initStorage sd=" + strC);
        if (strC != null) {
            l4.C.b = strC;
            String strH = W.h(new StringBuilder(), l4.C.b, "/DCIM/Camera");
            Locale locale = Locale.ENGLISH;
            l4.C.f23457k = strH.toLowerCase(locale).hashCode();
            l4.C.f23459m = (l4.C.b + "/DCIM/Camera/Raw").toLowerCase(locale).hashCode();
        } else {
            l4.C.b = null;
        }
        boolean zL = l4.C.l();
        int i10 = PriorityStorageBroadcastReceiver.f15887a;
        Application application = Global.getApplication();
        int componentEnabledSetting = application.getPackageManager().getComponentEnabledSetting(new ComponentName(application, (Class<?>) PriorityStorageBroadcastReceiver.class));
        if (componentEnabledSetting == 0) {
            z4 = application.getResources().getBoolean(Pb.a.priority_storage);
        } else {
            z4 = true;
            if (componentEnabledSetting != 1) {
                z4 = false;
            }
        }
        String str2 = (zL && z4) ? l4.C.b : l4.C.f23450a;
        l4.C.d = str2;
        l4.C.e = str2;
        l4.C.A();
        if (zL) {
            P.i("pref_priority_storage", z4);
        }
    }

    public static void a(InterfaceC1191h interfaceC1191h) {
        Eg.p0 p0Var = (Eg.p0) interfaceC1191h.get(p0.a.f2475a);
        if (p0Var != null) {
            p0Var.a(null);
        }
    }

    public static void b(float[] fArr) {
        if (fArr == null || fArr.length == 0 || fArr.length % 2 != 0) {
            throw new IllegalArgumentException(O.d(new StringBuilder("points length incorrect! "), fArr));
        }
    }

    public static void c(float[] fArr) {
        if (fArr == null || fArr.length % 2 != 0 || fArr.length < 6) {
            throw new IllegalArgumentException(O.d(new StringBuilder("poly points num incorrect! "), fArr));
        }
    }

    public static final int d(int i10) {
        A3.H2.j(i10, "<this>");
        int iA = t.i.a(i10);
        if (iA == 0) {
            return 3;
        }
        if (iA == 1) {
            return 1;
        }
        if (iA == 2) {
            return 2;
        }
        throw new We.h();
    }

    public static MeteringRectangle f(int i10, int i11, int i12, int i13) {
        try {
            MeteringRectangle meteringRectangle = new MeteringRectangle(0, 0, 0, 0, 0);
            Ci.a.h(meteringRectangle, MeteringRectangle.class, "mX", Integer.valueOf(i10));
            Ci.a.h(meteringRectangle, MeteringRectangle.class, "mY", Integer.valueOf(i11));
            Ci.a.h(meteringRectangle, MeteringRectangle.class, "mWidth", Integer.valueOf(i12));
            Ci.a.h(meteringRectangle, MeteringRectangle.class, "mHeight", Integer.valueOf(i13));
            Ci.a.h(meteringRectangle, MeteringRectangle.class, "mWeight", 1);
            return meteringRectangle;
        } catch (Exception unused) {
            return new MeteringRectangle(i10, i11, i12, i13, 1);
        }
    }

    public static final InterfaceC3332d g(Annotation annotation) {
        kotlin.jvm.internal.l.f(annotation, "<this>");
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        kotlin.jvm.internal.l.e(clsAnnotationType, "annotationType(...)");
        return p(clsAnnotationType);
    }

    public static final int h(wf.f fVar) {
        kotlin.jvm.internal.l.f(fVar, "<this>");
        return fVar.getParameterTypes().size();
    }

    public static Context i() {
        Context context = f245a;
        if (context != null) {
            return context;
        }
        throw new IllegalArgumentException("sContext is null,should call setContext first!!");
    }

    public static float j(float f10, float f11, float f12, float f13) {
        return (float) Math.sqrt(Math.pow(f11 - f13, 2.0d) + Math.pow(f10 - f12, 2.0d));
    }

    public static float k(PointF pointF, PointF pointF2) {
        if (pointF == null || pointF2 == null) {
            return 0.0f;
        }
        return j(pointF.x, pointF.y, pointF2.x, pointF2.y);
    }

    public static int[] l(long j10) {
        int iRound;
        int iRound2;
        long j11;
        double d = j10;
        float f10 = (float) (d / 1.0E9d);
        int i10 = 1;
        if (0.0f >= f10) {
            iRound = 0;
            iRound2 = 0;
        } else if (1.0f > f10) {
            long j12 = 1000000000;
            long j13 = j10;
            while (j12 > 0) {
                long j14 = j12;
                j12 = j13 % j12;
                j13 = j14;
            }
            int i11 = (int) j13;
            iRound = (int) (j10 / ((long) i11));
            iRound2 = 1000000000 / i11;
        } else if (3600.0f > f10) {
            int iRound3 = (int) Math.round(d / 1000.0d);
            long j15 = iRound3;
            long j16 = 1000000;
            while (true) {
                j11 = j15;
                j15 = j16;
                if (j15 <= 0) {
                    break;
                }
                j16 = j11 % j15;
            }
            int i12 = (int) j11;
            iRound = iRound3 / i12;
            iRound2 = 1000000 / i12;
        } else {
            iRound = Math.round(f10);
            iRound2 = 1;
        }
        if (iRound < iRound2) {
            iRound2 = Math.round(iRound2 / iRound);
        } else {
            i10 = iRound;
        }
        return new int[]{i10, iRound2};
    }

    public static final Class m(InterfaceC3332d interfaceC3332d) {
        kotlin.jvm.internal.l.f(interfaceC3332d, "<this>");
        Class<?> clsE = ((InterfaceC2857e) interfaceC3332d).e();
        kotlin.jvm.internal.l.d(clsE, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class n(InterfaceC3332d interfaceC3332d) {
        kotlin.jvm.internal.l.f(interfaceC3332d, "<this>");
        Class<?> clsE = ((InterfaceC2857e) interfaceC3332d).e();
        if (!clsE.isPrimitive()) {
            return clsE;
        }
        String name = clsE.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals(XmlErrorCodes.DOUBLE)) {
                }
                break;
            case 104431:
                if (!name.equals(XmlErrorCodes.INT)) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals(XmlErrorCodes.LONG)) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return clsE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class o(InterfaceC3332d interfaceC3332d) {
        kotlin.jvm.internal.l.f(interfaceC3332d, "<this>");
        Class<?> clsE = ((InterfaceC2857e) interfaceC3332d).e();
        if (clsE.isPrimitive()) {
            return clsE;
        }
        String name = clsE.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    public static final InterfaceC3332d p(Class cls) {
        kotlin.jvm.internal.l.f(cls, "<this>");
        return kotlin.jvm.internal.D.f23411a.b(cls);
    }

    public static int q(int i10) {
        if (i10 == 1000 || i10 == -1) {
            return (com.android.camera.module.L.l() || com.android.camera.module.L.g()) ? 3 : 4;
        }
        return 0;
    }

    public static PointF r(float f10, float f11, float f12, float f13) {
        return new PointF((f10 + f12) / 2.0f, (f11 + f13) / 2.0f);
    }

    public static PointF s(PointF pointF, PointF pointF2) {
        if (pointF == null || pointF2 == null) {
            return null;
        }
        return r(pointF.x, pointF.y, pointF2.x, pointF2.y);
    }

    public static final C0843k t(InterfaceC1188e interfaceC1188e) {
        C0843k c0843k;
        C0843k c0843k2;
        if (!(interfaceC1188e instanceof C0899f)) {
            return new C0843k(1, interfaceC1188e);
        }
        C0899f c0899f = (C0899f) interfaceC1188e;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0899f.f4100h;
            Object obj = atomicReferenceFieldUpdater.get(c0899f);
            Ja.a aVar = Jg.g.b;
            c0843k = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c0899f, aVar);
                c0843k2 = null;
                break;
            }
            if (obj instanceof C0843k) {
                while (!atomicReferenceFieldUpdater.compareAndSet(c0899f, obj, aVar)) {
                    if (atomicReferenceFieldUpdater.get(c0899f) != obj) {
                        break;
                    }
                }
                c0843k2 = (C0843k) obj;
                break loop0;
            }
            if (obj != aVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0843k2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0843k.f2468g;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0843k2);
            if (!(obj2 instanceof C0855t) || ((C0855t) obj2).d == null) {
                C0843k.f2467f.set(c0843k2, 536870911);
                atomicReferenceFieldUpdater2.set(c0843k2, C0825b.f2445a);
                c0843k = c0843k2;
            } else {
                c0843k2.m();
            }
            if (c0843k != null) {
                return c0843k;
            }
        }
        return new C0843k(2, interfaceC1188e);
    }

    public static Rect u(float[] fArr) {
        c(fArr);
        int iMin = Integer.MAX_VALUE;
        int iMax = Integer.MIN_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (int i10 = 0; i10 < fArr.length; i10++) {
            int i11 = (int) fArr[i10];
            if (i10 % 2 == 0) {
                iMin = Math.min(iMin, i11);
                iMax2 = Math.max(iMax2, i11);
            } else {
                iMin2 = Math.min(iMin2, i11);
                iMax = Math.max(iMax, i11);
            }
        }
        return new Rect(iMin, iMin2, iMax2, iMax);
    }

    public static byte[] v(int i10, ByteOrder byteOrder) {
        byte[] bArr = new byte[4];
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            bArr[0] = (byte) (i10 & 255);
            bArr[1] = (byte) ((i10 >> 8) & 255);
            bArr[2] = (byte) ((i10 >> 16) & 255);
            bArr[3] = (byte) ((i10 >> 24) & 255);
        } else {
            bArr[0] = (byte) ((i10 >> 24) & 255);
            bArr[1] = (byte) ((i10 >> 16) & 255);
            bArr[2] = (byte) ((i10 >> 8) & 255);
            bArr[3] = (byte) (i10 & 255);
        }
        return bArr;
    }

    public static final Eg.Z w(Eg.p0 p0Var, boolean z4, Eg.t0 t0Var) {
        return p0Var instanceof Eg.u0 ? ((Eg.u0) p0Var).S(z4, t0Var) : p0Var.c(t0Var.h(), z4, new Eg.s0(1, t0Var, Eg.t0.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }

    public static boolean x(float f10, float f11, float[] fArr) {
        float f12;
        float[] fArr2 = fArr;
        c(fArr);
        RectF rectF = new RectF(u(fArr));
        char c6 = 0;
        if (!rectF.contains(f10, f11)) {
            return false;
        }
        float f13 = rectF.right;
        C1178a c1178a = new C1178a();
        c1178a.b(f10, f11, f13, f11);
        C1178a c1178a2 = new C1178a();
        float f14 = 0.0f;
        c1178a2.b(0.0f, 0.0f, 0.0f, 0.0f);
        int i10 = 0;
        int i11 = 0;
        while (i10 < fArr2.length) {
            int i12 = i10 + 2;
            if (i12 < fArr2.length) {
                c1178a2.b(fArr2[i10], fArr2[i10 + 1], fArr2[i12], fArr2[i10 + 3]);
            } else {
                c1178a2.b(fArr2[i10], fArr2[i10 + 1], fArr2[c6], fArr2[1]);
            }
            if (c1178a.a(c1178a2.f10839a, c1178a2.b) || c1178a.a(c1178a2.f10840c, c1178a2.d) || c1178a2.a(c1178a.f10839a, c1178a.b) || c1178a2.a(c1178a.f10840c, c1178a.d)) {
                f12 = f14;
            } else {
                float f15 = c1178a.f10839a;
                float f16 = c1178a.b;
                float f17 = c1178a.f10840c - f15;
                float f18 = c1178a.d - f16;
                ac.b bVar = c1178a2.e;
                bVar.getClass();
                if ((bVar.f10841a * f18) - (bVar.b * f17) == f14) {
                    f12 = f14;
                } else {
                    float f19 = c1178a2.f10839a;
                    float f20 = c1178a2.b;
                    float f21 = c1178a.f10839a;
                    float f22 = c1178a.b;
                    float f23 = f21 - f19;
                    float f24 = f22 - f20;
                    float f25 = c1178a.f10840c - f19;
                    float f26 = c1178a.d - f20;
                    float f27 = f19 - f21;
                    float f28 = f20 - f22;
                    float f29 = c1178a2.f10840c - f21;
                    float f30 = c1178a2.d - f22;
                    ac.b bVar2 = c1178a2.e;
                    bVar2.getClass();
                    float f31 = (bVar2.f10841a * f24) - (f23 * bVar2.b);
                    ac.b bVar3 = c1178a2.e;
                    bVar3.getClass();
                    float f32 = ((bVar3.f10841a * f26) - (f25 * bVar3.b)) * f31;
                    f12 = 0.0f;
                    if (f32 <= 0.0f) {
                        if (((f17 * f30) - (f29 * f18)) * ((f28 * f17) - (f27 * f18)) <= 0.0f) {
                        }
                    }
                }
                fArr2 = fArr;
                f14 = f12;
                i10 = i12;
                c6 = 0;
            }
            i11++;
            fArr2 = fArr;
            f14 = f12;
            i10 = i12;
            c6 = 0;
        }
        return i11 % 2 > 0;
    }

    public static void y(int i10, Context context, int i11) {
        if (context != null) {
            Log.d("SendBroadcastNotifyExternal", X.g(i10, i11, "notify external(mode:", ",facing:", ")"), new Object[0]);
            Intent intent = new Intent("com.android.camera.action.camera_status");
            intent.putExtra("module", String.valueOf(i10));
            intent.putExtra("lens", String.valueOf(i11));
            context.sendBroadcast(intent, "com.android.camera.permission.CAMERA_STATUS");
        }
    }

    public static void z(Matrix matrix, boolean z4, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        matrix.setScale(z4 ? -1.0f : 1.0f, 1.0f);
        matrix.postRotate(i10);
        if (i10 == 90 || i10 == 270) {
            float f10 = i12;
            float f11 = i11;
            float f12 = i15;
            float f13 = i16;
            if (f10 / f11 < f12 / f13) {
                float f14 = f11 / f13;
                matrix.postScale(f14, f14);
            } else {
                float f15 = f10 / f12;
                matrix.postScale(f15, f15);
            }
        } else {
            float f16 = i11;
            float f17 = i12;
            float f18 = i15;
            float f19 = i16;
            if (f16 / f17 < f18 / f19) {
                float f20 = f17 / f19;
                matrix.postScale(f20, f20);
            } else {
                float f21 = f16 / f18;
                matrix.postScale(f21, f21);
            }
        }
        matrix.postTranslate(i13, i14);
    }

    @Override // F7.a
    public boolean e(String str, String cloudValue) {
        kotlin.jvm.internal.l.f(cloudValue, "cloudValue");
        return E2.x.d(str, cloudValue) > 0;
    }
}
