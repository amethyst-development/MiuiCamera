package K;

import A.C0594m2;
import H.m;
import android.text.TextUtils;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.api.be;
import ec.d;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4176a;
    public Object b;

    public a(Object obj, a aVar) {
        this.f4176a = obj;
        this.b = aVar;
    }

    public static HashMap a() {
        HashMap map = new HashMap();
        C0594m2.l(R.string.ezn, map, "taj_mahal", R.string.eya, "red_fort");
        C0594m2.l(R.string.exu, map, "gateway_mumbai", R.string.ext, "gateway_delhi");
        C0594m2.l(R.string.exf, map, "agra_fort", R.string.exg, "amber_fort");
        C0594m2.l(R.string.eys, map, "flower", R.string.ezb, "fleshiness");
        C0594m2.l(R.string.eyz, map, "leafs", R.string.eyu, "grassplot");
        C0594m2.l(R.string.eyv, map, "plants", R.string.eyn, "cow");
        Integer numValueOf = Integer.valueOf(R.string.eyq);
        map.put("dog", numValueOf);
        Integer numValueOf2 = Integer.valueOf(R.string.eyj);
        map.put("cat", numValueOf2);
        C0594m2.l(R.string.ez_, map, "bluesky", R.string.ez4, "overcast");
        C0594m2.l(R.string.eyl, map, "cloudy", R.string.eyt, "delicacy");
        C0594m2.l(R.string.eyf, map, "buddha", R.string.ez2, "motorcycle");
        C0594m2.l(R.string.ezc, map, "sunrise_sunset", R.string.ez3, "nightscape");
        C0594m2.l(R.string.eym, map, "coconut_tree", R.string.ez0, "monkey");
        Integer numValueOf3 = Integer.valueOf(R.string.ewh);
        map.put("time", numValueOf3);
        map.put("ai_trigger", Integer.valueOf(R.string.exe));
        C0594m2.l(R.string.exs, map, "happy_time", R.string.exj, "beauty_charm");
        C0594m2.l(R.string.ey9, map, "party_time", R.string.eyb, "republic_day");
        C0594m2.l(R.string.ey0, map, "holi", R.string.ey_, "rakhi");
        C0594m2.l(R.string.exr, map, "elephant_god", R.string.exp, "diwali");
        C0594m2.l(R.string.exq, map, "dussehra", R.string.exn, "1225");
        map.put("curry", Integer.valueOf(R.string.eyo));
        Integer numValueOf4 = Integer.valueOf(R.string.exo);
        map.put("coffee", numValueOf4);
        C0594m2.l(R.string.ezf, map, "tutuk", R.string.ey5, "namaste");
        Integer numValueOf5 = Integer.valueOf(R.string.exh);
        map.put("kids", numValueOf5);
        map.put("great_wall", Integer.valueOf(R.string.exv));
        C0594m2.l(R.string.ezp, map, "the_palace_museum", R.string.ezo, "temple_of_heaven");
        C0594m2.l(R.string.ezr, map, "the_summer_palace", R.string.ezx, "west_lake");
        C0594m2.l(R.string.ezm, map, "suzhou_gardens", R.string.ey4, "mount_huang");
        C0594m2.l(R.string.ezs, map, "the_terracotta_army", R.string.ezz, "zhang_jia_jie");
        C0594m2.l(R.string.exy, map, "hang_ya_cave", R.string.exw, "gu_lang_island");
        C0594m2.l(R.string.ezq, map, "the_potala_palace", R.string.ezv, "victoria_harbor");
        C0594m2.l(R.string.ezk, map, "0101_c", R.string.ey3, "0815_c");
        C0594m2.l(R.string.ey8, map, "0100_c", R.string.ey2, "1208_c");
        C0594m2.l(R.string.ey7, map, "0101", R.string.exl, "0601");
        C0594m2.l(R.string.ezu, map, "0214", R.string.eza, "snow");
        C0594m2.l(R.string.eyk, map, be.f19891i, R.string.ez7, "water_edge");
        C0594m2.l(R.string.eyr, map, "underwater", R.string.eye, "beach");
        C0594m2.l(R.string.exm, map, "chongqing", R.string.exi, "beijing");
        C0594m2.l(R.string.ezj, map, "shanghai", R.string.exx, "guangzhou");
        C0594m2.l(R.string.ezt, map, "tianjin", R.string.exz, "hangzhou");
        C0594m2.l(R.string.exk, map, "chengdu", R.string.ezy, "wuhan");
        C0594m2.l(R.string.ezl, map, "suzhou", R.string.ey6, "nanjing");
        map.put("huoguo", Integer.valueOf(R.string.ey1));
        map.put("coffee_c", numValueOf4);
        map.put("dog_c", numValueOf);
        map.put("cat_c", numValueOf2);
        map.put("kids_c", numValueOf5);
        map.put("super_moon_reset", Integer.valueOf(R.string.fow));
        C0594m2.l(R.string.gon, map, "super_moon_airplane", R.string.goo, "super_moon_flying_bird");
        C0594m2.l(R.string.goj, map, "super_moon_black_cat", R.string.gol, "super_moon_cable_car");
        C0594m2.l(R.string.gom, map, "super_moon_climb", R.string.gor, "super_moon_leaf");
        C0594m2.l(R.string.gok, map, "super_moon_branch_bird", R.string.gov, "super_moon_window");
        C0594m2.l(R.string.goq, map, "super_moon_text_2", R.string.gou, "super_moon_text_3");
        map.put("super_moon_text_5", Integer.valueOf(R.string.g03));
        Integer numValueOf6 = Integer.valueOf(R.string.goi);
        map.put("super_moon_text_6", numValueOf6);
        map.put("super_moon_text_7", numValueOf6);
        map.put("super_moon_text_8", Integer.valueOf(R.string.gos));
        map.put("super_moon_text_1", numValueOf3);
        map.put("super_moon_text_4", Integer.valueOf(R.string.eqz));
        Integer numValueOf7 = Integer.valueOf(R.string.f01);
        map.put("location", numValueOf7);
        map.put("location_time_1", numValueOf7);
        map.put("location_time_2", numValueOf7);
        map.put("longitude_latitude", Integer.valueOf(R.string.gck));
        return map;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011b A[Catch: IOException | XmlPullParserException -> 0x00ef, IOException | XmlPullParserException -> 0x00ef, TryCatch #0 {IOException | XmlPullParserException -> 0x00ef, blocks: (B:3:0x000f, B:79:0x0206, B:79:0x0206, B:13:0x0074, B:13:0x0074, B:15:0x007e, B:15:0x007e, B:17:0x00a1, B:17:0x00a1, B:20:0x00a9, B:20:0x00a9, B:21:0x00af, B:21:0x00af, B:23:0x00d2, B:23:0x00d2, B:26:0x00da, B:26:0x00da, B:27:0x00e0, B:27:0x00e0, B:30:0x00ea, B:30:0x00ea, B:33:0x00f2, B:33:0x00f2, B:35:0x00ff, B:35:0x00ff, B:36:0x011b, B:36:0x011b, B:39:0x0123, B:39:0x0123, B:40:0x012b, B:40:0x012b, B:64:0x0175, B:64:0x0175, B:66:0x017a, B:66:0x017a, B:67:0x0188, B:67:0x0188, B:68:0x019a, B:68:0x019a, B:69:0x01ab, B:69:0x01ab, B:70:0x01bc, B:70:0x01bc, B:71:0x01cd, B:71:0x01cd, B:73:0x01df, B:73:0x01df, B:75:0x01e5, B:75:0x01e5, B:77:0x01ee, B:77:0x01ee, B:42:0x012f, B:42:0x012f, B:45:0x0139, B:45:0x0139, B:48:0x0143, B:48:0x0143, B:51:0x014e, B:51:0x014e, B:54:0x0159, B:54:0x0159, B:57:0x0162, B:57:0x0162, B:60:0x016c, B:60:0x016c, B:78:0x0203, B:78:0x0203), top: B:83:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList b() {
        new ArrayList();
        ArrayList arrayList = (ArrayList) this.f4176a;
        try {
            HashMap mapA = a();
            InputStream inputStreamOpenRawResource = Global.getApplication().getResources().openRawResource(R.raw.ai_watermark);
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new InputStreamReader(inputStreamOpenRawResource));
            int iA = d.a();
            int eventType = xmlPullParserNewPullParser.getEventType();
            Log.d("AbstractParser", "start ... type =" + eventType, new Object[0]);
            Pe.a aVar = new Pe.a();
            aVar.g();
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            String str = null;
            String str2 = null;
            while (true) {
                byte b = 1;
                if (eventType != 1) {
                    if (eventType == 0) {
                        arrayList.clear();
                    } else if (eventType == 2) {
                        if (xmlPullParserNewPullParser.getName() != null) {
                            String name = xmlPullParserNewPullParser.getName();
                            switch (name.hashCode()) {
                                case -213424028:
                                    b = !name.equals("watermark") ? (byte) -1 : (byte) 0;
                                    break;
                                case 3355:
                                    if (name.equals(TtmlNode.ATTR_ID)) {
                                        b = 3;
                                        break;
                                    }
                                    break;
                                case 106079:
                                    if (name.equals("key")) {
                                        break;
                                    }
                                    break;
                                case 3556653:
                                    if (name.equals("text")) {
                                        b = 6;
                                        break;
                                    }
                                    break;
                                case 3575610:
                                    if (name.equals("type")) {
                                        b = 2;
                                        break;
                                    }
                                    break;
                                case 957831062:
                                    if (name.equals("country")) {
                                        b = 5;
                                        break;
                                    }
                                    break;
                                case 1901043637:
                                    if (name.equals("location")) {
                                        b = 4;
                                        break;
                                    }
                                    break;
                                default:
                                    break;
                            }
                            switch (b) {
                                case 0:
                                    this.b = new m(str, i10, str2, i11, i12, i13);
                                    break;
                                case 1:
                                    String strNextText = xmlPullParserNewPullParser.nextText();
                                    ((m) this.b).f3225a = strNextText;
                                    Integer num = (Integer) mapA.get(strNextText);
                                    if (num != null && num.intValue() != 0) {
                                        ((m) this.b).f3228g = num;
                                    }
                                    str = strNextText;
                                    break;
                                case 2:
                                    int i14 = Integer.parseInt(xmlPullParserNewPullParser.nextText());
                                    ((m) this.b).b = i14;
                                    i10 = i14;
                                    break;
                                case 3:
                                    int i15 = Integer.parseInt(xmlPullParserNewPullParser.nextText());
                                    ((m) this.b).d = i15;
                                    i11 = i15;
                                    break;
                                case 4:
                                    int i16 = Integer.parseInt(xmlPullParserNewPullParser.nextText());
                                    ((m) this.b).e = i16;
                                    i12 = i16;
                                    break;
                                case 5:
                                    int i17 = Integer.parseInt(xmlPullParserNewPullParser.nextText());
                                    ((m) this.b).f3227f = i17;
                                    i13 = i17;
                                    break;
                                case 6:
                                    String strNextText2 = xmlPullParserNewPullParser.nextText();
                                    ((m) this.b).f3226c = strNextText2;
                                    str2 = strNextText2;
                                    break;
                            }
                        }
                    } else if (eventType != 3) {
                        if (eventType != 4) {
                        }
                    } else if (TextUtils.equals("watermark", xmlPullParserNewPullParser.getName())) {
                        Integer num2 = (Integer) ((HashMap) aVar.f7934a).get("ic_wp_" + ((m) this.b).f3225a);
                        int iIntValue = num2 != null ? num2.intValue() : -1;
                        if (iIntValue != -1) {
                            ((m) this.b).d = iIntValue;
                        }
                        Integer num3 = (Integer) ((HashMap) aVar.f7934a).get("ic_wr_" + ((m) this.b).f3225a);
                        int iIntValue2 = num3 != null ? num3.intValue() : -1;
                        if (iIntValue2 != -1) {
                            ((m) this.b).f3229h = iIntValue2;
                        }
                        m mVar = (m) this.b;
                        int i18 = mVar.f3227f;
                        if (iA == i18 || i18 == 0) {
                            arrayList.add(mVar);
                        }
                    } else if (TextUtils.equals("watermarks", xmlPullParserNewPullParser.getName())) {
                        Log.d("AbstractParser", "end this parser watermarkItems=" + arrayList.size(), new Object[0]);
                    }
                    eventType = xmlPullParserNewPullParser.next();
                }
            }
        } catch (IOException | XmlPullParserException e) {
            Log.w("AbstractParser", e);
        }
        return arrayList;
    }
}
