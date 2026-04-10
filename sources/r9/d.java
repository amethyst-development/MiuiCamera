package r9;

import android.content.ContentProviderClient;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import com.android.camera.log.Log;
import com.xiaomi.camera.mivi.MIVISDKConfig;
import j6.C2797b;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Integer f27878a = -1;

    public static int a() {
        return ((!C2797b.f22981Y && (Build.VERSION.SDK_INT < 36 || C2797b.f23000p < 3)) || !N9.f.e()) ? 5 : 8;
    }

    public static int b() {
        int iC;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (C2797b.f22981Y) {
            return 8;
        }
        if (f27878a.intValue() != -1) {
            return f27878a.intValue();
        }
        try {
            applicationInfo = MIVISDKConfig.getInstance().getContext().getPackageManager().getApplicationInfo("com.miui.gallery", 128);
        } catch (PackageManager.NameNotFoundException e) {
            Log.w("GalleryUtil", "failed to find package", e);
            if (!MIVISDKConfig.getInstance().isAndroidGo() && !MIVISDKConfig.getInstance().isAndroidOne()) {
                iC = 4;
            }
        } catch (Exception e2) {
            Log.w("GalleryUtil", "failed to get version from metadata", e2);
        }
        iC = (applicationInfo == null || (bundle = applicationInfo.metaData) == null) ? 0 : bundle.getInt("com.miui.gallery.target_ppp_version", 0);
        if (iC == 0) {
            try {
                iC = c();
                Log.w("GalleryUtil", "targetVersion(PROVIDER): " + iC, new Object[0]);
                if (iC == 0) {
                    iC = 2;
                    Log.w("GalleryUtil", "targetVersion(DEFAULT): 2", new Object[0]);
                }
            } finally {
                f27878a = Integer.valueOf(iC);
            }
        }
        return iC;
    }

    public static int c() {
        try {
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = MIVISDKConfig.getInstance().getContext().getContentResolver().acquireUnstableContentProviderClient("com.miui.gallery.scanner");
            Bundle bundleCall = null;
            try {
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    Log.w("GalleryUtil", "getTargetVersionFromProvider, provider client is null.", new Object[0]);
                } else {
                    bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("com.miui.gallery.scanner", "query_external_supported_version", null, Bundle.EMPTY);
                }
                i = bundleCall != null ? bundleCall.getInt("supported_version", 0) : 0;
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    contentProviderClientAcquireUnstableContentProviderClient.close();
                }
            } catch (Throwable th2) {
                if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    try {
                        contentProviderClientAcquireUnstableContentProviderClient.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (DeadObjectException e) {
            Log.w("GalleryUtil", "getTargetVersionFromProvider, remote dead object.", e);
        } catch (Exception e2) {
            Log.w("GalleryUtil", "getTargetVersionFromProvider, exception.", e2);
        }
        return i;
    }

    public static boolean d() {
        return a() >= 8 && b() >= 8;
    }
}
