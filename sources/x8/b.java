package x8;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.RestrictTo;
import kotlin.jvm.internal.l;
import s8.e;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class b {
    public static final void a(Activity activity) throws IllegalAccessException {
        l.f(activity, "activity");
        Resources resources = activity.getResources();
        if (resources instanceof s8.d) {
            Log.w("ResGuardResourcesHooker", "skip hook resources, activity resources is already hooked");
            return;
        }
        Object obj = a.b(Activity.class, "mToken").get(activity);
        l.d(obj, "null cannot be cast to non-null type android.os.IBinder");
        l.c(resources);
        s8.b bVar = new s8.b(resources);
        e.b((IBinder) obj, resources, bVar);
        a.c(activity, "mResources").set(activity, bVar);
    }

    public static final void b(Application application) {
        l.f(application, "application");
        Resources resources = application.getResources();
        if (resources instanceof s8.d) {
            Log.w("ResGuardResourcesHooker", "skip hook resources, application resources is already hooked");
            return;
        }
        l.c(resources);
        s8.d dVar = new s8.d(resources);
        Context baseContext = application.getBaseContext();
        a.c(baseContext, "mResources").set(baseContext, dVar);
        Object obj = a.c(baseContext, "mPackageInfo").get(baseContext);
        a.c(obj, "mResources").set(obj, dVar);
    }
}
