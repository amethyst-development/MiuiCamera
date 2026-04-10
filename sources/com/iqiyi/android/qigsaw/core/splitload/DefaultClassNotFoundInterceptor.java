package com.iqiyi.android.qigsaw.core.splitload;

import android.content.Context;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.extension.AABExtension;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManagerService;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class DefaultClassNotFoundInterceptor implements ClassNotFoundInterceptor {
    private static final String TAG = "Split:ClassNotFound";
    private final Context context;
    private final ClassLoader originClassLoader;
    private final int splitLoadMode;

    public DefaultClassNotFoundInterceptor(Context context, ClassLoader classLoader, int i10) {
        this.context = context;
        this.originClassLoader = classLoader;
        this.splitLoadMode = i10;
    }

    private Class<?> findClassInSplits(String str) {
        for (SplitDexClassLoader splitDexClassLoader : SplitApplicationLoaders.getInstance().getClassLoaders()) {
            try {
                Class<?> clsLoadClassItself = splitDexClassLoader.loadClassItself(str);
                SplitLog.i(TAG, "Class %s is found in %s ClassLoader", str, splitDexClassLoader.moduleName());
                return clsLoadClassItself;
            } catch (ClassNotFoundException unused) {
                SplitLog.w(TAG, "Class %s is not found in %s ClassLoader", str, splitDexClassLoader.moduleName());
            }
        }
        return null;
    }

    private boolean isSplitEntryFragments(String str) {
        List<String> splitEntryFragments;
        SplitInfoManager splitInfoManagerService = SplitInfoManagerService.getInstance();
        if (splitInfoManagerService == null || (splitEntryFragments = splitInfoManagerService.getSplitEntryFragments(this.context)) == null || splitEntryFragments.isEmpty()) {
            return false;
        }
        return splitEntryFragments.contains(str);
    }

    private Class<?> onClassNotFound(String str) {
        Class<?> clsFindClassInSplits = findClassInSplits(str);
        if (clsFindClassInSplits != null) {
            return clsFindClassInSplits;
        }
        Class<?> fakeComponent = AABExtension.getInstance().getFakeComponent(str);
        if (fakeComponent == null && !isSplitEntryFragments(str)) {
            return null;
        }
        SplitLoadManagerService.getInstance().loadInstalledSplits();
        Class<?> clsFindClassInSplits2 = findClassInSplits(str);
        if (clsFindClassInSplits2 != null) {
            SplitLog.i(TAG, "Class %s is found in Splits after loading all installed splits.", str);
            return clsFindClassInSplits2;
        }
        if (fakeComponent == null) {
            return null;
        }
        SplitLog.w(TAG, "Split component %s is still not found after installing all installed splits, return a %s to avoid crash", str, fakeComponent.getSimpleName());
        return fakeComponent;
    }

    private Class<?> onClassNotFound2(String str) {
        Class<?> fakeComponent = AABExtension.getInstance().getFakeComponent(str);
        if (fakeComponent == null && !isSplitEntryFragments(str)) {
            return null;
        }
        SplitLoadManagerService.getInstance().loadInstalledSplits();
        try {
            return this.originClassLoader.loadClass(str);
        } catch (ClassNotFoundException unused) {
            if (fakeComponent == null) {
                return null;
            }
            SplitLog.w(TAG, "Split component %s is still not found after installing all installed splits,return a %s to avoid crash", str, fakeComponent.getSimpleName());
            return fakeComponent;
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.ClassNotFoundInterceptor
    public Class<?> findClass(String str) {
        if (!SplitLoadManagerService.hasInstance()) {
            return null;
        }
        int i10 = this.splitLoadMode;
        if (i10 == 1) {
            return onClassNotFound(str);
        }
        if (i10 == 2) {
            return onClassNotFound2(str);
        }
        return null;
    }
}
