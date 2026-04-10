package cb;

import A.N2;
import android.app.Activity;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.android.camera.log.Log;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final boolean a(Activity context) {
        int i10;
        l.f(context, "context");
        if (Ag.c.x(context, "com.miui.mediaeditor")) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.miui.mediaeditor", 128);
                l.e(applicationInfo, "getApplicationInfo(...)");
                i10 = applicationInfo.metaData.getInt("mediaeditor_api_for_camera_version_code");
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("MediaEditorDependencyUtil", N2.g("isMediaEditorInstalled: exception occur -> ", e.getMessage()), new Object[0]);
                i10 = -1;
            }
        } else {
            i10 = -1;
        }
        return i10 >= 1;
    }
}
