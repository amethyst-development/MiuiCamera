package u2;

import A.C0644w3;
import P5.C0998h;
import android.content.res.Resources;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.android.camera.R;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import defpackage.C0491;
import java.util.ArrayList;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static g a(String key) {
        g gVar;
        String[] stringArray;
        l.f(key, "key");
        switch (key.hashCode()) {
            case -1782859454:
                if (key.equals("pref_camera_handle_wheel")) {
                    Resources resources = Global.getContext().getResources();
                    boolean z4 = C3593b.f29847h;
                    C3593b c3593b = C3593b.C0436b.f29857a;
                    c3593b.e();
                    String[] stringArray2 = resources.getStringArray(R.array.do_res_0x7f030036);
                    l.e(stringArray2, "getStringArray(...)");
                    c3593b.e();
                    String[] stringArray3 = resources.getStringArray(R.array.dp);
                    l.e(stringArray3, "getStringArray(...)");
                    String string = resources.getString(R.string.f6c);
                    l.e(string, "getString(...)");
                    c3593b.e();
                    gVar = new g("pref_camera_handle_wheel", stringArray2, stringArray3, null, string, true, R.string.g9c, null, 256);
                    return gVar;
                }
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
            case -1374884777:
                if (key.equals("pref_camera_main_back_default_focal")) {
                    String strValueOf = String.valueOf(Math.round(Ag.a.z(C0998h.o(F3.f.T().O(F3.f.T().x())))));
                    String[] strArrC0 = C3593b.C0436b.f29857a.e.c0();
                    G g2 = new G(2);
                    g2.a(strValueOf);
                    g2.b(strArrC0);
                    ArrayList arrayList = (ArrayList) g2.b;
                    String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                    ArrayList arrayList2 = new ArrayList(strArr.length);
                    for (String str : strArr) {
                        arrayList2.add(str + "mm");
                    }
                    return new g("pref_camera_main_back_default_focal", (String[]) arrayList2.toArray(new String[0]), strArr, null, strValueOf, true, R.string.fs6, new C0644w3(17), 128);
                }
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
            case -429350087:
                if (key.equals("pref_camera_image_format_key")) {
                    String[] stringArray4 = Global.getContext().getResources().getStringArray(R.array.e2);
                    l.e(stringArray4, "getStringArray(...)");
                    String[] stringArray5 = Global.getContext().getResources().getStringArray(R.array.e2);
                    l.e(stringArray5, "getStringArray(...)");
                    boolean z7 = C3593b.f29847h;
                    C3593b c3593b2 = C3593b.C0436b.f29857a;
                    boolean zJ0 = c3593b2.J0();
                    C0491 c0491 = c3593b2.e;
                    if (!zJ0) {
                        stringArray = c0491.i6() ? Global.getContext().getResources().getStringArray(R.array.e6) : Global.getContext().getResources().getStringArray(R.array.e5);
                    } else if (c0491.i6()) {
                        c3593b2.z();
                        stringArray = Global.getContext().getResources().getStringArray(R.array.e4);
                    } else {
                        stringArray = Global.getContext().getResources().getStringArray(R.array.e3);
                    }
                    String[] strArr2 = stringArray;
                    String string2 = Global.getContext().getResources().getString(R.string.ge2);
                    l.e(string2, "getString(...)");
                    return new g("pref_camera_image_format_key", stringArray4, stringArray5, strArr2, string2, false, R.string.ga4, new Mf.f(13), 128);
                }
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
            case -22813141:
                if (key.equals("pref_camera_handle_button")) {
                    Resources resources2 = Global.getContext().getResources();
                    boolean z10 = C3593b.f29847h;
                    C3593b c3593b3 = C3593b.C0436b.f29857a;
                    c3593b3.e();
                    String[] stringArray6 = resources2.getStringArray(R.array.dk);
                    l.e(stringArray6, "getStringArray(...)");
                    c3593b3.e();
                    String[] stringArray7 = resources2.getStringArray(R.array.dl);
                    l.e(stringArray7, "getStringArray(...)");
                    String string3 = resources2.getString(R.string.f60);
                    l.e(string3, "getString(...)");
                    c3593b3.e();
                    gVar = new g("pref_camera_handle_button", stringArray6, stringArray7, null, string3, true, R.string.g9b, null, 256);
                    return gVar;
                }
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
            case 498142611:
                if (key.equals("pref_camera_watermark_type_key")) {
                    String[] stringArray8 = Global.getContext().getResources().getStringArray(R.array.ee);
                    l.e(stringArray8, "getStringArray(...)");
                    String[] stringArray9 = Global.getContext().getResources().getStringArray(R.array.ef);
                    l.e(stringArray9, "getStringArray(...)");
                    String str2 = Global.getContext().getResources().getStringArray(R.array.ef)[0];
                    l.e(str2, "get(...)");
                    return new g("pref_camera_watermark_type_key", stringArray8, stringArray9, null, str2, false, R.string.gi0, null, TypedValues.CycleType.TYPE_PATH_ROTATE);
                }
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
            case 773624681:
                if (key.equals("pref_camera_handle_ring")) {
                    Resources resources3 = Global.getContext().getResources();
                    String[] stringArray10 = resources3.getStringArray(R.array.ds);
                    l.e(stringArray10, "getStringArray(...)");
                    String[] stringArray11 = resources3.getStringArray(R.array.dt);
                    l.e(stringArray11, "getStringArray(...)");
                    String string4 = resources3.getString(R.string.f6p);
                    l.e(string4, "getString(...)");
                    gVar = new g("pref_camera_handle_ring", stringArray10, stringArray11, null, string4, true, R.string.g9g, null, 384);
                    return gVar;
                }
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
            case 773658883:
                if (key.equals("pref_camera_handle_snap")) {
                    Resources resources4 = Global.getContext().getResources();
                    String[] stringArray12 = resources4.getStringArray(R.array.dm);
                    l.e(stringArray12, "getStringArray(...)");
                    String[] stringArray13 = resources4.getStringArray(R.array.dn);
                    l.e(stringArray13, "getStringArray(...)");
                    String string5 = resources4.getString(R.string.f65);
                    l.e(string5, "getString(...)");
                    boolean z11 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e();
                    gVar = new g("pref_camera_handle_snap", stringArray12, stringArray13, null, string5, true, R.string.f5k, null, 256);
                    return gVar;
                }
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
            case 773868812:
                if (key.equals("pref_camera_handle_zoom")) {
                    Resources resources5 = Global.getContext().getResources();
                    String[] stringArray14 = resources5.getStringArray(R.array.dq);
                    l.e(stringArray14, "getStringArray(...)");
                    String[] stringArray15 = resources5.getStringArray(R.array.dr);
                    l.e(stringArray15, "getStringArray(...)");
                    String string6 = resources5.getString(R.string.f6q);
                    l.e(string6, "getString(...)");
                    boolean z12 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e();
                    gVar = new g("pref_camera_handle_zoom", stringArray14, stringArray15, null, string6, true, R.string.g9d, null, 256);
                    return gVar;
                }
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
            case 1101417378:
                if (key.equals("pref_metering_weight")) {
                    String[] stringArray16 = Global.getContext().getResources().getStringArray(R.array.dy);
                    l.e(stringArray16, "getStringArray(...)");
                    String[] stringArray17 = Global.getContext().getResources().getStringArray(R.array.e0);
                    l.e(stringArray17, "getStringArray(...)");
                    return new g("pref_metering_weight", stringArray16, stringArray17, Global.getContext().getResources().getStringArray(R.array.dz), SessionDescription.SUPPORTED_SDP_VERSION, false, R.string.fkl, null, 384);
                }
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
            case 1613717468:
                if (key.equals("pref_video_encoder_key")) {
                    Resources resources6 = Global.getContext().getResources();
                    boolean z13 = C3593b.f29847h;
                    String strI7 = C3593b.C0436b.f29857a.e.i7();
                    int i10 = R.string.ggk;
                    boolean zA = l.a(strI7, resources6.getString(R.string.ggk));
                    String[] stringArray18 = resources6.getStringArray(R.array.e_);
                    l.e(stringArray18, "getStringArray(...)");
                    String[] stringArray19 = Global.getContext().getResources().getStringArray(R.array.ea);
                    l.e(stringArray19, "getStringArray(...)");
                    String[] stringArray20 = resources6.getStringArray(R.array.e9);
                    if (!zA) {
                        i10 = R.string.ggj;
                    }
                    String string7 = resources6.getString(i10);
                    l.e(string7, "getString(...)");
                    return new g("pref_video_encoder_key", stringArray18, stringArray19, stringArray20, string7, true, R.string.ggp, null, 384);
                }
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
            case 1934228025:
                if (key.equals("pref_camera_jpegquality_key")) {
                    String[] stringArray21 = Global.getContext().getResources().getStringArray(R.array.dw);
                    l.e(stringArray21, "getStringArray(...)");
                    String[] stringArray22 = Global.getContext().getResources().getStringArray(R.array.dx);
                    l.e(stringArray22, "getStringArray(...)");
                    boolean z14 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                    String string8 = Global.getContext().getResources().getString(R.string.g_l);
                    l.e(string8, "getString(...)");
                    return new g("pref_camera_jpegquality_key", stringArray21, stringArray22, null, string8, true, R.string.g_p, null, 384);
                }
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
            default:
                throw new IllegalArgumentException("unknown preference key: ".concat(key));
        }
    }
}
