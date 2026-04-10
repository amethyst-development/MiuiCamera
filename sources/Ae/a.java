package Ae;

import Cg.p;
import Xe.u;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;
import we.C3601a;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f918a = 0;

    /* JADX INFO: renamed from: Ae.a$a, reason: collision with other inner class name */
    public static final class C0002a {
        /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: (wrap:java.lang.Object:CAST), 32 */
        /* JADX WARN: Removed duplicated region for block: B:51:0x011f  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x015b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static C3601a a(String str, String brand, String str2, boolean z4) {
            String upperCase;
            Object next;
            int i10;
            int i11;
            l.f(brand, "brand");
            if (z4) {
                upperCase = brand.toUpperCase(Locale.ROOT);
                l.e(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            } else {
                upperCase = brand;
            }
            C3601a c3601a = new C3601a();
            c3601a.f29916a = "";
            c3601a.b = "";
            c3601a.f29917c = "";
            c3601a.d = "";
            if (str == null || str.length() == 0) {
                c3601a.f29916a = brand;
                return c3601a;
            }
            List listH0 = p.h0(upperCase, new String[]{" "}, 0, 6);
            Iterator it = listH0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String input = (String) next;
                Pattern patternCompile = Pattern.compile("^[A-Za-z]*\\d+[A-Za-z]*$");
                l.e(patternCompile, "compile(...)");
                l.f(input, "input");
                if (patternCompile.matcher(input).matches()) {
                    break;
                }
            }
            String str3 = (String) next;
            int iIndexOf = listH0.indexOf(str3);
            boolean z7 = iIndexOf == 0 || iIndexOf == 1;
            String strA0 = u.a0(listH0.subList(iIndexOf + 1, listH0.size()), " ", null, null, null, 62);
            String str4 = iIndexOf != 0 ? (String) u.U(listH0) : "";
            if (z7 && str3 != null) {
                Pattern patternCompile2 = Pattern.compile("^[A-Za-z]+\\d+[A-Za-z]*$");
                l.e(patternCompile2, "compile(...)");
                if (patternCompile2.matcher(str3).matches()) {
                    int i12 = a.f918a;
                    if ("Redmi".equalsIgnoreCase(str)) {
                        int length = str3.length();
                        int i13 = 0;
                        while (true) {
                            if (i13 >= length) {
                                i13 = -1;
                                break;
                            }
                            if (Character.isDigit(str3.charAt(i13))) {
                                break;
                            }
                            i13++;
                        }
                        if (i13 < 0) {
                            i11 = 0;
                            i10 = 0;
                        } else {
                            i10 = i13;
                            i11 = 0;
                        }
                        CharSequence charSequenceSubSequence = str3.subSequence(i11, i10);
                        CharSequence charSequenceSubSequence2 = str3.subSequence(i13, str3.length());
                        c3601a.f29916a = charSequenceSubSequence.toString();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append((Object) charSequenceSubSequence2);
                        sb2.append(' ');
                        c3601a.b = sb2.toString();
                        c3601a.f29917c = str2;
                        c3601a.d = strA0;
                    } else {
                        if (!"POCO".equalsIgnoreCase(str)) {
                            c3601a.f29916a = brand;
                            return c3601a;
                        }
                        c3601a.b = str3.concat(" ");
                        c3601a.d = strA0;
                    }
                }
            } else if (z7 && str3 != null) {
                Pattern patternCompile3 = Pattern.compile("^\\d+[A-Za-z]*$");
                l.e(patternCompile3, "compile(...)");
                if (patternCompile3.matcher(str3).matches()) {
                    int i14 = a.f918a;
                    if ("Redmi".equalsIgnoreCase(str)) {
                        c3601a.b = str3.concat(" ");
                        c3601a.f29917c = str2;
                        c3601a.d = strA0;
                    } else {
                        if (!"POCO".equalsIgnoreCase(str)) {
                            c3601a.f29916a = brand;
                            return c3601a;
                        }
                        c3601a.b = str3.concat(" ");
                        c3601a.d = strA0;
                    }
                }
            } else {
                if (z7) {
                    c3601a.f29916a = brand;
                    return c3601a;
                }
                int i15 = a.f918a;
                if (!"Redmi".equalsIgnoreCase(str) && !"POCO".equalsIgnoreCase(str)) {
                    c3601a.f29916a = brand;
                    return c3601a;
                }
                c3601a.d = u.a0(listH0.subList(1, listH0.size()), " ", null, null, null, 62);
            }
            if (str4.length() > 0) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str4);
                sb3.append(' ');
                String str5 = c3601a.f29916a;
                sb3.append(str5 != null ? str5 : "");
                c3601a.f29916a = sb3.toString();
            }
            return c3601a;
        }

        public static float b(int i10, int i11) {
            if (i10 > i11) {
                i10 = i11;
            }
            return (i10 * 1.0f) / 1080;
        }

        public static TextPaint c(Typeface typeface, float f10, int i10, Paint.Align textAlign, float f11) {
            l.f(textAlign, "textAlign");
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(f10);
            textPaint.setColor(i10);
            textPaint.setTypeface(typeface);
            textPaint.setStyle(Paint.Style.FILL);
            textPaint.setTextAlign(textAlign);
            textPaint.setLetterSpacing(f11);
            return textPaint;
        }

        public static /* synthetic */ TextPaint d(Typeface typeface, float f10, int i10, Paint.Align align, float f11, int i11) {
            if ((i11 & 8) != 0) {
                align = Paint.Align.LEFT;
            }
            if ((i11 & 16) != 0) {
                f11 = 0.0f;
            }
            return c(typeface, f10, i10, align, f11);
        }

        public static int e(int i10) {
            Color colorValueOf = Color.valueOf(i10);
            l.e(colorValueOf, "valueOf(colorInt)");
            float fRed = colorValueOf.red();
            float fGreen = colorValueOf.green();
            float fBlue = colorValueOf.blue();
            float fAlpha = colorValueOf.alpha();
            float f10 = 1.0f - fRed;
            float f11 = 1.0f - fGreen;
            float f12 = 1.0f - fBlue;
            if (1.0f != fAlpha && 0.0f != fAlpha) {
                fAlpha = 1.0f - fAlpha;
            }
            return Color.argb(fAlpha, f10, f11, f12);
        }
    }

    static {
        Color.parseColor("#0C0D0D");
    }
}
