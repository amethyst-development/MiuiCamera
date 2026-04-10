package uc;

import Bc.a;
import android.content.Context;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Lambda;
import wc.C3599a;
import xc.C3634a;
import yc.C3719a;
import zc.C3773b;
import zc.C3777f;
import zc.C3778g;
import zc.C3782k;

/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Path f28816i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f28819l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f28820m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f28811a = 1.0d;
    public final xc.e b = new xc.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3634a f28812c = new C3634a();
    public final LinkedHashMap d = new LinkedHashMap();
    public String e = TtmlNode.TAG_LAYOUT;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f28813f = "mivi_%d.json";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f28814g = new LinkedHashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f28815h = 100;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f28817j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f28818k = "";

    public static final class a extends Lambda implements lf.l<Ac.a, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f28821a = new a(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Boolean invoke(Ac.a aVar) {
            Ac.a it = aVar;
            kotlin.jvm.internal.l.f(it, "it");
            return Boolean.valueOf((it instanceof C3777f) && it.getId().equals("custom_icon"));
        }
    }

    public static final class b extends Lambda implements lf.l<Ac.a, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f28822a = new b(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Boolean invoke(Ac.a aVar) {
            Ac.a it = aVar;
            kotlin.jvm.internal.l.f(it, "it");
            return Boolean.valueOf((it instanceof C3777f) && it.getId().equals("custom_signature"));
        }
    }

    public static final class c extends Lambda implements lf.l<Ac.a, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f28823a = new c(1);

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.l
        public final Boolean invoke(Ac.a aVar) {
            Ac.a it = aVar;
            kotlin.jvm.internal.l.f(it, "it");
            return Boolean.valueOf(it instanceof C3773b);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: A */
    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: B */
    /* JADX WARN: Multi-variable type inference failed */
    public v() {
        String str = (String) Re.a.a().f9910a;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        kotlin.jvm.internal.l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        this.f28819l = lowerCase;
        String lowerCase2 = ((String) Re.a.a().b).toLowerCase(locale);
        kotlin.jvm.internal.l.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        this.f28820m = lowerCase2;
    }

    public final void a(String str, String str2, boolean z4) {
        for (Ac.a aVar : h(str, str2)) {
            if (aVar.a()) {
                aVar.c(z4);
            }
        }
    }

    public final void b(String str, boolean z4) {
        for (Ac.a aVar : o()) {
            if (str != null && aVar.getId().equals("mix_text_".concat(str))) {
                aVar.c(z4);
            }
        }
    }

    public final void c(boolean z4) {
        for (Ac.a aVar : s("speed_unit_text", "type_speed_unit")) {
            if (aVar.a()) {
                aVar.c(z4);
            }
        }
    }

    public final ArrayList d() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).b(arrayList, C3415a.b);
        }
        return arrayList;
    }

    public final C3719a.C0452a e() {
        xc.e eVar = this.b;
        if (eVar.b.b.isEmpty()) {
            return null;
        }
        ArrayList<C3719a.C0452a> arrayList = eVar.b.b;
        ArrayList arrayList2 = new ArrayList();
        for (C3719a.C0452a c0452a : arrayList) {
            C3719a.C0452a c0452a2 = c0452a;
            ArrayList<Ac.a> arrayList3 = new ArrayList<>();
            Iterator it = this.d.values().iterator();
            while (it.hasNext()) {
                ((xc.b) it.next()).b(arrayList3, C3416b.b);
            }
            if (arrayList3.isEmpty()) {
                return null;
            }
            String str = c0452a2.f30386a;
            Object objU = Xe.u.U(arrayList3);
            kotlin.jvm.internal.l.d(objU, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmLayout");
            if (str.equals(Cg.p.h0(((C3778g) objU).f(), new String[]{"="}, 0, 6).get(1))) {
                arrayList2.add(c0452a);
            }
        }
        return (C3719a.C0452a) arrayList2.get(0);
    }

    public final String f() {
        Locale locale = Locale.SIMPLIFIED_CHINESE;
        AtomicInteger atomicInteger = (AtomicInteger) this.f28814g.get(this.f28812c.b());
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(1);
        }
        return String.format(locale, this.f28813f, Arrays.copyOf(new Object[]{Integer.valueOf(atomicInteger.get())}, 1));
    }

    public final ArrayList g() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).a(arrayList, f.b);
        }
        return arrayList;
    }

    public final ArrayList h(String str, String str2) {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).b(arrayList, new g(str, str2));
        }
        return arrayList;
    }

    public final ArrayList i() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).a(arrayList, h.b);
        }
        return arrayList;
    }

    public final ArrayList j() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).a(arrayList, i.f28798a);
        }
        return arrayList;
    }

    public final ArrayList k() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).a(arrayList, l.f28801a);
        }
        return arrayList;
    }

    public final ArrayList l() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).a(arrayList, m.f28802a);
        }
        return arrayList;
    }

    public final xc.b m() {
        Ag.a.l("WaterMarkConfig", "getLayoutConfig: " + this.e);
        Object obj = this.d.get(this.e);
        kotlin.jvm.internal.l.c(obj);
        return (xc.b) obj;
    }

    public final ArrayList n() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).a(arrayList, n.f28803a);
        }
        return arrayList;
    }

    public final ArrayList o() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).b(arrayList, o.f28804a);
        }
        return arrayList;
    }

    public final ArrayList p() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).a(arrayList, p.f28805a);
        }
        return arrayList;
    }

    public final ArrayList q() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).b(arrayList, q.f28806a);
        }
        return arrayList;
    }

    public final ArrayList r() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).b(arrayList, r.f28807a);
        }
        return arrayList;
    }

    public final ArrayList s(String str, String str2) {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).b(arrayList, new s(str, str2));
        }
        return arrayList;
    }

    public final ArrayList t() {
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        Iterator it = this.d.values().iterator();
        while (it.hasNext()) {
            ((xc.b) it.next()).a(arrayList, t.f28809a);
        }
        return arrayList;
    }

    public final void u(String str) {
        for (Ac.a aVar : g()) {
            if (aVar instanceof C3778g) {
                ArrayList<Ac.a> arrayList = new ArrayList<>();
                ((C3778g) aVar).h(arrayList, a.f28821a);
                for (Ac.a aVar2 : arrayList) {
                    if (str == null || str.length() == 0) {
                        kotlin.jvm.internal.l.d(aVar2, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmImageView");
                        ((C3777f) aVar2).j();
                    } else {
                        kotlin.jvm.internal.l.d(aVar2, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmImageView");
                        ((C3777f) aVar2).f30688l = str;
                    }
                }
            } else if (aVar instanceof C3777f) {
                if (str == null || str.length() == 0) {
                    ((C3777f) aVar).j();
                } else {
                    C3777f c3777f = (C3777f) aVar;
                    c3777f.getClass();
                    c3777f.f30688l = str;
                }
            }
        }
    }

    public final void v(String str) {
        for (Ac.a aVar : i()) {
            if (aVar instanceof C3778g) {
                ArrayList<Ac.a> arrayList = new ArrayList<>();
                ((C3778g) aVar).h(arrayList, b.f28822a);
                for (Ac.a aVar2 : arrayList) {
                    if (str == null || str.length() == 0) {
                        kotlin.jvm.internal.l.d(aVar2, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmImageView");
                        ((C3777f) aVar2).j();
                    } else {
                        kotlin.jvm.internal.l.d(aVar2, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmImageView");
                        ((C3777f) aVar2).f30688l = str;
                    }
                }
            } else if (aVar instanceof C3777f) {
                if (str == null || str.length() == 0) {
                    ((C3777f) aVar).j();
                } else {
                    C3777f c3777f = (C3777f) aVar;
                    c3777f.getClass();
                    c3777f.f30688l = str;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w(Context context, String text) {
        boolean zI;
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(text, "text");
        ArrayList<Ac.a> arrayListJ = j();
        if (arrayListJ.isEmpty()) {
            return true;
        }
        for (Ac.a aVar : arrayListJ) {
            boolean z4 = aVar instanceof C3778g;
            xc.e eVar = this.b;
            if (z4) {
                ArrayList<Ac.a> arrayList = new ArrayList<>();
                ((C3778g) aVar).h(arrayList, c.f28823a);
                if (arrayList.isEmpty()) {
                    zI = true;
                } else {
                    for (Ac.a aVar2 : arrayList) {
                        kotlin.jvm.internal.l.d(aVar2, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmCustomTextView");
                        C3773b c3773b = (C3773b) aVar2;
                        LinkedHashMap linkedHashMap = eVar.f30060c.f30395a;
                        C3719a.C0452a c0452aE = e();
                        Path path = this.f28816i;
                        if (!c3773b.i(context, text, linkedHashMap, c0452aE, path != null ? p000if.a.u(path) : null)) {
                            zI = false;
                            break;
                        }
                    }
                    zI = true;
                }
            } else if (aVar instanceof C3773b) {
                C3773b c3773b2 = (C3773b) aVar;
                LinkedHashMap linkedHashMap2 = eVar.f30060c.f30395a;
                C3719a.C0452a c0452aE2 = e();
                Path path2 = this.f28816i;
                zI = c3773b2.i(context, text, linkedHashMap2, c0452aE2, path2 != null ? p000if.a.u(path2) : null);
            }
            if (!zI) {
                return false;
            }
        }
        return true;
    }

    public final boolean x(Context context, String mixId, String text) {
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(mixId, "mixId");
        kotlin.jvm.internal.l.f(text, "text");
        String strConcat = "mix_text_".concat(mixId);
        ArrayList arrayListO = o();
        ArrayList<Ac.a> arrayList = new ArrayList();
        for (Object obj : arrayListO) {
            if (((Ac.a) obj).getId().equals(strConcat)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        if (!arrayList.isEmpty()) {
            for (Ac.a aVar : arrayList) {
                kotlin.jvm.internal.l.d(aVar, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmMixTextView");
                C3782k c3782k = (C3782k) aVar;
                LinkedHashMap fontsMap = this.b.f30060c.f30395a;
                C3719a.C0452a c0452aE = e();
                Path path = this.f28816i;
                String strU = path != null ? p000if.a.u(path) : null;
                kotlin.jvm.internal.l.f(fontsMap, "fontsMap");
                Ag.a.l("WmMixTextView", "setCustomText: ".concat(text));
                Object obj2 = fontsMap.get(c3782k.f30740o);
                kotlin.jvm.internal.l.c(obj2);
                Cg.g gVar = Bc.a.f1095a;
                float fMeasureText = a.C0011a.c(context, (C3599a) obj2, c0452aE, strU).measureText(text);
                Ag.a.l("WmMixTextView", "updateText: " + fMeasureText);
                if (fMeasureText > c3782k.f30733y * 1080) {
                    return false;
                }
                c3782k.f30739n = text;
            }
        }
        return true;
    }
}
