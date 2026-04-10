package Cb;

import Cg.p;
import We.k;
import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.RequiresPermission;
import androidx.annotation.WorkerThread;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f1708a = Uri.parse("content://com.miui.riskcontrol/censorResult");

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @RequiresPermission("com.miui.security.permission.DETECT_TEXT")
    @WorkerThread
    public static boolean a(Context context, String sentence) {
        Object objA;
        Object objA2;
        l.f(context, "context");
        l.f(sentence, "sentence");
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo("com.miui.securitycenter", 128).metaData;
            objA = Boolean.valueOf(bundle != null ? bundle.getBoolean("security.miui.support.text.detect", false) : false);
        } catch (Throwable th2) {
            objA = We.l.a(th2);
        }
        boolean z4 = objA instanceof k.a;
        if (z4) {
            Log.w("SensitiveWordUtil", "isSupported: " + k.a(objA));
        }
        Boolean bool = Boolean.FALSE;
        if (z4) {
            objA = bool;
        }
        if (!((Boolean) objA).booleanValue()) {
            Log.d("SensitiveWordUtil", "SDK is unsupported");
            return false;
        }
        if (p.Y(sentence)) {
            return false;
        }
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f1708a);
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                try {
                    Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("METHOD_SENSITIVE_WORD_DETECT", sentence, null);
                    z = bundleCall != null ? bundleCall.getBoolean("hasSensitiveWords", false) : false;
                    Log.d("SensitiveWordUtil", "detect: hasSensitiveWord=" + z + ", content=" + sentence);
                    Eh.a.b(contentProviderClientAcquireUnstableContentProviderClient, null);
                } finally {
                }
            }
            objA2 = Boolean.valueOf(z);
        } catch (Throwable th3) {
            objA2 = We.l.a(th3);
        }
        boolean z7 = objA2 instanceof k.a;
        if (z7) {
            Log.w("SensitiveWordUtil", "detect: " + k.a(objA2));
        }
        Boolean bool2 = Boolean.FALSE;
        if (z7) {
            objA2 = bool2;
        }
        return ((Boolean) objA2).booleanValue();
    }
}
