package miuix.autodensity;

import android.text.TextUtils;
import android.util.Log;
import miuix.core.util.SystemProperties;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f25620a;
    public static final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f25621c;
    public static final int d;

    static {
        float f10;
        float f11;
        int i10;
        String str = SystemProperties.get("ro.miui.density.primaryscale", null);
        String str2 = SystemProperties.get("ro.miui.density.secondaryscale", null);
        f25620a = 0.0f;
        b = 0.0f;
        String str3 = SystemProperties.get("ro.miui.density.primaryppi", null);
        String str4 = SystemProperties.get("ro.miui.density.secondaryppi", null);
        int i11 = 0;
        f25621c = 0;
        d = 0;
        if (!TextUtils.isEmpty(str)) {
            try {
                f10 = Float.parseFloat(str);
            } catch (NumberFormatException e) {
                Log.w("AutoDensity", "catch error: sku scale is not a number", e);
                f10 = 0.0f;
            }
            f25620a = f10;
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                f11 = Float.parseFloat(str2);
            } catch (NumberFormatException e2) {
                Log.w("AutoDensity", "catch error: sku scale is not a number", e2);
                f11 = 0.0f;
            }
            b = f11;
        }
        if (!TextUtils.isEmpty(str3)) {
            try {
                i10 = Integer.parseInt(str3);
            } catch (NumberFormatException e4) {
                Log.w("AutoDensity", "catch error: sku scale is not a number", e4);
                i10 = 0;
            }
            f25621c = i10;
        }
        if (!TextUtils.isEmpty(str4)) {
            try {
                i11 = Integer.parseInt(str4);
            } catch (NumberFormatException e7) {
                Log.w("AutoDensity", "catch error: sku scale is not a number", e7);
            }
            d = i11;
        }
        if (b == 0.0f) {
            b = f25620a;
        }
    }
}
