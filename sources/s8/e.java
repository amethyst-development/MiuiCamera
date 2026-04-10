package s8;

import A.C0594m2;
import android.app.ResourcesManager;
import android.content.res.CompatibilityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.ResourcesImpl;
import android.content.res.ResourcesKey;
import android.content.res.loader.ResourcesLoader;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static ResourcesImpl a(ResourcesKey resourcesKey, int i10) {
        try {
            Configuration configuration = new Configuration();
            configuration.setTo((Configuration) x8.a.b(ResourcesKey.class, "mOverrideConfiguration").get(resourcesKey));
            configuration.densityDpi = i10;
            Integer num = (Integer) x8.a.b(ResourcesKey.class, "mDisplayId").get(resourcesKey);
            num.intValue();
            String[] strArr = (String[]) x8.a.b(ResourcesKey.class, "mLibDirs").get(resourcesKey);
            CompatibilityInfo compatibilityInfo = (CompatibilityInfo) x8.a.b(ResourcesKey.class, "mCompatInfo").get(resourcesKey);
            int i11 = Build.VERSION.SDK_INT;
            String[] strArr2 = i11 <= 30 ? (String[]) x8.a.b(ResourcesKey.class, "mOverlayDirs").get(resourcesKey) : (String[]) x8.a.b(ResourcesKey.class, "mOverlayPaths").get(resourcesKey);
            return (ResourcesImpl) x8.a.d(ResourcesManager.class, "findOrCreateResourcesImplForKeyLocked", ResourcesKey.class).invoke(ResourcesManager.getInstance(), i11 <= 29 ? (ResourcesKey) x8.a.a(ResourcesKey.class, String.class, String[].class, String[].class, String[].class, Integer.TYPE, Configuration.class, CompatibilityInfo.class).newInstance(resourcesKey.mResDir, resourcesKey.mSplitResDirs, strArr2, strArr, num, configuration, compatibilityInfo) : (ResourcesKey) x8.a.a(ResourcesKey.class, String.class, String[].class, String[].class, String[].class, Integer.TYPE, Configuration.class, CompatibilityInfo.class, ResourcesLoader[].class).newInstance(resourcesKey.mResDir, resourcesKey.mSplitResDirs, strArr2, strArr, num, configuration, compatibilityInfo, (ResourcesLoader[]) x8.a.b(ResourcesKey.class, "mLoaders").get(resourcesKey)));
        } catch (Error e) {
            Log.e("ResourcesUtil", "findOrCreateResourcesImplForKeyLocked failed " + e.toString());
            return null;
        } catch (Exception e2) {
            C0594m2.m(e2, new StringBuilder("findOrCreateResourcesImplForKeyLocked failed "), "ResourcesUtil");
            return null;
        }
    }

    public static void b(IBinder iBinder, Resources resources, b bVar) {
        try {
            Object objInvoke = x8.a.d(ResourcesManager.class, "getOrCreateActivityResourcesStructLocked", IBinder.class).invoke(ResourcesManager.getInstance(), iBinder);
            for (Object obj : (List) x8.a.c(objInvoke, "activityResources").get(objInvoke)) {
                Field fieldC = x8.a.c(obj, "resources");
                WeakReference weakReference = (WeakReference) fieldC.get(obj);
                if (weakReference.get() != null && weakReference.get() == resources) {
                    fieldC.set(obj, new WeakReference(bVar));
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
