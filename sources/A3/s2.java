package A3;

import A.C0644w3;
import Bf.EnumC0753f;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0755h;
import Bf.InterfaceC0756i;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.play.core.tasks.OnFailureListener;
import com.market.sdk.utils.Constants$Properties;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import lc.C2901c;
import mc.C2974a;
import qc.AbstractC3191a;
import rg.AbstractC3250C;
import rg.AbstractC3275w;
import rg.C3251D;
import sf.InterfaceC3339k;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class s2 implements OnFailureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f812a;

    public static C2901c a(String str, Object[] objArr) {
        C2974a.c("NetBusManager", str, objArr);
        return new C2901c();
    }

    public static final rg.h0 d(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        return new rg.h0(1, abstractC3250C);
    }

    public static final boolean e(AbstractC3250C abstractC3250C, rg.a0 a0Var, Set set) {
        boolean zE;
        if (kotlin.jvm.internal.l.a(abstractC3250C.D0(), a0Var)) {
            return true;
        }
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        InterfaceC0756i interfaceC0756i = interfaceC0755hC instanceof InterfaceC0756i ? (InterfaceC0756i) interfaceC0755hC : null;
        List<Bf.Z> listN = interfaceC0756i != null ? interfaceC0756i.n() : null;
        Iterable iterableX0 = Xe.u.x0(abstractC3250C.B0());
        if (!(iterableX0 instanceof Collection) || !((Collection) iterableX0).isEmpty()) {
            Iterator it = iterableX0.iterator();
            do {
                Xe.B b = (Xe.B) it;
                if (b.f10149a.hasNext()) {
                    Xe.z zVar = (Xe.z) b.next();
                    int i10 = zVar.f10171a;
                    rg.f0 f0Var = (rg.f0) zVar.b;
                    Bf.Z z4 = listN != null ? (Bf.Z) Xe.u.X(i10, listN) : null;
                    if ((z4 == null || set == null || !set.contains(z4)) && !f0Var.a()) {
                        AbstractC3250C type = f0Var.getType();
                        kotlin.jvm.internal.l.e(type, "argument.type");
                        zE = e(type, a0Var, set);
                    } else {
                        zE = false;
                    }
                }
            } while (!zE);
            return true;
        }
        return false;
    }

    public static final rg.h0 f(AbstractC3250C type, int i10, Bf.Z z4) {
        kotlin.jvm.internal.l.f(type, "type");
        H2.j(i10, "projectionKind");
        if ((z4 != null ? z4.r() : 0) == i10) {
            i10 = 1;
        }
        return new rg.h0(i10, type);
    }

    public static int g(Context context, int i10) {
        return (int) ((i10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final void h(AbstractC3250C abstractC3250C, rg.J j10, LinkedHashSet linkedHashSet, Set set) {
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        if (interfaceC0755hC instanceof Bf.Z) {
            if (!kotlin.jvm.internal.l.a(abstractC3250C.D0(), j10.D0())) {
                linkedHashSet.add(interfaceC0755hC);
                return;
            }
            for (AbstractC3250C upperBound : ((Bf.Z) interfaceC0755hC).getUpperBounds()) {
                kotlin.jvm.internal.l.e(upperBound, "upperBound");
                h(upperBound, j10, linkedHashSet, set);
            }
            return;
        }
        InterfaceC0755h interfaceC0755hC2 = abstractC3250C.D0().c();
        InterfaceC0756i interfaceC0756i = interfaceC0755hC2 instanceof InterfaceC0756i ? (InterfaceC0756i) interfaceC0755hC2 : null;
        List<Bf.Z> listN = interfaceC0756i != null ? interfaceC0756i.n() : null;
        int i10 = 0;
        for (rg.f0 f0Var : abstractC3250C.B0()) {
            int i11 = i10 + 1;
            Bf.Z z4 = listN != null ? (Bf.Z) Xe.u.X(i10, listN) : null;
            if ((z4 == null || set == null || !set.contains(z4)) && !f0Var.a() && !Xe.u.O(linkedHashSet, f0Var.getType().D0().c()) && !kotlin.jvm.internal.l.a(f0Var.getType().D0(), j10.D0())) {
                AbstractC3250C type = f0Var.getType();
                kotlin.jvm.internal.l.e(type, "argument.type");
                h(type, j10, linkedHashSet, set);
            }
            i10 = i11;
        }
    }

    public static final yf.j i(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        yf.j jVarJ = abstractC3250C.D0().j();
        kotlin.jvm.internal.l.e(jVarJ, "constructor.builtIns");
        return jVarJ;
    }

    public static final AbstractC3250C j(Bf.Z z4) {
        Object obj;
        List<AbstractC3250C> upperBounds = z4.getUpperBounds();
        kotlin.jvm.internal.l.e(upperBounds, "upperBounds");
        upperBounds.isEmpty();
        List<AbstractC3250C> upperBounds2 = z4.getUpperBounds();
        kotlin.jvm.internal.l.e(upperBounds2, "upperBounds");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC0755h interfaceC0755hC = ((AbstractC3250C) next).D0().c();
            InterfaceC0752e interfaceC0752e = interfaceC0755hC instanceof InterfaceC0752e ? (InterfaceC0752e) interfaceC0755hC : null;
            if (interfaceC0752e != null && interfaceC0752e.getKind() != EnumC0753f.b && interfaceC0752e.getKind() != EnumC0753f.e) {
                obj = next;
                break;
            }
        }
        AbstractC3250C abstractC3250C = (AbstractC3250C) obj;
        if (abstractC3250C != null) {
            return abstractC3250C;
        }
        List<AbstractC3250C> upperBounds3 = z4.getUpperBounds();
        kotlin.jvm.internal.l.e(upperBounds3, "upperBounds");
        Object objU = Xe.u.U(upperBounds3);
        kotlin.jvm.internal.l.e(objU, "upperBounds.first()");
        return (AbstractC3250C) objU;
    }

    public static final Object k(qg.i iVar, InterfaceC3339k p10) {
        kotlin.jvm.internal.l.f(iVar, "<this>");
        kotlin.jvm.internal.l.f(p10, "p");
        return iVar.invoke();
    }

    public static final boolean l(Bf.Z typeParameter, rg.a0 a0Var, Set set) {
        kotlin.jvm.internal.l.f(typeParameter, "typeParameter");
        List<AbstractC3250C> upperBounds = typeParameter.getUpperBounds();
        kotlin.jvm.internal.l.e(upperBounds, "typeParameter.upperBounds");
        List<AbstractC3250C> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (AbstractC3250C upperBound : list) {
            kotlin.jvm.internal.l.e(upperBound, "upperBound");
            if (e(upperBound, typeParameter.m().D0(), set) && (a0Var == null || kotlin.jvm.internal.l.a(upperBound.D0(), a0Var))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean m(Bf.Z z4, rg.a0 a0Var, int i10) {
        if ((i10 & 2) != 0) {
            a0Var = null;
        }
        return l(z4, a0Var, null);
    }

    public static boolean n(Context context) {
        return context != null && (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static final boolean o(AbstractC3250C abstractC3250C, AbstractC3250C superType) {
        kotlin.jvm.internal.l.f(superType, "superType");
        return sg.d.f28356a.d(abstractC3250C, superType);
    }

    public static final boolean p() {
        long jLongValue;
        boolean zA;
        int i10;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.w();
        int i11 = Cc.a.f1709a;
        int i12 = Integer.parseInt(AbstractC3191a.a("ro.product.camera.livephoto.support", SessionDescription.SUPPORTED_SDP_VERSION));
        int i13 = 0;
        boolean zA2 = Cc.a.a(i12, 0);
        boolean zA3 = Cc.a.a(i12, 1);
        boolean zA4 = Cc.a.a(i12, 2);
        Log.d("LivePhotoImp", "isDeviceSupportLivePhoto isSupportByMeminfo " + zA4);
        if (zA4) {
            try {
                jLongValue = ((Long) Process.class.getMethod("getTotalMemory", null).invoke(null, null)).longValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                Log.e("ProcessCompat", "getTotalMemory", e);
                jLongValue = 0;
            }
            int i14 = (int) (((jLongValue + 1073741823) & (-1073741824)) / IjkMediaMeta.AV_CH_STEREO_RIGHT);
            H2.m(i14, "isDeviceSupportLivePhoto memory ", "LivePhotoImp");
            if (i14 < 8) {
                if (i14 == 6) {
                    zA = Cc.a.a(i12, 4);
                } else {
                    i10 = i14 == 4 ? 3 : 5;
                    zA = true;
                }
            }
            zA = Cc.a.a(i12, i10);
        } else {
            zA = true;
        }
        boolean zContains = AbstractC3191a.a(Constants$Properties.RO_PRODUCT_MOD_DEVICE, "").contains("_global");
        boolean z7 = (zContains && zA3) ? zA : false;
        if (zContains) {
            return z7;
        }
        if (zA2) {
            return zA;
        }
        while (true) {
            Cc.c cVar = Cc.d.b;
            if (i13 >= cVar.size()) {
                break;
            }
            if (Build.DEVICE.equals(cVar.get(i13))) {
                Cc.d.f1710a = true;
                break;
            }
            i13++;
        }
        return Cc.d.f1710a;
    }

    public static final rg.q0 q(AbstractC3250C abstractC3250C) {
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        rg.q0 q0VarH = rg.o0.h(abstractC3250C, true);
        kotlin.jvm.internal.l.e(q0VarH, "makeNullable(this)");
        return q0VarH;
    }

    public static final AbstractC3250C r(AbstractC3250C abstractC3250C, Cf.h hVar) {
        return (abstractC3250C.getAnnotations().isEmpty() && hVar.isEmpty()) ? abstractC3250C : abstractC3250C.G0().J0(Bg.l.s(abstractC3250C.C0(), hVar));
    }

    /* JADX DEBUG: Class process forced to load method for inline: rg.k0.d(rg.J, java.util.List, rg.Y, int):rg.J */
    public static final rg.q0 s(AbstractC3250C abstractC3250C) {
        rg.q0 q0VarD;
        kotlin.jvm.internal.l.f(abstractC3250C, "<this>");
        rg.q0 q0VarG0 = abstractC3250C.G0();
        if (q0VarG0 instanceof AbstractC3275w) {
            AbstractC3275w abstractC3275w = (AbstractC3275w) q0VarG0;
            rg.J jD = abstractC3275w.b;
            if (!jD.D0().getParameters().isEmpty() && jD.D0().c() != null) {
                List<Bf.Z> parameters = jD.D0().getParameters();
                kotlin.jvm.internal.l.e(parameters, "constructor.parameters");
                List<Bf.Z> list = parameters;
                ArrayList arrayList = new ArrayList(Xe.m.y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new rg.P((Bf.Z) it.next()));
                }
                jD = rg.k0.d(jD, arrayList, null, 2);
            }
            rg.J jD2 = abstractC3275w.f28034c;
            if (!jD2.D0().getParameters().isEmpty() && jD2.D0().c() != null) {
                List<Bf.Z> parameters2 = jD2.D0().getParameters();
                kotlin.jvm.internal.l.e(parameters2, "constructor.parameters");
                List<Bf.Z> list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(Xe.m.y(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new rg.P((Bf.Z) it2.next()));
                }
                jD2 = rg.k0.d(jD2, arrayList2, null, 2);
            }
            q0VarD = C3251D.c(jD, jD2);
        } else {
            if (!(q0VarG0 instanceof rg.J)) {
                throw new We.h();
            }
            rg.J j10 = (rg.J) q0VarG0;
            boolean zIsEmpty = j10.D0().getParameters().isEmpty();
            q0VarD = j10;
            if (!zIsEmpty) {
                InterfaceC0755h interfaceC0755hC = j10.D0().c();
                q0VarD = j10;
                if (interfaceC0755hC != null) {
                    List<Bf.Z> parameters3 = j10.D0().getParameters();
                    kotlin.jvm.internal.l.e(parameters3, "constructor.parameters");
                    List<Bf.Z> list3 = parameters3;
                    ArrayList arrayList3 = new ArrayList(Xe.m.y(list3, 10));
                    Iterator<T> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new rg.P((Bf.Z) it3.next()));
                    }
                    q0VarD = rg.k0.d(j10, arrayList3, null, 2);
                }
            }
        }
        return E2.x.k(q0VarD, q0VarG0);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean t(int i10, boolean z4, boolean z7) {
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.M3() && !z4 && z7) {
            if (i10 != 162 && i10 != 163) {
                if (i10 == 167) {
                    c3593b.G1();
                } else if (i10 != 169) {
                    if (i10 == 172) {
                        c3593b.z0();
                    } else if (i10 != 180) {
                        if (i10 != 186) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static String u(int i10) {
        switch (i10) {
            case -1:
                return "ZOOMING_BY_UNKNOWN_SOURCE";
            case 0:
                return "ZOOMING_BY_TOGGLE_BUTTON";
            case 1:
                return "ZOOMING_BY_VOLUME_KEY";
            case 2:
                return "ZOOMING_BY_PINCH_GESTURE";
            case 3:
                return "ZOOMING_BY_SLIDER_BAR";
            case 4:
                return "ZOOMING_BY_SLIDER_BAR_BUTTON";
            case 5:
                return "ZOOMING_BY_STABILIZER_KEY_EVENT";
            case 6:
                return "ZOOMING_BY_INPROCESS_TOGGLE_BUTTON";
            case 7:
                return "ZOOMING_BY_VIDEO_BAR";
            case 8:
                return "ZOOMING_BY_MIRROR_ANY_CROP";
            case 9:
                return "ZOOMING_BY_LAYOUT_CHANGE";
            case 10:
                return "ZOOMING_BY_ZOOM_RING";
            case 11:
                return "ZOOMING_BY_WORKSPACE";
            case 12:
                return "ZOOMING_BY_DOLLY_AUTO_ZOOM";
            case 13:
                return "ZOOMING_BY_DOLLY_AUTO_ZOOM_RESET";
            case 14:
                return "ZOOMING_RING_BY_CAMERA_HANDLE";
            case 15:
                return "ZOOMING_SEGMENT_BY_CAMERA_HANDLE";
            case 16:
                return "ZOOMING_BY_INPROCESS_TOGGLE_FOCAL_BUTTON";
            case 17:
                return "ZOOMING_BY_TOGGLE_BUTTON_BY_LENS";
            case 18:
                return "ZOOMING_BY_AI_AGENT";
            case 19:
                return "ZOOMING_BY_PANEL_SCALE_VALUE_CLICK";
            default:
                throw new IllegalArgumentException(C0644w3.i("Unknown zooming action: ", i10));
        }
    }

    public void b(Ib.f fVar) {
        String strA = fVar.a();
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        LinkedHashMap linkedHashMap = Ib.h.f3745a;
        Ib.b bVar = (Ib.b) linkedHashMap.get(strA);
        if (bVar == null) {
            bVar = new Ib.b();
            linkedHashMap.put(strA, bVar);
        }
        bVar.a(fVar);
    }

    public void c(Ib.e eVar) {
        LinkedHashMap linkedHashMap = Ib.h.f3745a;
        String strA = eVar.a();
        List<Ib.f<?>> listCreate = eVar.create();
        if (listCreate.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMap2 = Ib.h.f3745a;
        Object bVar = linkedHashMap2.get(strA);
        if (bVar == null) {
            bVar = new Ib.b();
            linkedHashMap2.put(strA, bVar);
        }
        Iterator<T> it = listCreate.iterator();
        while (it.hasNext()) {
            ((Ib.b) bVar).a((Ib.f) it.next());
        }
    }

    @Override // com.google.android.play.core.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        com.android.camera.log.Log.d("onInstallFailed:", exc.getMessage(), new Object[0]);
    }
}
