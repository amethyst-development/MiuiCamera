package Pe;

import A.C0636v0;
import O9.c;
import O9.f;
import P5.C0996g;
import P5.C0998h;
import S5.b;
import X.k;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CaptureRequest;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.R;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.android.camera.data.data.h;
import com.android.camera.data.data.w;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.common.base.Ascii;
import d6.J;
import d6.s;
import f0.d0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.l;
import okio.Utf8;
import org.apache.poi.hslf.model.PPFont;
import org.apache.poi.hssf.record.PaletteRecord;
import org.apache.poi.ss.formula.ptg.Area3DPtg;
import org.apache.poi.ss.formula.ptg.AreaErrPtg;
import org.apache.poi.ss.formula.ptg.DeletedArea3DPtg;
import org.apache.poi.ss.formula.ptg.DeletedRef3DPtg;
import org.apache.poi.ss.formula.ptg.MemFuncPtg;
import org.apache.poi.ss.formula.ptg.Ref3DPtg;
import org.apache.poi.ss.formula.ptg.RefErrorPtg;
import org.apache.poi.ss.formula.ptg.RefNPtg;
import org.apache.poi.ss.formula.ptg.RefPtg;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f7934a;

    public static void a(ArrayList arrayList, int i10, String str, String str2, C0996g c0996g) {
        w wVarC = c(str, str2, true, c0996g);
        if (wVarC == null) {
            return;
        }
        if (i10 != -1) {
            arrayList.add(i10, wVarC);
        } else {
            arrayList.add(wVarC);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0076 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static w c(String str, String str2, boolean z4, C0996g c0996g) {
        boolean zY3;
        byte b = 0;
        if (z4) {
            if (str2 == null || c0996g == null) {
                zY3 = false;
                if (!zY3) {
                    return null;
                }
            } else {
                if ((str2.equals("pref_beautify_color_skin_ratio_key") && c0996g.B0(s.f21251K0.b())) || ((str.equals("12") && C0998h.g2(c0996g)) || ((str.equals("FrontMakeupsCapture") && C0998h.h2(c0996g)) || ((str.equals("19") && C0998h.z2(c0996g)) || (str.equals("15") && C0998h.r1(c0996g)))))) {
                    zY3 = true;
                } else {
                    Map<String, J<CaptureRequest.Key<Integer>>> map = Wb.a.f9859a;
                    if (map.containsKey(str2)) {
                        zY3 = C0998h.y3(c0996g, map.get(str2).b());
                    }
                }
                if (!zY3) {
                }
            }
        }
        str2.getClass();
        switch (str2.hashCode()) {
            case -1870923997:
                if (!str2.equals("pref_beautify_yanku_makeups_ratio_key")) {
                    b = -1;
                }
                break;
            case -1735290593:
                b = !str2.equals("pref_beauty_body_slim_ratio") ? (byte) -1 : (byte) 1;
                break;
            case -1733775525:
                b = !str2.equals("pref_beautify_bms_makeups_ratio_key") ? (byte) -1 : (byte) 2;
                break;
            case -1678722752:
                b = !str2.equals("pref_beautify_mll_makeups_ratio_key") ? (byte) -1 : (byte) 3;
                break;
            case -1646494018:
                b = !str2.equals("pref_beautify_solid_makeups_ratio_key") ? (byte) -1 : (byte) 4;
                break;
            case -1518569458:
                b = !str2.equals("pref_beauty_butt_slim_ratio") ? (byte) -1 : (byte) 5;
                break;
            case -1468874271:
                b = !str2.equals("key_video_bokeh_zoom_ratio") ? (byte) -1 : (byte) 6;
                break;
            case -1460101178:
                b = !str2.equals("pref_beautify_xiazhi_makeups_ratio_key") ? (byte) -1 : (byte) 7;
                break;
            case -1395497732:
                b = !str2.equals("pref_beautify_yuanqi_makeups_ratio_key") ? (byte) -1 : (byte) 8;
                break;
            case -1362033664:
                b = !str2.equals("pref_beautify_female_blue_makeups_ratio_key") ? (byte) -1 : (byte) 9;
                break;
            case -1262324777:
                b = !str2.equals("pref_beauty_whole_body_slim_ratio") ? (byte) -1 : (byte) 10;
                break;
            case -1110975408:
                b = !str2.equals("pref_beautify_smile_ratio_key") ? (byte) -1 : (byte) 11;
                break;
            case -983277782:
                b = !str2.equals("pref_ambient_lighting_blue") ? (byte) -1 : (byte) 12;
                break;
            case -983248178:
                b = !str2.equals("pref_ambient_lighting_clod") ? (byte) -1 : (byte) 13;
                break;
            case -982917624:
                b = !str2.equals("pref_ambient_lighting_none") ? (byte) -1 : (byte) 14;
                break;
            case -982662827:
                b = !str2.equals("pref_ambient_lighting_warm") ? (byte) -1 : (byte) 15;
                break;
            case -902532899:
                b = !str2.equals("key_video_bokeh_blur_null") ? (byte) -1 : (byte) 16;
                break;
            case -897176419:
                b = !str2.equals("pref_beautify_slim_nose_ratio_key") ? (byte) -1 : (byte) 17;
                break;
            case -335791057:
                b = !str2.equals("pref_beautify_neck_ratio_key") ? (byte) -1 : (byte) 18;
                break;
            case -310919472:
                b = !str2.equals("pref_beautify_lips_ratio_key") ? (byte) -1 : (byte) 19;
                break;
            case -297211226:
                b = !str2.equals("pref_beautify_cheekbone") ? (byte) -1 : (byte) 20;
                break;
            case -271212966:
                b = !str2.equals("pref_beautify_chin_ratio_key") ? (byte) -1 : (byte) 21;
                break;
            case -146567779:
                b = !str2.equals("key_beauty_leg_slim_ratio") ? (byte) -1 : (byte) 22;
                break;
            case -132921808:
                b = !str2.equals("pref_beautify_gentleman_makeups_ratio_key") ? (byte) -1 : (byte) 23;
                break;
            case -50850767:
                b = !str2.equals("pref_beautify_temple") ? (byte) -1 : (byte) 24;
                break;
            case -39674120:
                b = !str2.equals("pref_beautify_risorius_ratio_key") ? (byte) -1 : (byte) 25;
                break;
            case 48:
                b = !str2.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? (byte) -1 : Ascii.SUB;
                break;
            case 49:
                b = !str2.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? (byte) -1 : Ascii.ESC;
                break;
            case 50:
                b = !str2.equals(ExifInterface.GPS_MEASUREMENT_2D) ? (byte) -1 : Ascii.FS;
                break;
            case 51:
                b = !str2.equals(ExifInterface.GPS_MEASUREMENT_3D) ? (byte) -1 : (byte) 29;
                break;
            case 52:
                b = !str2.equals("4") ? (byte) -1 : (byte) 30;
                break;
            case 53:
                b = !str2.equals("5") ? (byte) -1 : (byte) 31;
                break;
            case 54:
                b = !str2.equals("6") ? (byte) -1 : (byte) 32;
                break;
            case 55:
                b = !str2.equals("7") ? (byte) -1 : (byte) 33;
                break;
            case 56:
                b = !str2.equals("8") ? (byte) -1 : (byte) 34;
                break;
            case 57:
                b = !str2.equals("9") ? (byte) -1 : (byte) 35;
                break;
            case 1567:
                b = !str2.equals("10") ? (byte) -1 : RefPtg.sid;
                break;
            case 1568:
                b = !str2.equals("11") ? (byte) -1 : (byte) 37;
                break;
            case 1569:
                b = !str2.equals("12") ? (byte) -1 : (byte) 38;
                break;
            case 1570:
                b = !str2.equals("13") ? (byte) -1 : (byte) 39;
                break;
            case 1571:
                b = !str2.equals("14") ? (byte) -1 : (byte) 40;
                break;
            case 1572:
                b = !str2.equals("15") ? (byte) -1 : MemFuncPtg.sid;
                break;
            case 1573:
                b = !str2.equals("16") ? (byte) -1 : RefErrorPtg.sid;
                break;
            case 127139113:
                b = !str2.equals("pref_beautify_color_skin_ratio_key") ? (byte) -1 : AreaErrPtg.sid;
                break;
            case 296236919:
                b = !str2.equals("pref_ambient_lighting_nature") ? (byte) -1 : RefNPtg.sid;
                break;
            case 365626019:
                b = !str2.equals("pref_beautify_nude_makeups_ratio_key") ? (byte) -1 : (byte) 45;
                break;
            case 371901068:
                b = !str2.equals("pref_ambient_lighting_purple") ? (byte) -1 : (byte) 46;
                break;
            case 457899194:
                b = !str2.equals("pref_beautify_qcy_makeups_ratio_key") ? (byte) -1 : (byte) 47;
                break;
            case 509951248:
                b = !str2.equals("pref_beautify_danyan_makeups_ratio_key") ? (byte) -1 : PPFont.FF_MODERN;
                break;
            case 678742590:
                b = !str2.equals("key_video_bokeh_color_point_ratio") ? (byte) -1 : (byte) 49;
                break;
            case 780524732:
                b = !str2.equals("pref_beautify_jaw") ? (byte) -1 : (byte) 50;
                break;
            case 783507892:
                b = !str2.equals("pref_beautify_ruanmei_makeups_ratio_key") ? (byte) -1 : (byte) 51;
                break;
            case 1057690737:
                b = !str2.equals("pref_beautify_skin_color_ratio_key") ? (byte) -1 : (byte) 52;
                break;
            case 1251441939:
                b = !str2.equals("pref_beautify_nose_tip") ? (byte) -1 : (byte) 53;
                break;
            case 1414809360:
                b = !str2.equals("key_video_bokeh_spin_ratio") ? (byte) -1 : (byte) 54;
                break;
            case 1468056573:
                b = !str2.equals("pref_beautify_qianjin_makeups_ratio_key") ? (byte) -1 : (byte) 55;
                break;
            case 1625802268:
                b = !str2.equals("pref_beautify_female_pink_makeups_ratio_key") ? (byte) -1 : PaletteRecord.STANDARD_PALETTE_SIZE;
                break;
            case 1669104856:
                b = !str2.equals("pref_beautify_myq_makeups_ratio_key") ? (byte) -1 : (byte) 57;
                break;
            case 1697860273:
                b = !str2.equals("pref_beautify_makeups_none") ? (byte) -1 : Ref3DPtg.sid;
                break;
            case 1709402593:
                b = !str2.equals("pref_beauty_shoulder_slim_ratio") ? (byte) -1 : Area3DPtg.sid;
                break;
            case 1812931326:
                b = !str2.equals("pref_beautify_lts_makeups_ratio_key") ? (byte) -1 : DeletedRef3DPtg.sid;
                break;
            case 1907295709:
                b = !str2.equals("pref_beautify_xqc_makeups_ratio_key") ? (byte) -1 : DeletedArea3DPtg.sid;
                break;
            case 1945143841:
                b = !str2.equals("pref_beauty_head_slim_ratio") ? (byte) -1 : (byte) 62;
                break;
            case 1978946586:
                b = !str2.equals("pref_beautify_toughman_makeups_ratio_key") ? (byte) -1 : Utf8.REPLACEMENT_BYTE;
                break;
            case 2089357173:
                b = !str2.equals("key_video_bokeh_blur_ratio") ? (byte) -1 : (byte) 64;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return new w(c.beauty_makeup_yanku, f.beauty_makeups_yanku, str2);
            case 1:
                return new w(c.ic_vector_body_slim, f.beauty_body_body, str2);
            case 2:
                return new w(c.beauty_makeup_bms, f.beauty_makeups_bms, str2);
            case 3:
                return new w(c.beauty_makeup_mll, f.beauty_makeups_mll, str2);
            case 4:
                return new w(c.beauty_makeup_solid, f.beauty_makeups_solid, str2);
            case 5:
                return null;
            case 6:
                return new w(c.icon_video_bokeh_zoom_in, f.video_bokeh_zoom, str2);
            case 7:
                return new w(c.beauty_makeup_xiazhi, f.beauty_makeups_xiazhi, str2);
            case 8:
                return new w(c.beauty_makeup_yuanqi, f.beauty_makeups_yuanqi, str2);
            case 9:
                return new w(c.beauty_makeup_bluefemale, f.beauty_makeups_bluefemale, str2);
            case 10:
                return new w(c.ic_vector_whole_body_slim, f.beauty_body_whole, str2);
            case 11:
                return new w(c.ic_vector_beauty_smile, f.edit_smile, str2);
            case 12:
                return new w(c.ic_beauty_ambient_lighting_blue, f.ambient_lighting_type_blue, str2);
            case 13:
                return new w(c.ic_beauty_ambient_lighting_sun, f.ambient_lighting_type_sun, str2);
            case 14:
                return new w(c.ic_vector_makeups_none, f.ambilight_description_title, str2);
            case 15:
                return new w(c.ic_beauty_ambient_lighting_warm, f.ambient_lighting_type_warm, str2);
            case 16:
                return new w(c.ic_lighting_none, f.lighting_pattern_null, str2);
            case 17:
                return new w(c.ic_vector_beauty_nose_n, f.edit_slim_nose, str2);
            case 18:
                return new w(c.icon_neck_n, f.edit_neck, str2);
            case 19:
                return new w(c.ic_vector_beauty_lips_n, f.edit_lips, str2);
            case 20:
                return new w(c.ic_vector_beauty_cheekbone, f.edit_cheekbone, str2);
            case 21:
                return new w(c.ic_vector_beauty_chin_n, f.edit_chin, str2);
            case 22:
                return new w(c.ic_vector_leg_slim, f.beauty_body_legged, str2);
            case 23:
                return new w(c.beauty_makeup_gentleman, f.beauty_makeups_gentleman, str2);
            case 24:
                return new w(c.ic_vector_beauty_temple, f.edit_temple, str2);
            case 25:
                return new w(c.icon_risorius_n, f.edit_risorius, str2);
            case 26:
                return new w(c.ic_effect_off, f.pref_camera_pro_video_log_lut_invalid, str2);
            case 27:
                return new w(c.ic_beauty_portrait_star_film, f.beauty_portrait_star_film, str2);
            case 28:
                return new w(c.ic_beauty_portrait_star_clear, f.beauty_portrait_star_clear, str2);
            case 29:
                return new w(c.ic_beauty_portrait_star_soft, f.beauty_portrait_star_soft, str2);
            case 30:
                return new w(c.ic_beauty_portrait_star_movie, f.beauty_portrait_star_movie, str2);
            case 31:
                return new w(c.ic_beauty_portrait_star_dream, f.beauty_portrait_star_dream, str2);
            case 32:
                return new w(c.ic_beauty_portrait_star_light, f.beauty_portrait_star_soft, str2);
            case 33:
                return new w(c.ic_beauty_portrait_star_princesses, f.beauty_portrait_star_princesses, str2);
            case 34:
                return new w(c.ic_beauty_portrait_star_queen, f.beauty_portrait_star_queen, str2);
            case 35:
                return new w(c.ic_beauty_portrait_star_comic, f.beauty_portrait_star_comic, str2);
            case 36:
                return new w(c.ic_beauty_portrait_star_purple, f.beauty_portrait_star_purple, str2);
            case 37:
                return new w(c.ic_beauty_portrait_star_wind, f.beauty_portrait_star_wind, str2);
            case 38:
                return new w(c.ic_beauty_portrait_star_brown, f.beauty_portrait_star_film, str2);
            case 39:
                return new w(c.ic_beauty_portrait_star_grace, f.portait_effect_entry_japanese, str2);
            case 40:
                return new w(c.ic_beauty_portrait_star_pink, f.beauty_makeups_rf, str2);
            case 41:
                return new w(c.ic_beauty_portrait_star_warm, f.beauty_makeups_ny, str2);
            case 42:
                return new w(c.ic_beauty_portrait_star_cool, f.beauty_makeups_tk, str2);
            case 43:
                w wVar = new w(c.ic_vector_beauty_skin_color, f.edit_color_skin, str2);
                wVar.d = true;
                return wVar;
            case 44:
                return new w(c.ic_beauty_ambient_lighting_wind, f.ambient_lighting_type_wind, str2);
            case 45:
                return new w(c.beauty_makeup_nude, f.beauty_makeups_nude, str2);
            case 46:
                return new w(c.ic_beauty_ambient_lighting_purple, f.ambient_lighting_type_purple, str2);
            case 47:
                return new w(c.beauty_makeup_qcy, f.beauty_makeups_qcy, str2);
            case 48:
                return new w(c.beauty_makeup_danyan, f.beauty_makeups_danyan, str2);
            case 49:
                return new w(c.icon_video_bokeh_color_point, f.video_bokeh_color_point, str2);
            case 50:
                return new w(c.ic_vector_beauty_jaw, f.edit_jaw, str2);
            case 51:
                return new w(c.beauty_makeup_ruanmei, f.beauty_makeups_tianmei, str2);
            case 52:
                return new w(c.ic_vector_beauty_smile, f.edit_skin_white, str2);
            case 53:
                return new w(c.ic_vector_beauty_nose_tip, f.edit_nose_tip, str2);
            case 54:
                return new w(c.icon_video_bokeh_spin, f.video_bokeh_spin, str2);
            case 55:
                return new w(c.beauty_makeup_qianjin, f.beauty_makeups_qianjin, str2);
            case 56:
                return new w(c.beauty_makeup_pinkfemale, f.beauty_makeups_pinkfemale, str2);
            case 57:
                return new w(c.beauty_makeup_myq, f.beauty_makeups_myq, str2);
            case 58:
                return new w(c.ic_effect_off, f.lighting_pattern_null, str2);
            case 59:
                return new w(c.ic_vector_shoulder_slim, f.beauty_body_shoulder, str2);
            case 60:
                return new w(c.beauty_makeup_lts, f.beauty_makeups_lts, str2);
            case 61:
                return new w(c.beauty_makeup_xqc, f.beauty_makeups_xqc, str2);
            case 62:
                return new w(c.ic_vector_beauty_head_slim, f.beauty_body_head, str2);
            case 63:
                return new w(c.beauty_makeup_toughman, f.beauty_makeups_toughman, str2);
            case 64:
                return new w(c.icon_video_bokeh_blur, f.video_bokeh_blur, str2);
            default:
                return ComponentThemeCompat.getImpl().getComponentThemeMakeup().getTypeItem(str, str2, c0996g);
        }
    }

    public static void d(ArrayList arrayList, String str) {
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i10 = -1;
                break;
            } else if (((w) arrayList.get(i10)).f12825c == str) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 != -1) {
            arrayList.remove(i10);
        }
    }

    public static void i(String str, String[] strArr, List list, boolean z4, C0996g c0996g) {
        for (String str2 : strArr) {
            w wVarC = c(str, str2, z4, c0996g);
            if (wVarC != null) {
                list.add(wVarC);
            }
        }
    }

    public void b(int i10, int i11) {
        ((Canvas) this.f7934a).clipRect(0, 0, i10, i11);
    }

    public void e(Bitmap bitmap, Rect rect, RectF dst, Paint paint) {
        l.f(bitmap, "bitmap");
        l.f(dst, "dst");
        ((Canvas) this.f7934a).drawBitmap(bitmap, rect, dst, paint);
    }

    public void f(String text, float f10, float f11, Paint paint) {
        l.f(text, "text");
        l.f(paint, "paint");
        ((Canvas) this.f7934a).drawText(text, f10, f11, paint);
    }

    public void g() {
        HashMap map = new HashMap(256);
        this.f7934a = map;
        map.put("ic_wp_0100_c", Integer.valueOf(R.drawable.ic_wp_0100_c));
        ((HashMap) this.f7934a).put("ic_wp_0101", Integer.valueOf(R.drawable.ic_wp_0101));
        ((HashMap) this.f7934a).put("ic_wp_0101_c", Integer.valueOf(R.drawable.ic_wp_0101_c));
        ((HashMap) this.f7934a).put("ic_wp_0214", Integer.valueOf(R.drawable.ic_wp_0214));
        ((HashMap) this.f7934a).put("ic_wp_0601", Integer.valueOf(R.drawable.ic_wp_0601));
        ((HashMap) this.f7934a).put("ic_wp_0815_c", Integer.valueOf(R.drawable.ic_wp_0815_c));
        ((HashMap) this.f7934a).put("ic_wp_1208_c", Integer.valueOf(R.drawable.ic_wp_1208_c));
        ((HashMap) this.f7934a).put("ic_wp_1225", Integer.valueOf(R.drawable.ic_wp_1225));
        ((HashMap) this.f7934a).put("ic_wp_agra_fort", Integer.valueOf(R.drawable.ic_wp_agra_fort));
        ((HashMap) this.f7934a).put("ic_wp_amber_fort", Integer.valueOf(R.drawable.ic_wp_amber_fort));
        ((HashMap) this.f7934a).put("ic_wp_beauty_charm", Integer.valueOf(R.drawable.ic_wp_beauty_charm));
        ((HashMap) this.f7934a).put("ic_wp_beijing", Integer.valueOf(R.drawable.ic_wp_beijing));
        ((HashMap) this.f7934a).put("ic_wp_bluesky", Integer.valueOf(R.drawable.ic_wp_bluesky));
        ((HashMap) this.f7934a).put("ic_wp_buddha", Integer.valueOf(R.drawable.ic_wp_buddha));
        ((HashMap) this.f7934a).put("ic_wp_cat", Integer.valueOf(R.drawable.ic_wp_cat));
        ((HashMap) this.f7934a).put("ic_wp_cat_c", Integer.valueOf(R.drawable.ic_wp_cat_c));
        ((HashMap) this.f7934a).put("ic_wp_chengdu", Integer.valueOf(R.drawable.ic_wp_chengdu));
        ((HashMap) this.f7934a).put("ic_wp_chongqing", Integer.valueOf(R.drawable.ic_wp_chongqing));
        ((HashMap) this.f7934a).put("ic_wp_cloudy", Integer.valueOf(R.drawable.ic_wp_cloudy));
        ((HashMap) this.f7934a).put("ic_wp_coconut_tree", Integer.valueOf(R.drawable.ic_wp_coconut_tree));
        ((HashMap) this.f7934a).put("ic_wp_coffee", Integer.valueOf(R.drawable.ic_wp_coffee));
        ((HashMap) this.f7934a).put("ic_wp_coffee_c", Integer.valueOf(R.drawable.ic_wp_coffee_c));
        ((HashMap) this.f7934a).put("ic_wp_cow", Integer.valueOf(R.drawable.ic_wp_cow));
        ((HashMap) this.f7934a).put("ic_wp_curry", Integer.valueOf(R.drawable.ic_wp_curry));
        ((HashMap) this.f7934a).put("ic_wp_delicacy", Integer.valueOf(R.drawable.ic_wp_delicacy));
        ((HashMap) this.f7934a).put("ic_wp_diwali", Integer.valueOf(R.drawable.ic_wp_diwali));
        ((HashMap) this.f7934a).put("ic_wp_dog", Integer.valueOf(R.drawable.ic_wp_dog));
        ((HashMap) this.f7934a).put("ic_wp_dog_c", Integer.valueOf(R.drawable.ic_wp_dog_c));
        ((HashMap) this.f7934a).put("ic_wp_dussehra", Integer.valueOf(R.drawable.ic_wp_dussehra));
        ((HashMap) this.f7934a).put("ic_wp_elephant_god", Integer.valueOf(R.drawable.ic_wp_elephant_god));
        ((HashMap) this.f7934a).put("ic_wp_fleshiness", Integer.valueOf(R.drawable.ic_wp_fleshiness));
        ((HashMap) this.f7934a).put("ic_wp_flower", Integer.valueOf(R.drawable.ic_wp_flower));
        ((HashMap) this.f7934a).put("ic_wp_gateway_delhi", Integer.valueOf(R.drawable.ic_wp_gateway_delhi));
        ((HashMap) this.f7934a).put("ic_wp_gateway_mumbai", Integer.valueOf(R.drawable.ic_wp_gateway_mumbai));
        ((HashMap) this.f7934a).put("ic_wp_grassplot", Integer.valueOf(R.drawable.ic_wp_grassplot));
        ((HashMap) this.f7934a).put("ic_wp_great_wall", Integer.valueOf(R.drawable.ic_wp_great_wall));
        ((HashMap) this.f7934a).put("ic_wp_gu_lang_island", Integer.valueOf(R.drawable.ic_wp_gu_lang_island));
        ((HashMap) this.f7934a).put("ic_wp_guangzhou", Integer.valueOf(R.drawable.ic_wp_guangzhou));
        ((HashMap) this.f7934a).put("ic_wp_hang_ya_cave", Integer.valueOf(R.drawable.ic_wp_hang_ya_cave));
        ((HashMap) this.f7934a).put("ic_wp_hangzhou", Integer.valueOf(R.drawable.ic_wp_hangzhou));
        ((HashMap) this.f7934a).put("ic_wp_happy_time", Integer.valueOf(R.drawable.ic_wp_happy_time));
        ((HashMap) this.f7934a).put("ic_wp_holi", Integer.valueOf(R.drawable.ic_wp_holi));
        ((HashMap) this.f7934a).put("ic_wp_huoguo", Integer.valueOf(R.drawable.ic_wp_huoguo));
        ((HashMap) this.f7934a).put("ic_wp_kids", Integer.valueOf(R.drawable.ic_wp_kids));
        ((HashMap) this.f7934a).put("ic_wp_kids_c", Integer.valueOf(R.drawable.ic_wp_kids_c));
        ((HashMap) this.f7934a).put("ic_wp_leafs", Integer.valueOf(R.drawable.ic_wp_leafs));
        ((HashMap) this.f7934a).put("ic_wp_monkey", Integer.valueOf(R.drawable.ic_wp_monkey));
        ((HashMap) this.f7934a).put("ic_wp_motorcycle", Integer.valueOf(R.drawable.ic_wp_motorcycle));
        ((HashMap) this.f7934a).put("ic_wp_mount_huang", Integer.valueOf(R.drawable.ic_wp_mount_huang));
        ((HashMap) this.f7934a).put("ic_wp_namaste", Integer.valueOf(R.drawable.ic_wp_namaste));
        ((HashMap) this.f7934a).put("ic_wp_nanjing", Integer.valueOf(R.drawable.ic_wp_nanjing));
        ((HashMap) this.f7934a).put("ic_wp_nightscape", Integer.valueOf(R.drawable.ic_wp_nightscape));
        ((HashMap) this.f7934a).put("ic_wp_overcast", Integer.valueOf(R.drawable.ic_wp_overcast));
        ((HashMap) this.f7934a).put("ic_wp_party_time", Integer.valueOf(R.drawable.ic_wp_party_time));
        ((HashMap) this.f7934a).put("ic_wp_plants", Integer.valueOf(R.drawable.ic_wp_plants));
        ((HashMap) this.f7934a).put("ic_wp_rakhi", Integer.valueOf(R.drawable.ic_wp_rakhi));
        ((HashMap) this.f7934a).put("ic_wp_red_fort", Integer.valueOf(R.drawable.ic_wp_red_fort));
        ((HashMap) this.f7934a).put("ic_wp_republic_day", Integer.valueOf(R.drawable.ic_wp_republic_day));
        ((HashMap) this.f7934a).put("ic_wp_shanghai", Integer.valueOf(R.drawable.ic_wp_shanghai));
        ((HashMap) this.f7934a).put("ic_wp_sunrise_sunset", Integer.valueOf(R.drawable.ic_wp_sunrise_sunset));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_airplane", Integer.valueOf(R.drawable.ic_wp_super_moon_airplane));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_black_cat", Integer.valueOf(R.drawable.ic_wp_super_moon_black_cat));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_branch_bird", Integer.valueOf(R.drawable.ic_wp_super_moon_branch_bird));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_cable_car", Integer.valueOf(R.drawable.ic_wp_super_moon_cable_car));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_climb", Integer.valueOf(R.drawable.ic_wp_super_moon_climb));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_flying_bird", Integer.valueOf(R.drawable.ic_wp_super_moon_flying_bird));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_leaf", Integer.valueOf(R.drawable.ic_wp_super_moon_leaf));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_text_1", Integer.valueOf(R.drawable.ic_wp_super_moon_text_1));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_text_2", Integer.valueOf(R.drawable.ic_wp_super_moon_text_2));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_text_3", Integer.valueOf(R.drawable.ic_wp_super_moon_text_3));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_text_4", Integer.valueOf(R.drawable.ic_wp_super_moon_text_4));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_text_5", Integer.valueOf(R.drawable.ic_wp_super_moon_text_5));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_text_7", Integer.valueOf(R.drawable.ic_wp_super_moon_text_7));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_text_8", Integer.valueOf(R.drawable.ic_wp_super_moon_text_8));
        ((HashMap) this.f7934a).put("ic_wp_super_moon_window", Integer.valueOf(R.drawable.ic_wp_super_moon_window));
        ((HashMap) this.f7934a).put("ic_wp_suzhou", Integer.valueOf(R.drawable.ic_wp_suzhou));
        ((HashMap) this.f7934a).put("ic_wp_suzhou_gardens", Integer.valueOf(R.drawable.ic_wp_suzhou_gardens));
        ((HashMap) this.f7934a).put("ic_wp_taj_mahal", Integer.valueOf(R.drawable.ic_wp_taj_mahal));
        ((HashMap) this.f7934a).put("ic_wp_temple_of_heaven", Integer.valueOf(R.drawable.ic_wp_temple_of_heaven));
        ((HashMap) this.f7934a).put("ic_wp_the_palace_museum", Integer.valueOf(R.drawable.ic_wp_the_palace_museum));
        ((HashMap) this.f7934a).put("ic_wp_the_potala_palace", Integer.valueOf(R.drawable.ic_wp_the_potala_palace));
        ((HashMap) this.f7934a).put("ic_wp_the_summer_palace", Integer.valueOf(R.drawable.ic_wp_the_summer_palace));
        ((HashMap) this.f7934a).put("ic_wp_the_terracotta_army", Integer.valueOf(R.drawable.ic_wp_the_terracotta_army));
        ((HashMap) this.f7934a).put("ic_wp_tianjin", Integer.valueOf(R.drawable.ic_wp_tianjin));
        ((HashMap) this.f7934a).put("ic_wp_time", Integer.valueOf(R.drawable.ic_wp_time));
        ((HashMap) this.f7934a).put("ic_wp_tutuk", Integer.valueOf(R.drawable.ic_wp_tutuk));
        ((HashMap) this.f7934a).put("ic_wp_underwater", Integer.valueOf(R.drawable.ic_wp_underwater));
        ((HashMap) this.f7934a).put("ic_wp_victoria_harbor", Integer.valueOf(R.drawable.ic_wp_victoria_harbor));
        ((HashMap) this.f7934a).put("ic_wp_west_lake", Integer.valueOf(R.drawable.ic_wp_west_lake));
        ((HashMap) this.f7934a).put("ic_wp_wuhan", Integer.valueOf(R.drawable.ic_wp_wuhan));
        ((HashMap) this.f7934a).put("ic_wp_zhang_jia_jie", Integer.valueOf(R.drawable.ic_wp_zhang_jia_jie));
        ((HashMap) this.f7934a).put("ic_wr_0100_c", Integer.valueOf(R.drawable.ic_wr_0100_c));
        ((HashMap) this.f7934a).put("ic_wr_0101", Integer.valueOf(R.drawable.ic_wr_0101));
        ((HashMap) this.f7934a).put("ic_wr_0101_c", Integer.valueOf(R.drawable.ic_wr_0101_c));
        ((HashMap) this.f7934a).put("ic_wr_0214", Integer.valueOf(R.drawable.ic_wr_0214));
        ((HashMap) this.f7934a).put("ic_wr_0601", Integer.valueOf(R.drawable.ic_wr_0601));
        ((HashMap) this.f7934a).put("ic_wr_0815_c", Integer.valueOf(R.drawable.ic_wr_0815_c));
        ((HashMap) this.f7934a).put("ic_wr_1208_c", Integer.valueOf(R.drawable.ic_wr_1208_c));
        ((HashMap) this.f7934a).put("ic_wr_1225", Integer.valueOf(R.drawable.ic_wr_1225));
        ((HashMap) this.f7934a).put("ic_wr_agra_fort", Integer.valueOf(R.drawable.ic_wr_agra_fort));
        ((HashMap) this.f7934a).put("ic_wr_ai_trigger", Integer.valueOf(R.drawable.ic_wr_ai_trigger));
        ((HashMap) this.f7934a).put("ic_wr_amber_fort", Integer.valueOf(R.drawable.ic_wr_amber_fort));
        ((HashMap) this.f7934a).put("ic_wr_beauty_charm", Integer.valueOf(R.drawable.ic_wr_beauty_charm));
        ((HashMap) this.f7934a).put("ic_wr_beijing", Integer.valueOf(R.drawable.ic_wr_beijing));
        ((HashMap) this.f7934a).put("ic_wr_bluesky", Integer.valueOf(R.drawable.ic_wr_bluesky));
        ((HashMap) this.f7934a).put("ic_wr_buddha", Integer.valueOf(R.drawable.ic_wr_buddha));
        ((HashMap) this.f7934a).put("ic_wr_cat", Integer.valueOf(R.drawable.ic_wr_cat));
        ((HashMap) this.f7934a).put("ic_wr_cat_c", Integer.valueOf(R.drawable.ic_wr_cat_c));
        ((HashMap) this.f7934a).put("ic_wr_chengdu", Integer.valueOf(R.drawable.ic_wr_chengdu));
        ((HashMap) this.f7934a).put("ic_wr_chongqing", Integer.valueOf(R.drawable.ic_wr_chongqing));
        ((HashMap) this.f7934a).put("ic_wr_cloudy", Integer.valueOf(R.drawable.ic_wr_cloudy));
        ((HashMap) this.f7934a).put("ic_wr_coconut_tree", Integer.valueOf(R.drawable.ic_wr_coconut_tree));
        ((HashMap) this.f7934a).put("ic_wr_coffee", Integer.valueOf(R.drawable.ic_wr_coffee));
        ((HashMap) this.f7934a).put("ic_wr_coffee_c", Integer.valueOf(R.drawable.ic_wr_coffee_c));
        ((HashMap) this.f7934a).put("ic_wr_cow", Integer.valueOf(R.drawable.ic_wr_cow));
        ((HashMap) this.f7934a).put("ic_wr_curry", Integer.valueOf(R.drawable.ic_wr_curry));
        ((HashMap) this.f7934a).put("ic_wr_date_time", Integer.valueOf(R.drawable.ic_wr_date_time));
        ((HashMap) this.f7934a).put("ic_wr_delicacy", Integer.valueOf(R.drawable.ic_wr_delicacy));
        ((HashMap) this.f7934a).put("ic_wr_diwali", Integer.valueOf(R.drawable.ic_wr_diwali));
        ((HashMap) this.f7934a).put("ic_wr_dog", Integer.valueOf(R.drawable.ic_wr_dog));
        ((HashMap) this.f7934a).put("ic_wr_dog_c", Integer.valueOf(R.drawable.ic_wr_dog_c));
        ((HashMap) this.f7934a).put("ic_wr_dussehra", Integer.valueOf(R.drawable.ic_wr_dussehra));
        ((HashMap) this.f7934a).put("ic_wr_elephant_god", Integer.valueOf(R.drawable.ic_wr_elephant_god));
        ((HashMap) this.f7934a).put("ic_wr_fleshiness", Integer.valueOf(R.drawable.ic_wr_fleshiness));
        ((HashMap) this.f7934a).put("ic_wr_flower", Integer.valueOf(R.drawable.ic_wr_flower));
        ((HashMap) this.f7934a).put("ic_wr_gateway_delhi", Integer.valueOf(R.drawable.ic_wr_gateway_delhi));
        ((HashMap) this.f7934a).put("ic_wr_gateway_mumbai", Integer.valueOf(R.drawable.ic_wr_gateway_mumbai));
        ((HashMap) this.f7934a).put("ic_wr_grassplot", Integer.valueOf(R.drawable.ic_wr_grassplot));
        ((HashMap) this.f7934a).put("ic_wr_great_wall", Integer.valueOf(R.drawable.ic_wr_great_wall));
        ((HashMap) this.f7934a).put("ic_wr_gu_lang_island", Integer.valueOf(R.drawable.ic_wr_gu_lang_island));
        ((HashMap) this.f7934a).put("ic_wr_guangzhou", Integer.valueOf(R.drawable.ic_wr_guangzhou));
        ((HashMap) this.f7934a).put("ic_wr_hang_ya_cave", Integer.valueOf(R.drawable.ic_wr_hang_ya_cave));
        ((HashMap) this.f7934a).put("ic_wr_hangzhou", Integer.valueOf(R.drawable.ic_wr_hangzhou));
        ((HashMap) this.f7934a).put("ic_wr_happy_time", Integer.valueOf(R.drawable.ic_wr_happy_time));
        ((HashMap) this.f7934a).put("ic_wr_holi", Integer.valueOf(R.drawable.ic_wr_holi));
        ((HashMap) this.f7934a).put("ic_wr_huoguo", Integer.valueOf(R.drawable.ic_wr_huoguo));
        ((HashMap) this.f7934a).put("ic_wr_kids", Integer.valueOf(R.drawable.ic_wr_kids));
        ((HashMap) this.f7934a).put("ic_wr_kids_c", Integer.valueOf(R.drawable.ic_wr_kids_c));
        ((HashMap) this.f7934a).put("ic_wr_leafs", Integer.valueOf(R.drawable.ic_wr_leafs));
        ((HashMap) this.f7934a).put("ic_wr_location", Integer.valueOf(R.drawable.ic_wr_location));
        ((HashMap) this.f7934a).put("ic_wr_location_icon", Integer.valueOf(R.drawable.ic_wr_location_icon));
        ((HashMap) this.f7934a).put("ic_wr_location_time_1", Integer.valueOf(R.drawable.ic_wr_location_time_1));
        ((HashMap) this.f7934a).put("ic_wr_location_time_2", Integer.valueOf(R.drawable.ic_wr_location_time_2));
        ((HashMap) this.f7934a).put("ic_wr_longitude_latitude", Integer.valueOf(R.drawable.ic_wr_longitude_latitude));
        ((HashMap) this.f7934a).put("ic_wr_monkey", Integer.valueOf(R.drawable.ic_wr_monkey));
        ((HashMap) this.f7934a).put("ic_wr_motorcycle", Integer.valueOf(R.drawable.ic_wr_motorcycle));
        ((HashMap) this.f7934a).put("ic_wr_mount_huang", Integer.valueOf(R.drawable.ic_wr_mount_huang));
        ((HashMap) this.f7934a).put("ic_wr_namaste", Integer.valueOf(R.drawable.ic_wr_namaste));
        ((HashMap) this.f7934a).put("ic_wr_nanjing", Integer.valueOf(R.drawable.ic_wr_nanjing));
        ((HashMap) this.f7934a).put("ic_wr_nightscape", Integer.valueOf(R.drawable.ic_wr_nightscape));
        ((HashMap) this.f7934a).put("ic_wr_overcast", Integer.valueOf(R.drawable.ic_wr_overcast));
        ((HashMap) this.f7934a).put("ic_wr_party_time", Integer.valueOf(R.drawable.ic_wr_party_time));
        ((HashMap) this.f7934a).put("ic_wr_plants", Integer.valueOf(R.drawable.ic_wr_plants));
        ((HashMap) this.f7934a).put("ic_wr_rakhi", Integer.valueOf(R.drawable.ic_wr_rakhi));
        ((HashMap) this.f7934a).put("ic_wr_red_fort", Integer.valueOf(R.drawable.ic_wr_red_fort));
        ((HashMap) this.f7934a).put("ic_wr_republic_day", Integer.valueOf(R.drawable.ic_wr_republic_day));
        ((HashMap) this.f7934a).put("ic_wr_shanghai", Integer.valueOf(R.drawable.ic_wr_shanghai));
        ((HashMap) this.f7934a).put("ic_wr_sunrise_sunset", Integer.valueOf(R.drawable.ic_wr_sunrise_sunset));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_airplane", Integer.valueOf(R.drawable.ic_wr_super_moon_airplane));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_black_cat", Integer.valueOf(R.drawable.ic_wr_super_moon_black_cat));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_branch_bird", Integer.valueOf(R.drawable.ic_wr_super_moon_branch_bird));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_cable_car", Integer.valueOf(R.drawable.ic_wr_super_moon_cable_car));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_climb", Integer.valueOf(R.drawable.ic_wr_super_moon_climb));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_flying_bird", Integer.valueOf(R.drawable.ic_wr_super_moon_flying_bird));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_leaf", Integer.valueOf(R.drawable.ic_wr_super_moon_leaf));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_reset", Integer.valueOf(R.drawable.ic_wr_super_moon_reset));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_text_1", Integer.valueOf(R.drawable.ic_wr_super_moon_text_1));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_text_2", Integer.valueOf(R.drawable.ic_wr_super_moon_text_2));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_text_3", Integer.valueOf(R.drawable.ic_wr_super_moon_text_3));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_text_4", Integer.valueOf(R.drawable.ic_wr_super_moon_text_4));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_text_5", Integer.valueOf(R.drawable.ic_wr_super_moon_text_5));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_text_6", Integer.valueOf(R.drawable.ic_wr_super_moon_text_6));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_text_7", Integer.valueOf(R.drawable.ic_wr_super_moon_text_7));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_text_8", Integer.valueOf(R.drawable.ic_wr_super_moon_text_8));
        ((HashMap) this.f7934a).put("ic_wr_super_moon_window", Integer.valueOf(R.drawable.ic_wr_super_moon_window));
        ((HashMap) this.f7934a).put("ic_wr_suzhou", Integer.valueOf(R.drawable.ic_wr_suzhou));
        ((HashMap) this.f7934a).put("ic_wr_suzhou_gardens", Integer.valueOf(R.drawable.ic_wr_suzhou_gardens));
        ((HashMap) this.f7934a).put("ic_wr_taj_mahal", Integer.valueOf(R.drawable.ic_wr_taj_mahal));
        ((HashMap) this.f7934a).put("ic_wr_temple_of_heaven", Integer.valueOf(R.drawable.ic_wr_temple_of_heaven));
        ((HashMap) this.f7934a).put("ic_wr_the_palace_museum", Integer.valueOf(R.drawable.ic_wr_the_palace_museum));
        ((HashMap) this.f7934a).put("ic_wr_the_potala_palace", Integer.valueOf(R.drawable.ic_wr_the_potala_palace));
        ((HashMap) this.f7934a).put("ic_wr_the_summer_palace", Integer.valueOf(R.drawable.ic_wr_the_summer_palace));
        ((HashMap) this.f7934a).put("ic_wr_the_terracotta_army", Integer.valueOf(R.drawable.ic_wr_the_terracotta_army));
        ((HashMap) this.f7934a).put("ic_wr_tianjin", Integer.valueOf(R.drawable.ic_wr_tianjin));
        ((HashMap) this.f7934a).put("ic_wr_time", Integer.valueOf(R.drawable.ic_wr_time));
        ((HashMap) this.f7934a).put("ic_wr_tutuk", Integer.valueOf(R.drawable.ic_wr_tutuk));
        ((HashMap) this.f7934a).put("ic_wr_underwater", Integer.valueOf(R.drawable.ic_wr_underwater));
        ((HashMap) this.f7934a).put("ic_wr_victoria_harbor", Integer.valueOf(R.drawable.ic_wr_victoria_harbor));
        ((HashMap) this.f7934a).put("ic_wr_west_lake", Integer.valueOf(R.drawable.ic_wr_west_lake));
        ((HashMap) this.f7934a).put("ic_wr_wuhan", Integer.valueOf(R.drawable.ic_wr_wuhan));
        ((HashMap) this.f7934a).put("ic_wr_zhang_jia_jie", Integer.valueOf(R.drawable.ic_wr_zhang_jia_jie));
    }

    public ArrayList h(b bVar, C0996g c0996g, String str) {
        d0 d0Var;
        String str2;
        ArrayList arrayList;
        String str3;
        ArrayList arrayList2;
        List<b.a> list;
        int i10;
        d0Var = (d0) this.f7934a;
        str2 = "pref_beautify_risorius_ratio_key";
        arrayList = new ArrayList();
        str.getClass();
        switch (str) {
            case "3":
                i(ExifInterface.GPS_MEASUREMENT_3D, X.b.f9961s, arrayList, true, c0996g);
                return arrayList;
            case "4":
                i("4", X.b.f9955m, arrayList, true, c0996g);
                if (C0998h.m1(c0996g)) {
                    int size = arrayList.size();
                    int i11 = -1;
                    int i12 = -1;
                    int i13 = 0;
                    while (i13 < size) {
                        String str4 = ((w) arrayList.get(i13)).f12825c;
                        str4.getClass();
                        String str5 = str2;
                        if (str4.equals(str5)) {
                            i12 = i13;
                        } else if (str4.equals("pref_beautify_hairline_ratio_key")) {
                            i11 = i13;
                        }
                        i13++;
                        str2 = str5;
                    }
                    str3 = str2;
                    if (i11 != -1 && i12 != -1) {
                        arrayList.remove(i12);
                    }
                    a(arrayList, 0, "4", "pref_beautify_skin_smooth_ratio_key", c0996g);
                    if (c0996g != null && c0996g.m() == 4) {
                        a(arrayList, 3, "4", "pref_beautify_color_skin_ratio_key", c0996g);
                    }
                } else {
                    str3 = str2;
                }
                d(arrayList, str3);
                if (!d0Var.f21820s) {
                    return arrayList;
                }
                a(arrayList, -1, "4", "pref_beautify_makeup_ratio_key", c0996g);
                return arrayList;
            case "5":
                i("5", X.b.f9956n, arrayList, true, c0996g);
                if (c0996g == null || c0996g.m() != 5 || !h.d1("male")) {
                    return arrayList;
                }
                d(arrayList, "pref_beautify_whiten_ratio_key");
                d(arrayList, "pref_beautify_makeup_ratio_key");
                return arrayList;
            case "6":
                arrayList2 = arrayList;
                i("6", X.b.f9954l, arrayList2, true, c0996g);
                if (C0998h.m1(c0996g)) {
                    a(arrayList2, 0, "4", "pref_beautify_skin_smooth_ratio_key", c0996g);
                    break;
                }
                break;
            case "8":
                arrayList2 = arrayList;
                i("8", k.f10007a, arrayList2, false, c0996g);
                break;
            case "9":
                arrayList2 = arrayList;
                i("9", X.b.f9962t, arrayList2, true, c0996g);
                if (C0998h.m1(c0996g)) {
                    a(arrayList2, 0, "9", "pref_beautify_skin_smooth_ratio_key", c0996g);
                    break;
                }
                break;
            case "11":
                arrayList2 = arrayList;
                i("11", X.b.f9963u, arrayList2, false, c0996g);
                break;
            case "12":
                arrayList2 = arrayList;
                if (C0998h.g2(c0996g)) {
                    i("12", X.b.f9958p, arrayList2, true, c0996g);
                    break;
                }
                break;
            case "14":
                arrayList2 = arrayList;
                if (d0Var.f21816o) {
                    i("14", X.b.f9957o, arrayList2, true, c0996g);
                }
                if ((c0996g != null && c0996g.m() == 7) || (c0996g != null && c0996g.m() == 8)) {
                    d(arrayList2, "pref_beautify_makeup_ratio_key");
                }
                if (c0996g != null && c0996g.m() == 9) {
                    d(arrayList2, "pref_beautify_whiten_ratio_key");
                    d(arrayList2, "pref_beautify_solid_ratio_key");
                    break;
                }
                break;
            case "15":
                arrayList2 = arrayList;
                if (C0998h.r1(c0996g)) {
                    i("15", X.b.f9964v, arrayList2, true, c0996g);
                    break;
                }
                break;
            case "19":
                arrayList2 = arrayList;
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                i("19", C3593b.j1() ? X.b.f9946a : d0Var.f21789W ? X.b.f9947c : X.b.b, arrayList2, true, c0996g);
                break;
            case "FrontMakeupsCapture":
                arrayList2 = arrayList;
                if (bVar != null && (list = bVar.d) != null && !list.isEmpty()) {
                    String[] strArrA = bVar.a(true);
                    if (strArrA.length > 0) {
                        i10 = 0;
                        Log.d("TypeElementsBeauty", "initMakeupItemsByJson start", new Object[0]);
                        i("FrontMakeupsCapture", strArrA, arrayList2, true, c0996g);
                        Log.d("TypeElementsBeauty", "initMakeupItems finish.", new Object[0]);
                    } else {
                        i10 = 0;
                    }
                    a(arrayList2, i10, "FrontMakeupsCapture", "pref_beautify_makeups_none", c0996g);
                    break;
                } else {
                    if (C0998h.h2(c0996g)) {
                        i("FrontMakeupsCapture", X.b.f9959q, arrayList2, true, c0996g);
                    }
                    break;
                }
                break;
            default:
                if (C0636v0.e(str)) {
                    if (bVar != null) {
                        String[] strArrA2 = bVar.a(false);
                        if (C0636v0.e(str) && strArrA2.length > 0) {
                            Log.d("TypeElementsBeauty", "initBeautyItemsByJson:".concat(str), new Object[0]);
                            arrayList2 = arrayList;
                            i(str, strArrA2, arrayList2, true, c0996g);
                            Log.d("TypeElementsBeauty", "initBeautyItems finish.", new Object[0]);
                            break;
                        }
                    } else {
                        Log.e("TypeElementsBeauty", "initBeautyItemsByJson fail: BeautyJsonData is null!", new Object[0]);
                    }
                    arrayList2 = arrayList;
                    break;
                } else {
                    arrayList2 = arrayList;
                    Log.e("TypeElementsBeauty", "initAndGetSupportItems FAIL!  shineType was ".concat(str), new Object[0]);
                    break;
                }
                break;
        }
        return arrayList2;
    }

    public void j(int i10) {
        ((Canvas) this.f7934a).restoreToCount(i10);
    }

    public void k(float f10, float f11, float f12) {
        ((Canvas) this.f7934a).rotate(f10, f11, f12);
    }

    public void l(float f10, float f11) {
        ((Canvas) this.f7934a).translate(f10, f11);
    }
}
