package com.xiaomi.cam.watermark;

import A.N;
import A.N2;
import A.O;
import A.P;
import A.W;
import A.X;
import Bg.e;
import Bg.q;
import Bg.w;
import Cg.e;
import Cg.p;
import V1.A;
import We.j;
import We.n;
import We.s;
import Xe.C;
import Xe.k;
import Xe.m;
import Xe.u;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import androidx.core.app.NotificationCompat;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.offline.DownloadService;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.market.sdk.utils.Constants$Properties;
import com.xiaomi.onetrack.api.al;
import hf.C2712j;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import miuix.smartaction.SmartAction;
import n9.C3009B;
import n9.C3015H;
import n9.I;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rf.C3245c;
import rf.C3246d;
import rf.C3247e;
import uc.C3415a;
import uc.C3416b;
import uc.C3418d;
import uc.C3419e;
import uc.f;
import uc.h;
import uc.v;
import vc.EnumC3506b;
import wc.C3599a;
import xc.C3634a;
import xc.d;
import yc.C3719a;
import yc.C3720b;
import yc.C3721c;
import yc.C3722d;
import zc.AbstractC3772a;
import zc.C3774c;
import zc.C3777f;
import zc.C3778g;
import zc.C3780i;
import zc.C3782k;
import zc.C3783l;
import zc.C3785n;
import zc.o;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f18246a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f18247c = Ag.a.w(new C0264b());
    public final n d = Ag.a.w(new a());
    public C3009B e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final I f18248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f18249g;

    public static final class a extends Lambda implements InterfaceC2906a<v> {
        public a() {
            super(0);
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:209:0x0648 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:175:0x07e1  */
        /* JADX WARN: Removed duplicated region for block: B:181:0x07f0  */
        /* JADX WARN: Type inference failed for: r13v10, types: [java.util.List<java.lang.String>] */
        /* JADX WARN: Type inference failed for: r13v12, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r13v9, types: [java.util.List] */
        @Override // lf.InterfaceC2906a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final v invoke() throws Exception {
            String str;
            C3015H c3015h;
            Object obj;
            v vVar;
            JSONObject jSONObject;
            long j10;
            String str2;
            String str3;
            String str4;
            ?? A10;
            C3015H c3015h2;
            int i10;
            JSONArray jSONArray;
            b bVar = b.this;
            C3015H wmTranslator = bVar.x();
            long jCurrentTimeMillis = System.currentTimeMillis();
            v vVar2 = new v();
            String jsonPath = (String) bVar.f18247c.getValue();
            l.f(jsonPath, "jsonPath");
            l.f(wmTranslator, "wmTranslator");
            Path path = bVar.f18246a;
            Ag.a.l("WaterMarkConfig", "init: ".concat(jsonPath));
            vVar2.f28816i = path;
            try {
                JSONObject jSONObject2 = new JSONObject(C2712j.M(new File(jsonPath), Cg.a.b));
                vVar2.f28811a = jSONObject2.getDouble("version");
                JSONObject jSONObject3 = jSONObject2.getJSONObject(TtmlNode.TAG_METADATA);
                l.e(jSONObject3, "it.getJSONObject(WmKey.KEY_METADATA)");
                C3634a c3634a = vVar2.f28812c;
                c3634a.getClass();
                long jNanoTime = System.nanoTime();
                String string = jSONObject3.getString("description");
                l.e(string, "jsonObject.getString(WmKey.KEY_DESCRIPTION)");
                c3634a.f30038a = string;
                String strOptString = jSONObject3.optString(NotificationCompat.CATEGORY_REMINDER);
                l.e(strOptString, "jsonObject.optString(WmKey.KEY_REMINDER)");
                c3634a.b = strOptString;
                JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("reminder_not_support_mode");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    int i11 = 0;
                    while (i11 < length) {
                        ArrayList arrayList = c3634a.f30046l;
                        int i12 = length;
                        String string2 = jSONArrayOptJSONArray.getString(i11);
                        JSONArray jSONArray2 = jSONArrayOptJSONArray;
                        l.e(string2, "reminderNotSupportMode.getString(i)");
                        String lowerCase = string2.toLowerCase(Locale.ROOT);
                        l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        arrayList.add(lowerCase);
                        i11++;
                        length = i12;
                        jSONArrayOptJSONArray = jSONArray2;
                    }
                }
                String str5 = TtmlNode.ATTR_ID;
                String string3 = jSONObject3.getString(TtmlNode.ATTR_ID);
                l.e(string3, "jsonObject.getString(WmKey.KEY_ID)");
                c3634a.f30039c = string3;
                String string4 = jSONObject3.getString("name");
                l.e(string4, "jsonObject.getString(WmKey.KEY_NAME)");
                c3634a.d = string4;
                String strOptString2 = jSONObject3.optString("provider");
                l.e(strOptString2, "jsonObject.optString(WmKey.KEY_PROVIDER)");
                c3634a.e = strOptString2;
                String strOptString3 = jSONObject3.optString("show_location_type");
                l.e(strOptString3, "jsonObject.optString(WmKey.KEY_SHOW_LOCATION_TYPE)");
                c3634a.f30040f = strOptString3;
                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("limitation");
                d dVar = c3634a.f30041g;
                dVar.getClass();
                String str6 = "value";
                if (jSONObjectOptJSONObject == null) {
                    c3015h = wmTranslator;
                    obj = "";
                    vVar = vVar2;
                    jSONObject = jSONObject2;
                    str = "WaterMarkConfig";
                    j10 = jNanoTime;
                    str2 = "description";
                    str3 = TtmlNode.ATTR_ID;
                    str4 = "name";
                } else {
                    str = "WaterMarkConfig";
                    dVar.f30050a = jSONObjectOptJSONObject.optString("validity");
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("system_properties");
                    if (jSONObjectOptJSONObject2 != null) {
                        str2 = "description";
                        str4 = "name";
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("ro.product.device");
                        if (jSONArrayOptJSONArray2 != null) {
                            obj = "";
                            int length2 = jSONArrayOptJSONArray2.length();
                            c3015h = wmTranslator;
                            int i13 = 0;
                            while (i13 < length2) {
                                int i14 = length2;
                                ArrayList arrayList2 = dVar.b;
                                String str7 = str5;
                                String strOptString4 = jSONArrayOptJSONArray2.optString(i13);
                                l.e(strOptString4, "deviceArray.optString(i)");
                                String lowerCase2 = strOptString4.toLowerCase(Locale.ROOT);
                                l.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                arrayList2.add(lowerCase2);
                                i13++;
                                length2 = i14;
                                str5 = str7;
                                jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                            }
                        } else {
                            c3015h = wmTranslator;
                            obj = "";
                        }
                        str3 = str5;
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject2.optJSONArray("exclude_ro.product.device");
                        if (jSONArrayOptJSONArray3 != null) {
                            int length3 = jSONArrayOptJSONArray3.length();
                            int i15 = 0;
                            while (i15 < length3) {
                                int i16 = length3;
                                String strOptString5 = jSONArrayOptJSONArray3.optString(i15);
                                JSONArray jSONArray3 = jSONArrayOptJSONArray3;
                                l.e(strOptString5, "exDeviceArray.optString(i)");
                                String lowerCase3 = strOptString5.toLowerCase(Locale.ROOT);
                                l.e(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                dVar.f30051c.add(lowerCase3);
                                i15++;
                                length3 = i16;
                                jSONArrayOptJSONArray3 = jSONArray3;
                            }
                        }
                        String strOptString6 = jSONObjectOptJSONObject2.optString("ro.boot.product.theme_customize");
                        l.e(strOptString6, "systemProperties.optStri…KEY_INCLUDE_DEVICE_THEME)");
                        dVar.f30052f = strOptString6;
                        JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject2.optJSONArray("exclude_ro.boot.product.theme_customize");
                        vVar = vVar2;
                        if (jSONArrayOptJSONArray4 != null) {
                            int length4 = jSONArrayOptJSONArray4.length();
                            jSONObject = jSONObject2;
                            int i17 = 0;
                            while (i17 < length4) {
                                int i18 = length4;
                                ArrayList arrayList3 = dVar.f30053g;
                                long j11 = jNanoTime;
                                String strOptString7 = jSONArrayOptJSONArray4.optString(i17);
                                l.e(strOptString7, "excludeThemesArray.optString(i)");
                                String lowerCase4 = strOptString7.toLowerCase(Locale.ROOT);
                                l.e(lowerCase4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                arrayList3.add(lowerCase4);
                                i17++;
                                length4 = i18;
                                jNanoTime = j11;
                            }
                        } else {
                            jSONObject = jSONObject2;
                        }
                        j10 = jNanoTime;
                        Set setV = k.V(new String[]{"ro.product.device", "exclude_ro.product.device", "ro.boot.product.theme_customize", "exclude_ro.boot.product.theme_customize"});
                        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                        l.e(itKeys, "systemProperties.keys()");
                        e eVarF = w.F(q.x(itKeys), new xc.c(setV));
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        e.a aVar = new e.a(eVarF);
                        while (aVar.hasNext()) {
                            Object next = aVar.next();
                            Object obj2 = jSONObjectOptJSONObject2.get((String) next);
                            if (obj2 == null) {
                                obj2 = obj;
                            }
                            linkedHashMap.put(next, obj2);
                        }
                        Map<String, Object> mapB = H.b(linkedHashMap);
                        dVar.f30056j = mapB;
                        Ag.a.l("WmMetaLimitation", "parseConfig: extraSystemProperties = " + mapB);
                    } else {
                        c3015h = wmTranslator;
                        obj = "";
                        vVar = vVar2;
                        jSONObject = jSONObject2;
                        j10 = jNanoTime;
                        str2 = "description";
                        str3 = TtmlNode.ATTR_ID;
                        str4 = "name";
                    }
                    JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject.optJSONArray(Constants$Properties.RO_MIUI_BUILD_REGION);
                    if (jSONArrayOptJSONArray5 != null) {
                        int length5 = jSONArrayOptJSONArray5.length();
                        for (int i19 = 0; i19 < length5; i19++) {
                            ArrayList arrayList4 = dVar.d;
                            String strOptString8 = jSONArrayOptJSONArray5.optString(i19);
                            l.e(strOptString8, "buildRegionArray.optString(i)");
                            String lowerCase5 = strOptString8.toLowerCase(Locale.ROOT);
                            l.e(lowerCase5, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            arrayList4.add(lowerCase5);
                        }
                    }
                    JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject.optJSONArray("exclude_ro.miui.build.region");
                    if (jSONArrayOptJSONArray6 != null) {
                        int length6 = jSONArrayOptJSONArray6.length();
                        for (int i20 = 0; i20 < length6; i20++) {
                            ArrayList arrayList5 = dVar.e;
                            String strOptString9 = jSONArrayOptJSONArray6.optString(i20);
                            l.e(strOptString9, "excludeBuildRegionArray.optString(i)");
                            String lowerCase6 = strOptString9.toLowerCase(Locale.ROOT);
                            l.e(lowerCase6, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            arrayList5.add(lowerCase6);
                        }
                    }
                    JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject.optJSONArray("device_type");
                    if (jSONArrayOptJSONArray7 != null) {
                        int length7 = jSONArrayOptJSONArray7.length();
                        for (int i21 = 0; i21 < length7; i21++) {
                            ArrayList arrayList6 = dVar.f30054h;
                            String strOptString10 = jSONArrayOptJSONArray7.optString(i21);
                            l.e(strOptString10, "deviceTypeArray.optString(i)");
                            String lowerCase7 = strOptString10.toLowerCase(Locale.ROOT);
                            l.e(lowerCase7, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            arrayList6.add(lowerCase7);
                        }
                    }
                    JSONArray jSONArrayOptJSONArray8 = jSONObjectOptJSONObject.optJSONArray("exclude_device_type");
                    if (jSONArrayOptJSONArray8 != null) {
                        int length8 = jSONArrayOptJSONArray8.length();
                        for (int i22 = 0; i22 < length8; i22++) {
                            ArrayList arrayList7 = dVar.f30055i;
                            String strOptString11 = jSONArrayOptJSONArray8.optString(i22);
                            l.e(strOptString11, "excludeDeviceTypeArray.optString(i)");
                            String lowerCase8 = strOptString11.toLowerCase(Locale.ROOT);
                            l.e(lowerCase8, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            arrayList7.add(lowerCase8);
                        }
                    }
                    dVar.f30057k = jSONObjectOptJSONObject.optJSONArray("name_length_limitation");
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("custom_not_support");
                    if (jSONObjectOptJSONObject3 != null) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
                        while (itKeys2.hasNext()) {
                            String k10 = itKeys2.next();
                            JSONArray jSONArrayOptJSONArray9 = jSONObjectOptJSONObject3.optJSONArray(k10);
                            if (jSONArrayOptJSONArray9 != null) {
                                ArrayList arrayList8 = new ArrayList();
                                int length9 = jSONArrayOptJSONArray9.length();
                                for (int i23 = 0; i23 < length9; i23++) {
                                    String value = jSONArrayOptJSONArray9.getString(i23);
                                    l.e(value, "value");
                                    arrayList8.add(value);
                                }
                                LinkedHashMap linkedHashMap2 = dVar.f30058l;
                                l.e(k10, "k");
                                linkedHashMap2.put(k10, arrayList8);
                            }
                        }
                    }
                }
                c3634a.f30043i = jSONObject3.optDouble("priority", 100.0d);
                c3634a.f30042h = jSONObject3.optBoolean("show_in_menu", false);
                JSONArray jSONArrayOptJSONArray10 = jSONObject3.optJSONArray("exclude_cases");
                if (jSONArrayOptJSONArray10 != null) {
                    int length10 = jSONArrayOptJSONArray10.length();
                    for (int i24 = 0; i24 < length10; i24++) {
                        ArrayList arrayList9 = c3634a.f30044j;
                        String string5 = jSONArrayOptJSONArray10.getString(i24);
                        l.e(string5, "excludes.getString(i)");
                        String lowerCase9 = string5.toLowerCase(Locale.ROOT);
                        l.e(lowerCase9, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        arrayList9.add(lowerCase9);
                    }
                }
                JSONArray jSONArrayOptJSONArray11 = jSONObject3.optJSONArray("include_cases");
                if (jSONArrayOptJSONArray11 != null) {
                    int length11 = jSONArrayOptJSONArray11.length();
                    for (int i25 = 0; i25 < length11; i25++) {
                        ArrayList arrayList10 = c3634a.f30045k;
                        String string6 = jSONArrayOptJSONArray11.getString(i25);
                        l.e(string6, "includes.getString(i)");
                        String lowerCase10 = string6.toLowerCase(Locale.ROOT);
                        l.e(lowerCase10, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        arrayList10.add(lowerCase10);
                    }
                }
                String strOptString12 = jSONObject3.optString("position", "out");
                l.e(strOptString12, "jsonObject.optString(WmKey.KEY_POSITION, \"out\")");
                c3634a.f30047m = strOptString12;
                Ag.a.l("WatermarkMeta", "parseConfig: " + c3634a.f30043i);
                Ag.a.l("WatermarkMeta", "parseConfig: time = " + (((float) (System.nanoTime() - j10)) / 1000000.0f) + " ms");
                JSONObject jSONObject4 = jSONObject;
                JSONArray jSONArray4 = jSONObject4.getJSONArray("layout_group");
                String next2 = jSONArray4.getJSONObject(0).keys().next();
                l.e(next2, "layoutArray.getJSONObject(0).keys().next()");
                v vVar3 = vVar;
                vVar3.e = next2;
                int length12 = jSONArray4.length();
                int i26 = 0;
                while (i26 < length12) {
                    xc.b bVar2 = new xc.b();
                    JSONObject jSONObject5 = jSONArray4.getJSONObject(i26);
                    String keyLayout = jSONObject5.keys().next();
                    l.e(keyLayout, "keyLayout");
                    JSONArray jSONArray5 = jSONObject5.getJSONArray(keyLayout);
                    int length13 = jSONArray5.length();
                    int i27 = 0;
                    while (i27 < length13) {
                        JSONObject jSONObject6 = jSONArray5.getJSONObject(i27);
                        String str8 = str3;
                        String string7 = jSONObject6.getString(str8);
                        Ag.a.l("WmLayoutConfig", "keyLayout:" + keyLayout + " id = " + string7);
                        String string8 = jSONObject6.getString("type");
                        JSONArray jSONArray6 = jSONArray4;
                        if (l.a(string8, "Layout")) {
                            C3778g c3778g = new C3778g();
                            C3015H c3015h3 = c3015h;
                            c3778g.d(jSONObject6, c3015h3);
                            bVar2.f30048a = c3778g;
                            i10 = length12;
                            c3015h2 = c3015h3;
                            jSONArray = jSONArray5;
                        } else {
                            c3015h2 = c3015h;
                            i10 = length12;
                            jSONArray = jSONArray5;
                            Ag.a.n("WmLayoutConfig", N2.h("id:", string7, " type: ", string8, " is not supported"), null);
                        }
                        i27++;
                        length12 = i10;
                        jSONArray5 = jSONArray;
                        c3015h = c3015h2;
                        jSONArray4 = jSONArray6;
                        str3 = str8;
                    }
                    String str9 = str3;
                    JSONArray jSONArray7 = jSONArray4;
                    vVar3.d.put(keyLayout, bVar2);
                    i26++;
                    length12 = length12;
                    c3015h = c3015h;
                    jSONArray4 = jSONArray7;
                    str3 = str9;
                }
                C3015H c3015h4 = c3015h;
                JSONObject jSONObject7 = jSONObject4.getJSONObject("wmRes");
                l.e(jSONObject7, "it.getJSONObject(WmKey.KEY_RESOURCES)");
                xc.e eVar = vVar3.b;
                eVar.getClass();
                JSONArray jSONArrayOptJSONArray12 = jSONObject7.optJSONArray("greeting");
                G g2 = eVar.e;
                g2.getClass();
                if (jSONArrayOptJSONArray12 != null) {
                    int length14 = jSONArrayOptJSONArray12.length();
                    for (int i28 = 0; i28 < length14; i28++) {
                        ((ArrayList) g2.b).add(jSONArrayOptJSONArray12.optString(i28, obj));
                    }
                }
                JSONArray jSONArrayOptJSONArray13 = jSONObject7.optJSONArray("dynamic_img");
                C3720b c3720b = eVar.f30059a;
                c3720b.getClass();
                String str10 = "jsonObject";
                if (jSONArrayOptJSONArray13 != null) {
                    int length15 = jSONArrayOptJSONArray13.length();
                    int i29 = 0;
                    while (i29 < length15) {
                        JSONObject jSONObject8 = jSONArrayOptJSONArray13.getJSONObject(i29);
                        ArrayList<C3720b.a> arrayList11 = c3720b.f30392a;
                        l.e(jSONObject8, str10);
                        C3720b.a aVar2 = new C3720b.a();
                        String string9 = jSONObject8.getString(al.f19770I);
                        l.e(string9, "jsonObject.getString(WmKey.KEY_DYNAMIC_PATH)");
                        aVar2.f30393a = string9;
                        JSONArray jSONArray8 = jSONObject8.getJSONArray("grid_size");
                        l.e(jSONArray8, "jsonObject.getJSONArray(…y.KEY_DYNAMIC_LAYER_GRID)");
                        JSONArray jSONArray9 = jSONArrayOptJSONArray13;
                        aVar2.b = new Size(jSONArray8.getInt(0), jSONArray8.getInt(1));
                        JSONArray jSONArray10 = jSONObject8.getJSONArray("display_rect");
                        l.e(jSONArray10, "jsonObject.getJSONArray(…KEY_DYNAMIC_DISPLAY_RECT)");
                        v vVar4 = vVar3;
                        aVar2.f30394c = new RectF((float) jSONArray10.getDouble(0), (float) jSONArray10.getDouble(1), (float) jSONArray10.getDouble(2), (float) jSONArray10.getDouble(3));
                        String strOptString13 = jSONObject8.optString("layer_type");
                        l.e(strOptString13, "jsonObject.optString(WmKey.KEY_DYNAMIC_LAYER_TYPE)");
                        aVar2.d = strOptString13;
                        arrayList11.add(aVar2);
                        i29++;
                        jSONArrayOptJSONArray13 = jSONArray9;
                        c3720b = c3720b;
                        str10 = str10;
                        vVar3 = vVar4;
                    }
                }
                v vVar5 = vVar3;
                String str11 = str10;
                JSONObject jSONObject9 = jSONObject7.getJSONObject("fonts");
                l.e(jSONObject9, "resJson.getJSONObject(WmKey.KEY_FONTS)");
                C3721c c3721c = eVar.f30060c;
                c3721c.getClass();
                Iterator<String> itKeys3 = jSONObject9.keys();
                String str12 = "jsonObject.keys()";
                l.e(itKeys3, "jsonObject.keys()");
                while (itKeys3.hasNext()) {
                    String fontKey = itKeys3.next();
                    JSONObject jSONObject10 = jSONObject9.getJSONObject(fontKey);
                    C3599a.C0437a c0437a = new C3599a.C0437a();
                    c0437a.b = "";
                    c0437a.f29912c = "";
                    c0437a.d = "";
                    c0437a.e = "";
                    c0437a.f29914g = Xe.w.f10168a;
                    c0437a.f29911a = jSONObject10.optDouble("size", 0.0d);
                    String strOptString14 = jSONObject10.optString("color", "#FF000000");
                    l.e(strOptString14, "fontObject.optString(WmK…_FONT_COLOR, \"#FF000000\")");
                    c0437a.b = strOptString14;
                    String strOptString15 = jSONObject10.optString("typeface", "default");
                    l.e(strOptString15, "fontObject.optString(WmK…FONT_TYPEFACE, \"default\")");
                    c0437a.f29912c = strOptString15;
                    String strOptString16 = jSONObject10.optString("variation", "'wght' 400");
                    l.e(strOptString16, "fontObject.optString(WmK…_VARIATION, \"'wght' 400\")");
                    c0437a.d = strOptString16;
                    String strOptString17 = jSONObject10.optString(TtmlNode.ATTR_TTS_TEXT_ALIGN, TtmlNode.LEFT);
                    l.e(strOptString17, "fontObject.optString(WmK…_FONT_TEXT_ALIGN, \"left\")");
                    c0437a.e = strOptString17;
                    c0437a.f29913f = jSONObject10.optDouble("letterSpacing", 0.0d);
                    JSONArray jSONArrayOptJSONArray14 = jSONObject10.optJSONArray("shadow");
                    if (jSONArrayOptJSONArray14 != null) {
                        C3246d c3246dV = C3247e.v(0, jSONArrayOptJSONArray14.length());
                        A10 = new ArrayList(m.y(c3246dV, 10));
                        Iterator<Integer> it = c3246dV.iterator();
                        while (((C3245c) it).f27966c) {
                            A10.add(jSONArrayOptJSONArray14.getString(((C) it).nextInt()));
                        }
                    } else {
                        A10 = m.A("0f", "0f", "0f", "#00000000");
                    }
                    c0437a.f29914g = A10;
                    LinkedHashMap linkedHashMap3 = c3721c.f30395a;
                    l.e(fontKey, "fontKey");
                    linkedHashMap3.put(fontKey, new C3599a(c0437a.f29911a, c0437a.b, c0437a.f29912c, c0437a.d, c0437a.e, c0437a.f29913f, c0437a.f29914g));
                    jSONObject9 = jSONObject9;
                    c3721c = c3721c;
                    itKeys3 = itKeys3;
                    str12 = str12;
                }
                String str13 = str12;
                JSONArray jSONArrayOptJSONArray15 = jSONObject7.optJSONArray("background");
                if (jSONArrayOptJSONArray15 != null) {
                    C3719a c3719a = eVar.b;
                    c3719a.getClass();
                    int length16 = jSONArrayOptJSONArray15.length();
                    int i30 = 0;
                    while (i30 < length16) {
                        JSONObject jSONObject11 = jSONArrayOptJSONArray15.getJSONObject(i30);
                        ArrayList<C3719a.C0452a> arrayList12 = c3719a.b;
                        String str14 = str11;
                        l.e(jSONObject11, str14);
                        boolean z4 = c3719a.f30385a;
                        String str15 = str4;
                        String strOptString18 = jSONObject11.optString(str15);
                        String str16 = str2;
                        String strA = c3015h4.a(jSONObject11.optString(str16));
                        String iconStr = jSONObject11.optString("icon");
                        JSONArray jSONArray11 = jSONArrayOptJSONArray15;
                        String valueStr = jSONObject11.optString(str6);
                        String str17 = str6;
                        String valueMiviStr = jSONObject11.optString("value_mivi");
                        C3719a c3719a2 = c3719a;
                        ArrayList arrayList13 = new ArrayList();
                        int i31 = length16;
                        if (jSONObject11.optJSONArray(DownloadService.KEY_FOREGROUND) != null) {
                            JSONArray jSONArray12 = jSONObject11.getJSONArray(DownloadService.KEY_FOREGROUND);
                            str11 = str14;
                            int i32 = 0;
                            for (int length17 = jSONArray12.length(); i32 < length17; length17 = length17) {
                                arrayList13.add(jSONArray12.getString(i32));
                                i32++;
                            }
                        } else {
                            str11 = str14;
                        }
                        l.e(strOptString18, str15);
                        l.e(iconStr, "iconStr");
                        l.e(valueStr, "valueStr");
                        l.e(valueMiviStr, "valueMiviStr");
                        arrayList12.add(new C3719a.C0452a(strOptString18, strA, iconStr, z4, valueStr, valueMiviStr, arrayList13));
                        i30++;
                        jSONArrayOptJSONArray15 = jSONArray11;
                        str6 = str17;
                        c3719a = c3719a2;
                        length16 = i31;
                        str4 = str15;
                        str2 = str16;
                    }
                }
                String str18 = str2;
                JSONObject jSONObjectOptJSONObject4 = jSONObject7.optJSONObject("orientation");
                if (jSONObjectOptJSONObject4 != null) {
                    C3722d c3722d = eVar.d;
                    c3722d.getClass();
                    Iterator<String> itKeys4 = jSONObjectOptJSONObject4.keys();
                    l.e(itKeys4, str13);
                    while (itKeys4.hasNext()) {
                        String key = itKeys4.next();
                        JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4.optJSONObject(key);
                        if (jSONObjectOptJSONObject5 != null) {
                            C3722d.a.C0454a c0454a = new C3722d.a.C0454a();
                            if (key != null) {
                                int iHashCode = key.hashCode();
                                if (iHashCode != 35532037) {
                                    if (iHashCode != 259019131) {
                                        if (iHashCode == 968632819 && key.equals("orientation_horizontal")) {
                                            ArrayList<String> arrayListA = C3722d.a("tab", jSONObjectOptJSONObject5);
                                            if (arrayListA != null) {
                                                c0454a.f30399a = arrayListA;
                                            }
                                        }
                                    } else if (key.equals("orientation_border")) {
                                        ArrayList<String> arrayListA2 = C3722d.a("tab", jSONObjectOptJSONObject5);
                                        if (arrayListA2 != null) {
                                            c0454a.f30399a = arrayListA2;
                                        }
                                        ArrayList<String> arrayListA3 = C3722d.a("icon_dark", jSONObjectOptJSONObject5);
                                        if (arrayListA3 != null) {
                                            c0454a.b = arrayListA3;
                                        }
                                        ArrayList<String> arrayListA4 = C3722d.a("icon_light", jSONObjectOptJSONObject5);
                                        if (arrayListA4 != null) {
                                            c0454a.f30400c = arrayListA4;
                                        }
                                        JSONArray jSONArrayOptJSONArray16 = jSONObjectOptJSONObject5.optJSONArray(str18);
                                        if (jSONArrayOptJSONArray16 != null) {
                                            ArrayList<String> arrayList14 = new ArrayList<>();
                                            int length18 = jSONArrayOptJSONArray16.length();
                                            for (int i33 = 0; i33 < length18; i33++) {
                                                String strOptString19 = jSONArrayOptJSONArray16.optString(i33);
                                                if (strOptString19 != null) {
                                                    if (strOptString19.length() <= 0) {
                                                        strOptString19 = null;
                                                    }
                                                    if (strOptString19 != null) {
                                                        arrayList14.add(c3015h4.a(strOptString19));
                                                    }
                                                }
                                            }
                                            if (arrayList14.isEmpty()) {
                                                arrayList14 = null;
                                            }
                                            if (arrayList14 != null) {
                                                c0454a.d = arrayList14;
                                            }
                                        }
                                    }
                                } else if (key.equals("orientation_vertical")) {
                                }
                            }
                            LinkedHashMap linkedHashMap4 = c3722d.f30396a;
                            l.e(key, "key");
                            linkedHashMap4.put(key, new C3722d.a(c0454a.f30399a, c0454a.b, c0454a.f30400c, c0454a.d));
                        }
                    }
                }
                if (s.f9920a == null) {
                    Ag.a.n(str, "configJson is null", null);
                }
                Ag.a.l("WatermarkItem", "initconfig cost: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                return vVar5;
            } catch (FileNotFoundException e) {
                Ag.a.A("file not exist: ".concat(jsonPath), e);
                throw e;
            } catch (Exception e2) {
                Ag.a.n("JsonLoader", "load fail", e2);
                throw e2;
            }
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.cam.watermark.b$b, reason: collision with other inner class name */
    public static final class C0264b extends Lambda implements InterfaceC2906a<String> {
        public C0264b() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final String invoke() {
            return b.this.f18246a.resolve("config.json").toString();
        }
    }

    public static final class c extends Lambda implements InterfaceC2906a<C3015H> {
        public c() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final C3015H invoke() {
            return new C3015H(b.this.f18246a.resolve("i18n.json").toString());
        }
    }

    public b(Path path, boolean z4) {
        JSONObject jSONObject;
        this.f18246a = path;
        this.b = z4;
        I i10 = new I();
        this.f18248f = i10;
        this.f18249g = Ag.a.w(new c());
        File file = new File(path.toString());
        if (file.exists() && file.isDirectory()) {
            File file2 = new File(file, "userData/current");
            if (!file2.exists()) {
                file2.mkdir();
            }
        }
        Path pathResolve = path.resolve("userData/current");
        l.e(pathResolve, "folderPath.resolve(WmValue.CURRENT_DIR)");
        i10.b = z();
        String string = pathResolve.resolve("userConfig.json").toString();
        i10.f26709c = string;
        Ae.b bVar = new Ae.b();
        if (string == null) {
            l.n("configPath");
            throw null;
        }
        synchronized (bVar) {
            try {
                try {
                    File file3 = new File(string);
                    if (!file3.getParentFile().exists()) {
                        file3.getParentFile().mkdirs();
                    }
                    if (file3.exists()) {
                        String strM = C2712j.M(file3, Cg.a.b);
                        if (p.Y(strM)) {
                            Ag.a.A("File is empty: ".concat(string), null);
                            jSONObject = new JSONObject();
                        } else {
                            jSONObject = new JSONObject(strM);
                        }
                    } else {
                        file3.createNewFile();
                        String msg = "File created: ".concat(string);
                        l.f(msg, "msg");
                        Log.i("CCW_".concat("JsonLoader"), msg, (Throwable) null);
                        jSONObject = new JSONObject();
                    }
                } catch (Exception e) {
                    Ag.a.n("JsonLoader", "loadUserConfigFromFile fail", e);
                    jSONObject = new JSONObject();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        i10.f26708a = jSONObject;
        String str = i10.b;
        if (str == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveWatermark: ".concat(str));
        String str2 = i10.b;
        if (str2 == null) {
            l.n("watermarkId");
            throw null;
        }
        i10.s(str2, "watermark_id");
        String str3 = i10.f26709c;
        if (str3 == null) {
            l.n("configPath");
            throw null;
        }
        String str4 = i10.b;
        if (str4 == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "init config, path:" + str3 + ", watermarkId:" + str4);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: A */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: B */
    /* JADX WARN: Multi-variable type inference failed */
    public static void K(b bVar, String str, String str2, String str3, boolean z4) {
        StringBuilder sbG = P.g("setCustomIconById id:", str, " type:", str2, " p:");
        X.o(sbG, str3, " pt:", "direct", " fg:");
        sbG.append(0);
        Ag.a.l("WatermarkItem", sbG.toString());
        int iHashCode = str.hashCode();
        I i10 = bVar.f18248f;
        if (iHashCode != -353856028) {
            if (iHashCode != 64944115) {
                if (iHashCode == 1633379365 && str.equals("g_force_icon")) {
                    i10.getClass();
                    Ag.a.l("WmUserConfig", "saveGForceIcon: " + str3);
                    i10.s(str3, "custom_gforce");
                }
            } else if (str.equals("avatar_force_icon")) {
                i10.getClass();
                Ag.a.l("WmUserConfig", "saveAvatarIcon: " + str3);
                i10.s(str3, "custom_avatar");
            }
        } else if (str.equals("weather_icon")) {
            i10.getClass();
            Ag.a.l("WmUserConfig", "saveWeatherIcon: " + str3);
            i10.s(str3, "weather");
        }
        if (str3 == null || p.Y(str3)) {
            bVar.l().a(str, str2, false);
            return;
        }
        bVar.l().a(str, str2, true);
        String strQuote = Pattern.quote("userData/current");
        l.e(strQuote, "quote(...)");
        String pattern = "^" + Cg.m.N(strQuote, "/", "/") + "/([^/]+)/([^/]+\\.webp)$";
        l.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        l.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(str3);
        l.e(matcher, "matcher(...)");
        String string = null;
        Cg.e eVar = !matcher.matches() ? null : new Cg.e(matcher, str3);
        j jVar = eVar != null ? new j((String) ((e.a) eVar.a()).get(1), (String) ((e.a) eVar.a()).get(2)) : null;
        if (jVar != null) {
            String str4 = (String) jVar.f9910a;
            String str5 = (String) jVar.b;
            Path path = Paths.get("userData/current", str4);
            Path path2 = Paths.get("userData/resource", str4);
            Path path3 = bVar.f18246a;
            File file = new File(path3.resolve(path2).toString(), str5);
            if (!z4 && file.exists()) {
                n9.p.a(path3.resolve(path).toString());
                n9.p.e(path3.resolve(path2).toString(), path3.resolve(path).toString(), str5);
            }
        }
        if ("direct".equals("direct")) {
            string = N.g("pathType=", "direct", ";path=", str3);
        } else if ("direct".equals(SmartAction.Feature.SELECT)) {
            StringBuilder sbG2 = P.g("pathType=", "direct", ";path=", str3, ";foreground=");
            sbG2.append(0);
            string = sbG2.toString();
        }
        if (string != null) {
            v vVarL = bVar.l();
            vVarL.getClass();
            for (Ac.a aVar : vVarL.h(str, str2)) {
                if (aVar instanceof C3777f) {
                    if (string.length() == 0) {
                        ((C3777f) aVar).j();
                    } else {
                        C3777f c3777f = (C3777f) aVar;
                        c3777f.getClass();
                        c3777f.f30688l = string;
                    }
                }
            }
        }
    }

    public static Bitmap c(b bVar, Context context, Bitmap srcBitmap, EnumC3506b enumC3506b, int i10, int i11) {
        int i12 = (i11 & 8) != 0 ? 0 : i10;
        bVar.getClass();
        l.f(context, "context");
        l.f(srcBitmap, "srcBitmap");
        if (srcBitmap.getWidth() <= 0 || srcBitmap.getHeight() <= 0) {
            throw new IllegalArgumentException("invalid bitmap size");
        }
        long jNanoTime = System.nanoTime();
        try {
            Bitmap bitmapB = new com.xiaomi.cam.watermark.c().b(context, srcBitmap, enumC3506b, i12, bVar.l(), bVar.f18246a.toString(), false, null);
            Ag.a.l("WatermarkItem", bVar.l().f28812c.b() + " createWaterBitmap process cost: " + ((System.nanoTime() - jNanoTime) / ((long) 1000000)) + "ms");
            return bitmapB;
        } catch (Exception e) {
            Ag.a.l("WatermarkItem", "createWaterBitmap error: " + e.getMessage());
            return srcBitmap;
        }
    }

    public final boolean A() {
        ArrayList arrayListK = l().k();
        if (arrayListK.isEmpty()) {
            return false;
        }
        Iterator it = arrayListK.iterator();
        while (it.hasNext()) {
            if (((Ac.a) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    public final boolean B() {
        ArrayList arrayListN = l().n();
        if (arrayListN.isEmpty()) {
            return false;
        }
        Iterator it = arrayListN.iterator();
        while (it.hasNext()) {
            if (((Ac.a) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    public final boolean C(String str) {
        v vVarL = l();
        vVarL.getClass();
        ArrayList<Ac.a> arrayListO = vVarL.o();
        if (arrayListO.isEmpty()) {
            return false;
        }
        for (Ac.a aVar : arrayListO) {
            if (aVar.getId().equals("mix_text_".concat(str)) && aVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final boolean D() {
        ArrayList arrayListP = l().p();
        if (arrayListP.isEmpty()) {
            return false;
        }
        Iterator it = arrayListP.iterator();
        while (it.hasNext()) {
            if (((Ac.a) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    public final boolean E() {
        v vVarL = l();
        vVarL.getClass();
        ArrayList<Ac.a> arrayList = new ArrayList<>();
        xc.b bVar = (xc.b) vVarL.d.get(vVarL.e);
        if (bVar != null) {
            bVar.a(arrayList, C3415a.f28783c);
        }
        Iterator<Ac.a> it = arrayList.iterator();
        while (it.hasNext()) {
            Ag.a.l("WaterMarkConfig", "enable view is:".concat(it.next().getId()));
        }
        return arrayList.size() > 1;
    }

    public final boolean F() {
        ArrayList arrayListT = l().t();
        if (arrayListT.isEmpty()) {
            return false;
        }
        Iterator it = arrayListT.iterator();
        while (it.hasNext()) {
            if (((Ac.a) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    public final String G() {
        C3015H c3015hX = x();
        String str = l().f28812c.d;
        if (str != null) {
            return c3015hX.a(str);
        }
        l.n("wmName");
        throw null;
    }

    public final void H() {
        if (this.b) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            I();
            StringBuilder sb2 = new StringBuilder("sendDataToMivi: from path >: ");
            Path path = this.f18246a;
            sb2.append(path);
            Ag.a.l("WatermarkItem", sb2.toString());
            if (n9.p.f26723a) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Log.d("FileUtil", "sendDataToMivi: from path >: " + path, new Object[0]);
                Path path2 = FileSystems.getDefault().getPath("/data/vendor/camera", new String[0]);
                if (Ra.a.b(path2.getParent().toString(), path2.getFileName().toString())) {
                    Path watermarksPath = path2.resolve("watermarks");
                    l.e(watermarksPath, "watermarksPath");
                    n9.p.f(watermarksPath);
                    Path wmGroupPath = watermarksPath.resolve(path.getParent().getFileName());
                    l.e(wmGroupPath, "wmGroupPath");
                    n9.p.f(wmGroupPath);
                    Path wmDirName = wmGroupPath.resolve(path.getFileName());
                    l.e(wmDirName, "wmDirName");
                    n9.p.f(wmDirName);
                    n9.p.c(path, wmDirName);
                    Log.d("FileUtil", A.d(System.currentTimeMillis() - jCurrentTimeMillis2, "sendDataToMivi cost: ", " ms"), new Object[0]);
                } else {
                    Log.e("FileUtil", "sendDataToMivi: vendor path not exist", new Object[0]);
                }
            }
            Ag.a.l("WatermarkItem", "sendDataToMivi: cost >: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I() throws JSONException {
        String str;
        boolean z4 = this.b;
        if (z4) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Path path = this.f18246a;
            if (z4) {
                v vVarL = l();
                vVarL.getClass();
                LinkedHashMap linkedHashMap = vVarL.f28814g;
                C3634a c3634a = vVarL.f28812c;
                AtomicInteger atomicInteger = (AtomicInteger) linkedHashMap.get(c3634a.b());
                if (atomicInteger == null) {
                    atomicInteger = new AtomicInteger(0);
                }
                if (atomicInteger.incrementAndGet() > vVarL.f28815h) {
                    atomicInteger.set(1);
                }
                linkedHashMap.put(c3634a.b(), atomicInteger);
                String strF = vVarL.f();
                Path pathResolve = path.resolve(strF);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("version", vVarL.f28811a);
                JSONObject jSONObject2 = new JSONObject();
                String str2 = c3634a.d;
                if (str2 == null) {
                    l.n("wmName");
                    throw null;
                }
                jSONObject2.put("name", str2);
                jSONObject2.put(TtmlNode.ATTR_ID, c3634a.b());
                jSONObject2.put("description", c3634a.a());
                jSONObject.put(TtmlNode.TAG_METADATA, jSONObject2);
                JSONArray jSONArray = new JSONArray();
                xc.b bVar = (xc.b) vVarL.d.get(vVarL.e);
                if (bVar != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    JSONArray jSONArray2 = new JSONArray();
                    bVar.c().i(jSONArray2);
                    jSONObject3.put(TtmlNode.TAG_LAYOUT, jSONArray2);
                    jSONArray.put(jSONObject3);
                }
                jSONObject.put("layout_group", jSONArray);
                xc.e eVar = vVarL.b;
                eVar.getClass();
                JSONObject jSONObject4 = new JSONObject();
                C3721c c3721c = eVar.f30060c;
                c3721c.getClass();
                JSONObject jSONObject5 = new JSONObject();
                Iterator it = c3721c.f30395a.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str3 = (String) entry.getKey();
                    C3599a c3599a = (C3599a) entry.getValue();
                    JSONObject jSONObject6 = new JSONObject();
                    String str4 = strF;
                    Iterator it2 = it;
                    jSONObject6.put("size", c3599a.f29907a);
                    jSONObject6.put("color", c3599a.b);
                    jSONObject6.put("typeface", c3599a.f29908c);
                    jSONObject6.put("variation", c3599a.d);
                    jSONObject6.put(TtmlNode.ATTR_TTS_TEXT_ALIGN, c3599a.e);
                    jSONObject6.put("letterSpacing", c3599a.f29909f);
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator<T> it3 = c3599a.f29910g.iterator();
                    while (it3.hasNext()) {
                        jSONArray3.put((String) it3.next());
                    }
                    jSONObject6.put("shadow", jSONArray3);
                    jSONObject5.put(str3, jSONObject6);
                    strF = str4;
                    it = it2;
                }
                String str5 = strF;
                jSONObject4.put("fonts", jSONObject5);
                C3719a c3719a = eVar.b;
                c3719a.getClass();
                JSONArray jSONArray4 = new JSONArray();
                for (C3719a.C0452a c0452a : c3719a.b) {
                    c0452a.getClass();
                    JSONObject jSONObject7 = new JSONObject();
                    String str6 = c0452a.f30386a;
                    jSONObject7.put("name", str6);
                    jSONObject7.put("description", c0452a.b);
                    String str7 = c0452a.e;
                    if (Cg.m.P(str7, "@algo=gradient_color", false)) {
                        jSONObject7.put("value", "@img=" + str6 + FUMediaConstants.IMAGE_FORMAT_PNG);
                    } else if (c0452a.d) {
                        String str8 = c0452a.f30388f;
                        if (str8.length() > 0) {
                            jSONObject7.put("value", str8);
                        } else {
                            jSONObject7.put("value", str7);
                        }
                    }
                    JSONArray jSONArray5 = new JSONArray();
                    Iterator<String> it4 = c0452a.f30389g.iterator();
                    while (it4.hasNext()) {
                        jSONArray5.put(it4.next());
                    }
                    jSONObject7.put(DownloadService.KEY_FOREGROUND, jSONArray5);
                    jSONArray4.put(jSONObject7);
                }
                jSONObject4.put("background", jSONArray4);
                jSONObject.put("wmRes", jSONObject4);
                String content = jSONObject.toString(2);
                Ag.a.l("WaterMarkConfig", "saveLayout: " + pathResolve);
                String filePath = pathResolve.toString();
                l.e(content, "content");
                l.f(filePath, "filePath");
                try {
                    C2712j.Q(new File(filePath), content, Cg.a.b);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                str = str5;
            } else {
                str = "";
            }
            Ag.a.l("WatermarkItem", "sendJsonToMivi: from path >: " + path);
            if (n9.p.f26723a) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Log.d("FileUtil", "sendJsonToMivi: from path >: " + path, new Object[0]);
                Path path2 = FileSystems.getDefault().getPath("/data/vendor/camera", new String[0]);
                if (Ra.a.b(path2.getParent().toString(), path2.getFileName().toString())) {
                    Path watermarksPath = path2.resolve("watermarks");
                    l.e(watermarksPath, "watermarksPath");
                    n9.p.f(watermarksPath);
                    Path wmGroupPath = watermarksPath.resolve(path.getParent().getFileName());
                    l.e(wmGroupPath, "wmGroupPath");
                    n9.p.f(wmGroupPath);
                    Path wmDirName = wmGroupPath.resolve(path.getFileName());
                    l.e(wmDirName, "wmDirName");
                    n9.p.f(wmDirName);
                    Path path3 = Paths.get(path.toString(), (String[]) Arrays.copyOf(new String[]{str}, 1));
                    l.e(path3, "get(base, *subpaths)");
                    Path path4 = Paths.get(wmDirName.toString(), (String[]) Arrays.copyOf(new String[]{str}, 1));
                    l.e(path4, "get(base, *subpaths)");
                    n9.p.d(path3, path4);
                    Log.d("FileUtil", A.d(System.currentTimeMillis() - jCurrentTimeMillis2, "sendJsonToMivi cost: ", " ms"), new Object[0]);
                } else {
                    Log.e("FileUtil", "sendJsonToMivi: vendor path not exist", new Object[0]);
                }
            }
            Ag.a.l("WatermarkItem", "sendJsonToMivi: cost >: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    public final void J(String str, boolean z4) {
        I i10 = this.f18248f;
        String str2 = i10.b;
        if (str2 == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveCustomIcon: " + str2 + " " + str);
        i10.s(str, "custom_icon");
        if (str == null || str.length() == 0) {
            l().u(null);
            return;
        }
        boolean zQ = p.Q(str, "userData/current/icon", false);
        Path path = this.f18246a;
        if (zQ) {
            File file = new File(path.resolve("userData/resource/icon").toString(), (String) u.c0(p.g0(str, new char[]{'/'})));
            if (!z4 && file.exists()) {
                n9.p.a(path.resolve("userData/current/icon").toString());
                n9.p.e(path.resolve("userData/resource/icon").toString(), path.resolve("userData/current/icon").toString(), (String) u.c0(p.g0(str, new char[]{'/'})));
            }
            l().u("pathType=direct;path=".concat(str));
            return;
        }
        l().u(null);
        File file2 = new File(str);
        if (z4 || !file2.exists()) {
            return;
        }
        n9.p.a(path.resolve("userData/current/icon").toString());
        n9.p.b(str, path.resolve("userData/current/icon").toString(), (String) u.c0(p.g0(str, new char[]{'/'})));
    }

    public final void L(String str, boolean z4) {
        I i10 = this.f18248f;
        String str2 = i10.b;
        if (str2 == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveCustomSignature: " + str2 + " " + str);
        i10.s(str, "custom_signature");
        if (str == null || str.length() == 0) {
            l().v(null);
            return;
        }
        boolean zQ = p.Q(str, "userData/current/signature", false);
        Path path = this.f18246a;
        if (zQ) {
            File file = new File(path.resolve("userData/resource/signature").toString(), (String) u.c0(p.g0(str, new char[]{'/'})));
            if (!z4 && file.exists()) {
                n9.p.a(path.resolve("userData/current/signature").toString());
                n9.p.e(path.resolve("userData/resource/signature").toString(), path.resolve("userData/current/signature").toString(), (String) u.c0(p.g0(str, new char[]{'/'})));
            }
            l().v("pathType=direct;path=".concat(str));
            return;
        }
        l().v(null);
        File file2 = new File(str);
        if (z4 || !file2.exists()) {
            return;
        }
        n9.p.a(path.resolve("userData/current/signature").toString());
        n9.p.b(str, path.resolve("userData/current/signature").toString(), (String) u.c0(p.g0(str, new char[]{'/'})));
    }

    public final void M(Context context, String str) {
        l.f(context, "context");
        I i10 = this.f18248f;
        String str2 = i10.b;
        if (str2 == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveCustomText: " + str2 + " " + str);
        i10.s(str, "custom_text");
        if (str == null || p.Y(str)) {
            Iterator it = l().j().iterator();
            while (it.hasNext()) {
                ((Ac.a) it.next()).c(false);
            }
        } else {
            Iterator it2 = l().j().iterator();
            while (it2.hasNext()) {
                ((Ac.a) it2.next()).c(true);
            }
            l().w(context, str);
        }
    }

    public final void N(int i10, String str, float f10, int i11) {
        v vVarL = l();
        vVarL.getClass();
        for (Ac.a aVar : vVarL.k()) {
            if (aVar instanceof C3778g) {
                ArrayList<Ac.a> arrayList = new ArrayList<>();
                ((C3778g) aVar).h(arrayList, C3416b.f28785c);
                for (Ac.a aVar2 : arrayList) {
                    C3774c c3774c = aVar2 instanceof C3774c ? (C3774c) aVar2 : null;
                    if (c3774c != null) {
                        c3774c.i(i10, str, f10, i11);
                    }
                }
            } else if (aVar instanceof C3774c) {
                C3774c c3774c2 = (C3774c) aVar;
                c3774c2.getClass();
                c3774c2.i(i10, str, f10, i11);
            }
        }
    }

    public final void O(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        v vVarL = l();
        vVarL.getClass();
        if (vVarL.d.containsKey(str)) {
            vVarL.e = str;
            I i10 = this.f18248f;
            String str2 = i10.b;
            if (str2 == null) {
                l.n("watermarkId");
                throw null;
            }
            Ag.a.l("WmUserConfig", "saveKeyLayout: " + str2 + " " + str);
            i10.s(str, "key_layout");
        }
    }

    public final void P(Context context, int i10, String locationAddress) {
        xc.e eVar;
        l.f(context, "context");
        l.f(locationAddress, "locationAddress");
        I i11 = this.f18248f;
        String str = i11.b;
        if (str == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "setLocationAddressType: " + str + " " + i10);
        i11.s(Integer.valueOf(i10), "location_address_type");
        v vVarL = l();
        vVarL.getClass();
        Iterator it = vVarL.n().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            eVar = vVarL.b;
            if (!zHasNext) {
                break;
            }
            Ac.a aVar = (Ac.a) it.next();
            if (aVar instanceof C3778g) {
                ArrayList<Ac.a> arrayList = new ArrayList<>();
                ((C3778g) aVar).h(arrayList, C3418d.f28789c);
                for (Ac.a aVar2 : arrayList) {
                    C3780i c3780i = aVar2 instanceof C3780i ? (C3780i) aVar2 : null;
                    if (c3780i != null) {
                        LinkedHashMap fontsMap = eVar.f30060c.f30395a;
                        C3719a.C0452a c0452aE = vVarL.e();
                        Path path = vVarL.f28816i;
                        String strU = path != null ? p000if.a.u(path) : null;
                        l.f(fontsMap, "fontsMap");
                        c3780i.f30721u = c3780i.k(context, locationAddress, fontsMap, c0452aE, strU);
                        c3780i.j();
                    }
                }
            } else if (aVar instanceof C3780i) {
                C3780i c3780i2 = (C3780i) aVar;
                LinkedHashMap fontsMap2 = eVar.f30060c.f30395a;
                C3719a.C0452a c0452aE2 = vVarL.e();
                Path path2 = vVarL.f28816i;
                String strU2 = path2 != null ? p000if.a.u(path2) : null;
                c3780i2.getClass();
                l.f(fontsMap2, "fontsMap");
                c3780i2.f30721u = c3780i2.k(context, locationAddress, fontsMap2, c0452aE2, strU2);
                c3780i2.j();
            }
        }
        for (Ac.a aVar3 : vVarL.o()) {
            l.d(aVar3, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmMixTextView");
            C3782k c3782k = (C3782k) aVar3;
            LinkedHashMap fontsMap3 = eVar.f30060c.f30395a;
            C3719a.C0452a c0452aE3 = vVarL.e();
            Path path3 = vVarL.f28816i;
            String strU3 = path3 != null ? p000if.a.u(path3) : null;
            l.f(fontsMap3, "fontsMap");
            c3782k.f30730v = c3782k.k(context, locationAddress, fontsMap3, c0452aE3, strU3);
            c3782k.j();
        }
        f("", locationAddress);
    }

    public final void Q(Context context, String locationLatlng, String locationAddress) {
        l.f(context, "context");
        l.f(locationLatlng, "locationLatlng");
        l.f(locationAddress, "locationAddress");
        v vVarL = l();
        vVarL.getClass();
        for (Ac.a aVar : vVarL.n()) {
            boolean z4 = aVar instanceof C3778g;
            xc.e eVar = vVarL.b;
            if (z4) {
                ArrayList<Ac.a> arrayList = new ArrayList<>();
                ((C3778g) aVar).h(arrayList, C3419e.f28791c);
                for (Ac.a aVar2 : arrayList) {
                    C3780i c3780i = aVar2 instanceof C3780i ? (C3780i) aVar2 : null;
                    if (c3780i != null) {
                        LinkedHashMap linkedHashMap = eVar.f30060c.f30395a;
                        C3719a.C0452a c0452aE = vVarL.e();
                        Path path = vVarL.f28816i;
                        c3780i.i(locationLatlng, locationAddress, context, linkedHashMap, c0452aE, path != null ? p000if.a.u(path) : null);
                    }
                }
            } else if (aVar instanceof C3780i) {
                C3780i c3780i2 = (C3780i) aVar;
                LinkedHashMap linkedHashMap2 = eVar.f30060c.f30395a;
                C3719a.C0452a c0452aE2 = vVarL.e();
                Path path2 = vVarL.f28816i;
                c3780i2.i(locationLatlng, locationAddress, context, linkedHashMap2, c0452aE2, path2 != null ? p000if.a.u(path2) : null);
            }
        }
        f(locationLatlng, locationAddress);
    }

    public void R(String str) {
        I i10 = this.f18248f;
        i10.getClass();
        String str2 = i10.b;
        if (str2 == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveLocationOption: " + str2 + " " + str);
        i10.s(str, "location_option");
        if (str.equals("location_off")) {
            return;
        }
        v vVarL = l();
        vVarL.getClass();
        for (Ac.a aVar : vVarL.n()) {
            if (aVar instanceof C3778g) {
                ArrayList<Ac.a> arrayList = new ArrayList<>();
                ((C3778g) aVar).h(arrayList, f.f28793c);
                for (Ac.a aVar2 : arrayList) {
                    C3780i c3780i = aVar2 instanceof C3780i ? (C3780i) aVar2 : null;
                    if (c3780i != null) {
                        c3780i.f30719s = str;
                        c3780i.j();
                    }
                }
            } else if (aVar instanceof C3780i) {
                C3780i c3780i2 = (C3780i) aVar;
                c3780i2.f30719s = str;
                c3780i2.j();
            }
        }
    }

    public final void S(Context context, String mixId, String str) {
        l.f(context, "context");
        l.f(mixId, "mixId");
        I i10 = this.f18248f;
        i10.getClass();
        String str2 = i10.b;
        if (str2 == null) {
            l.n("watermarkId");
            throw null;
        }
        StringBuilder sbG = P.g("saveMixCustomText: ", str2, " ", mixId, " ");
        sbG.append(str);
        Ag.a.l("WmUserConfig", sbG.toString());
        i10.s(str, "custom_text_".concat(mixId));
        if (str == null || str.length() == 0) {
            l().b(mixId, false);
        } else {
            l().b(mixId, true);
            l().x(context, mixId, str);
        }
    }

    public final void T(int i10, int i11, String str, String str2, float f10) {
        v vVarL = l();
        vVarL.getClass();
        for (Ac.a aVar : vVarL.o()) {
            if (str != null && aVar.getId().equals("mix_text_".concat(str))) {
                C3782k c3782k = (C3782k) aVar;
                if (l.a(c3782k.f30727s, "exif")) {
                    String strN = c3782k.f30732x;
                    if (i10 > 0) {
                        strN = Cg.m.N(strN, "@{focal}", String.valueOf(i10));
                    }
                    if (f10 > 0.0f) {
                        strN = Cg.m.N(strN, "@{aperture}", String.valueOf(f10));
                    }
                    if (str2.length() > 0) {
                        strN = Cg.m.N(strN, "@{speed}", str2);
                    }
                    if (i11 > 0) {
                        strN = Cg.m.N(strN, "@{iso}", String.valueOf(i11));
                    }
                    Ag.a.l("WmMixTextView", "updateExifString3: " + strN);
                    c3782k.h(strN);
                }
            }
        }
    }

    public final void U(Context context, String str, String locationLatlng, String locationAddress) {
        l.f(context, "context");
        l.f(locationLatlng, "locationLatlng");
        l.f(locationAddress, "locationAddress");
        v vVarL = l();
        vVarL.getClass();
        for (Ac.a aVar : vVarL.o()) {
            if (str != null && aVar.getId().equals("mix_text_".concat(str))) {
                C3782k c3782k = (C3782k) aVar;
                LinkedHashMap fontsMap = vVarL.b.f30060c.f30395a;
                C3719a.C0452a c0452aE = vVarL.e();
                Path path = vVarL.f28816i;
                String strU = path != null ? p000if.a.u(path) : null;
                l.f(fontsMap, "fontsMap");
                c3782k.f30729u = locationLatlng;
                c3782k.f30730v = c3782k.k(context, locationAddress, fontsMap, c0452aE, strU);
                c3782k.j();
            }
        }
        if (str == null) {
            return;
        }
        String str2 = "";
        for (Map.Entry entry : this.f18248f.o().entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            String strSubstring = str3.substring(p.a0(str3, NameUtil.USCORE, 0, 6) + 1);
            l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (str.equals(strSubstring)) {
                str2 = str4;
            }
        }
        Ag.a.l("WatermarkItem", "wmId->" + z() + ", targetMixTextOption->" + ((Object) str2) + ", locationLatlng isEmpty->" + (locationLatlng.length() == 0) + ", locationAddress isEmpty->" + (locationAddress.length() == 0));
        if (l.a(str2, "location_latlng") && locationLatlng.length() > 0) {
            i(str, true);
            return;
        }
        if (l.a(str2, "location_address") && locationAddress.length() > 0) {
            i(str, true);
            return;
        }
        if (l.a(str2, "location_latlng") && locationLatlng.length() == 0) {
            i(str, false);
        } else if (l.a(str2, "location_address") && locationAddress.length() == 0) {
            i(str, false);
        }
    }

    public final void V(String mixId, String str) {
        l.f(mixId, "mixId");
        this.f18248f.u(mixId, str);
        v vVarL = l();
        vVarL.getClass();
        for (Ac.a aVar : vVarL.o()) {
            if (aVar.getId().equals("mix_text_".concat(mixId))) {
                C3782k c3782k = (C3782k) aVar;
                Ag.a.l("WmMixTextView", "setLocationType:".concat(str));
                c3782k.f30728t = str;
                c3782k.j();
            }
        }
    }

    public final void W(String mixId, String type) {
        l.f(mixId, "mixId");
        l.f(type, "type");
        this.f18248f.u(mixId, type);
        v vVarL = l();
        vVarL.getClass();
        for (Ac.a aVar : vVarL.o()) {
            if (aVar.getId().equals("mix_text_".concat(mixId))) {
                ((C3782k) aVar).f30727s = type;
            }
        }
    }

    public final void X(long j10, String str) {
        for (Ac.a aVar : l().o()) {
            if (str != null && aVar.getId().equals("mix_text_".concat(str))) {
                ((C3782k) aVar).i(j10, true);
            }
        }
    }

    public final void Y(String deviceLogo, String deviceName) {
        l.f(deviceLogo, "deviceLogo");
        l.f(deviceName, "deviceName");
        v vVarL = l();
        vVarL.getClass();
        Locale locale = Locale.ROOT;
        String lowerCase = deviceLogo.toLowerCase(locale);
        l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        vVarL.f28819l = lowerCase;
        String lowerCase2 = deviceName.toLowerCase(locale);
        l.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        vVarL.f28820m = lowerCase2;
        for (Ac.a aVar : vVarL.p()) {
            if (aVar instanceof C3778g) {
                ArrayList<Ac.a> arrayList = new ArrayList<>();
                ((C3778g) aVar).h(arrayList, uc.w.f28824a);
                for (Ac.a aVar2 : arrayList) {
                    l.d(aVar2, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmModelView");
                    C3783l c3783l = (C3783l) aVar2;
                    c3783l.i(deviceLogo, deviceName, c3783l.f30735s);
                }
            } else if (aVar instanceof C3783l) {
                C3783l c3783l2 = (C3783l) aVar;
                c3783l2.getClass();
                c3783l2.i(deviceLogo, deviceName, c3783l2.f30735s);
            }
        }
    }

    public final void Z(boolean z4) {
        C3719a c3719a = l().b.b;
        c3719a.f30385a = z4;
        Iterator<C3719a.C0452a> it = c3719a.b.iterator();
        while (it.hasNext()) {
            it.next().d = c3719a.f30385a;
        }
    }

    public final void a() {
        if (this.b) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Log.d("FileUtil", O.b("clearMiviData: ", Ra.a.a("/data/vendor/camera", "watermarks")), new Object[0]);
            Ag.a.l("WatermarkItem", "clearMiviData: cost >: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    public final void a0(long j10) {
        for (Ac.a aVar : l().t()) {
            if (aVar instanceof C3778g) {
                ArrayList<Ac.a> arrayList = new ArrayList<>();
                ((C3778g) aVar).h(arrayList, h.f28796c);
                for (Ac.a aVar2 : arrayList) {
                    o oVar = aVar2 instanceof o ? (o) aVar2 : null;
                    if (oVar != null) {
                        oVar.j(j10, true);
                    }
                }
            } else if (aVar instanceof o) {
                ((o) aVar).j(j10, true);
            }
        }
    }

    public final Bitmap b(Application context, Bitmap srcBitmap, EnumC3506b enumC3506b, int i10) {
        l.f(context, "context");
        l.f(srcBitmap, "srcBitmap");
        return c(this, context, srcBitmap, enumC3506b, i10, 48);
    }

    public final void b0(float f10) {
        I i10 = this.f18248f;
        String str = i10.b;
        if (str == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveAlpha: " + str + " " + f10);
        i10.s(Float.valueOf(f10), "view_alpha_ratio");
        for (Ac.a aVar : l().d()) {
            if (aVar instanceof AbstractC3772a) {
                AbstractC3772a abstractC3772a = (AbstractC3772a) aVar;
                if (abstractC3772a.f30680i) {
                    abstractC3772a.f30681j = f10;
                }
            } else if (aVar instanceof C3778g) {
                C3778g c3778g = (C3778g) aVar;
                if (c3778g.f30715r) {
                    c3778g.f30716s = f10;
                }
            }
        }
    }

    public final void c0(float f10) {
        I i10 = this.f18248f;
        String str = i10.b;
        if (str == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveFontScale: " + str + " " + f10);
        i10.s(Float.valueOf(f10), "font_scale");
        for (Ac.a aVar : l().r()) {
            if (aVar instanceof C3777f) {
                C3777f c3777f = (C3777f) aVar;
                if (c3777f.f30696t) {
                    c3777f.f30697u = f10;
                }
            } else if (aVar instanceof C3785n) {
                ((C3785n) aVar).f30741p = f10;
            }
        }
    }

    public final void d(boolean z4) {
        File[] fileArrListFiles;
        if (!z4) {
            String dirPath = this.f18246a.resolve("userData/current/icon").toString();
            l.f(dirPath, "dirPath");
            File file = new File(dirPath);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        file2.delete();
                    }
                }
            }
        }
        I i10 = this.f18248f;
        String str = i10.b;
        if (str == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveEnableCustomIcon: " + str + " " + z4);
        i10.s(Boolean.valueOf(z4), "custom_icon_enable");
        for (Ac.a aVar : l().g()) {
            if (aVar.a()) {
                aVar.c(z4);
            }
        }
    }

    public final void e(boolean z4) {
        File[] fileArrListFiles;
        if (!z4) {
            String dirPath = this.f18246a.resolve("userData/current/signature").toString();
            l.f(dirPath, "dirPath");
            File file = new File(dirPath);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        file2.delete();
                    }
                }
            }
        }
        I i10 = this.f18248f;
        String str = i10.b;
        if (str == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveEnableCustomSignature: " + str + " " + z4);
        i10.s(Boolean.valueOf(z4), "custom_signature_enable");
        for (Ac.a aVar : l().i()) {
            if (aVar.a()) {
                aVar.c(z4);
            }
        }
    }

    public final void f(String str, String str2) {
        String strM = this.f18248f.m();
        String strZ = z();
        boolean z4 = str.length() == 0;
        boolean z7 = str2.length() == 0;
        StringBuilder sbG = P.g("wmId->", strZ, ", targetLocationOption->", strM, ", locationLatlng isEmpty-> ");
        sbG.append(z4);
        sbG.append(", locationAddress isEmpty->");
        sbG.append(z7);
        Ag.a.l("WatermarkItem", sbG.toString());
        if ((l.a(strM, "location_latlng") || l.a(strM, "location_latlng_switch")) && str.length() > 0) {
            h(true);
            return;
        }
        if ((l.a(strM, "location_address") || l.a(strM, "location_address_switch")) && str2.length() > 0) {
            h(true);
            return;
        }
        if (l.a(strM, "location_address_list") && str2.length() > 0) {
            h(true);
            return;
        }
        if ((l.a(strM, "location_latlng") || l.a(strM, "location_latlng_switch")) && str.length() == 0) {
            h(false);
            return;
        }
        if ((l.a(strM, "location_address") || l.a(strM, "location_address_switch")) && str2.length() == 0) {
            h(false);
        } else if (l.a(strM, "location_address_list") && str2.length() == 0) {
            h(false);
        }
    }

    public final void g(boolean z4) {
        I i10 = this.f18248f;
        String str = i10.b;
        if (str == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveExifSwitch: " + str + " " + z4);
        i10.s(Boolean.valueOf(z4), "exif_switch");
        for (Ac.a aVar : l().k()) {
            if (aVar.a()) {
                aVar.c(z4);
            }
        }
    }

    public void h(boolean z4) {
        for (Ac.a aVar : l().n()) {
            if (aVar.a()) {
                aVar.c(z4);
            }
        }
    }

    public final void i(String mixId, boolean z4) {
        l.f(mixId, "mixId");
        v vVarL = l();
        vVarL.getClass();
        for (Ac.a aVar : vVarL.o()) {
            if (aVar.a() && aVar.getId().equals("mix_text_".concat(mixId))) {
                aVar.c(z4);
            }
        }
    }

    public final void j(boolean z4) {
        I i10 = this.f18248f;
        String str = i10.b;
        if (str == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveModelSwitch: " + str + " " + z4);
        i10.s(Boolean.valueOf(z4), "model_switch");
        for (Ac.a aVar : l().p()) {
            if (aVar.a()) {
                aVar.c(z4);
            }
        }
    }

    public final void k(boolean z4) {
        I i10 = this.f18248f;
        String str = i10.b;
        if (str == null) {
            l.n("watermarkId");
            throw null;
        }
        Ag.a.l("WmUserConfig", "saveTimeSwitch: " + str + " " + z4);
        i10.s(Boolean.valueOf(z4), "time_switch");
        for (Ac.a aVar : l().t()) {
            if (aVar.a()) {
                aVar.c(z4);
            }
        }
    }

    public final v l() {
        return (v) this.d.getValue();
    }

    public final boolean m() {
        ArrayList arrayListG = l().g();
        if (arrayListG.isEmpty()) {
            return false;
        }
        Iterator it = arrayListG.iterator();
        while (it.hasNext()) {
            if (((Ac.a) it.next()).e()) {
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        ArrayList arrayListI = l().i();
        if (arrayListI.isEmpty()) {
            return false;
        }
        Iterator it = arrayListI.iterator();
        while (it.hasNext()) {
            if (((Ac.a) it.next()).e()) {
                return true;
            }
        }
        return false;
    }

    public final String o() {
        String str;
        Iterator it = l().n().iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            Ac.a aVar = (Ac.a) it.next();
            if (aVar instanceof C3780i) {
                str = ((C3780i) aVar).f30719s;
            } else if (aVar instanceof C3778g) {
                ArrayList<Ac.a> arrayList = new ArrayList<>();
                ((C3778g) aVar).h(arrayList, C3419e.b);
                Iterator<Ac.a> it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Ac.a next = it2.next();
                    C3780i c3780i = next instanceof C3780i ? (C3780i) next : null;
                    String str2 = c3780i != null ? c3780i.f30719s : null;
                    if (str2 != null) {
                        str = str2;
                        break;
                    }
                }
            }
        } while (str == null);
        return str == null ? "location_latlng" : str;
    }

    public final String p(String str) {
        String str2;
        v vVarL = l();
        vVarL.getClass();
        Iterator it = vVarL.o().iterator();
        while (true) {
            if (!it.hasNext()) {
                str2 = null;
                break;
            }
            Ac.a aVar = (Ac.a) it.next();
            if (aVar.getId().equals("mix_text_".concat(str))) {
                str2 = ((C3782k) aVar).f30727s;
                break;
            }
        }
        return str2 == null ? "off" : str2;
    }

    public final String q() {
        String strH = this.f18248f.h();
        if (strH == null) {
            String str = l().b.b.b.get(0).f30389g.get(0);
            l.e(str, "backgroundList().datas[0].foreground[0]");
            return str;
        }
        for (C3719a.C0452a c0452a : l().b.b.b) {
            if (c0452a.f30386a.equals(strH)) {
                String str2 = c0452a.f30389g.get(0);
                l.e(str2, "backgroundList().datas.f…          }.foreground[0]");
                return str2;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final String r() {
        v vVarL = l();
        vVarL.getClass();
        ArrayList arrayList = new ArrayList();
        for (Ac.a aVar : vVarL.g()) {
            if (aVar instanceof C3778g) {
                ArrayList<Ac.a> arrayList2 = new ArrayList<>();
                ((C3778g) aVar).h(arrayList2, uc.j.f28799a);
                for (Ac.a aVar2 : arrayList2) {
                    l.d(aVar2, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmImageView");
                    String str = ((C3777f) aVar2).f30689m;
                    if (str == null) {
                        l.n("imagePathDefault");
                        throw null;
                    }
                    arrayList.add(str);
                }
            } else if (aVar instanceof C3777f) {
                String str2 = ((C3777f) aVar).f30689m;
                if (str2 == null) {
                    l.n("imagePathDefault");
                    throw null;
                }
                arrayList.add(str2);
            } else {
                continue;
            }
        }
        Object obj = arrayList.get(0);
        l.e(obj, "pathList[0]");
        LinkedHashMap linkedHashMapI = n9.p.i((String) obj);
        if (!l.a(linkedHashMapI.get("pathType"), SmartAction.Feature.SELECT)) {
            return null;
        }
        Object obj2 = linkedHashMapI.get(al.f19770I);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18246a);
        sb2.append("/");
        sb2.append(obj2);
        sb2.append("_");
        return W.h(sb2, "black", ".webp");
    }

    public final String s(boolean z4) {
        v vVarL = l();
        vVarL.getClass();
        ArrayList arrayList = new ArrayList();
        for (Ac.a aVar : vVarL.i()) {
            if (aVar instanceof C3778g) {
                ArrayList<Ac.a> arrayList2 = new ArrayList<>();
                ((C3778g) aVar).h(arrayList2, uc.k.f28800a);
                for (Ac.a aVar2 : arrayList2) {
                    l.d(aVar2, "null cannot be cast to non-null type com.xiaomi.json.parser.data.wmimp.view.WmImageView");
                    String str = ((C3777f) aVar2).f30689m;
                    if (str == null) {
                        l.n("imagePathDefault");
                        throw null;
                    }
                    arrayList.add(str);
                }
            } else if (aVar instanceof C3777f) {
                String str2 = ((C3777f) aVar).f30689m;
                if (str2 == null) {
                    l.n("imagePathDefault");
                    throw null;
                }
                arrayList.add(str2);
            } else {
                continue;
            }
        }
        Object obj = arrayList.get(0);
        l.e(obj, "pathList[0]");
        LinkedHashMap linkedHashMapI = n9.p.i((String) obj);
        Ag.a.l("WatermarkItem", "getDefaultCustomSignaturePath pathMap:" + linkedHashMapI);
        if (!l.a(linkedHashMapI.get("pathType"), SmartAction.Feature.SELECT)) {
            return null;
        }
        String str3 = z4 ? "white" : "black";
        Object obj2 = linkedHashMapI.get(al.f19770I);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18246a);
        sb2.append("/");
        sb2.append(obj2);
        sb2.append("_");
        return W.h(sb2, str3, ".webp");
    }

    public final Bitmap t(Context context) {
        Bitmap bitmapA;
        EnumC3506b enumC3506b = EnumC3506b.d;
        if (context == null) {
            C3009B c3009b = this.e;
            if (c3009b != null) {
                return c3009b.a();
            }
            return null;
        }
        C3009B c3009b2 = this.e;
        if (c3009b2 == null || (bitmapA = c3009b2.a()) == null) {
            return null;
        }
        return c(this, context, bitmapA, enumC3506b, 0, 56);
    }

    public final TimeUnit u(String mixId) {
        l.f(mixId, "mixId");
        v vVarL = l();
        vVarL.getClass();
        for (Ac.a aVar : vVarL.o()) {
            if (aVar.getId().equals("mix_text_".concat(mixId))) {
                C3782k c3782k = (C3782k) aVar;
                if (p.Q(c3782k.f30731w, "ss", false)) {
                    return TimeUnit.SECONDS;
                }
                if (p.Q(c3782k.f30731w, "mm", false)) {
                    return TimeUnit.MINUTES;
                }
                if (p.Q(c3782k.f30731w, "HH", false)) {
                    return TimeUnit.HOURS;
                }
                if (p.Q(c3782k.f30731w, "dd", false)) {
                    return TimeUnit.DAYS;
                }
                return null;
            }
        }
        return null;
    }

    public final TimeUnit v() {
        TimeUnit timeUnitI;
        Iterator it = l().t().iterator();
        do {
            timeUnitI = null;
            if (!it.hasNext()) {
                break;
            }
            Ac.a aVar = (Ac.a) it.next();
            if (aVar instanceof o) {
                timeUnitI = ((o) aVar).i();
            } else if (aVar instanceof C3778g) {
                ArrayList<Ac.a> arrayList = new ArrayList<>();
                ((C3778g) aVar).h(arrayList, uc.u.f28810a);
                Iterator<Ac.a> it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Ac.a next = it2.next();
                    o oVar = next instanceof o ? (o) next : null;
                    TimeUnit timeUnitI2 = oVar != null ? oVar.i() : null;
                    if (timeUnitI2 != null) {
                        timeUnitI = timeUnitI2;
                        break;
                    }
                }
            }
        } while (timeUnitI == null);
        return timeUnitI;
    }

    public final byte[] w() {
        Path targetPath = this.f18246a.resolve("userData/current");
        try {
            l.e(targetPath, "targetPath");
            return n9.p.j(targetPath);
        } catch (IOException unused) {
            return new byte[0];
        }
    }

    public final C3015H x() {
        return (C3015H) this.f18249g.getValue();
    }

    public final boolean y() {
        return !l().o().isEmpty();
    }

    public final String z() {
        return l().f28812c.b();
    }
}
