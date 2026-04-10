package M9;

import A.C0644w3;
import A.P;
import A.X;
import A3.C0696j;
import L3.l;
import V3.e1;
import android.text.TextUtils;
import b0.C1291c0;
import b0.C1297f0;
import b0.b1;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.loader.base.StartControl;
import e0.q;
import j0.C2784a;
import s3.InterfaceC3310f;
import s3.InterfaceC3314j;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
@JacocoForceIgnore
public final class a {
    public static boolean a() {
        if (!Ec.a.o()) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        return (C3593b.F() || c3593b.y0() || c3593b.e.J3()) ? false : true;
    }

    public static void b(InterfaceC3314j interfaceC3314j, InterfaceC3310f interfaceC3310f) {
        String str = interfaceC3314j.r() != null ? "valid" : "invalid";
        String str2 = interfaceC3310f.isCreated() ? "created" : "destroyed";
        String str3 = interfaceC3310f.isDeparted() ? "departed" : "alive";
        StringBuilder sbG = P.g("device: ", str, " module: ", str2, "|");
        sbG.append(str3);
        Log.e("ModuleUtil", DumpTrace.getCallers(2) + "|" + sbG.toString(), new Object[0]);
    }

    public static boolean c(int i10, String str, String str2) {
        boolean z4 = false;
        if (!Z.a.f().I()) {
            Log.d("ModuleUtil", "isCurrentQualitySupportTrackFocus: ignore front/external camera", new Object[0]);
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            Log.w("ModuleUtil", "isCurrentQualitySupportTrackFocus quality is empty", new Object[0]);
            return false;
        }
        int i11 = TextUtils.isEmpty(str2) ? 30 : Integer.parseInt(str2);
        if (!str.equals("3001") && i11 != 60 && i11 != 120 && !str.equals("8") && !((C1297f0) Z.a.a().v(C1297f0.class)).t(Integer.parseInt(str), i11)) {
            Log.d("ModuleUtil", "isCurrentQualitySupportTrackFocus origin quality unsupport size:" + str + ",fps:" + i11, new Object[0]);
            return false;
        }
        int iG = b1.g(Integer.parseInt(str), i11);
        if ((i10 != 162 && i10 != 180) || !o.k0(i10) || !((C1291c0) Z.a.a().v(C1291c0.class)).h(iG) || v.A()) {
            return false;
        }
        X.k(iG, "configVideoQuality track focus not support : ", "ModuleUtil");
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.b0() && !o.l0(i10)) {
            z4 = true;
        }
        e1.impl().ifPresent(new C0696j(z4, 2));
        return true;
    }

    public static int d(int i10, int i11) {
        if (i11 == -1) {
            return (((i10 + 45) / 90) * 90) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        }
        int iAbs = Math.abs(i10 - i11);
        if (Math.min(iAbs, 360 - iAbs) < 67) {
            return i11;
        }
        int i12 = (((i10 + 70) / 90) * 90) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        Log.d("ModuleUtil", C0644w3.i("roundOrientation: orientation = ", i12), new Object[0]);
        return i12;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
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
    public static void e(J j10, boolean z4, int i10) {
        q qVar = ((C2784a.C0314a) Z.a.h()).b;
        int iB = qVar.B(qVar.f21573r);
        Object[] objArr = iB == 204;
        qVar.W(j10.getCameraManager().x0() ? 1 : 0);
        l.g().n(Z.a.f().I() ? L3.a.f4664V : L3.a.f4665W);
        j10.getModuleCallback().ac(StartControl.create(iB).setResetType(128).setViewConfigType(i10).setNeedBlurAnimation(!objArr == true || z4));
    }
}
