package b6;

import A.C0594m2;
import A.N2;
import A.O;
import A.Q;
import Ae.a;
import D5.f;
import E2.x;
import H.m;
import Hg.g;
import L9.r;
import P5.RunnableC1011n0;
import Xb.I;
import Xe.G;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.location.Location;
import android.text.TextUtils;
import android.util.Size;
import b3.C1345e;
import b6.C1353b;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import e0.q;
import f0.C2300b;
import f6.C2340e;
import java.io.ByteArrayOutputStream;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import kotlin.jvm.internal.l;
import ma.C2972a;
import n9.C3012E;
import org.json.JSONException;
import org.json.JSONObject;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;
import we.C3601a;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends Ud.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f11369o = "/data/vendor/camera/";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f11370c;
    public final m d;
    public final m e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Location f11371f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<Size> f11372g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f11373h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f11374i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Size f11375j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f11376k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f11377l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f11378m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f11379n;

    /* JADX WARN: Removed duplicated region for block: B:120:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0382  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e(Location location, List<Size> list, float f10, int i10, boolean z4, int i11, int i12, float f11, Size size, boolean z7) throws JSONException {
        boolean z10;
        boolean z11;
        String str;
        Object obj;
        String str2;
        String str3;
        String str4;
        String str5;
        Object obj2;
        String str6;
        String str7;
        String str8;
        Size size2;
        Object obj3;
        String str9;
        boolean z12;
        int i13;
        int i14;
        this.f11376k = "";
        this.f11377l = null;
        this.f11378m = false;
        this.f11371f = location;
        this.f11372g = list;
        this.f11373h = f10;
        this.f11374i = i10;
        this.f11375j = size;
        this.f11370c = f11;
        this.f11379n = z7;
        if (f11 < 3.001f) {
            f11369o = "/mnt/vendor/persist/camera/";
        }
        list.sort(new c(0));
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        this.d = c2300b.j();
        this.e = (c2300b.g() && c2300b.f21783h == 188) ? c2300b.f21782g : null;
        m mVar = this.d;
        if (mVar == null || "super_moon_reset".equals(mVar.f3225a) || "punch_in_location".equals(this.d.f3225a)) {
            z10 = false;
            z11 = false;
        } else {
            m mVar2 = this.d;
            int i15 = mVar2.b;
            boolean z13 = i15 != 11;
            boolean z14 = i15 != 11;
            Bitmap bitmap = mVar2.f3234m;
            z10 = z14;
            z11 = z13;
            if (bitmap != null) {
                z10 = z14;
                z11 = z13;
                if (!bitmap.isRecycled()) {
                    this.f8792a |= 32;
                    z10 = z14;
                    z11 = z13;
                }
            }
        }
        m mVar3 = this.e;
        boolean z15 = z11;
        if (mVar3 != null) {
            z15 = z11;
            if (!"super_moon_reset".equals(mVar3.f3225a)) {
                Bitmap bitmap2 = this.e.f3234m;
                z15 = z11;
                if (bitmap2 != null) {
                    z15 = z11;
                    if (!bitmap2.isRecycled()) {
                        this.f8792a |= 128;
                        z15 = true;
                    }
                }
            }
        }
        C3012E c3012e = C3012E.f26691a;
        if (C3012E.f()) {
            if (r.c()) {
                if (j.L()) {
                    this.f8792a |= 268435456;
                }
                this.f8792a |= 262144;
                String str10 = c3012e.a().l().f28812c.f30047m;
                if (str10 == null) {
                    l.n("position");
                    throw null;
                }
                if ("in".equals(str10)) {
                    this.f8792a |= 524288;
                } else if ("with".equals(str10)) {
                    this.f8792a |= 2097152;
                } else {
                    this.f8792a |= 1048576;
                }
            } else {
                Log.d("MIVIWatermarkTag", "initType: Watermark is not support, return.", new Object[0]);
            }
        } else if (h.U0() && Ti.b.o()) {
            boolean zO = Ti.b.o();
            q qVarF = Z.a.f();
            m mVar4 = (163 == qVarF.B(qVarF.f21573r) && zO) ? c2300b.f21781f : null;
            this.d = mVar4;
            Bitmap bitmap3 = mVar4.f3234m;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                this.f8792a |= 1;
                this.f11378m = true;
            }
        } else {
            if (!z15 && h.L0()) {
                int i16 = this.f8792a | (h.m0() ? 1 : 0);
                this.f8792a = i16;
                int i17 = i16 | (h.Y0() ? 2 : 0);
                this.f8792a = i17;
                this.f8792a = i17 | (!I.b(Global.getContext()) ? 0 : 1073741824);
            }
            if (!z10) {
                D5.b.a().getClass();
                if (D5.b.b()) {
                    if (j.L()) {
                        this.f8792a |= 268435456;
                    }
                    o.G();
                    D5.b.a().getClass();
                    D5.b.c();
                    o.p0();
                    if (o.q0()) {
                        this.f8792a |= 131072;
                        boolean zG = Z.a.f().g("pref_leica100_watermark_time", true);
                        D5.b.a().getClass();
                        boolean zE = D5.b.e();
                        boolean zR0 = o.r0();
                        if (zG || zE) {
                            this.f8792a |= zG ? 8 : 0;
                            if (zE) {
                                String strD = C2972a.d(location);
                                this.f11376k = strD;
                                if (strD.isEmpty()) {
                                    this.f8792a = (zG ? 0 : 4) | this.f8792a;
                                } else {
                                    this.f8792a |= 16;
                                }
                            }
                        } else {
                            this.f8792a |= 4;
                        }
                        if (!zR0) {
                            this.f8792a |= 536870912;
                        }
                    } else {
                        boolean z16 = C3593b.f29847h;
                        C3593b c3593b = C3593b.C0436b.f29857a;
                        c3593b.getClass();
                        this.f11377l = c3593b.o();
                        if (!o.G()) {
                            D5.b.a().getClass();
                            if (D5.b.c() || this.f11377l != null) {
                                this.f8792a |= o.G() ? 16384 : 0;
                                D5.b.a().getClass();
                                if (D5.b.c()) {
                                    String strD2 = C2972a.d(location);
                                    this.f11376k = strD2;
                                    if (strD2.isEmpty()) {
                                        this.f8792a |= o.G() ? 0 : 8192;
                                    } else {
                                        this.f8792a |= 32768;
                                    }
                                }
                                if (this.f11377l != null) {
                                    this.f8792a |= 65536;
                                }
                            } else {
                                this.f8792a |= 8192;
                            }
                            if (!o.p0()) {
                                this.f8792a |= 536870912;
                            }
                        }
                    }
                }
            }
        }
        if (this.f8792a != 0) {
            HashMap map = new HashMap();
            map.put("version", Float.valueOf(f11));
            map.put("pictureSavePath", f11369o);
            String str11 = "height";
            if ((this.f8792a & 32) != 0) {
                m mVar5 = this.d;
                int iE = e(mVar5.f3234m, mVar5.f3225a);
                map.put("aiKey", this.d.f3225a);
                map.put("aiPictureNum", Integer.valueOf(iE));
                map.put("orientationApp", Integer.valueOf(i12));
                m mVar6 = this.d;
                int[] iArrRemove = mVar6.f3235n.remove(0L);
                iArrRemove = iArrRemove == null ? mVar6.f3231j : iArrRemove;
                int i18 = iArrRemove[0];
                int i19 = iArrRemove[1];
                Rect rect = this.d.f3232k;
                int iWidth = rect.width();
                int iHeight = rect.height();
                boolean z17 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if ((!C3594c.d() || C3299k.a() || C3299k.b()) && !C3594c.f29859c) {
                    i13 = iWidth;
                } else {
                    int i20 = ((i11 - i12) + CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY) % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
                    if (i20 != 0) {
                        int i21 = 180;
                        if (i20 == 180) {
                            if (Arrays.equals(iArrRemove, this.d.f3230i)) {
                                i21 = 180;
                            } else {
                                if (C3594c.f29859c) {
                                    i21 = 180;
                                } else {
                                    i21 = 180;
                                    if (i11 == 180) {
                                    }
                                }
                                if (i12 == 0) {
                                    i18 = iWidth - iArrRemove[3];
                                    i19 = iArrRemove[0];
                                } else if (i12 == i21) {
                                    i18 = iArrRemove[1];
                                    i19 = iHeight - iArrRemove[2];
                                }
                                i13 = iHeight;
                                iHeight = iWidth;
                            }
                            iWidth = iHeight;
                            iHeight = iWidth;
                            if (i12 == 0) {
                            }
                            i13 = iHeight;
                            iHeight = iWidth;
                        } else {
                            iWidth = iHeight;
                            iHeight = iWidth;
                            if (i12 == 0) {
                            }
                            i13 = iHeight;
                            iHeight = iWidth;
                        }
                    }
                }
                if (!C3594c.f29859c || (!(Z.a.f().K() && i12 == 90) && (Z.a.f().K() || i12 != 270))) {
                    i14 = 2;
                } else {
                    i14 = 2;
                    i18 = i13 - iArrRemove[2];
                    i19 = iHeight - iArrRemove[3];
                }
                HashMap map2 = new HashMap(i14);
                C0594m2.l(i18, map2, "x", i19, "y");
                map.put("aiStartPoint", map2);
                HashMap map3 = new HashMap(i14);
                C0594m2.l(i13, map3, "width", iHeight, "height");
                map.put("watermarkPreviewSize", map3);
                HashMap map4 = new HashMap(i14);
                map4.put("width", Integer.valueOf(this.d.f3234m.getWidth()));
                map4.put("height", Integer.valueOf(this.d.f3234m.getHeight()));
                map.put("aiWatermarkSize", map4);
            }
            if ((this.f8792a & 128) != 0) {
                m mVar7 = this.e;
                int iE2 = e(mVar7.f3234m, mVar7.f3225a);
                map.put("smTextKey", this.e.f3225a);
                map.put("smTextPictureNum", Integer.valueOf(iE2));
                HashMap map5 = new HashMap(2);
                map5.put("x", Integer.valueOf(this.e.f3230i[0]));
                map5.put("y", Integer.valueOf(this.e.f3230i[1]));
                map.put("smTextStartPoint", map5);
                HashMap map6 = new HashMap(2);
                map6.put("width", Integer.valueOf(this.e.f3232k.width()));
                map6.put("height", Integer.valueOf(this.e.f3232k.height()));
                map.put("watermarkPreviewSize", map6);
                HashMap map7 = new HashMap(2);
                map7.put("width", Integer.valueOf(this.e.f3234m.getWidth()));
                map7.put("height", Integer.valueOf(this.e.f3234m.getHeight()));
                map.put("textWatermarkSize", map7);
            }
            int i22 = this.f8792a;
            int i23 = i22 & 1;
            int i24 = 4096;
            if (i23 == 0 && (i22 & 2) == 0) {
                obj2 = "time";
                str2 = " ";
                str5 = "MIVIWatermarkTag";
            } else {
                if (i23 != 0 && (i22 & 2) != 0) {
                    map.put("modelPosition", String.valueOf(o.p()));
                }
                String str12 = "deviceCreateSize";
                String str13 = "devicePosition";
                if ((this.f8792a & 1) == 0 || this.f11378m) {
                    str = "deviceCreateSize";
                    obj = "time";
                    str2 = " ";
                    str3 = "devicePosition";
                    str4 = "height";
                    str5 = "MIVIWatermarkTag";
                } else {
                    Iterator<Size> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            str6 = str12;
                            str7 = str13;
                            str8 = str11;
                            size2 = null;
                            break;
                        }
                        Size next = it.next();
                        if (next.getWidth() <= i24) {
                            float fO = g.o(next);
                            str6 = str12;
                            str7 = str13;
                            str8 = str11;
                            float fPow = (int) Math.pow(10.0d, 1.0d);
                            if (Math.round(this.f11373h * fPow) == Math.round(fO * fPow)) {
                                size2 = new Size(next.getWidth(), next.getHeight());
                                break;
                            }
                        } else {
                            str6 = str12;
                            str7 = str13;
                            str8 = str11;
                        }
                        str12 = str6;
                        str11 = str8;
                        str13 = str7;
                        i24 = 4096;
                    }
                    size2 = size2 == null ? new Size(4096, 3072) : size2;
                    float fMin = Math.min(size2.getWidth(), size2.getHeight()) / 3000.0f;
                    C1353b c1353b = C1353b.a.f11365a;
                    String strG = o.g();
                    boolean z18 = !I.b(Global.getContext());
                    boolean z19 = z4 && (i11 == 0 || i11 == 180);
                    boolean z20 = C3593b.f29847h;
                    C3593b c3593b2 = C3593b.C0436b.f29857a;
                    String strP = c3593b2.p();
                    String strG2 = N2.g(" ", c3593b2.q());
                    str5 = "MIVIWatermarkTag";
                    C1352a c1352a = new C1352a(strG, fMin, z18, z19, strP, strG2);
                    str2 = " ";
                    C1352a c1352a2 = c1353b.f11354a;
                    if (c1352a2 == null || !c1352a2.equals(c1352a)) {
                        c1353b.f11354a = c1352a;
                        AtomicInteger atomicInteger = c1353b.b;
                        obj3 = "time";
                        if (atomicInteger.incrementAndGet() == 20) {
                            atomicInteger.set(1);
                        }
                        Bitmap bitmapM = C2340e.r(f.c(strP), strG, fMin, z18, strP, strG2).m();
                        Locale locale = Locale.SIMPLIFIED_CHINESE;
                        String strE = androidx.concurrent.futures.a.e(atomicInteger.get(), "_DeviceWatermark.png");
                        int iD = d(bitmapM, strE);
                        c1353b.f11357g = bitmapM.getWidth();
                        c1353b.f11358h = bitmapM.getHeight();
                        c1353b.f11359i = iD;
                        c1353b.f11360j = strE;
                    } else {
                        obj3 = "time";
                    }
                    map.put("deviceDataSize", Integer.valueOf(c1353b.f11359i));
                    map.put("deviceName", c1353b.f11360j);
                    HashMap map8 = new HashMap(2);
                    map8.put("width", Integer.valueOf(c1353b.f11357g));
                    Integer numValueOf = Integer.valueOf(c1353b.f11358h);
                    str4 = str8;
                    map8.put(str4, numValueOf);
                    map.put("deviceWatermarkSize", map8);
                    HashMap map9 = new HashMap(2);
                    map9.put("width", Integer.valueOf(size2.getWidth()));
                    map9.put(str4, Integer.valueOf(size2.getHeight()));
                    str = str6;
                    map.put(str, map9);
                    str3 = str7;
                    map.put(str3, String.valueOf(o.o()));
                    obj = obj3;
                }
                if ((this.f8792a & 1) != 0 && this.f11378m) {
                    Bitmap bitmap4 = this.d.f3234m;
                    C1353b c1353b2 = C1353b.a.f11365a;
                    Bitmap bitmap5 = c1353b2.f11355c;
                    if (bitmap5 == null || !bitmap5.equals(bitmap4)) {
                        c1353b2.f11355c = bitmap4;
                        AtomicInteger atomicInteger2 = c1353b2.d;
                        if (atomicInteger2.incrementAndGet() == 20) {
                            atomicInteger2.set(1);
                        }
                        String strE2 = androidx.concurrent.futures.a.e(atomicInteger2.get(), "_PunchInWatermark.png");
                        int iD2 = d(bitmap4, strE2);
                        c1353b2.f11361k = bitmap4.getWidth();
                        c1353b2.f11362l = bitmap4.getHeight();
                        c1353b2.f11363m = iD2;
                        c1353b2.f11364n = strE2;
                    }
                    map.put("deviceDataSize", Integer.valueOf(c1353b2.f11363m));
                    map.put("deviceName", c1353b2.f11364n);
                    HashMap map10 = new HashMap(2);
                    map10.put("width", Integer.valueOf(c1353b2.f11361k));
                    map10.put(str4, Integer.valueOf(c1353b2.f11362l));
                    map.put("deviceWatermarkSize", map10);
                    int iMax = Math.max(this.d.f3232k.width(), this.d.f3232k.height());
                    int iMin = Math.min(this.d.f3232k.width(), this.d.f3232k.height());
                    if (z4) {
                        Size size3 = this.f11375j;
                        iMin = (int) ((Math.min(size3.getWidth(), size3.getHeight()) / Math.max(size3.getWidth(), size3.getHeight())) * iMax);
                    }
                    HashMap map11 = new HashMap(2);
                    C0594m2.l(iMax, map11, "width", iMin, str4);
                    map.put(str, map11);
                    map.put(str3, String.valueOf(o.m()));
                    map.put("isPunchIn", Boolean.valueOf(this.f11378m));
                }
                if ((this.f8792a & 2) != 0) {
                    Object obj4 = obj;
                    map.put(obj4, x.j());
                    map.put(str3, String.valueOf(o.q()));
                    obj2 = obj4;
                } else {
                    obj2 = obj;
                }
            }
            int i25 = this.f8792a;
            int i26 = 4 & i25;
            boolean z21 = this.f11379n;
            String str14 = "XIAOMI";
            if (i26 == 0 && (8 & i25) == 0 && (i25 & 16) == 0 && (i25 & 256) == 0 && (i25 & 512) == 0 && (i25 & 1024) == 0 && (i25 & 2048) == 0 && (i25 & 4096) == 0) {
                str9 = str2;
            } else {
                boolean z22 = C3593b.f29847h;
                C3593b c3593b3 = C3593b.C0436b.f29857a;
                String strP2 = c3593b3.p();
                String strQ = c3593b3.q();
                if (TextUtils.isEmpty(strP2) || TextUtils.isEmpty(strQ)) {
                    str9 = str2;
                    map.put("brand", C3594c.f29862h);
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(strP2);
                    str9 = str2;
                    sb2.append(str9);
                    sb2.append(strQ);
                    map.put("brand", sb2.toString());
                }
                if (TextUtils.isEmpty(strP2)) {
                    int i27 = Ae.a.f918a;
                    strP2 = "XIAOMI";
                }
                strQ = TextUtils.isEmpty(strQ) ? "PHONE" : strQ;
                map.put("logo", strP2);
                map.put("name", strQ);
                map.put(obj2, x.j());
                map.put("location", this.f11376k);
                map.put("supportWCG", Boolean.valueOf(z21));
            }
            int i28 = this.f8792a;
            if ((8192 & i28) != 0 || (16384 & i28) != 0 || (i28 & 32768) != 0 || (i28 & 65536) != 0) {
                String str15 = this.f11377l;
                if (str15 != null) {
                    map.put("marketCopy", str15);
                }
                boolean z23 = C3593b.f29847h;
                C3593b c3593b4 = C3593b.C0436b.f29857a;
                String strP3 = c3593b4.p();
                String strQ2 = c3593b4.q();
                String str16 = o.p0() ? "#FF000000" : "#FFFFFFFF";
                int i29 = Ae.a.f918a;
                C3601a c3601aA = a.C0002a.a(strP3, strQ2, str16, false);
                map.put(obj2, x.j());
                map.put("location", this.f11376k);
                map.put("logo", strP3);
                map.put("seriesName", c3601aA.f29916a);
                map.put("versionNum", c3601aA.b);
                map.put("versionNumColor", str16);
                map.put("versionName", c3601aA.d);
            }
            int i30 = this.f8792a;
            if ((i30 & 262144) != 0) {
                map.put("watermark_type", Integer.valueOf(i30));
                boolean z24 = C3593b.f29847h;
                C3593b c3593b5 = C3593b.C0436b.f29857a;
                String strP4 = c3593b5.p();
                String strQ3 = c3593b5.q();
                if (TextUtils.isEmpty(strP4) || TextUtils.isEmpty(strQ3)) {
                    map.put("brand", C3594c.f29862h);
                } else {
                    map.put("brand", strP4 + str9 + strQ3);
                }
                if (TextUtils.isEmpty(strP4)) {
                    int i31 = Ae.a.f918a;
                } else {
                    str14 = strP4;
                }
                String str17 = TextUtils.isEmpty(strQ3) ? "PHONE" : strQ3;
                map.put("logo", str14);
                map.put("name", str17);
                map.put("supportWCG", Boolean.valueOf(z21));
                final com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                bVarA.Y(str14, str17);
                bVarA.Z(z21);
                Path path = FileSystems.getDefault().getPath(String.valueOf(bVarA.f18246a), new String[0]);
                map.put("cloud_resource_path", path.getParent().getParent().getFileName().resolve(path.getParent().getFileName()).resolve(path.getFileName()).toString());
                Calendar calendar = Calendar.getInstance();
                String[] strArr = Z5.a.b;
                HashMap map12 = new HashMap(strArr.length);
                for (String str18 : strArr) {
                    map12.put(str18, new SimpleDateFormat(str18, Locale.SIMPLIFIED_CHINESE).format(calendar.getTime()));
                }
                Date date = calendar.getTime();
                l.f(date, "date");
                L8.a aVar = new L8.a(date);
                int i32 = aVar.f4809j;
                String[] strArr2 = M8.a.f5184a;
                We.j jVar = new We.j("${yearGan}", strArr2[aVar.f4808i + 1]);
                String[] strArr3 = M8.a.b;
                map12.putAll(G.L(jVar, new We.j("${yearZhi}", strArr3[i32 + 1]), new We.j("${monthGan}", strArr2[aVar.f4806g + 1]), new We.j("${monthZhi}", strArr3[aVar.f4807h + 1]), new We.j("${dayGan}", strArr2[aVar.e + 1]), new We.j("${dayZhi}", strArr3[aVar.f4805f + 1]), new We.j("${jieQi}", aVar.a()), new We.j("${yearShengXiao}", M8.a.e[i32 + 1]), new We.j("${monthInChinese}", aVar.b()), new We.j("${dayInChinese}", M8.a.f5186f[aVar.f4804c])));
                map.put("time_elements", map12);
                final boolean zE2 = C1345e.e(Global.getApplication());
                Log.i(str5, O.b("takePhoto->isAllowShowLocation->", zE2), new Object[0]);
                boolean zEquals = bVarA.o().equals("location_address_list");
                n9.I i33 = bVarA.f18248f;
                if (zEquals) {
                    int iJ = i33.j();
                    if (iJ < 1) {
                        z12 = false;
                        bVarA.h(false);
                    } else {
                        z12 = false;
                        String strD3 = C1345e.d(iJ, false);
                        HashMap map13 = new HashMap();
                        map13.put("location_address_list", strD3);
                        map.put("location_elements", map13);
                        if (zE2) {
                            bVarA.P(Global.getApplication(), iJ, strD3);
                        } else {
                            bVarA.h(false);
                        }
                    }
                } else {
                    HashMap map14 = new HashMap();
                    Location location2 = this.f11371f;
                    final String strD4 = C2972a.d(location2);
                    final String strC = C1345e.c(Global.getContext(), location2);
                    map14.put("location_latlng", strD4);
                    map14.put("location_address", strC);
                    map.put("location_elements", map14);
                    if (zE2) {
                        bVarA.Q(Global.getApplication(), strD4, strC);
                    } else {
                        bVarA.h(false);
                    }
                    if (bVarA.y()) {
                        i33.o().forEach(new BiConsumer() { // from class: b6.d
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj5, Object obj6) {
                                String str19 = (String) obj5;
                                String str20 = (String) obj6;
                                String strSubstring = str19.substring(str19.lastIndexOf(95) + 1);
                                boolean z25 = zE2;
                                com.xiaomi.cam.watermark.b bVar = bVarA;
                                if (z25) {
                                    bVar.U(Global.getApplication(), strSubstring, strD4, strC);
                                } else if (str20.equals("off") || str20.equals("location_latlng") || str20.equals("location_address")) {
                                    bVar.i(strSubstring, false);
                                }
                            }
                        });
                    }
                    z12 = false;
                }
                boolean zE3 = C1345e.e(Global.getContext());
                if (!zE3) {
                    bVarA.h(z12);
                }
                if (bVarA.y()) {
                    for (Map.Entry entry : i33.o().entrySet()) {
                        String str19 = (String) entry.getKey();
                        String str20 = (String) entry.getValue();
                        String strSubstring = str19.substring(str19.lastIndexOf(95) + 1);
                        if (!zE3 && (str20.equals("off") || str20.equals("location_latlng") || str20.equals("location_address"))) {
                            bVarA.i(strSubstring, false);
                        }
                    }
                }
                bVarA.I();
                map.put("cloud_json_name", bVarA.l().f());
            }
            map.put("frameRatio", Integer.valueOf(this.f11374i));
            map.put("frontCamera", Boolean.valueOf(Z.a.f().K()));
            this.b = new JSONObject(map);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    public static int d(Bitmap bitmap, String str) {
        int length;
        byte[] byteArray = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 98, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
                length = byteArray.length;
                try {
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                    Log.w("MIVIWatermarkTag", "Failed to get device watermark png data", new Object[0]);
                }
            } finally {
            }
        } catch (Exception unused2) {
            length = 0;
        }
        if (Ra.a.c(f11369o, str, byteArray)) {
            Log.d("MIVIWatermarkTag", "Write device watermark to persist dir", new Object[0]);
        } else {
            Log.e("MIVIWatermarkTag", "Failed to write watermark to persist dir", new Object[0]);
        }
        return length;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int e(Bitmap bitmap, String str) {
        AtomicInteger atomicInteger;
        AtomicInteger atomicInteger2;
        C1353b c1353b = C1353b.a.f11365a;
        c1353b.getClass();
        List<String> list = Z5.a.f10422a;
        boolean zContains = list.contains(str);
        HashMap map = c1353b.f11356f;
        HashMap map2 = c1353b.e;
        if (zContains) {
            Bitmap bitmap2 = (Bitmap) map.get(str);
            if (bitmap2 == null || !bitmap2.sameAs(bitmap)) {
                map.put(str, bitmap);
                String strE = Q.e("ic_wp_", str, ".webp");
                if (this.f11370c >= 3.001f) {
                    Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC1011n0(1, bitmap, strE));
                } else if (list.contains(str)) {
                    AtomicInteger atomicInteger3 = (AtomicInteger) map2.get(str);
                    if (atomicInteger3 == null) {
                        atomicInteger3 = new AtomicInteger(0);
                        map2.put(str, atomicInteger3);
                    }
                    if (atomicInteger3.incrementAndGet() == 20) {
                        atomicInteger3.set(1);
                    }
                    Locale locale = Locale.SIMPLIFIED_CHINESE;
                    AtomicInteger atomicInteger4 = (AtomicInteger) map2.get(str);
                    Bg.l.u(CameraSchedulers.sCameraWorkScheduler, new RunnableC1011n0(1, bitmap, (atomicInteger4 == null ? 0 : atomicInteger4.get()) + "_ic_wp_" + str + ".webp"));
                }
                atomicInteger = (AtomicInteger) map2.get(str);
                if (atomicInteger != null) {
                    return 0;
                }
                return atomicInteger.get();
            }
            atomicInteger2 = (AtomicInteger) map2.get(str);
            if (atomicInteger2 != null) {
                return 0;
            }
            return atomicInteger2.get();
        }
        if (!map.containsKey(str)) {
            map.put(str, null);
            String strE2 = Q.e("ic_wp_", str, ".webp");
            if (this.f11370c >= 3.001f) {
            }
            atomicInteger = (AtomicInteger) map2.get(str);
            if (atomicInteger != null) {
            }
        }
        atomicInteger2 = (AtomicInteger) map2.get(str);
        if (atomicInteger2 != null) {
        }
    }
}
