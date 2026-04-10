package Ih;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.lang.reflect.Field;
import java.util.Locale;
import miuix.core.util.SystemProperties;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f3826a = 0;

    static {
        new TypedValue();
    }

    public static boolean a(Context context) {
        String str = SystemProperties.get("qemu.hw.mainkeys");
        if (IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(str)) {
            return false;
        }
        if (SessionDescription.SUPPORTED_SDP_VERSION.equals(str)) {
            return true;
        }
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier > 0) {
            return resources.getBoolean(identifier);
        }
        return false;
    }

    public static int b(float f10, float f11) {
        return (int) ((f11 * f10) + 0.5f);
    }

    public static int c(Context context, float f10) {
        return b(context.getResources().getConfiguration().densityDpi / 160.0f, f10);
    }

    public static Integer d(@NonNull Drawable drawable) {
        ColorStateList color;
        if (drawable instanceof ColorDrawable) {
            return Integer.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (!(drawable instanceof GradientDrawable) || (color = ((GradientDrawable) drawable).getColor()) == null) {
            return null;
        }
        return Integer.valueOf(color.getColorForState(drawable.getState(), color.getDefaultColor()));
    }

    public static int e(Context context) {
        return context.getResources().getConfiguration().fontScale < 1.55f ? 1 : 2;
    }

    public static int f(Context context) {
        Resources resources;
        int identifier;
        int dimensionPixelSize = ((m(context) || !i(context)) && a(context) && (identifier = (resources = context.getResources()).getIdentifier("navigation_bar_height", "dimen", "android")) > 0) ? resources.getDimensionPixelSize(identifier) : 0;
        if (dimensionPixelSize < 0) {
            return 0;
        }
        return dimensionPixelSize;
    }

    public static int g(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @Deprecated
    public static boolean h(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        Point point2 = new Point();
        WindowManager windowManager2 = (WindowManager) context.getSystemService("window");
        Display defaultDisplay = windowManager2.getDefaultDisplay();
        try {
            try {
                Object obj = Ci.b.a(defaultDisplay.getClass(), "mDisplayInfo").get(defaultDisplay);
                try {
                    Field field = obj.getClass().getField("logicalWidth");
                    field.setAccessible(true);
                    try {
                        point2.x = ((Integer) field.get(obj)).intValue();
                        try {
                            Field field2 = obj.getClass().getField("logicalHeight");
                            field2.setAccessible(true);
                            try {
                                point2.y = ((Integer) field2.get(obj)).intValue();
                            } catch (IllegalAccessException e) {
                                throw new RuntimeException(e);
                            }
                        } catch (NoSuchFieldException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (IllegalAccessException e4) {
                        throw new RuntimeException(e4);
                    }
                } catch (NoSuchFieldException e7) {
                    throw new RuntimeException(e7);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Exception e11) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager2.getDefaultDisplay().getRealMetrics(displayMetrics);
            point2.x = displayMetrics.widthPixels;
            point2.y = displayMetrics.heightPixels;
            Log.w("MiuixUtils", "catch error! failed to get physical size", e11);
        }
        return context.getResources().getConfiguration().toString().contains("mWindowingMode=freeform") && ((((float) point.x) + 0.0f) / ((float) point2.x) <= 0.9f || (((float) point.y) + 0.0f) / ((float) point2.y) <= 0.9f);
    }

    public static boolean i(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_navBarInteractionMode", "integer", "android");
        return (identifier > 0 ? resources.getInteger(identifier) : 0) == 2;
    }

    public static boolean j(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return ((Activity) context).isInMultiWindowMode();
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return false;
    }

    public static boolean k(View view) {
        return o(view.getContext()) || (view.getWindowSystemUiVisibility() & 512) != 0;
    }

    public static boolean l(int i10) {
        if (i10 == 0) {
            return true;
        }
        return (((double) (i10 & 255)) * 0.114d) + ((((double) ((i10 >> 8) & 255)) * 0.587d) + (((double) ((i10 >> 16) & 255)) * 0.299d)) > 128.0d;
    }

    public static boolean m(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "hide_gesture_line", 0) == 0 && i(context) && Settings.Global.getInt(context.getContentResolver(), "use_gesture_version_three", 0) != 0;
    }

    public static boolean n(Context context) {
        Resources resources;
        Configuration configuration;
        if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null) {
            return false;
        }
        Locale locale = configuration.locale;
        if (locale == null && configuration.getLocales() != null && !configuration.getLocales().isEmpty()) {
            locale = configuration.getLocales().get(0);
        }
        if (locale == null) {
            return false;
        }
        String language = locale.getLanguage();
        return "bo".equals(language) || "ta".equals(language);
    }

    public static boolean o(Context context) {
        return context != null && Build.VERSION.SDK_INT >= 35 && context.getApplicationContext().getApplicationInfo().targetSdkVersion >= 35;
    }

    public static int p(float f10, float f11) {
        return (int) ((f11 / f10) + 0.5f);
    }

    public static int q(Context context, float f10) {
        return p(context.getResources().getConfiguration().densityDpi / 160.0f, f10);
    }
}
