package Xb;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import w7.C3594c;

/* JADX INFO: renamed from: Xb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1111a {
    public static Intent a(Uri uri, boolean z4) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", uri);
        if (z4) {
            intent.setType(MimeTypes.VIDEO_MP4);
        } else {
            intent.setType("image/*");
        }
        intent.addFlags(1);
        return intent;
    }

    public static void b(Activity activity, Class<?> cls) throws ActivityNotFoundException {
        Intent intent = new Intent(activity, cls);
        if (C1116f.n(activity.getIntent())) {
            C1116f.w(intent, true);
        }
        activity.startActivity(intent);
    }

    public static void c(FragmentActivity fragmentActivity, String[] strArr, int i10) {
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setPackage(C3594c.f29867m ? "com.mi.android.globalFileexplorer" : "com.android.fileexplorer");
        intent.putExtra("android.intent.extra.MIME_TYPES", strArr);
        try {
            fragmentActivity.startActivityForResult(intent, i10);
        } catch (ActivityNotFoundException e) {
            Log.e("ActivityLauncher", "launchFileExplorerForResult: failed to pick file", e);
        }
    }

    public static void d(@NonNull Context context, Uri uri, boolean z4) {
        try {
            context.startActivity(Intent.createChooser(a(uri, z4), context.getString(M9.f.share)));
        } catch (ActivityNotFoundException e) {
            Log.e("ActivityLauncher", "shareMedia: failed to share media", e);
        }
    }

    public static void e(String str, String str2, Context context, Uri uri, String str3, boolean z4) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", uri);
        if (z4) {
            intent.setType(MimeTypes.VIDEO_MP4);
        } else {
            intent.setType("image/*");
        }
        intent.addFlags(1);
        intent.setComponent(new ComponentName(str, str2));
        try {
            context.startActivity(Intent.createChooser(intent, context.getString(M9.f.live_edit_share_title)));
        } catch (ActivityNotFoundException e) {
            Log.e("ActivityLauncher", "failed to share video " + str3, e);
        }
    }
}
