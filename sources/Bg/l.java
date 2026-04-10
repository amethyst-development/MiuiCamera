package Bg;

import A.C0644w3;
import Bf.EnumC0753f;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Jg.C0894a;
import Xe.AbstractC1125e;
import android.opengl.GLES20;
import com.android.camera.log.Log;
import com.xiaomi.gl.MIGL;
import com.xiaomi.renderengine.log.LogRE;
import io.reactivex.Completable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import k9.InterfaceC2842b;
import kf.C2850a;
import kotlin.jvm.internal.D;
import okhttp3.Response;
import rg.C3264k;
import rg.C3265l;
import rg.W;
import rg.Y;
import sf.InterfaceC3332d;
import sf.InterfaceC3333e;
import sf.InterfaceC3343o;
import sf.InterfaceC3344p;
import vf.C3521M;

/* JADX INFO: loaded from: classes6.dex */
public class l implements F7.a, InterfaceC2842b {
    public static final boolean d(Object[] objArr, int i10, int i11, List list) {
        if (i11 != list.size()) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            if (!kotlin.jvm.internal.l.a(objArr[i10 + i12], list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    public static final String f(Object[] objArr, int i10, int i11, AbstractC1125e abstractC1125e) {
        StringBuilder sb2 = new StringBuilder((i11 * 3) + 2);
        sb2.append("[");
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            Object obj = objArr[i10 + i12];
            if (obj == abstractC1125e) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        sb2.append("]");
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "toString(...)");
        return string;
    }

    public static Ye.b g(Ye.b bVar) {
        bVar.i();
        bVar.f10304c = true;
        return bVar.b > 0 ? bVar : Ye.b.d;
    }

    public static final long h(Response response) {
        kotlin.jvm.internal.l.f(response, "<this>");
        String strHeader$default = Response.header$default(response, "Content-Length", null, 2, null);
        if (strHeader$default != null) {
            return Long.parseLong(strHeader$default);
        }
        return -1L;
    }

    public static final long i(long j10, Dg.c sourceUnit, Dg.c targetUnit) {
        kotlin.jvm.internal.l.f(sourceUnit, "sourceUnit");
        kotlin.jvm.internal.l.f(targetUnit, "targetUnit");
        return targetUnit.f1991a.convert(j10, sourceUnit.f1991a);
    }

    public static Ye.b j() {
        return new Ye.b(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int k(String str, String str2) {
        int iR = r(35633, str);
        int i10 = 0;
        if (iR == 0) {
            LogRE.e("ShaderUtil", "Fail to init vertex shader " + str);
            return 0;
        }
        int iR2 = r(35632, str2);
        if (iR2 == 0) {
            LogRE.e("ShaderUtil", "Fail to init fragment shader " + str2);
            return 0;
        }
        int iGlCreateProgram = MIGL.glCreateProgram("ShaderUtil");
        if (iGlCreateProgram != 0) {
            MIGL.checkGlError(null);
            GLES20.glAttachShader(iGlCreateProgram, iR);
            MIGL.checkGlErrorAndExit("glAttachShader");
            GLES20.glAttachShader(iGlCreateProgram, iR2);
            MIGL.checkGlErrorAndExit("glAttachShader");
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                LogRE.e("ShaderUtil", "Could not link program: " + iGlCreateProgram);
                LogRE.e("ShaderUtil", GLES20.glGetProgramInfoLog(iGlCreateProgram));
                MIGL.glDeleteProgram(iGlCreateProgram, "ShaderUtil");
            } else {
                i10 = iGlCreateProgram;
            }
        }
        MIGL.glDeleteShader(iR, "ShaderUtil");
        MIGL.glDeleteShader(iR2, "ShaderUtil");
        return i10;
    }

    public static String l(int i10, boolean z4) {
        if (!(i10 != 255 && (!z4 ? i10 < 0 || i10 >= 128 : i10 < 128 || i10 >= 255))) {
            Log.w("PortraitUtil", C0644w3.i("Invalid vendor id:", i10), new Object[0]);
            return "invalid_bokeh";
        }
        if (i10 == 0) {
            return "mi_portrait";
        }
        if (i10 != 1) {
            if (i10 == 2) {
                return "megvii_portrait";
            }
            if (i10 == 3) {
                return "megvii_portrait_google";
            }
            if (i10 != 4) {
                if (i10 != 5) {
                    switch (i10) {
                        case 128:
                            return "soft-portrait";
                        case 129:
                            return "soft-portrait-enc";
                        case 130:
                            break;
                        case 131:
                            return "mi_portrait";
                        case 132:
                            break;
                        case 133:
                            break;
                        default:
                            Log.w("PortraitUtil", C0644w3.i("Unknown vendor id:", i10), new Object[0]);
                            break;
                    }
                }
                return "megvii_single_portrait";
            }
            return "mialgo_portrait";
        }
        return "portrait";
    }

    public static final InterfaceC3332d m(InterfaceC3333e interfaceC3333e) {
        Object obj;
        if (interfaceC3333e instanceof InterfaceC3332d) {
            return (InterfaceC3332d) interfaceC3333e;
        }
        if (!(interfaceC3333e instanceof InterfaceC3344p)) {
            throw new C2850a("Cannot calculate JVM erasure for type: " + interfaceC3333e);
        }
        List<InterfaceC3343o> upperBounds = ((InterfaceC3344p) interfaceC3333e).getUpperBounds();
        Iterator<T> it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC3343o interfaceC3343o = (InterfaceC3343o) next;
            kotlin.jvm.internal.l.d(interfaceC3343o, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC0755h interfaceC0755hC = ((C3521M) interfaceC3343o).f29489a.D0().c();
            InterfaceC0752e interfaceC0752e = interfaceC0755hC instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC : null;
            if (interfaceC0752e != null && interfaceC0752e.getKind() != EnumC0753f.b && interfaceC0752e.getKind() != EnumC0753f.e) {
                obj = next;
                break;
            }
        }
        InterfaceC3343o interfaceC3343o2 = (InterfaceC3343o) obj;
        if (interfaceC3343o2 == null) {
            interfaceC3343o2 = (InterfaceC3343o) Xe.u.W(upperBounds);
        }
        return interfaceC3343o2 != null ? n(interfaceC3343o2) : D.f23411a.b(Object.class);
    }

    public static final InterfaceC3332d n(InterfaceC3343o interfaceC3343o) {
        kotlin.jvm.internal.l.f(interfaceC3343o, "<this>");
        InterfaceC3333e interfaceC3333eF = interfaceC3343o.f();
        if (interfaceC3333eF != null) {
            return m(interfaceC3333eF);
        }
        throw new C2850a("Cannot calculate JVM erasure for type: " + interfaceC3343o);
    }

    public static final Jg.u o(Object obj) {
        if (obj != C0894a.f4095a) {
            return (Jg.u) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final boolean p(Object obj) {
        return obj == C0894a.f4095a;
    }

    public static List q(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        kotlin.jvm.internal.l.e(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static int r(int i10, String str) {
        int iGlCreateShader = MIGL.glCreateShader(i10, "ShaderUtil");
        if (iGlCreateShader == 0) {
            return iGlCreateShader;
        }
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        LogRE.e("ShaderUtil", "Could not compile shader " + i10 + ":" + str);
        StringBuilder sb2 = new StringBuilder("Info: ");
        sb2.append(GLES20.glGetShaderInfoLog(iGlCreateShader));
        LogRE.e("ShaderUtil", sb2.toString());
        MIGL.glDeleteShader(iGlCreateShader, "ShaderUtil");
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Y s(Y y10, Cf.h hVar) {
        Y yC;
        kotlin.jvm.internal.l.f(y10, "<this>");
        if (C3265l.a(y10) == hVar) {
            return y10;
        }
        C3264k c3264k = (C3264k) C3265l.b.getValue(y10, C3265l.f28021a[0]);
        if (c3264k != null) {
            if (y10.isEmpty()) {
                yC = y10;
                if (yC != null) {
                    y10 = yC;
                }
            } else {
                Iterable iterable = y10.f30158a;
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (!kotlin.jvm.internal.l.a((W) obj, c3264k)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() != y10.f30158a.c()) {
                    Y.b.getClass();
                    yC = Y.a.c(arrayList);
                }
                if (yC != null) {
                }
            }
        }
        if (!hVar.iterator().hasNext() && hVar.isEmpty()) {
            return y10;
        }
        C3264k c3264k2 = new C3264k(hVar);
        return y10.f30158a.get(Y.b.b(c3264k2.b())) != null ? y10 : y10.isEmpty() ? new Y(q(c3264k2)) : Y.a.c(Xe.u.g0(c3264k2, Xe.u.s0(y10)));
    }

    public static final void t(int i10, int i11, Object[] objArr) {
        kotlin.jvm.internal.l.f(objArr, "<this>");
        while (i10 < i11) {
            objArr[i10] = null;
            i10++;
        }
    }

    public static final Disposable u(Scheduler scheduler, Runnable runnable) {
        kotlin.jvm.internal.l.f(scheduler, "<this>");
        kotlin.jvm.internal.l.f(runnable, "runnable");
        Disposable disposableSubscribe = Completable.fromRunnable(runnable).subscribeOn(scheduler).subscribe();
        kotlin.jvm.internal.l.e(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static final Disposable v(Scheduler scheduler, Runnable runnable, long j10) {
        kotlin.jvm.internal.l.f(scheduler, "<this>");
        kotlin.jvm.internal.l.f(runnable, "runnable");
        Disposable disposableSubscribe = Completable.timer(j10, TimeUnit.MILLISECONDS, scheduler).subscribe(new bc.c(runnable, 0));
        kotlin.jvm.internal.l.e(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static final Y w(Cf.h hVar) {
        kotlin.jvm.internal.l.f(hVar, "<this>");
        if (hVar.isEmpty()) {
            Y.b.getClass();
            return Y.f27991c;
        }
        Y.a aVar = Y.b;
        List listQ = q(new C3264k(hVar));
        aVar.getClass();
        return Y.a.c(listQ);
    }

    @Override // k9.InterfaceC2842b
    public void a(String str, String str2) {
        android.util.Log.e(str, str2);
    }

    @Override // k9.InterfaceC2842b
    public void b(String str, String str2) {
        android.util.Log.i(str, str2);
    }

    @Override // k9.InterfaceC2842b
    public void c(String str, String str2) {
        android.util.Log.w(str, str2);
    }

    @Override // F7.a
    public boolean e(String str, String cloudValue) {
        kotlin.jvm.internal.l.f(cloudValue, "cloudValue");
        return E2.x.d(str, cloudValue) >= 0;
    }
}
