package f0;

import A.C0636v0;
import A.N2;
import A3.H0;
import P5.C0996g;
import P5.C0998h;
import S5.b;
import V3.InterfaceC1065d0;
import android.hardware.camera2.CameraCharacteristics;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import d6.C2215h;
import f0.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import org.json.JSONObject;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;
import w9.C3596a;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f21788V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f21789W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f21790Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f21791Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21792a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f21793a0;
    public final SparseArray<String> b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f21794b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21795c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f21796c0;
    public final SparseArray<String> d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f21797d0;
    public String e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public C1497p f21798e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21799f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Pe.a f21800f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0996g f21801g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final HashMap<String, Boolean> f21802g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public S5.b f21803h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final HashMap<String, Boolean> f21804h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21805i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f21806i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f21807j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f21808j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f21809k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f21810k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f21811l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f21812l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f21813m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public List<com.android.camera.data.data.d> f21814m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f21815n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f21816o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f21817p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f21818q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f21819r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f21820s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f21821t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f21822u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f21823w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f21824x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f21825y;

    public d0(s0 s0Var) {
        super(s0Var);
        this.f21802g0 = new HashMap<>();
        this.f21804h0 = new HashMap<>();
        Pe.a aVar = new Pe.a();
        aVar.f7934a = this;
        Pattern.compile("^pref_[^_]+_(.+?)_key$");
        this.f21800f0 = aVar;
        this.b = new SparseArray<>();
        this.d = new SparseArray<>();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAmbientLighting", type = 2)
    public static com.android.camera.data.data.d l() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "15";
        int i10 = O9.c.ic_shine_off;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = O9.f.pref_ambient_lighting_title;
        return dVar;
    }

    @JacocoIgnore(ignore = false, key = "!isSmoothDependBeautyVersion", type = 2)
    public static com.android.camera.data.data.d m() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        int i10 = O9.c.ic_shine_off;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = O9.f.beauty_fragment_tab_name_3d_beauty;
        return dVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportShortVideoBeautyModel", type = 0)
    public static com.android.camera.data.data.d n(C0996g c0996g) {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "6";
        int i10 = O9.c.ic_shine_off;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = C0998h.m1(c0996g) ? O9.f.beauty_fragment_tab_name_3d_beauty : O9.f.beauty_body;
        return dVar;
    }

    public static com.android.camera.data.data.d o() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "7";
        dVar.f12793c = C3290b.Y() ? O9.c.ic_filter_tab : O9.c.ic_new_effect_button_normal;
        dVar.f12794f = C3290b.Y() ? O9.c.ic_filter_tab : O9.c.ic_new_effect_button_selected;
        dVar.f12799k = O9.f.pref_camera_coloreffect_title;
        return dVar;
    }

    public static com.android.camera.data.data.d p() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "16";
        dVar.f12793c = C3290b.Y() ? O9.c.ic_filter_tab : O9.c.ic_new_effect_button_normal;
        dVar.f12794f = C3290b.Y() ? O9.c.ic_filter_tab : O9.c.ic_new_effect_button_selected;
        dVar.f12799k = O9.f.pref_camera_coloreffect_title;
        return dVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFrontSuperNightBeauty", type = 0)
    public static com.android.camera.data.data.d q() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "11";
        int i10 = O9.c.ic_shine_off;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = O9.f.beauty_fragment_tab_name_3d_beauty;
        return dVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public static com.android.camera.data.data.d r() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "FrontMakeupsCapture";
        int i10 = O9.c.ic_shine_off;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = O9.f.beauty_fragment_tab_name_makeups;
        return dVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups", type = 2)
    public static com.android.camera.data.data.d s() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "12";
        int i10 = O9.c.ic_shine_off;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = O9.f.beauty_fragment_tab_name_makeups;
        return dVar;
    }

    @JacocoIgnore(ignore = false, key = "isSupportShortVideoBeauty", type = 0)
    public static com.android.camera.data.data.d t() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "9";
        int i10 = O9.c.ic_shine_off;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = O9.f.beauty_fragment_tab_name_3d_beauty;
        return dVar;
    }

    public static com.android.camera.data.data.d u(C0996g c0996g) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        c3593b.H();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "4";
        int i10 = O9.c.ic_shine_off;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = C0998h.m1(c0996g) ? O9.f.beauty_fragment_tab_name_3d_beauty : O9.f.beauty_fragment_tab_name_3d_remodeling;
        return dVar;
    }

    public static com.android.camera.data.data.d v() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "19";
        int i10 = O9.c.ic_vector_portrait_star;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = O9.f.camera_guide_animation_portrait_star_new;
        return dVar;
    }

    public static com.android.camera.data.data.d w() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = ExifInterface.GPS_MEASUREMENT_2D;
        dVar.f12793c = C3290b.Y() ? O9.c.ic_beauty_tab : O9.c.ic_shine_off;
        dVar.f12794f = C3290b.Y() ? O9.c.ic_beauty_tab : O9.c.ic_shine_off;
        dVar.f12799k = O9.f.beauty_fragment_tab_name_3d_beauty;
        return dVar;
    }

    @JacocoIgnore(ignore = false, key = "isBeautyTrueSightAlgo", type = 2)
    public static com.android.camera.data.data.d x() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "5";
        int i10 = O9.c.ic_shine_off;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = O9.f.beauty_fragment_tab_name_3d_beauty;
        return dVar;
    }

    public final String A() {
        return this.d.get(this.f21807j);
    }

    public final String B(int i10) {
        return this.d.get(i10);
    }

    public final S5.b C(String str) {
        JSONObject jSONObject = null;
        if (!C0636v0.e(str)) {
            Log.e("ComponentRunningShine", "current scene is not supported!", new Object[0]);
            return null;
        }
        C0996g c0996g = this.f21801g;
        if (c0996g.f7258b6 == null) {
            String str2 = c0996g.F0() ? (String) d6.K.g(c0996g.d, C2215h.f21046i0, d6.K.f20871a) : null;
            if (str2 == null) {
                str2 = "";
            }
            c0996g.f7258b6 = str2;
        }
        String str3 = c0996g.f7258b6;
        S5.b bVar = new S5.b();
        Log.d("HalBeautyJsonData", N2.g("scene is:", str), new Object[0]);
        if (TextUtils.isEmpty(str3)) {
            Log.e("HalBeautyJsonData", "beauty json string is empty!", new Object[0]);
        } else {
            try {
                Log.d("HalBeautyJsonData", "start parseJson, beauty json string：" + str3, new Object[0]);
                JSONObject jSONObject2 = new JSONObject(str3);
                String strB = C0636v0.b();
                try {
                    jSONObject = jSONObject2.getJSONObject(strB);
                } catch (Exception e) {
                    Log.w("HalBeautyJsonData", "get region json object on exception:" + e, new Object[0]);
                    if (!C3594c.b()) {
                        jSONObject2 = jSONObject2.getJSONObject(C3594c.e() ? "INRegion" : "GLRegion");
                    }
                }
                if (jSONObject == null) {
                    jSONObject = jSONObject2;
                }
                bVar.f8390a = S5.b.d(str, jSONObject);
                bVar.b = S5.b.e(str, jSONObject);
                bVar.f8391c = S5.b.b(str, jSONObject);
                bVar.d = S5.b.b("FrontMakeupsCapture", jSONObject);
                bVar.e = S5.b.b("FrontPortraitMakeups", jSONObject);
                Log.d("HalBeautyJsonData", "optJson finish, region: ".concat(strB), new Object[0]);
            } catch (Exception e2) {
                Log.e("HalBeautyJsonData", A.W.d(e2, "parse json exception："), new Object[0]);
            }
        }
        return bVar;
    }

    @DrawableRes
    @JacocoForceIgnore
    public final int D(int i10) {
        boolean zI = i(i10);
        this.f21799f = zI;
        return this.f21805i != 5 ? O9.c.ic_shine_off : zI ? O9.c.ic_new_effect_button_selected : O9.c.ic_new_effect_button_normal_mm;
    }

    public final ArrayList E() {
        List<com.android.camera.data.data.d> list = this.mItems;
        ArrayList arrayList = new ArrayList();
        for (com.android.camera.data.data.d dVar : list) {
            String str = dVar.f12804p;
            str.getClass();
            switch (str) {
                case "7":
                case "8":
                case "16":
                case "18":
                    break;
                default:
                    arrayList.add(dVar);
                    break;
            }
        }
        return arrayList;
    }

    public final ArrayList F() {
        List<com.android.camera.data.data.d> list = this.mItems;
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (com.android.camera.data.data.d dVar : list) {
            String str = dVar.f12804p;
            str.getClass();
            switch (str) {
                case "7":
                case "16":
                case "18":
                    arrayList.add(dVar);
                    break;
            }
        }
        return arrayList;
    }

    @JacocoIgnore(ignore = false, key = "isSupportBeautyMode", type = 0)
    public final boolean G() {
        if (!((Boolean) InterfaceC1065d0.impl().map(new H0(24)).orElse(Boolean.FALSE)).booleanValue()) {
            return false;
        }
        String strA = A();
        if (C0998h.R3(this.f21801g)) {
            return C0636v0.d(strA);
        }
        if (this.f21791Z) {
            return TextUtils.equals(strA, "4") || TextUtils.equals(strA, "5");
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isNoneBeautyModeTsVersion", type = 2)
    public final boolean H() {
        C0996g c0996g;
        return this.mCurrentMode == 163 && this.f21792a && (c0996g = this.f21801g) != null && (c0996g.m() == 6 || c0996g.m() == 7);
    }

    public final boolean I(int i10, boolean z4) {
        boolean zBooleanValue;
        if (!com.android.camera.data.data.j.F(i10, false)) {
            if (i10 == 162 || i10 == 169) {
                zBooleanValue = this.f21804h0.getOrDefault(androidx.concurrent.futures.a.e(i10, z4 ? "front" : "back"), Boolean.FALSE).booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (!zBooleanValue) {
                return false;
            }
        }
        return true;
    }

    @JacocoIgnore(ignore = false, key = "supportHalJsonBeautyItem", type = 2)
    public final com.android.camera.data.data.d J(String str) {
        Q(str);
        if (this.f21803h.c()) {
            Log.d("ComponentRunningShine", "newJsonBeautyItem singleSmoothSlider, scene : ".concat(str), new Object[0]);
            return w();
        }
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = str;
        int i10 = O9.c.ic_shine_off;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = O9.f.beauty_fragment_tab_name_3d_beauty;
        return dVar;
    }

    public final void K(String str, String str2) {
        List<com.android.camera.data.data.d> list = this.mItems;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= list.size()) {
                break;
            }
            com.android.camera.data.data.d dVar = list.get(i11);
            if (dVar.f12804p.equals(str)) {
                list.remove(dVar);
                i10 = i11;
                break;
            }
            i11++;
        }
        list.add(i10, J(str2));
    }

    public final void L(int i10, String str) {
        this.f21807j = i10;
        this.d.put(i10, str);
    }

    public final void M(List<com.android.camera.data.data.d> list, int i10, String str) {
        this.f21814m0 = list;
        this.f21795c = str;
        this.b.put(i10, str);
        this.f21807j = i10;
        this.d.put(i10, str);
    }

    public final void N(int i10, boolean z4) {
        String strE = androidx.concurrent.futures.a.e(i10, this.f21792a ? "front" : "back");
        StringBuilder sb2 = new StringBuilder("setVideoBokehForceOn, key: ");
        sb2.append(strE);
        sb2.append(", status: ");
        sb2.append(z4);
        Log.d("ComponentRunningShine", A.S.g(2, sb2), new Object[0]);
        this.f21804h0.put(strE, Boolean.valueOf(z4));
    }

    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final boolean O() {
        List<b.a> list;
        List<b.a> list2;
        S5.b bVar = this.f21803h;
        if (bVar == null) {
            Log.e("ComponentRunningShine", "JSON is NULL unsupported! scene is " + A(), new Object[0]);
            return false;
        }
        if (this.mCurrentMode == 163 && (list2 = bVar.d) != null && !list2.isEmpty()) {
            Log.d("ComponentRunningShine", "supported front capture makeups", new Object[0]);
            return true;
        }
        if (this.mCurrentMode != 171 || (list = this.f21803h.e) == null || list.isEmpty()) {
            return false;
        }
        Log.d("ComponentRunningShine", "supported front portrait makeups", new Object[0]);
        return true;
    }

    public final boolean P() {
        return this.f21805i == 4;
    }

    @JacocoIgnore(ignore = false, key = "supportHalJsonBeautyItem", type = 2)
    public final void Q(String str) {
        S5.b bVarC = C(str);
        this.f21803h = bVarC;
        if (this.mCurrentMode == 183 && this.f21792a && bVarC.f8390a == -1) {
            bVarC.f8390a = 1;
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x0959  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(w0.a aVar) {
        String str;
        com.android.camera.data.data.d dVar;
        String str2;
        w0.a aVar2 = aVar;
        int i10 = aVar2.f12821a;
        int i11 = aVar2.b;
        C0996g c0996g = aVar2.f12822c;
        int i12 = aVar2.d;
        boolean z4 = i12 == 0 || i12 == 8;
        boolean z7 = i11 == 1;
        if (this.f21792a != z7) {
            this.f21792a = z7;
            this.d.clear();
        }
        if (this.mItems == null) {
            this.mItems = new CopyOnWriteArrayList();
        } else {
            this.mItems.clear();
        }
        this.f21801g = c0996g;
        this.mCurrentMode = i10;
        this.f21805i = -1;
        this.f21795c = null;
        this.b.clear();
        this.f21803h = null;
        this.f21813m = false;
        this.f21811l = false;
        this.f21815n = false;
        this.f21820s = false;
        this.f21821t = false;
        this.f21822u = false;
        this.f21823w = false;
        this.f21824x = false;
        this.f21791Z = false;
        this.f21793a0 = false;
        this.f21794b0 = false;
        this.f21816o = false;
        this.f21817p = false;
        this.f21818q = false;
        this.f21819r = false;
        this.f21809k = false;
        this.f21796c0 = false;
        this.f21806i0 = false;
        this.f21808j0 = false;
        this.f21797d0 = false;
        this.f21788V = false;
        this.f21789W = false;
        if (C3290b.Z()) {
            this.f21805i = 4;
            this.f21811l = true;
            this.f21815n = true;
            int i13 = this.mCurrentMode;
            if (i13 == 162) {
                if (C0998h.X2(this.f21801g)) {
                    boolean z10 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.R2()) {
                        this.f21793a0 = !C3290b.Y();
                    }
                    if (C3290b.Y()) {
                        this.f21806i0 = true;
                    }
                    this.e = "FrontFoldedRecordVideo";
                    this.mItems.add(J("FrontFoldedRecordVideo"));
                    S5.b bVar = this.f21803h;
                    this.f21817p = (bVar == null || bVar.c()) ? false : true;
                    this.f21819r = C0998h.Y2(this.f21801g);
                }
                boolean z11 = C3593b.f29847h;
                C3593b.C0436b.f29857a.e.getClass();
                if (C0998h.c3(this.f21801g)) {
                    if (C0998h.j3(this.f21801g)) {
                        this.mItems.add(p());
                    } else {
                        this.f21809k = true;
                        this.mItems.add(o());
                    }
                }
            } else if (i13 == 163) {
                this.f21794b0 = !C3290b.Y();
                if (!com.android.camera.data.data.j.Y(163)) {
                    this.mItems.add(J("FrontFoldedCapture"));
                }
                S5.b bVar2 = this.f21803h;
                this.f21818q = (bVar2 == null || bVar2.c()) ? false : true;
                boolean z12 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.R2()) {
                    this.f21793a0 = !C3290b.Y();
                }
                this.mItems.add(o());
            } else if (i13 == 171) {
                this.f21794b0 = !C3290b.Y();
                boolean z13 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.e.R2()) {
                    this.f21793a0 = !C3290b.Y();
                }
                this.f21816o = !C3290b.Y();
                this.mItems.add(J("FrontFoldedPortrait"));
                S5.b bVar3 = this.f21803h;
                this.f21818q = (bVar3 == null || bVar3.c()) ? false : true;
                this.mItems.add(o());
                if (C3290b.Y() && (c3593b.i0() || (Z.a.f().I() && c3593b.S()))) {
                    List<com.android.camera.data.data.d> list = this.mItems;
                    com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                    dVar2.d = -1;
                    dVar2.e = -1;
                    dVar2.f12797i = -1;
                    dVar2.f12798j = -1;
                    dVar2.f12814z = 0;
                    dVar2.f12804p = "21";
                    int i14 = O9.c.ic_bokeh_tab;
                    dVar2.f12793c = i14;
                    dVar2.f12794f = i14;
                    dVar2.f12799k = O9.f.fragment_tab_name_bokeh;
                    list.add(dVar2);
                }
            } else if (i13 == 228) {
                this.f21818q = true;
                this.f21794b0 = true;
                this.mItems.add(J("FrontFoldedPolaroid"));
                this.f21793a0 = true;
                this.mItems.add(o());
            }
            if (this.f21795c == null && !this.mItems.isEmpty()) {
                this.f21795c = this.mItems.get(0).f12804p;
            }
            if (C3290b.Y()) {
                Collections.reverse(this.mItems);
            }
            int i15 = this.f21805i;
            if (i15 != -1 && (str2 = this.f21795c) != null) {
                this.b.put(i15, str2);
            }
            Log.d("ComponentRunningShine", "reInit simple mode", new Object[0]);
            return;
        }
        if (i10 == 167) {
            boolean z14 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.j3()) {
                this.f21805i = 5;
                this.mItems.add(o());
            }
        } else if (i10 == 169) {
            boolean z15 = C3593b.f29847h;
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            c3593b2.e.getClass();
            if (C0998h.j3(c0996g)) {
                this.mItems.add(p());
                this.f21805i = 4;
            } else if ((c3593b2.q0() || c3593b2.r0()) && C0998h.c3(c0996g)) {
                this.f21805i = 5;
                this.mItems.add(o());
                this.f21809k = true;
            }
        } else if (i10 == 171) {
            boolean z16 = C3593b.f29847h;
            C3593b c3593b3 = C3593b.C0436b.f29857a;
            if (c3593b3.f0()) {
                if (C0998h.N1(c0996g)) {
                    this.f21796c0 = true;
                }
                if (this.f21792a) {
                    if (c3593b3.e.R2()) {
                        this.f21793a0 = true;
                    }
                    if (c0996g.m() == 7 || c0996g.m() == 8 || c0996g.m() == 9) {
                        this.f21815n = true;
                        this.f21811l = true;
                        this.f21816o = true;
                        this.f21818q = true;
                        this.f21794b0 = z();
                        List<com.android.camera.data.data.d> list2 = this.mItems;
                        if (C0998h.R3(c0996g)) {
                            dVar = J("FrontPortrait");
                        } else {
                            dVar = new com.android.camera.data.data.d();
                            dVar.d = -1;
                            dVar.e = -1;
                            dVar.f12797i = -1;
                            dVar.f12798j = -1;
                            dVar.f12814z = 0;
                            dVar.f12804p = "14";
                            int i16 = O9.c.ic_shine_off;
                            dVar.f12793c = i16;
                            dVar.f12794f = i16;
                            dVar.f12799k = O9.f.beauty_fragment_tab_name_3d_beauty;
                        }
                        list2.add(dVar);
                    } else if (C0998h.m1(c0996g)) {
                        this.f21811l = true;
                        this.mItems.add(w());
                        this.f21793a0 = false;
                    } else {
                        this.f21813m = true;
                        this.mItems.add(m());
                        this.f21793a0 = false;
                    }
                    this.f21805i = 4;
                } else {
                    C3596a c3596a = ((b0) Z.a.i().v(b0.class)).f21786a;
                    c3593b3.e.getClass();
                    if (((c3596a == null && !com.android.camera.data.data.v.D()) || ((c3596a != null && c3596a.f29879l > 0) || (c3596a != null && c3596a.f29879l == 0 && !com.android.camera.data.data.v.D()))) && !Z.a.i().f21941h) {
                        this.f21805i = 4;
                        if (C0998h.m1(c0996g)) {
                            this.f21811l = true;
                            this.f21793a0 = false;
                            this.mItems.add(C0998h.R3(c0996g) ? J("RearPortrait") : w());
                        } else {
                            this.f21813m = true;
                            this.mItems.add(m());
                            this.f21793a0 = false;
                        }
                    }
                }
                if (c0996g.m() == 9) {
                    this.f21820s = true;
                }
            }
            this.f21789W = C0998h.A2(c0996g);
            if (this.f21792a && O()) {
                if (!this.f21789W) {
                    this.mItems.add(r());
                }
                this.f21825y = true;
            }
            if (this.f21792a && ((C0998h.z2(c0996g) || this.f21789W) && C3594c.b())) {
                this.mItems.add(v());
                this.f21788V = true;
            }
            if (c3593b3.p0()) {
                if (this.f21792a) {
                    this.f21805i = 4;
                    this.mItems.add(o());
                } else {
                    this.f21805i = 4;
                    this.mItems.add(o());
                }
            }
        } else if (i10 != 173) {
            if (i10 == 175) {
                boolean z17 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.g3()) {
                    this.f21805i = 5;
                    this.mItems.add(o());
                }
            } else if (i10 != 180) {
                if (i10 == 190) {
                    if (C0998h.X2(c0996g)) {
                        if (C0998h.N1(c0996g)) {
                            this.f21796c0 = true;
                        }
                        boolean z18 = C3593b.f29847h;
                        if (C3593b.C0436b.f29857a.e.o4() && C0998h.R3(c0996g)) {
                            this.f21811l = true;
                            this.f21817p = true;
                            this.e = this.f21792a ? "FrontShortVideo" : "RearShortVideo";
                            this.mItems.add(J(this.f21792a ? "FrontShortVideo" : "RearShortVideo"));
                            S5.b bVar4 = this.f21803h;
                            if (bVar4 == null || bVar4.c()) {
                                this.f21806i0 = true;
                                this.f21817p = false;
                            }
                        } else if (C0998h.m1(c0996g)) {
                            this.f21811l = true;
                            this.mItems.add(w());
                            this.f21806i0 = true;
                        } else {
                            this.f21813m = true;
                            this.mItems.add(m());
                            this.f21806i0 = true;
                        }
                        this.f21819r = C0998h.Y2(c0996g);
                    }
                    if (C0998h.y1(c0996g) && this.f21792a) {
                        this.f21820s = true;
                    }
                    if (C0998h.g2(c0996g) && this.f21792a) {
                        this.mItems.add(s());
                        this.f21824x = true;
                    }
                    if (C0998h.h2(c0996g)) {
                        boolean z19 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.e.getClass();
                        if (this.f21792a) {
                            this.mItems.add(r());
                            this.f21825y = true;
                        }
                    }
                    boolean z20 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                    this.f21805i = 4;
                    this.mItems.add(p());
                    this.f21795c = "16";
                } else if (i10 == 205) {
                    if (this.mCurrentMode == 163) {
                        C3593b.s().e.getClass();
                    }
                    if (!C0998h.m1(c0996g)) {
                        this.f21813m = true;
                        this.mItems.add(m());
                    }
                    if (!this.f21792a) {
                        C3593b.s().e.getClass();
                        if (!com.android.camera.data.data.j.Y(this.mCurrentMode)) {
                            this.f21805i = 4;
                            this.f21811l = true;
                            this.f21818q = true;
                            if (!C3593b.s().e.O1()) {
                                this.f21815n = true;
                                if (i10 == 163 && C3593b.s().g0()) {
                                    this.f21791Z = true;
                                }
                                if (C0998h.R3(c0996g)) {
                                    if (this.f21791Z) {
                                        this.mItems.add(com.android.camera.data.data.j.e().equals("female") && this.f21791Z ? J("FrontClassicalCapture") : J("FrontTextureCapture"));
                                    } else {
                                        this.mItems.add(i10 == 205 ? J("FrontAIWatermark") : J("FrontCapture"));
                                    }
                                } else if (c0996g.k() == 3 || c0996g.k() == 2) {
                                    this.mItems.add(i10 == 205 ? q() : x());
                                } else {
                                    this.mItems.add(u(c0996g));
                                }
                                if (C0998h.y1(c0996g)) {
                                    this.f21820s = true;
                                }
                                if (C0998h.g2(c0996g)) {
                                    this.mItems.add(s());
                                    this.f21824x = true;
                                }
                                if (i10 == 163 && C3593b.s().e.R2()) {
                                    this.f21793a0 = true;
                                }
                                if (i10 == 163) {
                                    this.f21794b0 = z();
                                }
                                this.f21789W = C0998h.A2(c0996g);
                                if (i10 == 163 && C0998h.h2(c0996g)) {
                                    if (!this.f21789W) {
                                        this.mItems.add(r());
                                    }
                                    this.f21825y = true;
                                }
                                if (i10 == 163 && ((C0998h.z2(c0996g) || this.f21789W) && C3594c.b())) {
                                    this.mItems.add(v());
                                    this.f21788V = true;
                                }
                                if (C0998h.N1(c0996g)) {
                                    this.f21796c0 = true;
                                }
                            } else if (C0998h.m1(c0996g)) {
                                this.mItems.add(w());
                            }
                        }
                    } else if (C3593b.s().e.Q2() && !com.android.camera.data.data.j.Y(this.mCurrentMode)) {
                        this.f21805i = 4;
                        if (C0998h.m1(c0996g)) {
                            this.f21811l = true;
                            this.mItems.add(C0998h.R3(c0996g) ? J("RearCapture") : w());
                        }
                    }
                    if (C3593b.s().e.X2()) {
                        if (!this.f21792a) {
                            this.f21795c = "7";
                        }
                        this.f21805i = 4;
                        this.mItems.add(o());
                    }
                    if (this.f21792a && i10 == 163 && C0998h.r1(c0996g)) {
                        this.mItems.add(l());
                        this.f21790Y = true;
                        this.f21805i = 4;
                    }
                } else if (i10 == 225) {
                    boolean z21 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.j3()) {
                        this.f21805i = 5;
                        this.mItems.add(o());
                        if ((c0996g.R() & 8) != 0) {
                            this.f21808j0 = true;
                            List<com.android.camera.data.data.d> list3 = this.mItems;
                            com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                            dVar3.d = -1;
                            dVar3.e = -1;
                            dVar3.f12797i = -1;
                            dVar3.f12798j = -1;
                            dVar3.f12814z = 0;
                            dVar3.f12804p = "17";
                            dVar3.f12793c = O9.c.ic_new_effect_button_normal;
                            dVar3.f12794f = O9.c.ic_new_effect_button_selected;
                            dVar3.f12799k = O9.f.street_camera_portrait_style_title;
                            list3.add(dVar3);
                            this.f21805i = 4;
                        }
                    }
                } else if (i10 == 183) {
                    boolean z22 = C3593b.f29847h;
                    C3593b c3593b4 = C3593b.C0436b.f29857a;
                    if (c3593b4.e.o4()) {
                        if (C0998h.m1(c0996g)) {
                            this.f21811l = true;
                        } else {
                            this.f21813m = true;
                            this.mItems.add(m());
                        }
                        if (this.f21792a) {
                            c3593b4.H();
                            if (C0998h.m1(c0996g)) {
                                if (c3593b4.e.O1() || !c3593b4.e.p4()) {
                                    this.f21811l = true;
                                    this.mItems.add(w());
                                } else {
                                    this.f21822u = true;
                                    if (C0998h.R3(c0996g)) {
                                        this.mItems.add(J("FrontShortVideo"));
                                        S5.b bVar5 = this.f21803h;
                                        this.f21817p = (bVar5 == null || bVar5.c()) ? false : true;
                                    } else {
                                        this.mItems.add(t());
                                    }
                                }
                            } else if (c3593b4.e.O1() || !c3593b4.e.p4()) {
                                this.f21813m = true;
                                this.mItems.add(m());
                            } else {
                                this.f21822u = true;
                                if (C0998h.R3(c0996g)) {
                                    this.mItems.add(J("FrontShortVideo"));
                                    S5.b bVar6 = this.f21803h;
                                    this.f21817p = (bVar6 == null || bVar6.c()) ? false : true;
                                } else {
                                    this.mItems.add(t());
                                }
                            }
                        } else if (C0998h.m1(c0996g)) {
                            this.mItems.add(w());
                        }
                    }
                    this.f21795c = "7";
                    this.f21805i = 4;
                    if (!C0998h.c3(c0996g)) {
                        c3593b4.e.getClass();
                    } else if (c3593b4.e.U0() == 5 && C0998h.j3(c0996g)) {
                        this.f21795c = "16";
                        this.mItems.add(p());
                    } else {
                        List<com.android.camera.data.data.d> list4 = this.mItems;
                        com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
                        dVar4.d = -1;
                        dVar4.e = -1;
                        dVar4.f12797i = -1;
                        dVar4.f12798j = -1;
                        dVar4.f12814z = 0;
                        dVar4.f12804p = "7";
                        dVar4.f12793c = O9.c.ic_new_effect_button_normal;
                        dVar4.f12794f = O9.c.ic_new_effect_button_selected;
                        dVar4.f12799k = O9.f.pref_camera_coloreffect_title;
                        list4.add(dVar4);
                    }
                } else if (i10 == 184) {
                    this.f21811l = true;
                } else if (i10 != 219 && i10 != 220) {
                    switch (i10) {
                        case 161:
                            if (C0998h.X2(c0996g)) {
                                this.f21805i = 4;
                                if (!this.f21792a) {
                                    this.f21795c = "7";
                                    if (C0998h.m1(c0996g)) {
                                        this.f21811l = true;
                                        boolean z23 = C3593b.f29847h;
                                        if (C3593b.C0436b.f29857a.e.p4()) {
                                            this.f21821t = true;
                                            this.mItems.add(n(c0996g));
                                        } else {
                                            this.mItems.add(w());
                                        }
                                    } else {
                                        this.f21813m = true;
                                        this.mItems.add(m());
                                        if (C3593b.C0436b.f29857a.e.p4()) {
                                            this.f21821t = true;
                                            this.mItems.add(n(c0996g));
                                        }
                                    }
                                } else if (C0998h.m1(c0996g)) {
                                    this.f21811l = true;
                                    this.mItems.add(w());
                                } else {
                                    this.f21813m = true;
                                    this.mItems.add(m());
                                }
                                this.mItems.add(o());
                            } else {
                                this.f21805i = 5;
                                C3593b.s().v();
                                this.mItems.add(o());
                            }
                            if (C3593b.s().m1()) {
                                List<com.android.camera.data.data.d> list5 = this.mItems;
                                com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
                                dVar5.d = -1;
                                dVar5.e = -1;
                                dVar5.f12797i = -1;
                                dVar5.f12798j = -1;
                                dVar5.f12814z = 0;
                                dVar5.f12804p = "10";
                                int i17 = O9.c.ic_vector_kaleidoscope;
                                dVar5.f12793c = i17;
                                dVar5.f12794f = i17;
                                dVar5.f12799k = O9.f.kaleidoscope_fragment_tab_name;
                                list5.add(dVar5);
                            }
                            break;
                        case 162:
                            if (!com.android.camera.data.data.v.T()) {
                                boolean z24 = C3593b.f29847h;
                                C3593b c3593b5 = C3593b.C0436b.f29857a;
                                c3593b5.Q();
                                if (C0998h.X2(c0996g) && !com.android.camera.data.data.v.F(this.mCurrentMode)) {
                                    if (C0998h.N1(c0996g)) {
                                        this.f21796c0 = true;
                                    }
                                    if (c3593b5.e.l4() && C0998h.R3(c0996g)) {
                                        this.f21805i = 4;
                                        this.f21811l = true;
                                        this.f21817p = true;
                                        if (c3593b5.e.R2() && this.f21792a) {
                                            this.f21793a0 = true;
                                        }
                                        this.e = this.f21792a ? "FrontRecordVideo" : "RearRecordVideo";
                                        this.mItems.add(J(this.f21792a ? "FrontRecordVideo" : "RearRecordVideo"));
                                        S5.b bVar7 = this.f21803h;
                                        if (bVar7 == null || bVar7.c()) {
                                            this.f21806i0 = true;
                                            this.f21817p = false;
                                        }
                                    } else if (C0998h.m1(c0996g)) {
                                        this.f21805i = 4;
                                        this.f21811l = true;
                                        this.mItems.add(w());
                                        this.f21806i0 = true;
                                    } else {
                                        this.f21813m = true;
                                        this.mItems.add(m());
                                        this.f21806i0 = true;
                                    }
                                    this.f21819r = C0998h.Y2(c0996g);
                                }
                                if (com.android.camera.data.data.v.F(this.mCurrentMode)) {
                                    this.f21806i0 = true;
                                }
                                c3593b5.e.getClass();
                                if (C0998h.c3(c0996g)) {
                                    if (C0998h.j3(c0996g)) {
                                        this.mItems.add(p());
                                        if (!this.f21792a) {
                                            this.f21795c = "16";
                                        }
                                    } else {
                                        this.f21809k = true;
                                        if (!this.f21792a) {
                                            this.f21795c = "7";
                                        }
                                        this.mItems.add(o());
                                    }
                                }
                                if (c0996g.f7156N0 == null) {
                                    if (c0996g.w() == 0) {
                                        c0996g.f7156N0 = Boolean.valueOf(c0996g.x0() && c0996g.B0(d6.s.f21298U.b()));
                                    } else {
                                        c0996g.f7156N0 = Boolean.valueOf(c0996g.x0() && c0996g.B0(d6.s.f21293T.b()));
                                    }
                                }
                                c0996g.f7156N0.getClass();
                                if (z4 && C0998h.a3(c0996g)) {
                                    if (!this.f21792a) {
                                        if (c0996g.f7330l5 == null) {
                                            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20935L3;
                                            if (c0996g.B0(j10.b())) {
                                                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                                                c0996g.f7330l5 = Boolean.valueOf(bool != null && bool.booleanValue());
                                            } else {
                                                c0996g.f7330l5 = Boolean.FALSE;
                                            }
                                        }
                                        if (!c0996g.f7330l5.booleanValue()) {
                                        }
                                    } else if (!com.android.camera.data.data.v.C(i10) && !com.android.camera.data.data.v.F(i10)) {
                                        List<com.android.camera.data.data.d> list6 = this.mItems;
                                        com.android.camera.data.data.d dVar6 = new com.android.camera.data.data.d();
                                        dVar6.d = -1;
                                        dVar6.e = -1;
                                        dVar6.f12797i = -1;
                                        dVar6.f12798j = -1;
                                        dVar6.f12814z = 0;
                                        dVar6.f12804p = "8";
                                        int i18 = O9.c.ic_shine_off;
                                        dVar6.f12793c = i18;
                                        dVar6.f12794f = i18;
                                        dVar6.f12799k = O9.f.fragment_tab_name_bokeh;
                                        list6.add(dVar6);
                                    }
                                }
                                if (this.mItems.size() > 0) {
                                    this.f21805i = 4;
                                }
                            }
                            break;
                        case 163:
                            if (z4 && com.android.camera.data.data.v.X(i10, c0996g)) {
                                List<com.android.camera.data.data.d> list7 = this.mItems;
                                com.android.camera.data.data.d dVar7 = new com.android.camera.data.data.d();
                                dVar7.d = -1;
                                dVar7.e = -1;
                                dVar7.f12797i = -1;
                                dVar7.f12798j = -1;
                                dVar7.f12814z = 0;
                                dVar7.f12804p = "20";
                                dVar7.f12793c = O9.c.ic_new_effect_button_normal;
                                dVar7.f12794f = O9.c.ic_new_effect_button_selected;
                                dVar7.f12799k = O9.f.smart_composition_title;
                                list7.add(dVar7);
                            }
                            if (this.mCurrentMode == 163) {
                            }
                            if (!C0998h.m1(c0996g)) {
                            }
                            if (!this.f21792a) {
                            }
                            if (C3593b.s().e.X2()) {
                            }
                            if (this.f21792a) {
                                this.mItems.add(l());
                                this.f21790Y = true;
                                this.f21805i = 4;
                            }
                            break;
                        case 164:
                            C3593b.s().e.getClass();
                            if (C0998h.j3(c0996g)) {
                                this.mItems.add(p());
                                this.f21805i = 4;
                            } else if (C0998h.c3(c0996g)) {
                                this.f21805i = 5;
                                this.mItems.add(o());
                                this.f21809k = true;
                            }
                            break;
                        default:
                            switch (i10) {
                                case 227:
                                    this.f21795c = "16";
                                    boolean z25 = C3593b.f29847h;
                                    C3593b.C0436b.f29857a.e.getClass();
                                    this.mItems.add(p());
                                    break;
                                case 228:
                                    this.f21805i = 4;
                                    this.f21811l = true;
                                    if (this.f21792a) {
                                        this.f21818q = true;
                                        this.f21815n = true;
                                        this.f21793a0 = true;
                                        this.f21794b0 = z();
                                        this.mItems.add(J("FrontPolaroid"));
                                        if (C0998h.y1(c0996g)) {
                                            this.f21820s = true;
                                        }
                                    } else {
                                        this.mItems.add(J("RearPolaroid"));
                                    }
                                    this.mItems.add(o());
                                    break;
                            }
                            break;
                    }
                } else {
                    boolean z26 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                    this.f21811l = true;
                    this.mItems.add((this.f21792a && C0998h.R3(c0996g)) ? J("FrontVlog") : w());
                }
            }
        } else if (this.f21792a) {
            boolean z27 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.v3()) {
                this.f21805i = 4;
                this.f21811l = true;
                this.f21823w = true;
                this.f21818q = true;
                boolean z28 = z();
                this.f21794b0 = z28;
                this.f21793a0 = z28;
                this.mItems.add(C0998h.R3(c0996g) ? J("FrontSuperNight") : q());
            }
        }
        if (this.f21795c == null && !this.mItems.isEmpty()) {
            this.f21795c = this.mItems.get(0).f12804p;
        }
        int i19 = this.f21805i;
        if (i19 == -1 || (str = this.f21795c) == null) {
            return;
        }
        this.b.put(i19, str);
    }

    public final boolean g(String str) {
        Iterator it = E().iterator();
        while (it.hasNext()) {
            if (((com.android.camera.data.data.d) it.next()).f12804p.equals(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return this.f21795c;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningShine";
    }

    public final boolean h(String str) {
        Iterator<com.android.camera.data.data.d> it = this.mItems.iterator();
        while (it.hasNext()) {
            if (it.next().f12804p.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean i(int i10) {
        if (this.f21798e0 == null) {
            this.f21798e0 = new C1497p();
        }
        if (this.f21810k0 || this.mItems == null) {
            this.f21799f = false;
        } else {
            this.f21799f = j(i10, this.mItems);
        }
        return this.f21799f;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x0212 A[PHI: r4 r6
      0x0212: PHI (r4v7 boolean) = (r4v6 boolean), (r4v6 boolean), (r4v8 boolean) binds: [B:151:0x0229, B:153:0x0233, B:144:0x0210] A[DONT_GENERATE, DONT_INLINE]
      0x0212: PHI (r6v7 boolean) = (r6v4 boolean), (r6v4 boolean), (r6v1 boolean) binds: [B:151:0x0229, B:153:0x0233, B:144:0x0210] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0214 A[PHI: r6
      0x0214: PHI (r6v5 boolean) = (r6v4 boolean), (r6v1 boolean), (r6v1 boolean) binds: [B:153:0x0233, B:142:0x0208, B:144:0x0210] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0150 A[PHI: r7 r9 r10 r11 r15
      0x0150: PHI (r7v8 boolean) = 
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v1 boolean)
      (r7v9 boolean)
     binds: [B:125:0x01db, B:132:0x01ee, B:134:0x01f2, B:135:0x01f4, B:128:0x01e5, B:123:0x01d3, B:120:0x01b5, B:121:0x01b7, B:118:0x01ad, B:119:0x01af, B:116:0x01a5, B:111:0x0179, B:108:0x016d, B:109:0x016f, B:107:0x016b, B:89:0x0135, B:90:0x0137, B:98:0x014f] A[DONT_GENERATE, DONT_INLINE]
      0x0150: PHI (r9v5 boolean) = 
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v3 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
      (r9v1 boolean)
     binds: [B:125:0x01db, B:132:0x01ee, B:134:0x01f2, B:135:0x01f4, B:128:0x01e5, B:123:0x01d3, B:120:0x01b5, B:121:0x01b7, B:118:0x01ad, B:119:0x01af, B:116:0x01a5, B:111:0x0179, B:108:0x016d, B:109:0x016f, B:107:0x016b, B:89:0x0135, B:90:0x0137, B:98:0x014f] A[DONT_GENERATE, DONT_INLINE]
      0x0150: PHI (r10v5 boolean) = 
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v3 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
      (r10v1 boolean)
     binds: [B:125:0x01db, B:132:0x01ee, B:134:0x01f2, B:135:0x01f4, B:128:0x01e5, B:123:0x01d3, B:120:0x01b5, B:121:0x01b7, B:118:0x01ad, B:119:0x01af, B:116:0x01a5, B:111:0x0179, B:108:0x016d, B:109:0x016f, B:107:0x016b, B:89:0x0135, B:90:0x0137, B:98:0x014f] A[DONT_GENERATE, DONT_INLINE]
      0x0150: PHI (r11v5 boolean) = 
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v3 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
      (r11v1 boolean)
     binds: [B:125:0x01db, B:132:0x01ee, B:134:0x01f2, B:135:0x01f4, B:128:0x01e5, B:123:0x01d3, B:120:0x01b5, B:121:0x01b7, B:118:0x01ad, B:119:0x01af, B:116:0x01a5, B:111:0x0179, B:108:0x016d, B:109:0x016f, B:107:0x016b, B:89:0x0135, B:90:0x0137, B:98:0x014f] A[DONT_GENERATE, DONT_INLINE]
      0x0150: PHI (r15v5 boolean) = 
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v3 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
      (r15v1 boolean)
     binds: [B:125:0x01db, B:132:0x01ee, B:134:0x01f2, B:135:0x01f4, B:128:0x01e5, B:123:0x01d3, B:120:0x01b5, B:121:0x01b7, B:118:0x01ad, B:119:0x01af, B:116:0x01a5, B:111:0x0179, B:108:0x016d, B:109:0x016f, B:107:0x016b, B:89:0x0135, B:90:0x0137, B:98:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(int i10, List<com.android.camera.data.data.d> list) {
        String str;
        boolean z4;
        if (list == null) {
            Log.e("ComponentRunningShine", "determineStatus specifiedItems are null", new Object[0]);
            return false;
        }
        boolean zI = false;
        boolean z7 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean zI2 = false;
        boolean zM = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        for (com.android.camera.data.data.d dVar : list) {
            if (dVar != null) {
                str = dVar.f12804p;
                str.getClass();
                switch (str) {
                    case "1":
                    case "3":
                    case "4":
                    case "5":
                    case "6":
                    case "9":
                    case "11":
                    case "14":
                    case "15":
                        z4 = true;
                        zI = I(i10, this.f21792a);
                        if (z7) {
                            break;
                        } else {
                            boolean z16 = (com.android.camera.data.data.h.p0(i10, this.f21798e0) || !SessionDescription.SUPPORTED_SDP_VERSION.equals(com.android.camera.data.data.j.u())) ? z4 : false;
                            z7 = z16;
                            break;
                        }
                        break;
                    case "2":
                        if (!z7) {
                            z4 = true;
                            if (!com.android.camera.data.data.j.F(i10, true) || !com.android.camera.data.data.h.p0(i10, this.f21798e0)) {
                            }
                            z7 = z16;
                            break;
                        }
                        break;
                    case "7":
                        if (!z10) {
                            int iK = com.android.camera.data.data.h.K();
                            if (this.f21809k) {
                                if (iK != 0) {
                                    z10 = true;
                                }
                            } else if (iK != P0.d.f6479w && iK != P0.d.f6480x && iK > 0) {
                                if ((iK >> 16) != 21) {
                                    z10 = true;
                                }
                            }
                            break;
                        }
                        break;
                    case "8":
                        if (com.android.camera.data.data.h.e1()) {
                            z14 = true;
                            break;
                        }
                        break;
                    case "10":
                        if (!z11) {
                            z11 = !((Q) Z.a.i().v(Q.class)).g().equals(SessionDescription.SUPPORTED_SDP_VERSION);
                        }
                        break;
                    case "16":
                        if (!zI2) {
                            zI2 = com.android.camera.data.data.v.I(i10);
                        }
                        break;
                    case "17":
                        if (((b0.Q) Z.a.a().v(b0.Q.class)).isSwitchOn(this.mCurrentMode) || ((b0.S) Z.a.a().v(b0.S.class)).j()) {
                            z12 = true;
                            break;
                        }
                        break;
                    case "18":
                        if (com.android.camera.data.data.h.U() != 0) {
                            z13 = true;
                            break;
                        }
                        break;
                    case "20":
                        if (!zM) {
                            zM = com.android.camera.data.data.v.M(i10);
                        }
                        break;
                    case "21":
                        z15 = C3290b.Y() && Float.parseFloat(com.android.camera.data.data.v.i0()) > 0.0f;
                        break;
                    default:
                        if (C0636v0.e(str) && !z7) {
                            z7 = com.android.camera.data.data.h.p0(i10, this.f21798e0) || !SessionDescription.SUPPORTED_SDP_VERSION.equals(com.android.camera.data.data.j.u());
                        }
                        break;
                }
            }
        }
        return zI || z7 || z10 || z11 || zI2 || z12 || z13 || z14 || zM || z15;
    }

    public final ArrayList k() {
        List<com.android.camera.data.data.d> list = this.mItems;
        ArrayList arrayList = new ArrayList();
        for (com.android.camera.data.data.d dVar : list) {
            dVar.f12804p.getClass();
            arrayList.add(dVar);
        }
        return arrayList;
    }

    public final List<com.android.camera.data.data.d> y() {
        return this.mItems;
    }

    public final boolean z() {
        return !C3290b.Z() && C0998h.N3(this.f21801g) && C0998h.R3(this.f21801g);
    }
}
