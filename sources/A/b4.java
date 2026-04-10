package A;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.android.camera.log.Log;
import j6.C2802g;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f268a = Wb.f.c("camera.toast.usesystem", false);
    public static String b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f269c;

    public static WindowManager.LayoutParams a(Toast toast) {
        try {
            Field declaredField = Toast.class.getDeclaredField("mTN");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(toast);
            Field declaredField2 = Class.forName(Toast.class.getCanonicalName() + "$TN").getDeclaredField("mParams");
            declaredField2.setAccessible(true);
            return (WindowManager.LayoutParams) declaredField2.get(obj);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
            Log.w("ToastUtils", new IllegalStateException("Toast reflection failed", e));
            return null;
        }
    }

    public static void b(Context context, int i10, String str) {
        f(context, str, false, 80, i10, false);
    }

    public static void c(final Context context, final int i10, final boolean z4) {
        Optional.ofNullable(context).map(new C0607p0(3)).ifPresent(new Consumer() { // from class: A.a4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                b4.f(context, ((Resources) obj).getString(i10), z4, 0, 0, false);
            }
        });
    }

    public static void d(Context context, String str) {
        e(context, str, false);
    }

    public static void e(Context context, String str, boolean z4) {
        f(context, str, z4, 0, 0, false);
    }

    @SuppressLint({"ToastUsage"})
    public static void f(Context context, String str, boolean z4, int i10, int i11, boolean z7) {
        WeakReference<Activity> weakReferenceB;
        WindowManager.LayoutParams layoutParamsA;
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str2 = b;
        if (str2 != null && !str2.equals(str)) {
            b = str;
        } else if (jElapsedRealtime - f269c <= 2000) {
            return;
        }
        f269c = jElapsedRealtime;
        if (f268a) {
            Toast.makeText(context.getApplicationContext(), str, z4 ? 1 : 0).show();
            return;
        }
        Activity activity = ((context instanceof Activity) || (weakReferenceB = u9.a.b()) == null || weakReferenceB.get() == null) ? context : weakReferenceB.get();
        Toast toast = new Toast(activity);
        View viewInflate = LayoutInflater.from(context).inflate(u9.c.toast_custom, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(u9.b.message);
        textView.setText(str);
        if ((activity instanceof Activity) && activity.getDisplay().getDisplayId() != 0) {
            textView.setMinLines(2);
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(u9.b.icon);
        ApplicationInfo applicationInfo = activity.getApplicationInfo();
        if (Build.VERSION.SDK_INT > 33) {
            imageView.setImageDrawable(applicationInfo.loadIcon(activity.getPackageManager()));
        } else {
            if ((applicationInfo.flags & 128) != 0) {
                imageView.setImageDrawable(applicationInfo.loadIcon(activity.getPackageManager()));
            } else {
                imageView.setVisibility(8);
            }
            textView.setTextSize(2, 12.5f);
        }
        if (z7) {
            imageView.setVisibility(8);
        }
        toast.setView(viewInflate);
        toast.setDuration(z4 ? 1 : 0);
        if (i10 != 0) {
            toast.setGravity(i10, 0, i11);
        }
        if (C2802g.d() && (layoutParamsA = a(toast)) != null) {
            layoutParamsA.flags |= 524288;
            Log.d("ToastUtils", "prepareShowOnKeyguard: flag added", new Object[0]);
        }
        toast.show();
    }
}
