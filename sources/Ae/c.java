package Ae;

import Wb.f;
import android.graphics.Typeface;
import androidx.collection.ArrayMap;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f920a = f.b("ro.miui.ui.font.mi_font_path", "system/fonts/MiSansVF.ttf");
    public static final ArrayMap<String, Typeface> b = new ArrayMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f921c = new Object();

    public static Typeface a(int i10, String fontPath, String str, String str2) {
        l.f(fontPath, "fontPath");
        return b(fontPath, str, -1, false, 0, str2, i10);
    }

    public static Typeface b(String fontPath, String str, int i10, boolean z4, int i11, String str2, int i12) {
        l.f(fontPath, "fontPath");
        String str3 = fontPath + "-" + str + "-" + i10 + "-" + z4 + "-" + i11;
        l.e(str3, "sb.toString()");
        synchronized (f921c) {
            ArrayMap<String, Typeface> arrayMap = b;
            Typeface typeface = arrayMap.get(str3);
            if (typeface != null) {
                return typeface;
            }
            Typeface typefaceBuild = i10 < 0 ? new Typeface.Builder(fontPath).setFontVariationSettings(str).setItalic(z4).setTtcIndex(i11).build() : new Typeface.Builder(fontPath).setFontVariationSettings(str).setWeight(i10).setItalic(z4).setTtcIndex(i11).build();
            if (typefaceBuild != null) {
                arrayMap.put(str3, typefaceBuild);
                return typefaceBuild;
            }
            Typeface typefaceCreate = Typeface.create(str2, i12);
            l.e(typefaceCreate, "create(family, style)");
            return typefaceCreate;
        }
    }

    public static /* synthetic */ Typeface c(int i10, String str, String str2, String str3) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return b(str, str2, -1, false, 0, str3, 0);
    }
}
