package cb;

import A.N2;
import Xb.C1116f;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.PrivacyWatermarkEditActivity;

/* JADX INFO: renamed from: cb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1435a {
    @JacocoIgnore(ignore = false, key = "isSupportPrivacyWatermark", type = 0)
    public static void a(FragmentActivity fragmentActivity) {
        Intent intent = new Intent(fragmentActivity, (Class<?>) PrivacyWatermarkEditActivity.class);
        b(fragmentActivity, intent);
        try {
            fragmentActivity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Log.e("ActivityUtils", N2.g("launchCatchException: ", e.getMessage()), new Object[0]);
        }
    }

    @JacocoForceIgnore
    public static void b(Activity activity, Intent intent) {
        if (C1116f.n(activity.getIntent())) {
            C1116f.w(intent, true);
        }
    }

    @JacocoForceIgnore
    public static Uri c(String str) {
        return new Uri.Builder().scheme("photo").path(str).build();
    }
}
