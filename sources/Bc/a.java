package Bc;

import A.B2;
import A3.H2;
import Ae.a;
import Ae.c;
import Cg.g;
import Cg.h;
import Cg.p;
import Wb.f;
import We.j;
import Xe.G;
import Xe.m;
import Xe.u;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.core.content.res.ResourcesCompat;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.cam.watermark.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import vc.EnumC3505a;
import wc.C3599a;
import yc.C3719a;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f1095a;
    public static final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f1096c;
    public static final Object d;

    /* JADX INFO: renamed from: Bc.a$a, reason: collision with other inner class name */
    public static final class C0011a {
        /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.util.Map] */
        public static j a(String str) {
            if (a.f1095a.a(p.n0(str).toString())) {
                Pattern patternCompile = Pattern.compile("[a-zA-Z]+$");
                l.e(patternCompile, "compile(...)");
                String strReplaceAll = patternCompile.matcher(str).replaceAll("");
                l.e(strReplaceAll, "replaceAll(...)");
                return new j(Double.valueOf(Double.parseDouble(strReplaceAll)), EnumC3505a.f29369a);
            }
            if (a.b.a(p.n0(str).toString())) {
                String input = p.n0(str).toString();
                Pattern patternCompile2 = Pattern.compile("[^0-9.]");
                l.e(patternCompile2, "compile(...)");
                l.f(input, "input");
                String strReplaceAll2 = patternCompile2.matcher(input).replaceAll("");
                l.e(strReplaceAll2, "replaceAll(...)");
                return new j(Double.valueOf(Double.parseDouble(strReplaceAll2) / ((double) 100)), EnumC3505a.b);
            }
            if (a.f1096c.a(p.n0(str).toString())) {
                String input2 = p.n0(str).toString();
                Pattern patternCompile3 = Pattern.compile("[^0-9.]");
                l.e(patternCompile3, "compile(...)");
                l.f(input2, "input");
                String strReplaceAll3 = patternCompile3.matcher(input2).replaceAll("");
                l.e(strReplaceAll3, "replaceAll(...)");
                return new j(Double.valueOf(Double.parseDouble(strReplaceAll3) / ((double) 100)), EnumC3505a.f29370c);
            }
            String lowerCase = str.toLowerCase(Locale.ROOT);
            l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            int iIntValue = 0;
            List listH0 = p.h0(lowerCase, new String[]{"|"}, 0, 6);
            ArrayList arrayList = new ArrayList(m.y(listH0, 10));
            Iterator it = listH0.iterator();
            while (it.hasNext()) {
                arrayList.add(p.n0((String) it.next()).toString());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Integer num = (Integer) a.d.get((String) it2.next());
                iIntValue |= num != null ? num.intValue() : -999;
            }
            return new j(Double.valueOf(iIntValue), EnumC3505a.d);
        }

        public static a.b b(String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1354776857) {
                    if (iHashCode != 951020559) {
                        if (iHashCode == 1556853930 && str.equals("descend")) {
                            return a.b.b;
                        }
                    } else if (str.equals("concave")) {
                        return a.b.d;
                    }
                } else if (str.equals("convex")) {
                    return a.b.f18243c;
                }
            }
            return a.b.f18242a;
        }

        public static TextPaint c(Context context, C3599a c3599a, C3719a.C0452a c0452a, String str) {
            Typeface typefaceC;
            int color;
            l.f(context, "context");
            String str2 = c3599a.d;
            Integer numE = Cg.l.E((String) u.c0(p.h0(str2, new String[]{" "}, 0, 6)));
            String str3 = c3599a.f29908c;
            if (str3.equals("oxanium")) {
                typefaceC = (numE != null && numE.intValue() == 400) ? ResourcesCompat.getFont(context, ve.m.oxanium_regular) : (numE != null && numE.intValue() == 700) ? ResourcesCompat.getFont(context, ve.m.oxanium_bold) : ResourcesCompat.getFont(context, ve.m.oxanium_medium);
            } else if (str3.equals("lg1056")) {
                typefaceC = (numE != null && numE.intValue() == 300) ? ResourcesCompat.getFont(context, ve.m.lg1056_light) : ResourcesCompat.getFont(context, ve.m.lg1056_regular);
            } else if (str3.equals("turbo")) {
                typefaceC = ResourcesCompat.getFont(context, ve.m.miturbovf_regular);
            } else if (Cg.m.P(str3, "@file=", false)) {
                String strG = B2.g(str, "/", (String) p.h0(str3, new String[]{"="}, 0, 6).get(1));
                if (H2.l(strG)) {
                    typefaceC = c.c(94, strG, null, C.SANS_SERIF_NAME);
                } else {
                    String path = f.b("ro.miui.ui.font.mi_font_path", "system/fonts/MiSansVF.ttf");
                    String str4 = c.f920a;
                    l.e(path, "path");
                    typefaceC = c.c(92, path, str2, C.SANS_SERIF_NAME);
                }
            } else {
                String path2 = f.b("ro.miui.ui.font.mi_font_path", "system/fonts/MiSansVF.ttf");
                String str5 = c.f920a;
                l.e(path2, "path");
                typefaceC = c.c(92, path2, str2, C.SANS_SERIF_NAME);
            }
            l.c(typefaceC);
            float f10 = (float) c3599a.f29907a;
            String str6 = c3599a.b;
            if (Cg.m.P(str6, "#", false) || c0452a == null) {
                color = Color.parseColor(str6);
            } else {
                String str7 = c0452a.f30389g.get(Integer.parseInt((String) p.h0(c3599a.b, new String[]{"="}, 0, 6).get(1)));
                l.e(str7, "background.foreground[fo…ef.split(\"=\")[1].toInt()]");
                color = Color.parseColor(str7);
            }
            String str8 = c3599a.e;
            Paint.Align align = str8.equals(TtmlNode.RIGHT) ? Paint.Align.RIGHT : str8.equals(TtmlNode.CENTER) ? Paint.Align.CENTER : Paint.Align.LEFT;
            float f11 = (float) c3599a.f29909f;
            int i10 = Ae.a.f918a;
            return a.C0002a.c(typefaceC, f10, color, align, f11);
        }
    }

    static {
        h[] hVarArr = h.f1798a;
        f1095a = new g("^(\\d+\\.?\\d*)(dp|px|sp)?$", 0);
        b = new g("^(\\d+\\.?\\d*)%?[wW]$", 0);
        f1096c = new g("^(\\d+\\.?\\d*)%?[hH]$", 0);
        d = G.L(new j("top", 1), new j("bottom", 2), new j(TtmlNode.LEFT, 4), new j(TtmlNode.RIGHT, 8), new j("center_vertical", 16), new j("center_horizontal", 32), new j(TtmlNode.CENTER, 48), new j("wrap_content", -1), new j("match_parent", -2), new j("fit_content", -3));
    }
}
