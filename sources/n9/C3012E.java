package n9;

import Eg.C0833f;
import Eg.J;
import Eg.v0;
import af.C1192i;
import af.InterfaceC1188e;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.xiaomi.onetrack.util.ab;
import hf.C2712j;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Lambda;
import n9.r;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.json.JSONException;
import org.json.JSONObject;
import uc.C3417c;
import uc.C3418d;
import yc.C3719a;
import zc.C3773b;
import zc.C3776e;
import zc.C3778g;
import zc.C3784m;

/* JADX INFO: renamed from: n9.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3012E {
    public static ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static com.xiaomi.cam.watermark.b f26692c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f26694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static r.a f26695h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Path f26697j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f26698k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f26701n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3012E f26691a = new C3012E();
    public static final Object d = new Object();
    public static WeakReference<Context> e = new WeakReference<>(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C3013F f26693f = new C3013F();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f26696i = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f26699l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f26700m = new a();

    /* JADX INFO: renamed from: n9.E$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ng.d f26702a = Ng.e.a();
        public final Eg.r b = v0.a();

        /* JADX INFO: renamed from: n9.E$a$a, reason: collision with other inner class name */
        @InterfaceC1448e(c = "com.xiaomi.cam.watermark.WmManager$SafeInited$waitInited$1", f = "WmManager.kt", l = {AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD}, m = "invokeSuspend")
        public static final class C0358a extends AbstractC1452i implements lf.p<Eg.F, InterfaceC1188e<? super We.s>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f26703a;

            public C0358a(InterfaceC1188e<? super C0358a> interfaceC1188e) {
                super(2, interfaceC1188e);
            }

            @Override // cf.AbstractC1444a
            public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                return a.this.new C0358a(interfaceC1188e);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // lf.p
            /* JADX INFO: renamed from: invoke */
            public final Object mo1invoke(Eg.F f10, InterfaceC1188e<? super We.s> interfaceC1188e) {
                return ((C0358a) create(f10, interfaceC1188e)).invokeSuspend(We.s.f9920a);
            }

            @Override // cf.AbstractC1444a
            public final Object invokeSuspend(Object obj) {
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                int i10 = this.f26703a;
                if (i10 == 0) {
                    We.l.b(obj);
                    Eg.r rVar = a.this.b;
                    this.f26703a = 1;
                    if (rVar.l(this) == enumC1371a) {
                        return enumC1371a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    We.l.b(obj);
                }
                return We.s.f9920a;
            }
        }

        public final void a() {
            C0833f.c(C1192i.f10857a, new C0358a(null));
        }
    }

    /* JADX INFO: renamed from: n9.E$b */
    public static final class b extends Lambda implements lf.l<C3009B, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f26704a = new b(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Boolean invoke(C3009B c3009b) {
            Boolean boolValueOf;
            C3009B group = c3009b;
            kotlin.jvm.internal.l.f(group, "group");
            Path path = group.f26684a;
            boolean zIsEmpty = group.b.isEmpty();
            if (zIsEmpty) {
                try {
                    File[] fileArrListFiles = path.toFile().listFiles();
                    if (fileArrListFiles != null) {
                        int length = fileArrListFiles.length;
                        boolean z4 = false;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length) {
                                break;
                            }
                            if (fileArrListFiles[i10].isDirectory()) {
                                z4 = true;
                                break;
                            }
                            i10++;
                        }
                        boolValueOf = Boolean.valueOf(z4);
                    } else {
                        boolValueOf = null;
                    }
                    if (kotlin.jvm.internal.l.a(boolValueOf, Boolean.FALSE)) {
                        Ag.a.l("WmManager", "filterData: delete " + path);
                        File file = path.toFile();
                        kotlin.jvm.internal.l.e(file, "group.dirPath.toFile()");
                        C2712j.I(file);
                    }
                } catch (Exception e) {
                    Ag.a.n("WmManager", "filterData:delete " + path + " " + e.getMessage(), null);
                }
            }
            return Boolean.valueOf(zIsEmpty);
        }
    }

    public static void b(boolean z4) {
        f26699l.a();
        C3013F c3013f = f26693f;
        c3013f.getClass();
        Ag.a.l("WmPreference", "enableWatermark: " + z4);
        SharedPreferences sharedPreferences = c3013f.f26705a;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.l.n("pref");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("watermark_enable", z4);
        editorEdit.apply();
    }

    public static void c(boolean z4) {
        if (f26698k) {
            return;
        }
        ArrayList<com.xiaomi.cam.watermark.b> arrayList = new ArrayList();
        Ag.a.l("WmManager", "filterData: E " + e());
        We.n nVar = r.f26727a;
        r.a aVar = f26695h;
        ArrayList arrayList2 = b;
        List listE = e();
        if (!((Boolean) r.f26727a.getValue()).booleanValue()) {
            if (!listE.isEmpty() && arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Xe.q.J(((C3009B) it.next()).b, new t(listE, arrayList));
                }
            }
            LocalDateTime localDateTimeNow = LocalDateTime.now();
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Xe.q.J(((C3009B) it2.next()).b, new Of.j(localDateTimeNow, 2));
                }
            }
            if ((aVar != null ? aVar.f26728a : null) != null) {
                String str = aVar.f26728a;
                kotlin.jvm.internal.l.c(str);
                String lowerCase = str.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                Ag.a.l("LimitationUtil", "filterByDevice: currentDeviceName = ".concat(lowerCase));
                if (arrayList2 != null) {
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        Xe.q.J(((C3009B) it3.next()).b, new u(lowerCase));
                    }
                }
                if (arrayList2 != null) {
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        Xe.q.J(((C3009B) it4.next()).b, new v(lowerCase));
                    }
                }
            }
            if ((aVar != null ? aVar.f26729c : null) != null && arrayList2 != null) {
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    Xe.q.J(((C3009B) it5.next()).b, s.f26731a);
                }
            }
            if (arrayList2 != null) {
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    Xe.q.J(((C3009B) it6.next()).b, new z(aVar));
                }
            }
            if (arrayList2 != null) {
                Iterator it7 = arrayList2.iterator();
                while (it7.hasNext()) {
                    Xe.q.J(((C3009B) it7.next()).b, y.f26736a);
                }
            }
            if (arrayList2 != null) {
                Iterator it8 = arrayList2.iterator();
                while (it8.hasNext()) {
                    Xe.q.J(((C3009B) it8.next()).b, new w(aVar));
                }
            }
            if (arrayList2 != null) {
                Iterator it9 = arrayList2.iterator();
                while (it9.hasNext()) {
                    Xe.q.J(((C3009B) it9.next()).b, new x(1));
                }
            }
            if ((aVar != null ? aVar.d : null) != null && arrayList2 != null) {
                Iterator it10 = arrayList2.iterator();
                while (it10.hasNext()) {
                    Xe.q.J(((C3009B) it10.next()).b, new C3008A(aVar));
                }
            }
        }
        if (z4) {
            for (com.xiaomi.cam.watermark.b bVar : arrayList) {
                Ag.a.l("WmManager", "filterData: delete " + bVar.f18246a);
                File file = bVar.f18246a.toFile();
                kotlin.jvm.internal.l.e(file, "it.getFolderPath().toFile()");
                C2712j.I(file);
            }
        }
        arrayList.clear();
        ArrayList arrayList3 = b;
        if (arrayList3 != null) {
            Xe.q.J(arrayList3, b.f26704a);
        }
    }

    public static String d() {
        f26699l.a();
        SharedPreferences sharedPreferences = f26693f.f26705a;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.l.n("pref");
            throw null;
        }
        String string = sharedPreferences.getString("current_watermark", "");
        kotlin.jvm.internal.l.c(string);
        return string;
    }

    public static List e() {
        f26699l.a();
        SharedPreferences sharedPreferences = f26693f.f26705a;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("supported_watermark_list", null);
            return (string == null || string.length() == 0) ? Xe.w.f10168a : Cg.p.h0(string, new String[]{ab.b}, 0, 6);
        }
        kotlin.jvm.internal.l.n("pref");
        throw null;
    }

    public static boolean f() {
        f26699l.a();
        SharedPreferences sharedPreferences = f26693f.f26705a;
        if (sharedPreferences != null) {
            return sharedPreferences.getBoolean("watermark_enable", false);
        }
        kotlin.jvm.internal.l.n("pref");
        throw null;
    }

    public static String g() {
        f26699l.a();
        SharedPreferences sharedPreferences = f26693f.f26705a;
        if (sharedPreferences != null) {
            return sharedPreferences.getString("watermark_last_sync_date", null);
        }
        kotlin.jvm.internal.l.n("pref");
        throw null;
    }

    public static void m(long j10) {
        f26699l.a();
        C3013F c3013f = f26693f;
        c3013f.getClass();
        Ag.a.l("WmPreference", "setWatermarkLastSyncTime: " + j10);
        SharedPreferences sharedPreferences = c3013f.f26705a;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.l.n("pref");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putLong("watermark_last_sync_time", j10);
        editorEdit.apply();
    }

    public static void o(boolean z4) {
        f26699l.a();
        C3013F c3013f = f26693f;
        c3013f.getClass();
        Ag.a.l("WmPreference", "setWatermarkSyncDone: " + z4);
        SharedPreferences sharedPreferences = c3013f.f26705a;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.l.n("pref");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("watermark_sync_done", z4);
        editorEdit.apply();
    }

    public static void p(int i10) {
        f26699l.a();
        C3013F c3013f = f26693f;
        c3013f.getClass();
        Ag.a.l("WmPreference", "setWatermarkSyncTimes: " + i10);
        SharedPreferences sharedPreferences = c3013f.f26705a;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.l.n("pref");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putInt("watermark_sync_times", i10);
        editorEdit.apply();
    }

    public static void q(String id2) {
        kotlin.jvm.internal.l.f(id2, "id");
        synchronized (d) {
            List<C3009B> listH = f26691a.h();
            if (listH != null) {
                Iterator it = ((ArrayList) listH).iterator();
                while (it.hasNext()) {
                    for (com.xiaomi.cam.watermark.b bVar : ((C3009B) it.next()).b) {
                        if (bVar.z().equals(id2)) {
                            f26692c = bVar;
                            bVar.H();
                            f26693f.a(bVar.z());
                            Ag.a.l("WmManager", "updateCurrent: " + id2);
                            return;
                        }
                    }
                }
                We.s sVar = We.s.f9920a;
            }
        }
    }

    public final com.xiaomi.cam.watermark.b a() {
        if (f26692c == null) {
            f26699l.a();
            try {
                k();
            } catch (Exception e2) {
                Ag.a.l("WmManager", "current: " + e2.getMessage());
                return null;
            }
        }
        return f26692c;
    }

    public final synchronized List<C3009B> h() {
        try {
            Ag.a.l("WmManager", "getWaterMarkGroups: ");
            if (b == null) {
                k();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return b;
    }

    public final com.xiaomi.cam.watermark.b i(String id2) {
        kotlin.jvm.internal.l.f(id2, "id");
        Ag.a.l("WmManager", "getWatermarkItem: ".concat(id2));
        List<C3009B> listH = h();
        if (listH == null) {
            return null;
        }
        Iterator it = ((ArrayList) listH).iterator();
        while (it.hasNext()) {
            for (com.xiaomi.cam.watermark.b bVar : ((C3009B) it.next()).b) {
                if (bVar.z().equals(id2)) {
                    return bVar;
                }
            }
        }
        return null;
    }

    public final void j() {
        C3013F c3013f = f26693f;
        SharedPreferences sharedPreferences = c3013f.f26705a;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.l.n("pref");
            throw null;
        }
        String string = sharedPreferences.getString("current_watermark", "");
        kotlin.jvm.internal.l.c(string);
        Ag.a.l("WmManager", "initCurrentByPreference: wmId: ".concat(string));
        List<C3009B> listH = h();
        if (listH != null) {
            if (string.length() == 0) {
                com.xiaomi.cam.watermark.b bVar = (com.xiaomi.cam.watermark.b) ((C3009B) ((ArrayList) listH).get(0)).b.get(0);
                f26692c = bVar;
                if (bVar != null) {
                    bVar.H();
                }
                com.xiaomi.cam.watermark.b bVar2 = f26692c;
                if (bVar2 != null) {
                    c3013f.a(bVar2.z());
                }
            } else {
                Iterator it = ((ArrayList) listH).iterator();
                while (it.hasNext()) {
                    for (com.xiaomi.cam.watermark.b bVar3 : ((C3009B) it.next()).b) {
                        if (bVar3.z().equals(string)) {
                            f26692c = bVar3;
                            bVar3.H();
                            return;
                        }
                    }
                }
                f26692c = null;
            }
            if (f26692c == null) {
                com.xiaomi.cam.watermark.b bVar4 = (com.xiaomi.cam.watermark.b) ((C3009B) ((ArrayList) listH).get(0)).b.get(0);
                f26692c = bVar4;
                if (bVar4 != null) {
                    bVar4.H();
                }
                com.xiaomi.cam.watermark.b bVar5 = f26692c;
                if (bVar5 != null) {
                    c3013f.a(bVar5.z());
                }
            }
        }
    }

    public final synchronized void k() {
        f26699l.a();
        f26700m.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f26694g) {
            return;
        }
        Context context = e.get();
        if (context == null) {
            Ag.a.l("WmManager", "initData: context is null");
            return;
        }
        ArrayList arrayList = b;
        if (arrayList != null && !arrayList.isEmpty()) {
            Ag.a.l("WmManager", "initData: mWatermarkGroups is not null");
            return;
        }
        Ag.a.l("WmManager", "initData: E");
        Path path = f26697j;
        if (path == null) {
            kotlin.jvm.internal.l.n("workingPath");
            throw null;
        }
        b = p.g(path.toFile(), null, f26696i);
        c(true);
        n(context);
        j();
        f26694g = true;
        f26701n = false;
        Ag.a.l("WmManager", "initCost total: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        Ag.a.l("WmManager", "initData: X");
    }

    public final void l() {
        f26699l.a();
        C3013F c3013f = f26693f;
        SharedPreferences sharedPreferences = c3013f.f26705a;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.l.n("pref");
            throw null;
        }
        String string = sharedPreferences.getString("supported_watermark_list", null);
        SharedPreferences sharedPreferences2 = c3013f.f26705a;
        if (sharedPreferences2 == null) {
            kotlin.jvm.internal.l.n("pref");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
        editorEdit.clear();
        editorEdit.apply();
        if (string != null) {
            c3013f.b(string);
        }
        f26694g = false;
        b = null;
        f26692c = null;
        k();
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:228:0x047a A[LOOP:19: B:198:0x03bf->B:228:0x047a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0903 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0486 A[EDGE_INSN: B:596:0x0486->B:229:0x0486 BREAK  A[LOOP:19: B:198:0x03bf->B:228:0x047a], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(Context context) throws JSONException {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        String strA;
        Iterator it;
        Iterator it2;
        String str;
        String str2;
        uc.v vVar;
        String strI;
        String strM;
        JSONObject jSONObject;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        boolean zBooleanValue4;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String strSubstring;
        String str3;
        String str4;
        List<C3009B> listH = h();
        if (listH != null) {
            Iterator it3 = ((ArrayList) listH).iterator();
            while (it3.hasNext()) {
                C3009B c3009b = (C3009B) it3.next();
                c3009b.getClass();
                Iterator it4 = c3009b.b.iterator();
                while (it4.hasNext()) {
                    com.xiaomi.cam.watermark.b bVar = (com.xiaomi.cam.watermark.b) it4.next();
                    bVar.getClass();
                    I i10 = bVar.f18248f;
                    bVar.c0(i10.g());
                    bVar.b0(i10.r());
                    String strH = i10.h();
                    if (strH == null) {
                        C3719a.C0452a c0452aE = bVar.l().e();
                        strH = c0452aE != null ? c0452aE.f30386a : null;
                    }
                    i10.t(strH);
                    uc.v vVarL = bVar.l();
                    vVarL.getClass();
                    if (strH != null && strH.length() != 0) {
                        ArrayList<C3719a.C0452a> arrayList = vVarL.b.b.b;
                        ArrayList<C3719a.C0452a> arrayList2 = new ArrayList();
                        for (C3719a.C0452a c0452a : arrayList) {
                            if (c0452a.f30386a.equals(strH)) {
                                arrayList2.add(c0452a);
                            }
                        }
                        for (C3719a.C0452a c0452a2 : arrayList2) {
                            for (Ac.a aVar : vVarL.q()) {
                                kotlin.jvm.internal.l.d(aVar, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmLayout");
                                String strConcat = "@background=".concat(c0452a2.f30386a);
                                kotlin.jvm.internal.l.f(strConcat, "<set-?>");
                                ((C3778g) aVar).f30714q = strConcat;
                            }
                        }
                    }
                    String strB = i10.b();
                    boolean zI = true;
                    if (strB == null && !bVar.l().i().isEmpty()) {
                        strB = bVar.s((context.getResources().getConfiguration().uiMode & 48) == 32);
                    }
                    bVar.L(strB, false);
                    Boolean boolE = i10.e();
                    bVar.e(boolE != null ? boolE.booleanValue() : bVar.n());
                    String strA2 = i10.a();
                    if (strA2 == null && !bVar.l().g().isEmpty()) {
                        strA2 = bVar.r();
                    }
                    bVar.J(strA2, false);
                    Boolean boolD = i10.d();
                    bVar.d(boolD != null ? boolD.booleanValue() : bVar.m());
                    Boolean boolQ = i10.q();
                    if (boolQ != null) {
                        zBooleanValue = boolQ.booleanValue();
                    } else {
                        ArrayList arrayListT = bVar.l().t();
                        if (arrayListT.isEmpty()) {
                            zBooleanValue = false;
                        } else {
                            Iterator it5 = arrayListT.iterator();
                            while (it5.hasNext()) {
                                if (((Ac.a) it5.next()).e()) {
                                    zBooleanValue = true;
                                    break;
                                }
                            }
                            zBooleanValue = false;
                        }
                    }
                    bVar.k(zBooleanValue);
                    Boolean boolP = i10.p();
                    if (boolP != null) {
                        zBooleanValue2 = boolP.booleanValue();
                    } else {
                        ArrayList arrayListP = bVar.l().p();
                        if (arrayListP.isEmpty()) {
                            zBooleanValue2 = false;
                        } else {
                            Iterator it6 = arrayListP.iterator();
                            while (it6.hasNext()) {
                                if (((Ac.a) it6.next()).e()) {
                                    zBooleanValue2 = true;
                                    break;
                                }
                            }
                            zBooleanValue2 = false;
                        }
                    }
                    bVar.j(zBooleanValue2);
                    Boolean boolF = i10.f();
                    if (boolF != null) {
                        zBooleanValue3 = boolF.booleanValue();
                    } else {
                        ArrayList arrayListK = bVar.l().k();
                        if (arrayListK.isEmpty()) {
                            zBooleanValue3 = false;
                        } else {
                            Iterator it7 = arrayListK.iterator();
                            while (it7.hasNext()) {
                                if (((Ac.a) it7.next()).e()) {
                                    zBooleanValue3 = true;
                                    break;
                                }
                            }
                            zBooleanValue3 = false;
                        }
                    }
                    bVar.g(zBooleanValue3);
                    String strC = i10.c();
                    String str5 = "";
                    if (strC == null) {
                        C3015H c3015hX = bVar.x();
                        Iterator it8 = bVar.l().j().iterator();
                        while (true) {
                            if (!it8.hasNext()) {
                                str4 = null;
                                break;
                            }
                            Ac.a aVar2 = (Ac.a) it8.next();
                            if (aVar2 instanceof C3773b) {
                                str4 = ((C3773b) aVar2).f30684t;
                            } else if (aVar2 instanceof C3778g) {
                                ArrayList<Ac.a> arrayList3 = new ArrayList<>();
                                ((C3778g) aVar2).h(arrayList3, C3417c.b);
                                for (Ac.a aVar3 : arrayList3) {
                                    C3773b c3773b = aVar3 instanceof C3773b ? (C3773b) aVar3 : null;
                                    String str6 = c3773b != null ? c3773b.f30684t : null;
                                    if (str6 != null) {
                                        str4 = str6;
                                        break;
                                    }
                                }
                                str4 = null;
                            } else {
                                str4 = null;
                            }
                            if (str4 != null) {
                                break;
                            }
                        }
                        if (str4 == null) {
                            str4 = "";
                        }
                        String strA3 = c3015hX.a(str4);
                        if (!TextUtils.isEmpty(strA3)) {
                            File file = new File(bVar.f18246a + "/userData/resource", "custom_text");
                            if (file.getParentFile() != null) {
                                try {
                                    File parentFile = file.getParentFile();
                                    kotlin.jvm.internal.l.c(parentFile);
                                    if (!parentFile.exists()) {
                                        File parentFile2 = file.getParentFile();
                                        kotlin.jvm.internal.l.c(parentFile2);
                                        parentFile2.mkdirs();
                                    }
                                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file));
                                    try {
                                        bufferedWriter.write(strA3);
                                        bufferedWriter.newLine();
                                        We.s sVar = We.s.f9920a;
                                        J.b(bufferedWriter, null);
                                    } catch (Throwable th2) {
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            J.b(bufferedWriter, th2);
                                            throw th3;
                                        }
                                    }
                                } catch (IOException e2) {
                                    Log.w("FileUtil", "updateHistory->BufferedWriter error: " + e2, new Object[0]);
                                }
                            }
                        }
                        strC = strA3;
                    }
                    bVar.M(context, strC);
                    JSONObject jSONObject2 = i10.f26708a;
                    if (jSONObject2 == null) {
                        kotlin.jvm.internal.l.n("jsonObject");
                        throw null;
                    }
                    if (jSONObject2.has("greeting_text")) {
                        JSONObject jSONObject3 = i10.f26708a;
                        if (jSONObject3 == null) {
                            kotlin.jvm.internal.l.n("jsonObject");
                            throw null;
                        }
                        strA = jSONObject3.getString("greeting_text");
                    } else {
                        strA = null;
                    }
                    if (strA == null) {
                        C3015H c3015hX2 = bVar.x();
                        Iterator it9 = bVar.l().l().iterator();
                        while (true) {
                            if (!it9.hasNext()) {
                                str3 = null;
                                break;
                            }
                            Ac.a aVar4 = (Ac.a) it9.next();
                            if (aVar4 instanceof C3776e) {
                                str3 = ((C3776e) aVar4).f30687t;
                            } else if (aVar4 instanceof C3778g) {
                                ArrayList<Ac.a> arrayList4 = new ArrayList<>();
                                ((C3778g) aVar4).h(arrayList4, C3418d.b);
                                for (Ac.a aVar5 : arrayList4) {
                                    C3776e c3776e = aVar5 instanceof C3776e ? (C3776e) aVar5 : null;
                                    String str7 = c3776e != null ? c3776e.f30687t : null;
                                    if (str7 != null) {
                                        str3 = str7;
                                        break;
                                    }
                                }
                                str3 = null;
                            } else {
                                str3 = null;
                            }
                            if (str3 != null) {
                                break;
                            }
                        }
                        if (str3 == null) {
                            str3 = "";
                        }
                        strA = c3015hX2.a(str3);
                    }
                    String str8 = i10.b;
                    if (str8 == null) {
                        kotlin.jvm.internal.l.n("watermarkId");
                        throw null;
                    }
                    String str9 = "WmUserConfig";
                    Ag.a.l("WmUserConfig", "saveGreetingText: " + str8 + " " + strA);
                    i10.s(strA, "greeting_text");
                    if (Cg.p.Y(strA)) {
                        Iterator it10 = bVar.l().l().iterator();
                        while (it10.hasNext()) {
                            ((Ac.a) it10.next()).c(false);
                        }
                    } else {
                        Iterator it11 = bVar.l().l().iterator();
                        while (it11.hasNext()) {
                            ((Ac.a) it11.next()).c(true);
                        }
                        uc.v vVarL2 = bVar.l();
                        vVarL2.getClass();
                        ArrayList<Ac.a> arrayListL = vVarL2.l();
                        if (!arrayListL.isEmpty()) {
                            for (Ac.a aVar6 : arrayListL) {
                                boolean z4 = aVar6 instanceof C3778g;
                                xc.e eVar = vVarL2.b;
                                if (z4) {
                                    ArrayList<Ac.a> arrayList5 = new ArrayList<>();
                                    ((C3778g) aVar6).h(arrayList5, C3417c.f28787c);
                                    if (arrayList5.isEmpty()) {
                                        vVar = vVarL2;
                                        it = it3;
                                        it2 = it4;
                                        str = str9;
                                        str2 = str5;
                                    } else {
                                        for (Ac.a aVar7 : arrayList5) {
                                            kotlin.jvm.internal.l.d(aVar7, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmGreetingTextView");
                                            C3776e c3776e2 = (C3776e) aVar7;
                                            LinkedHashMap linkedHashMap = eVar.f30060c.f30395a;
                                            C3719a.C0452a c0452aE2 = vVarL2.e();
                                            Path path = vVarL2.f28816i;
                                            xc.e eVar2 = eVar;
                                            uc.v vVar2 = vVarL2;
                                            it = it3;
                                            str = str9;
                                            it2 = it4;
                                            str2 = str5;
                                            if (!c3776e2.i(context, strA, linkedHashMap, c0452aE2, path != null ? p000if.a.u(path) : null)) {
                                                vVar = vVar2;
                                                zI = false;
                                                break;
                                            }
                                            str9 = str;
                                            str5 = str2;
                                            eVar = eVar2;
                                            it4 = it2;
                                            it3 = it;
                                            vVarL2 = vVar2;
                                        }
                                        it = it3;
                                        it2 = it4;
                                        str = str9;
                                        str2 = str5;
                                        vVar = vVarL2;
                                        zI = true;
                                    }
                                    if (!zI) {
                                        break;
                                    }
                                    str9 = str;
                                    str5 = str2;
                                    vVarL2 = vVar;
                                    it4 = it2;
                                    it3 = it;
                                    zI = true;
                                } else {
                                    uc.v vVar3 = vVarL2;
                                    it = it3;
                                    it2 = it4;
                                    str = str9;
                                    str2 = str5;
                                    if (aVar6 instanceof C3776e) {
                                        C3776e c3776e3 = (C3776e) aVar6;
                                        LinkedHashMap linkedHashMap2 = eVar.f30060c.f30395a;
                                        C3719a.C0452a c0452aE3 = vVar3.e();
                                        vVar = vVar3;
                                        Path path2 = vVar.f28816i;
                                        zI = c3776e3.i(context, strA, linkedHashMap2, c0452aE3, path2 != null ? p000if.a.u(path2) : null);
                                        if (!zI) {
                                        }
                                    } else {
                                        vVar = vVar3;
                                        zI = true;
                                        if (!zI) {
                                        }
                                    }
                                }
                            }
                        }
                        strI = i10.i();
                        if (strI == null) {
                            strI = bVar.l().e;
                        }
                        bVar.O(strI);
                        strM = i10.m();
                        if (strM == null) {
                            strM = bVar.o();
                        }
                        bVar.R(strM);
                        bVar.h(!strM.equals("location_off"));
                        if (strM.equals("location_address_list")) {
                            String strL = i10.l();
                            JSONObject jSONObject4 = i10.f26708a;
                            if (jSONObject4 == null) {
                                kotlin.jvm.internal.l.n("jsonObject");
                                throw null;
                            }
                            String strOptString = jSONObject4.optString("location_data_complete_address", str2);
                            kotlin.jvm.internal.l.e(strOptString, "jsonObject.optString(KEY…ATA_COMPLETE_ADDRESS, \"\")");
                            bVar.Q(context, strL, strOptString);
                        } else {
                            String str10 = bVar.l().f28812c.f30040f;
                            if (str10 == null) {
                                kotlin.jvm.internal.l.n("showLocationType");
                                throw null;
                            }
                            if (!str10.equals("complete_address")) {
                                bVar.Q(context, i10.l(), i10.k());
                            }
                        }
                        if (bVar.y()) {
                            for (Map.Entry entry : i10.o().entrySet()) {
                                String str11 = (String) entry.getKey();
                                String strP = (String) entry.getValue();
                                if (str11 != null) {
                                    strSubstring = str11.substring(Cg.p.a0(str11, NameUtil.USCORE, 0, 6) + 1);
                                    kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                                } else {
                                    strSubstring = null;
                                }
                                if (strSubstring == null) {
                                    break;
                                }
                                if (strP == null) {
                                    strP = bVar.p(strSubstring);
                                }
                                bVar.i(strSubstring, !strP.equals("off"));
                                bVar.W(strSubstring, strP);
                                int iHashCode = strP.hashCode();
                                if (iHashCode != -1777536709) {
                                    if (iHashCode != -198385424) {
                                        if (iHashCode == 1338662250 && strP.equals("location_address")) {
                                            bVar.V(strSubstring, "location_address");
                                            bVar.U(context, strSubstring, i10.l(), i10.k());
                                        }
                                    } else if (strP.equals("location_latlng")) {
                                        bVar.V(strSubstring, "location_latlng");
                                        bVar.U(context, strSubstring, i10.l(), i10.k());
                                    }
                                } else if (strP.equals("custom_text")) {
                                    bVar.S(context, strSubstring, i10.n(strSubstring));
                                }
                            }
                        }
                        jSONObject = i10.f26708a;
                        if (jSONObject != null) {
                            kotlin.jvm.internal.l.n("jsonObject");
                            throw null;
                        }
                        if (jSONObject.has("custom_gforce_enable")) {
                            JSONObject jSONObject5 = i10.f26708a;
                            if (jSONObject5 == null) {
                                kotlin.jvm.internal.l.n("jsonObject");
                                throw null;
                            }
                            boolValueOf = Boolean.valueOf(jSONObject5.getBoolean("custom_gforce_enable"));
                        } else {
                            boolValueOf = null;
                        }
                        Boolean bool = Boolean.TRUE;
                        if (kotlin.jvm.internal.l.a(boolValueOf, bool)) {
                            JSONObject jSONObject6 = i10.f26708a;
                            if (jSONObject6 == null) {
                                kotlin.jvm.internal.l.n("jsonObject");
                                throw null;
                            }
                            if (jSONObject6.has("custom_gforce")) {
                                JSONObject jSONObject7 = i10.f26708a;
                                if (jSONObject7 == null) {
                                    kotlin.jvm.internal.l.n("jsonObject");
                                    throw null;
                                }
                                string5 = jSONObject7.getString("custom_gforce");
                            } else {
                                string5 = null;
                            }
                            com.xiaomi.cam.watermark.b.K(bVar, "g_force_icon", "type_gforce_icon", string5, false);
                        }
                        JSONObject jSONObject8 = i10.f26708a;
                        if (jSONObject8 == null) {
                            kotlin.jvm.internal.l.n("jsonObject");
                            throw null;
                        }
                        if (jSONObject8.has("custom_avatar_enable")) {
                            JSONObject jSONObject9 = i10.f26708a;
                            if (jSONObject9 == null) {
                                kotlin.jvm.internal.l.n("jsonObject");
                                throw null;
                            }
                            boolValueOf2 = Boolean.valueOf(jSONObject9.getBoolean("custom_avatar_enable"));
                        } else {
                            boolValueOf2 = null;
                        }
                        if (kotlin.jvm.internal.l.a(boolValueOf2, bool)) {
                            JSONObject jSONObject10 = i10.f26708a;
                            if (jSONObject10 == null) {
                                kotlin.jvm.internal.l.n("jsonObject");
                                throw null;
                            }
                            if (jSONObject10.has("custom_avatar")) {
                                JSONObject jSONObject11 = i10.f26708a;
                                if (jSONObject11 == null) {
                                    kotlin.jvm.internal.l.n("jsonObject");
                                    throw null;
                                }
                                string4 = jSONObject11.getString("custom_avatar");
                            } else {
                                string4 = null;
                            }
                            com.xiaomi.cam.watermark.b.K(bVar, "avatar_force_icon", "type_avatar_layout", string4, false);
                        }
                        JSONObject jSONObject12 = i10.f26708a;
                        if (jSONObject12 == null) {
                            kotlin.jvm.internal.l.n("jsonObject");
                            throw null;
                        }
                        if (jSONObject12.has("weather_switch")) {
                            JSONObject jSONObject13 = i10.f26708a;
                            if (jSONObject13 == null) {
                                kotlin.jvm.internal.l.n("jsonObject");
                                throw null;
                            }
                            boolValueOf3 = Boolean.valueOf(jSONObject13.getBoolean("weather_switch"));
                        } else {
                            boolValueOf3 = null;
                        }
                        if (kotlin.jvm.internal.l.a(boolValueOf3, bool)) {
                            JSONObject jSONObject14 = i10.f26708a;
                            if (jSONObject14 == null) {
                                kotlin.jvm.internal.l.n("jsonObject");
                                throw null;
                            }
                            if (jSONObject14.has("weather")) {
                                JSONObject jSONObject15 = i10.f26708a;
                                if (jSONObject15 == null) {
                                    kotlin.jvm.internal.l.n("jsonObject");
                                    throw null;
                                }
                                string3 = jSONObject15.getString("weather");
                            } else {
                                string3 = null;
                            }
                            com.xiaomi.cam.watermark.b.K(bVar, "weather_icon", "type_weather_icon", string3, false);
                        }
                        JSONObject jSONObject16 = i10.f26708a;
                        if (jSONObject16 == null) {
                            kotlin.jvm.internal.l.n("jsonObject");
                            throw null;
                        }
                        if (jSONObject16.has("mi_logo_switch")) {
                            JSONObject jSONObject17 = i10.f26708a;
                            if (jSONObject17 == null) {
                                kotlin.jvm.internal.l.n("jsonObject");
                                throw null;
                            }
                            boolValueOf4 = Boolean.valueOf(jSONObject17.getBoolean("mi_logo_switch"));
                        } else {
                            boolValueOf4 = null;
                        }
                        if (boolValueOf4 != null) {
                            zBooleanValue4 = boolValueOf4.booleanValue();
                        } else {
                            uc.v vVarL3 = bVar.l();
                            vVarL3.getClass();
                            ArrayList arrayListH = vVarL3.h("mi_logo", "type_logo_layout");
                            if (arrayListH.isEmpty()) {
                                zBooleanValue4 = false;
                            } else {
                                Iterator it12 = arrayListH.iterator();
                                while (it12.hasNext()) {
                                    if (((Ac.a) it12.next()).e()) {
                                        zBooleanValue4 = true;
                                        break;
                                    }
                                }
                                zBooleanValue4 = false;
                            }
                        }
                        Ag.a.l("WatermarkItem", "enableCustomIconById id:mi_logo type:type_logo_layout e:" + zBooleanValue4);
                        Ag.a.l(str, "saveMiLogoSwitch: " + zBooleanValue4);
                        i10.s(Boolean.valueOf(zBooleanValue4), "mi_logo_switch");
                        bVar.l().a("mi_logo", "type_logo_layout", zBooleanValue4);
                        JSONObject jSONObject18 = i10.f26708a;
                        if (jSONObject18 == null) {
                            kotlin.jvm.internal.l.n("jsonObject");
                            throw null;
                        }
                        if (jSONObject18.has("drive_mode")) {
                            JSONObject jSONObject19 = i10.f26708a;
                            if (jSONObject19 == null) {
                                kotlin.jvm.internal.l.n("jsonObject");
                                throw null;
                            }
                            string = jSONObject19.getString("drive_mode");
                        } else {
                            string = null;
                        }
                        boolean z7 = !(string == null || Cg.p.Y(string));
                        Ag.a.l(str, "saveDriveModeSwitch: " + z7);
                        i10.s(Boolean.valueOf(z7), "drive_mode_switch");
                        Ag.a.l(str, "saveMiLogo: " + string);
                        i10.s(string, "drive_mode");
                        if (string == null || Cg.p.Y(string)) {
                            for (Ac.a aVar8 : bVar.l().s("drive_mode_text", "type_drive_mode")) {
                                if (aVar8.a()) {
                                    aVar8.c(false);
                                }
                            }
                            bVar.l().c(true);
                        } else {
                            bVar.l().c(false);
                            for (Ac.a aVar9 : bVar.l().s("drive_mode_text", "type_drive_mode")) {
                                if (aVar9.a()) {
                                    aVar9.c(true);
                                }
                            }
                            uc.v vVarL4 = bVar.l();
                            vVarL4.getClass();
                            for (Ac.a aVar10 : vVarL4.s("drive_mode_text", "type_drive_mode")) {
                                if (aVar10 instanceof C3784m) {
                                    C3784m c3784m = (C3784m) aVar10;
                                    c3784m.getClass();
                                    c3784m.f30739n = string;
                                }
                            }
                        }
                        JSONObject jSONObject20 = i10.f26708a;
                        if (jSONObject20 == null) {
                            kotlin.jvm.internal.l.n("jsonObject");
                            throw null;
                        }
                        if (jSONObject20.has("altitude")) {
                            JSONObject jSONObject21 = i10.f26708a;
                            if (jSONObject21 == null) {
                                kotlin.jvm.internal.l.n("jsonObject");
                                throw null;
                            }
                            string2 = jSONObject21.getString("altitude");
                        } else {
                            string2 = null;
                        }
                        boolean z10 = !(string2 == null || Cg.p.Y(string2));
                        Ag.a.l(str, "saveAltitudeSwitch: " + z10);
                        i10.s(Boolean.valueOf(z10), "altitude_switch");
                        Ag.a.l(str, "saveAltitude: " + string2);
                        i10.s(string2, "altitude");
                        if (string2 == null || Cg.p.Y(string2)) {
                            for (Ac.a aVar11 : bVar.l().s("altitude_text", "type_altitude")) {
                                if (aVar11.a()) {
                                    aVar11.c(false);
                                }
                            }
                        } else {
                            for (Ac.a aVar12 : bVar.l().s("altitude_text", "type_altitude")) {
                                if (aVar12.a()) {
                                    aVar12.c(true);
                                }
                            }
                            uc.v vVarL5 = bVar.l();
                            vVarL5.getClass();
                            for (Ac.a aVar13 : vVarL5.s("altitude_text", "type_altitude")) {
                                if (aVar13 instanceof C3784m) {
                                    C3784m c3784m2 = (C3784m) aVar13;
                                    c3784m2.getClass();
                                    c3784m2.f30739n = string2;
                                }
                            }
                        }
                        it4 = it2;
                        it3 = it;
                    }
                    it = it3;
                    it2 = it4;
                    str = str9;
                    str2 = str5;
                    strI = i10.i();
                    if (strI == null) {
                    }
                    bVar.O(strI);
                    strM = i10.m();
                    if (strM == null) {
                    }
                    bVar.R(strM);
                    bVar.h(!strM.equals("location_off"));
                    if (strM.equals("location_address_list")) {
                    }
                    if (bVar.y()) {
                    }
                    jSONObject = i10.f26708a;
                    if (jSONObject != null) {
                    }
                }
            }
        }
    }

    public final synchronized void r() {
        try {
            f26699l.a();
            f26700m.a();
            if (!f26694g) {
                k();
            } else if (f26701n) {
                Context context = e.get();
                if (context == null) {
                    Ag.a.l("WmManager", "updateData: context is null");
                    return;
                }
                Path path = f26697j;
                if (path == null) {
                    kotlin.jvm.internal.l.n("workingPath");
                    throw null;
                }
                b = p.g(path.toFile(), b, f26696i);
                c(false);
                n(context);
                j();
            }
            f26701n = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
