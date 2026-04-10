package Ch;

import A3.C0671c2;
import Cg.p;
import Eg.J;
import Gg.x;
import Hg.F;
import Hg.InterfaceC0883f;
import We.k;
import We.s;
import Xe.I;
import Xe.m;
import Xe.u;
import android.graphics.Rect;
import androidx.preference.Preference;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import com.android.camera.log.Log;
import com.google.gson.Gson;
import com.hannto.avocado.lib.RequestListener;
import f.C2286a;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import vi.r;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1820a = 6;

    public static void a(byte[] bArr, int i10, RequestListener requestListener) {
        f.g.a().getClass();
        f.g.f21746a.a(new C2286a(i10, bArr, new Cf.b(requestListener), new f.e(requestListener)));
    }

    public static final String b(String... strArr) {
        return Xe.k.N(strArr, "\n", null, null, null, 62);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, CONST_STR, CONSTRUCTOR, INVOKE, INVOKE, IF, CHECK_CAST, IF, IF, INSTANCE_OF, THROW, IF, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:52:0x0021 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0073 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x002f, B:25:0x0056, B:29:0x006b, B:31:0x0073, B:20:0x0047, B:24:0x0052), top: B:52:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v0, types: [Gg.h, Gg.x] */
    /* JADX WARN: Type inference failed for: r8v1, types: [Gg.x] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2, types: [Gg.x] */
    /* JADX WARN: Type inference failed for: r8v3, types: [Gg.x] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0085 -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(InterfaceC0883f interfaceC0883f, Gg.h hVar, boolean z4, AbstractC1446c abstractC1446c) throws Throwable {
        Hg.h hVar2;
        Gg.j it;
        ?? r82;
        Gg.j jVar;
        InterfaceC0883f interfaceC0883f2;
        Object objA;
        if (abstractC1446c instanceof Hg.h) {
            hVar2 = (Hg.h) abstractC1446c;
            int i10 = hVar2.f3585f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar2.f3585f = i10 - Integer.MIN_VALUE;
            } else {
                hVar2 = new Hg.h(abstractC1446c);
            }
        }
        Object obj = hVar2.e;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = hVar2.f3585f;
        CancellationException cancellationException = null;
        try {
            if (i11 == 0) {
                We.l.b(obj);
                if (interfaceC0883f instanceof F) {
                    throw ((F) interfaceC0883f).f3572a;
                }
                it = hVar.iterator();
                hVar = hVar;
                hVar2.f3583a = interfaceC0883f;
                hVar2.b = hVar;
                hVar2.f3584c = it;
                hVar2.d = z4;
                hVar2.f3585f = 1;
                objA = it.a(hVar2);
                if (objA == enumC1371a) {
                }
            } else if (i11 == 1) {
                z4 = hVar2.d;
                jVar = hVar2.f3584c;
                x xVar = hVar2.b;
                interfaceC0883f2 = hVar2.f3583a;
                We.l.b(obj);
                r82 = xVar;
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z4 = hVar2.d;
                jVar = hVar2.f3584c;
                x xVar2 = hVar2.b;
                interfaceC0883f2 = hVar2.f3583a;
                We.l.b(obj);
                ?? r83 = xVar2;
                it = jVar;
                interfaceC0883f = interfaceC0883f2;
                hVar = r83;
                hVar2.f3583a = interfaceC0883f;
                hVar2.b = hVar;
                hVar2.f3584c = it;
                hVar2.d = z4;
                hVar2.f3585f = 1;
                objA = it.a(hVar2);
                if (objA == enumC1371a) {
                    return enumC1371a;
                }
                interfaceC0883f2 = interfaceC0883f;
                jVar = it;
                obj = objA;
                r82 = hVar;
                if (((Boolean) obj).booleanValue()) {
                    if (z4) {
                        r82.a(null);
                    }
                    return s.f9920a;
                }
                Object next = jVar.next();
                hVar2.f3583a = interfaceC0883f2;
                hVar2.b = r82;
                hVar2.f3584c = jVar;
                hVar2.d = z4;
                hVar2.f3585f = 2;
                r83 = r82;
                if (interfaceC0883f2.emit(next, hVar2) == enumC1371a) {
                    return enumC1371a;
                }
                it = jVar;
                interfaceC0883f = interfaceC0883f2;
                hVar = r83;
                hVar2.f3583a = interfaceC0883f;
                hVar2.b = hVar;
                hVar2.f3584c = it;
                hVar2.d = z4;
                hVar2.f3585f = 1;
                objA = it.a(hVar2);
                if (objA == enumC1371a) {
                }
            }
        } finally {
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public static final String d(String str) {
        Object objA;
        Object next;
        kotlin.jvm.internal.l.f(str, "<this>");
        try {
            Process processExec = Runtime.getRuntime().exec(new String[]{"sh", "-c", str});
            List<InputStream> listA = m.A(processExec.getInputStream(), processExec.getErrorStream());
            ArrayList arrayList = new ArrayList(m.y(listA, 10));
            for (InputStream inputStream : listA) {
                try {
                    kotlin.jvm.internal.l.c(inputStream);
                    byte[] bArrR = Ae.b.r(inputStream);
                    J.b(inputStream, null);
                    arrayList.add(new String(bArrR, Cg.a.b));
                } finally {
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (!p.Y((String) next)) {
                    break;
                }
            }
            objA = (String) next;
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null) {
            Log.e("StringExt", "execCMD: " + thA.getMessage(), thA);
        }
        return (String) (objA instanceof k.a ? null : objA);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: androidx.preference.Preference */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean e(Preference preference) {
        int iB;
        return (preference instanceof r) && (iB = ((r) preference).b()) > 0 && iB < 5;
    }

    public static final Object f(Set set, Enum r22, Enum r32, Enum r42, boolean z4) {
        if (!z4) {
            if (r42 != null) {
                set = u.w0(I.C(set, r42));
            }
            return u.k0(set);
        }
        Enum r12 = set.contains(r22) ? r22 : set.contains(r32) ? r32 : null;
        if (kotlin.jvm.internal.l.a(r12, r22) && kotlin.jvm.internal.l.a(r42, r32)) {
            return null;
        }
        return r42 == null ? r12 : r42;
    }

    public static Rect g(Rect rect, float f10) {
        if (!(f10 > 0.0f)) {
            throw new IllegalArgumentException("Zoom ratio must be greater than 0.0f");
        }
        if (!(rect != null)) {
            throw new IllegalArgumentException("activeArraySize must be non null");
        }
        int iWidth = rect.width() / 2;
        int iHeight = rect.height() / 2;
        float f11 = 2.0f * f10;
        int iWidth2 = (int) (rect.width() / f11);
        int iHeight2 = (int) (rect.height() / f11);
        Rect rect2 = new Rect();
        rect2.set(iWidth - iWidth2, iHeight - iHeight2, iWidth + iWidth2, iHeight + iHeight2);
        Log.d("CropRegionUtil", "toCropRegion(): zoom ratio = " + f10 + ", crop region = " + rect2, new Object[0]);
        return rect2;
    }

    public static final float h(float f10, String str) {
        Object objA;
        try {
            kotlin.jvm.internal.l.c(str);
            objA = Float.valueOf(Float.parseFloat(str));
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null) {
            Log.e("StringExt", "toFloatSafely: " + thA.getMessage(), thA);
        }
        if (objA instanceof k.a) {
            objA = null;
        }
        Float f11 = (Float) objA;
        return f11 != null ? f11.floatValue() : f10;
    }

    public static final int i(int i10, String str) {
        Object objA;
        try {
            kotlin.jvm.internal.l.c(str);
            objA = Integer.valueOf(Integer.parseInt(str));
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        Throwable thA = We.k.a(objA);
        if (thA != null) {
            Log.e("StringExt", "toIntSafely: " + thA.getMessage(), thA);
        }
        if (objA instanceof k.a) {
            objA = null;
        }
        Integer num = (Integer) objA;
        return num != null ? num.intValue() : i10;
    }

    public static final String j(String str) {
        CharSequence charSequenceSubSequence;
        if (str == null) {
            return null;
        }
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                charSequenceSubSequence = "";
                break;
            }
            if (!C0671c2.r(str.charAt(i10))) {
                charSequenceSubSequence = str.subSequence(i10, str.length());
                break;
            }
            i10++;
        }
        return charSequenceSubSequence.toString();
    }

    public String toString() {
        switch (this.f1820a) {
            case 6:
                String json = new Gson().toJson(this);
                kotlin.jvm.internal.l.e(json, "toJson(...)");
                return json;
            default:
                return super.toString();
        }
    }
}
