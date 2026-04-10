package Xb;

import A.N2;
import android.app.Activity;
import android.content.Intent;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: Xb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1112b {
    public static final boolean a(Activity activity, Intent intent, int i10) {
        if (activity != null) {
            try {
                activity.startActivityForResult(intent, i10);
                return true;
            } catch (Exception e) {
                Log.e("ActivityUtils", N2.g("launchForResultCatchException: ", e.getMessage()), new Object[0]);
            }
        }
        return false;
    }
}
