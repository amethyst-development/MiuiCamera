package com.google.android.play.core.splitinstall;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.splitload.SplitCompatResourcesLoader;
import com.iqiyi.android.qigsaw.core.splitload.SplitLibraryLoaderHelper;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class SplitInstallHelper {
    private SplitInstallHelper() {
    }

    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    public static void loadLibrary(Context context, String str) {
        if (SplitLibraryLoaderHelper.loadSplitLibrary(context, str)) {
            return;
        }
        try {
            System.loadLibrary(str);
        } catch (UnsatisfiedLinkError e) {
            String str2 = context.getApplicationInfo().nativeLibraryDir;
            String strMapLibraryName = System.mapLibraryName(str);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(strMapLibraryName).length());
            sb2.append(str2);
            sb2.append("/");
            sb2.append(strMapLibraryName);
            String string = sb2.toString();
            if (!new File(string).exists()) {
                throw e;
            }
            System.load(string);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void loadResources(Activity activity, Resources resources) {
        try {
            SplitCompatResourcesLoader.loadResources(activity, resources);
        } catch (Throwable th2) {
            throw new RuntimeException("Failed to load activity resources", th2);
        }
    }

    public static void updateAppInfo(Context context) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void loadResources(Service service) {
        try {
            SplitCompatResourcesLoader.loadResources(service, service.getBaseContext().getResources());
        } catch (Throwable th2) {
            throw new RuntimeException("Failed to load service resources", th2);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void loadResources(BroadcastReceiver broadcastReceiver, Context context) {
        if (context.getClass().getSimpleName().equals("ReceiverRestrictedContext")) {
            try {
                SplitCompatResourcesLoader.loadResources(((ContextWrapper) context).getBaseContext(), context.getResources());
            } catch (Throwable th2) {
                throw new RuntimeException("Failed to load receiver resources", th2);
            }
        }
    }
}
