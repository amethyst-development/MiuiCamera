package bc;

import A.C0535a3;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0757j;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.M;
import Bf.P;
import Bf.d0;
import Bf.e0;
import E2.x;
import Jg.w;
import android.app.ActivityManager;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.util.Size;
import androidx.fragment.app.FragmentActivity;
import com.xiaomi.idm.api.IDMServer;
import dg.k;
import hg.C2718b;
import ii.C2780a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kf.C2850a;
import kotlin.jvm.internal.l;
import p5.InterfaceC3135a;
import rg.AbstractC3250C;
import rg.J;
import rg.o0;
import vf.X;
import yf.j;

/* JADX INFO: loaded from: classes5.dex */
public /* synthetic */ class f implements F7.a, R9.b, InterfaceC3135a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f11486a = null;
    public static int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f11487c;

    public static final Object h(Object obj, InterfaceC0749b interfaceC0749b) {
        AbstractC3250C abstractC3250CJ;
        Class clsT;
        return (((interfaceC0749b instanceof M) && k.d((e0) interfaceC0749b)) || (abstractC3250CJ = j(interfaceC0749b)) == null || (clsT = t(abstractC3250CJ)) == null) ? obj : m(clsT, interfaceC0749b).invoke(obj, null);
    }

    public static final wf.f i(InterfaceC0767u descriptor, wf.f fVar, boolean z4) {
        AbstractC3250C returnType;
        AbstractC3250C abstractC3250CJ;
        l.f(descriptor, "descriptor");
        if (!k.a(descriptor)) {
            List<d0> listE = descriptor.e();
            l.e(listE, "descriptor.valueParameters");
            List<d0> list = listE;
            if ((list instanceof Collection) && list.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? fVar : fVar;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                AbstractC3250C type = ((d0) it.next()).getType();
                l.e(type, "it.type");
                if (k.c(type)) {
                    break;
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !k.c(returnType)) && ((fVar instanceof wf.e) || (abstractC3250CJ = j(descriptor)) == null || !k.c(abstractC3250CJ))) {
                return fVar;
            }
        }
        return new wf.h(descriptor, fVar, z4);
    }

    public static final AbstractC3250C j(InterfaceC0749b interfaceC0749b) {
        P pB0 = interfaceC0749b.b0();
        P pZ = interfaceC0749b.Z();
        if (pB0 != null) {
            return pB0.getType();
        }
        if (pZ != null) {
            if (interfaceC0749b instanceof InterfaceC0757j) {
                return pZ.getType();
            }
            InterfaceC0758k interfaceC0758kD = interfaceC0749b.d();
            InterfaceC0752e interfaceC0752e = interfaceC0758kD instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0758kD : null;
            if (interfaceC0752e != null) {
                return interfaceC0752e.m();
            }
        }
        return null;
    }

    public static final int k(Size size) {
        l.f(size, "size");
        return Math.max(size.getWidth(), size.getHeight());
    }

    public static final int l(Size size) {
        l.f(size, "size");
        return Math.min(size.getWidth(), size.getHeight());
    }

    public static final Method m(Class cls, InterfaceC0749b descriptor) {
        l.f(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            l.e(declaredMethod, "{\n        getDeclaredMet…LINE_CLASS_MEMBERS)\n    }");
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new C2850a("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    public static boolean n() {
        if (f11486a == null) {
            f11486a = Boolean.valueOf(Lh.a.k() || Lh.a.i() || Lh.a.l());
        }
        return f11486a.booleanValue();
    }

    public static boolean o(Intent intent) {
        int iIntValue;
        if (intent == null) {
            iIntValue = 0;
        } else {
            try {
                iIntValue = ((Integer) Ci.a.f(Intent.class, intent, "getMiuiFlags", new Class[0], new Object[0])).intValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                Log.e("IntentUtils", " getMiuiFlags error: " + e);
                iIntValue = 0;
            }
        }
        return (iIntValue & 16) != 0;
    }

    public static boolean p() {
        try {
            if (TextUtils.isEmpty(f11487c)) {
                f11487c = String.valueOf(((ActivityManager) C0535a3.i().getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY)).isLowRamDevice());
            }
            if (Boolean.parseBoolean(f11487c)) {
                return true;
            }
            return C2780a.f22798a;
        } catch (Throwable th2) {
            Log.d("MarketManager", th2.toString());
            return false;
        }
    }

    public static final long q(long j10, long j11, long j12, String str) {
        String property;
        int i10 = w.f4125a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j10;
        }
        Long lF = Cg.l.F(property);
        if (lF == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lF.longValue();
        if (j11 <= jLongValue && jLongValue <= j12) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j11 + ".." + j12 + ", but is '" + jLongValue + '\'').toString());
    }

    public static int r(String str, int i10, int i11, int i12, int i13) {
        if ((i13 & 4) != 0) {
            i11 = 1;
        }
        if ((i13 & 8) != 0) {
            i12 = Integer.MAX_VALUE;
        }
        return (int) q(i10, i11, i12, str);
    }

    public static final Class s(InterfaceC0758k interfaceC0758k) {
        if (!(interfaceC0758k instanceof InterfaceC0752e) || !k.b(interfaceC0758k)) {
            return null;
        }
        InterfaceC0752e interfaceC0752e = (InterfaceC0752e) interfaceC0758k;
        Class<?> clsJ = X.j(interfaceC0752e);
        if (clsJ != null) {
            return clsJ;
        }
        throw new C2850a("Class object for the class " + interfaceC0752e.getName() + " cannot be found (classId=" + C2718b.f((InterfaceC0755h) interfaceC0758k) + ')');
    }

    public static final Class t(AbstractC3250C abstractC3250C) {
        l.f(abstractC3250C, "<this>");
        Class clsS = s(abstractC3250C.D0().c());
        if (clsS == null) {
            return null;
        }
        if (!o0.f(abstractC3250C)) {
            return clsS;
        }
        J jF = k.f(abstractC3250C);
        if (jF == null || o0.f(jF) || j.G(jF)) {
            return null;
        }
        return clsS;
    }

    public void a() {
    }

    @Override // R9.b
    public void b(int i10) {
    }

    public void d() {
    }

    @Override // F7.a
    public boolean e(String str, String cloudValue) {
        l.f(cloudValue, "cloudValue");
        return x.d(str, cloudValue) <= 0;
    }

    @Override // R9.b
    public Intent f(FragmentActivity fragmentActivity, boolean z4) {
        return null;
    }

    @Override // R9.b
    public boolean g() {
        return true;
    }
}
