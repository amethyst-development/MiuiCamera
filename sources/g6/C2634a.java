package g6;

import M9.e;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.LongExposureModule;
import com.xiaomi.camera.basic.Global;
import java.util.HashMap;
import w7.C3593b;

/* JADX INFO: renamed from: g6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public final class C2634a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<String, Typeface> f22219a = new HashMap<>();

    public static Typeface a(int i10) {
        if (i10 == 400) {
            return ResourcesCompat.getFont(Global.getApplication(), e.oxanium_regular);
        }
        if (i10 != 500 && i10 == 700) {
            return ResourcesCompat.getFont(Global.getApplication(), e.oxanium_bold);
        }
        return ResourcesCompat.getFont(Global.getApplication(), e.oxanium_medium);
    }

    public static Typeface b() {
        Typeface typefaceA;
        if (c() || (typefaceA = a(LongExposureModule.NEXT_UPDATE_DELAY)) == null) {
            return null;
        }
        return typefaceA;
    }

    public static boolean c() {
        boolean z4 = C3593b.f29847h;
        return !C3593b.C0436b.f29857a.v1() || C3593b.J();
    }

    public static void d(TextView textView, String str) {
        f(textView, str, LongExposureModule.NEXT_UPDATE_DELAY);
    }

    public static boolean e(Paint paint, String str, int i10) {
        if (paint == null) {
            return false;
        }
        Typeface font = "lg-family".equals(str) ? ResourcesCompat.getFont(Global.getApplication(), e.lg_regular) : null;
        if (font != null) {
            paint.setTypeface(font);
            return true;
        }
        if (c()) {
            return false;
        }
        Typeface typefaceA = a(i10);
        Typeface typeface = typefaceA != null ? typefaceA : null;
        if (typeface == null) {
            return false;
        }
        paint.setTypeface(typeface);
        return true;
    }

    public static boolean f(TextView textView, String str, int i10) {
        if (textView == null) {
            return false;
        }
        Typeface font = "lg-family".equals(str) ? ResourcesCompat.getFont(Global.getApplication(), e.lg_regular) : null;
        if (font == null) {
            return i(textView, null, i10);
        }
        textView.setTypeface(font);
        return true;
    }

    public static void g(TextView textView) {
        i(textView, null, LongExposureModule.NEXT_UPDATE_DELAY);
    }

    public static boolean h(Paint paint, Typeface typeface) {
        if (!c() && paint != null) {
            Typeface typefaceA = a(LongExposureModule.NEXT_UPDATE_DELAY);
            if (typefaceA != null) {
                typeface = typefaceA;
            }
            if (typeface != null) {
                paint.setTypeface(typeface);
                return true;
            }
        }
        return false;
    }

    public static boolean i(TextView textView, Typeface typeface, int i10) {
        if (!c() && textView != null) {
            Typeface typefaceA = a(i10);
            if (typefaceA != null) {
                typeface = typefaceA;
            }
            if (typeface != null) {
                textView.setTypeface(typeface);
                return true;
            }
        }
        return false;
    }
}
