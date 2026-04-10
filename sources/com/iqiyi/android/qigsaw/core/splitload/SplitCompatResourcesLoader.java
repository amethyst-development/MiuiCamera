package com.iqiyi.android.qigsaw.core.splitload;

import A.N2;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.xiaomi.idm.api.IDMServer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SplitCompatResourcesLoader {
    private static final String TAG = "SplitCompatResourcesLoader";
    private static final Object sLock = new Object();

    /* JADX INFO: renamed from: com.iqiyi.android.qigsaw.core.splitload.SplitCompatResourcesLoader$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Context val$context;
        final /* synthetic */ Resources val$resources;
        final /* synthetic */ List val$splitResPaths;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public AnonymousClass1(Context context, Resources resources, List list) {
            this.val$context = context;
            this.val$resources = resources;
            this.val$splitResPaths = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (SplitCompatResourcesLoader.sLock) {
                try {
                    try {
                        V14.installSplitResDirs(this.val$context, this.val$resources, this.val$splitResPaths);
                        SplitCompatResourcesLoader.sLock.notify();
                    } catch (Throwable th2) {
                        throw new RuntimeException(th2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    public static class V14 extends VersionCompat {
        private V14() {
            super(null);
        }

        private static void checkOrUpdateResourcesForContext(Context context, Resources resources, Resources resources2) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException {
            if ((context instanceof ContextThemeWrapper) && ((Resources) VersionCompat.mResourcesInContextThemeWrapper().get(context)) == resources) {
                SplitLog.i(SplitCompatResourcesLoader.TAG, "context %s type is @ContextThemeWrapper, and it has its own resources instance!", context.getClass().getSimpleName());
                VersionCompat.mResourcesInContextThemeWrapper().set(context, resources2);
                VersionCompat.mThemeInContextThemeWrapper().set(context, null);
            }
            Context baseContext = getBaseContext(context);
            if (baseContext.getClass().getName().equals("android.app.ContextImpl")) {
                if (((Resources) VersionCompat.mResourcesInContextImpl().get(baseContext)) == resources) {
                    VersionCompat.mResourcesInContextImpl().set(baseContext, resources2);
                    VersionCompat.mThemeInContentImpl().set(baseContext, null);
                    return;
                }
                return;
            }
            try {
                if (((Resources) HiddenApiReflection.findField(baseContext, "mResources").get(baseContext)) == resources) {
                    HiddenApiReflection.findField(baseContext, "mResources").set(baseContext, resources2);
                    HiddenApiReflection.findField(baseContext, "mTheme").set(baseContext, null);
                }
            } catch (NoSuchFieldException e) {
                SplitLog.w(SplitCompatResourcesLoader.TAG, "Can not find mResources in ".concat(baseContext.getClass().getName()), e);
            }
            if (((Resources) VersionCompat.mResourcesInContextImpl().get(baseContext)) == resources) {
                VersionCompat.mResourcesInContextImpl().set(baseContext, resources2);
                VersionCompat.mThemeInContentImpl().set(baseContext, null);
            }
        }

        private static AssetManager createAssetManager() throws IllegalAccessException, InstantiationException {
            return (AssetManager) AssetManager.class.newInstance();
        }

        private static Resources createResources(Context context, Resources resources, List<String> list) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InstantiationException, InvocationTargetException {
            List<String> appResDirs = getAppResDirs(context.getPackageResourcePath(), resources.getAssets());
            appResDirs.addAll(0, list);
            AssetManager assetManagerCreateAssetManager = createAssetManager();
            for (String str : appResDirs) {
                if (((Integer) VersionCompat.getAddAssetPathMethod().invoke(assetManagerCreateAssetManager, str)).intValue() == 0) {
                    SplitLog.e(SplitCompatResourcesLoader.TAG, N2.g("Split Apk res path : ", str), new Object[0]);
                    throw new RuntimeException("invoke addAssetPath failure! apk format maybe incorrect");
                }
            }
            return newResources(resources, assetManagerCreateAssetManager);
        }

        private static List<String> getAppResDirs(String str, AssetManager assetManager) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InvocationTargetException {
            AssetManager assets = Resources.getSystem().getAssets();
            Object[] objArr = (Object[]) VersionCompat.mStringBlocksInAssetManager().get(assets);
            int length = ((Object[]) VersionCompat.mStringBlocksInAssetManager().get(assetManager)).length;
            int length2 = objArr.length;
            ArrayList arrayList = new ArrayList(length - length2);
            for (int i10 = length2 + 1; i10 <= length; i10++) {
                arrayList.add((String) VersionCompat.getGetCookieNameMethod().invoke(assetManager, Integer.valueOf(i10)));
            }
            if (!arrayList.contains(str)) {
                int i11 = 1;
                while (true) {
                    if (i11 > length2) {
                        arrayList.add(0, str);
                        break;
                    }
                    if (str.equals((String) VersionCompat.getGetCookieNameMethod().invoke(assets, Integer.valueOf(i11)))) {
                        break;
                    }
                    i11++;
                }
            }
            return arrayList;
        }

        private static Context getBaseContext(Context context) {
            while (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
            }
            return context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"PrivateApi"})
        public static void installSplitResDirs(Context context, Resources resources, List<String> list) throws Throwable {
            Resources resourcesCreateResources = createResources(context, resources, list);
            checkOrUpdateResourcesForContext(context, resources, resourcesCreateResources);
            Object activityThread = VersionCompat.getActivityThread();
            Iterator it = ((Map) VersionCompat.mActivitiesInActivityThread().get(activityThread)).entrySet().iterator();
            while (it.hasNext()) {
                Object value = ((Map.Entry) it.next()).getValue();
                Activity activity = (Activity) HiddenApiReflection.findField(value, IDMServer.PERSIST_TYPE_ACTIVITY).get(value);
                if (context != activity) {
                    SplitLog.i(SplitCompatResourcesLoader.TAG, "pre-resources found in @mActivities", new Object[0]);
                    checkOrUpdateResourcesForContext(activity, resources, resourcesCreateResources);
                }
            }
            Map map = (Map) VersionCompat.mActiveResourcesInResourcesManager().get(VersionCompat.getResourcesManager());
            Iterator it2 = map.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it2.next();
                Resources resources2 = (Resources) ((WeakReference) entry.getValue()).get();
                if (resources2 != null && resources2 == resources) {
                    map.put(entry.getKey(), new WeakReference(resourcesCreateResources));
                    SplitLog.i(SplitCompatResourcesLoader.TAG, "pre-resources found in @mActiveResources", new Object[0]);
                    break;
                }
            }
            Iterator it3 = ((Map) VersionCompat.mPackagesInActivityThread().get(activityThread)).entrySet().iterator();
            while (it3.hasNext()) {
                Object obj = ((WeakReference) ((Map.Entry) it3.next()).getValue()).get();
                if (obj != null && ((Resources) VersionCompat.mResourcesInLoadedApk().get(obj)) == resources) {
                    SplitLog.i(SplitCompatResourcesLoader.TAG, "pre-resources found in @mPackages", new Object[0]);
                    VersionCompat.mResourcesInLoadedApk().set(obj, resourcesCreateResources);
                }
            }
            Iterator it4 = ((Map) VersionCompat.mResourcePackagesInActivityThread().get(activityThread)).entrySet().iterator();
            while (it4.hasNext()) {
                Object obj2 = ((WeakReference) ((Map.Entry) it4.next()).getValue()).get();
                if (obj2 != null && ((Resources) VersionCompat.mResourcesInLoadedApk().get(obj2)) == resources) {
                    SplitLog.i(SplitCompatResourcesLoader.TAG, "pre-resources found in @mResourcePackages", new Object[0]);
                    VersionCompat.mResourcesInLoadedApk().set(obj2, resourcesCreateResources);
                }
            }
        }

        private static Resources newResources(Resources resources, AssetManager assetManager) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
            return (Resources) HiddenApiReflection.findConstructor(resources, (Class<?>[]) new Class[]{AssetManager.class, DisplayMetrics.class, Configuration.class}).newInstance(assetManager, resources.getDisplayMetrics(), resources.getConfiguration());
        }
    }

    public static class V21 extends VersionCompat {
        private V21() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void installSplitResDirs(Resources resources, List<String> list) throws Throwable {
            Method addAssetPathMethod = VersionCompat.getAddAssetPathMethod();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                addAssetPathMethod.invoke(resources.getAssets(), it.next());
            }
        }
    }

    public static abstract class VersionCompat {
        private static Object activityThread;
        private static Class<?> activityThreadClass;
        private static Method addAssetPathMethod;
        private static Class<?> contextImplClass;
        private static Method getApkAssetsMethod;
        private static Method getAssetPathMethod;
        private static Method getCookieNameMethod;
        private static Class<?> loadedApkClass;
        private static Field mActiveResourcesInActivityThread;
        private static Field mActiveResourcesInResourcesManager;
        private static Field mActivitiesInActivityThread;
        private static Field mPackagesInActivityThread;
        private static Field mResourcePackagesInActivityThread;
        private static Field mResourcesInContextImpl;
        private static Field mResourcesInContextThemeWrapper;
        private static Field mResourcesInLoadedApk;
        private static Field mStringBlocksField;
        private static Field mThemeInContentImpl;
        private static Field mThemeInContextThemeWrapper;
        private static Object resourcesManager;
        private static Class<?> resourcesManagerClass;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private VersionCompat() {
        }

        @SuppressLint({"PrivateApi"})
        public static Object getActivityThread() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
            if (activityThread == null) {
                activityThread = HiddenApiReflection.findMethod(getActivityThreadClass(), "currentActivityThread", (Class<?>[]) new Class[0]).invoke(null, null);
            }
            return activityThread;
        }

        @SuppressLint({"PrivateApi"})
        public static Class<?> getActivityThreadClass() throws ClassNotFoundException {
            if (activityThreadClass == null) {
                activityThreadClass = Class.forName("android.app.ActivityThread");
            }
            return activityThreadClass;
        }

        public static Method getAddAssetPathMethod() throws NoSuchMethodException {
            if (addAssetPathMethod == null) {
                addAssetPathMethod = HiddenApiReflection.findMethod((Class<?>) AssetManager.class, "addAssetPath", (Class<?>[]) new Class[]{String.class});
            }
            return addAssetPathMethod;
        }

        @SuppressLint({"PrivateApi"})
        public static Class<?> getContextImplClass() throws ClassNotFoundException {
            if (contextImplClass == null) {
                contextImplClass = Class.forName("android.app.ContextImpl");
            }
            return contextImplClass;
        }

        @RequiresApi(28)
        public static Method getGetApkAssetsMethod() throws NoSuchMethodException {
            if (getApkAssetsMethod == null) {
                getApkAssetsMethod = HiddenApiReflection.findMethod((Class<?>) AssetManager.class, "getApkAssets", (Class<?>[]) new Class[0]);
            }
            return getApkAssetsMethod;
        }

        @RequiresApi(28)
        @SuppressLint({"PrivateApi"})
        public static Method getGetAssetPathMethod() throws NoSuchMethodException, ClassNotFoundException {
            if (getAssetPathMethod == null) {
                getAssetPathMethod = HiddenApiReflection.findMethod(Class.forName("android.content.res.ApkAssets"), "getAssetPath", (Class<?>[]) new Class[0]);
            }
            return getAssetPathMethod;
        }

        public static Method getGetCookieNameMethod() throws NoSuchMethodException {
            if (getCookieNameMethod == null) {
                getCookieNameMethod = HiddenApiReflection.findMethod((Class<?>) AssetManager.class, "getCookieName", (Class<?>[]) new Class[]{Integer.TYPE});
            }
            return getCookieNameMethod;
        }

        @SuppressLint({"PrivateApi"})
        public static Class<?> getLoadedApkClass() throws ClassNotFoundException {
            if (loadedApkClass == null) {
                loadedApkClass = Class.forName("android.app.LoadedApk");
            }
            return loadedApkClass;
        }

        @SuppressLint({"PrivateApi"})
        public static Object getResourcesManager() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
            if (resourcesManager == null) {
                resourcesManager = HiddenApiReflection.findMethod(getResourcesManagerClass(), "getInstance", (Class<?>[]) new Class[0]).invoke(null, null);
            }
            return resourcesManager;
        }

        @SuppressLint({"PrivateApi"})
        public static Class<?> getResourcesManagerClass() throws ClassNotFoundException {
            if (resourcesManagerClass == null) {
                resourcesManagerClass = Class.forName("android.app.ResourcesManager");
            }
            return resourcesManagerClass;
        }

        public static Field mActiveResourcesInActivityThread() throws NoSuchFieldException, ClassNotFoundException {
            if (mActiveResourcesInActivityThread == null) {
                mActiveResourcesInActivityThread = HiddenApiReflection.findField(getActivityThreadClass(), "mActiveResources");
            }
            return mActiveResourcesInActivityThread;
        }

        public static Field mActiveResourcesInResourcesManager() throws NoSuchFieldException, ClassNotFoundException {
            if (mActiveResourcesInResourcesManager == null) {
                mActiveResourcesInResourcesManager = HiddenApiReflection.findField(getResourcesManagerClass(), "mActiveResources");
            }
            return mActiveResourcesInResourcesManager;
        }

        public static Field mActivitiesInActivityThread() throws NoSuchFieldException, ClassNotFoundException {
            if (mActivitiesInActivityThread == null) {
                mActivitiesInActivityThread = HiddenApiReflection.findField(getActivityThreadClass(), "mActivities");
            }
            return mActivitiesInActivityThread;
        }

        public static Field mPackagesInActivityThread() throws NoSuchFieldException, ClassNotFoundException {
            if (mPackagesInActivityThread == null) {
                mPackagesInActivityThread = HiddenApiReflection.findField(getActivityThreadClass(), "mPackages");
            }
            return mPackagesInActivityThread;
        }

        public static Field mResourcePackagesInActivityThread() throws NoSuchFieldException, ClassNotFoundException {
            if (mResourcePackagesInActivityThread == null) {
                mResourcePackagesInActivityThread = HiddenApiReflection.findField(getActivityThreadClass(), "mResourcePackages");
            }
            return mResourcePackagesInActivityThread;
        }

        public static Field mResourcesInContextImpl() throws NoSuchFieldException, ClassNotFoundException {
            if (mResourcesInContextImpl == null) {
                mResourcesInContextImpl = HiddenApiReflection.findField(getContextImplClass(), "mResources");
            }
            return mResourcesInContextImpl;
        }

        public static Field mResourcesInContextThemeWrapper() throws NoSuchFieldException {
            if (mResourcesInContextThemeWrapper == null) {
                mResourcesInContextThemeWrapper = HiddenApiReflection.findField((Class<?>) ContextThemeWrapper.class, "mResources");
            }
            return mResourcesInContextThemeWrapper;
        }

        public static Field mResourcesInLoadedApk() throws NoSuchFieldException, ClassNotFoundException {
            if (mResourcesInLoadedApk == null) {
                mResourcesInLoadedApk = HiddenApiReflection.findField(getLoadedApkClass(), "mResources");
            }
            return mResourcesInLoadedApk;
        }

        public static Field mStringBlocksInAssetManager() throws NoSuchFieldException {
            if (mStringBlocksField == null) {
                mStringBlocksField = HiddenApiReflection.findField((Class<?>) AssetManager.class, "mStringBlocks");
            }
            return mStringBlocksField;
        }

        public static Field mThemeInContentImpl() throws NoSuchFieldException, ClassNotFoundException {
            if (mThemeInContentImpl == null) {
                mThemeInContentImpl = HiddenApiReflection.findField(getContextImplClass(), "mTheme");
            }
            return mThemeInContentImpl;
        }

        public static Field mThemeInContextThemeWrapper() throws NoSuchFieldException {
            if (mThemeInContextThemeWrapper == null) {
                mThemeInContextThemeWrapper = HiddenApiReflection.findField((Class<?>) ContextThemeWrapper.class, "mTheme");
            }
            return mThemeInContextThemeWrapper;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.iqiyi.android.qigsaw.core.splitload.SplitCompatResourcesLoader.VersionCompat.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ VersionCompat(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private static void checkOrUpdateResources(Context context, Resources resources) throws SplitCompatResourcesException {
        try {
            List<String> loadedResourcesDirs = getLoadedResourcesDirs(resources.getAssets());
            Collection<String> loadedSplitPaths = getLoadedSplitPaths();
            if (loadedSplitPaths == null || loadedSplitPaths.isEmpty() || loadedResourcesDirs.containsAll(loadedSplitPaths)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : loadedSplitPaths) {
                if (!loadedResourcesDirs.contains(str)) {
                    arrayList.add(str);
                }
            }
            try {
                installSplitResDirs(context, resources, arrayList);
            } catch (Throwable th2) {
                throw new SplitCompatResourcesException("Failed to install resources " + arrayList.toString() + " for " + context.getClass().getName(), th2);
            }
        } catch (Throwable th3) {
            throw new SplitCompatResourcesException("Failed to get all loaded split resources for ".concat(context.getClass().getName()), th3);
        }
    }

    private static List<String> getLoadedResourcesDirs(AssetManager assetManager) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Object[]) VersionCompat.getGetApkAssetsMethod().invoke(assetManager, null)) {
            arrayList.add((String) VersionCompat.getGetAssetPathMethod().invoke(obj, null));
        }
        return arrayList;
    }

    private static Collection<String> getLoadedSplitPaths() {
        SplitLoadManager splitLoadManagerService = SplitLoadManagerService.getInstance();
        if (splitLoadManagerService != null) {
            return splitLoadManagerService.getLoadedSplitApkPaths();
        }
        return null;
    }

    private static void installSplitResDirs(Context context, Resources resources, List<String> list) throws Throwable {
        V21.installSplitResDirs(resources, list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void loadResources(Context context, Resources resources) throws Throwable {
        checkOrUpdateResources(context, resources);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void loadResources(Context context, Resources resources, String str) throws Throwable {
        if (getLoadedResourcesDirs(resources.getAssets()).contains(str)) {
            return;
        }
        installSplitResDirs(context, resources, Collections.singletonList(str));
        SplitLog.d(TAG, "Install split %s resources for application.", str);
    }
}
