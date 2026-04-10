package qh;

import Ih.o;
import android.util.Log;
import androidx.annotation.NonNull;
import miuix.appcompat.app.AppCompatActivity;
import miuix.autodensity.i;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f27775a;

    static {
        try {
            Class.forName("android.view.animation.TranslateWithClipAnimation");
            f27775a = true;
        } catch (ClassNotFoundException e) {
            Log.w("FloatingAnimHelper", "Failed to get isSupportTransWithClipAnim attributes", e);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: miuix.appcompat.app.AppCompatActivity */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(AppCompatActivity appCompatActivity) {
        if (appCompatActivity instanceof i) {
            ((i) appCompatActivity).getClass();
            return true;
        }
        if (!(appCompatActivity.getApplication() instanceof i)) {
            return false;
        }
        ((i) appCompatActivity.getApplication()).getClass();
        return true;
    }

    public static int b(@NonNull AppCompatActivity appCompatActivity) {
        Object tag = appCompatActivity.getWindow().getDecorView().getTag(C3113a.h.miuix_appcompat_floating_window_index);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    public static void c(@NonNull AppCompatActivity appCompatActivity, boolean z4) {
        if (f27775a) {
            if (!z4) {
                appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_anim_in_full_screen, C3113a.C0372a.miuix_appcompat_floating_window_anim_out_full_screen);
                return;
            }
            if (a(appCompatActivity)) {
                if (o.e(appCompatActivity)) {
                    appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_enter_anim_auto_dpi, C3113a.C0372a.miuix_appcompat_floating_window_exit_anim_auto_dpi);
                    return;
                } else {
                    appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_enter_anim_auto_dpi_land, C3113a.C0372a.miuix_appcompat_floating_window_exit_anim_auto_dpi_land);
                    return;
                }
            }
            if (o.e(appCompatActivity)) {
                appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_enter_anim, C3113a.C0372a.miuix_appcompat_floating_window_exit_anim);
            } else {
                appCompatActivity.overridePendingTransition(C3113a.C0372a.miuix_appcompat_floating_window_enter_anim_land, C3113a.C0372a.miuix_appcompat_floating_window_exit_anim_land);
            }
        }
    }
}
