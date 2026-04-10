package com.iqiyi.android.qigsaw.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.LruCache;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.extension.AABExtension;
import com.iqiyi.android.qigsaw.core.splitreport.SplitBriefInfo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManagerService;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SplitActivityLifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
    private static final String SPLIT_NAME_BASE = "base";
    private static final String TAG = "SplitActivityLifecycleCallbacks";
    private final LruCache<String, String> splitActivityNameCache = new LruCache<>(20);
    private final LruCache<String, SplitBriefInfo> splitBriefInfoCache = new LruCache<>(10);

    @Nullable
    private SplitBriefInfo getSplitBriefInfoForActivity(Activity activity) {
        SplitInfoManager splitInfoManagerService;
        SplitInfo splitInfo;
        String splitNameForActivityName = getSplitNameForActivityName(activity);
        if ("base".equals(splitNameForActivityName)) {
            return null;
        }
        SplitBriefInfo splitBriefInfo = this.splitBriefInfoCache.get(splitNameForActivityName);
        if (splitBriefInfo != null || (splitInfoManagerService = SplitInfoManagerService.getInstance()) == null || (splitInfo = splitInfoManagerService.getSplitInfo(activity, splitNameForActivityName)) == null) {
            return splitBriefInfo;
        }
        SplitBriefInfo splitBriefInfo2 = new SplitBriefInfo(splitInfo.getSplitName(), splitInfo.getSplitVersion(), splitInfo.isBuiltIn());
        this.splitBriefInfoCache.put(splitNameForActivityName, splitBriefInfo2);
        return splitBriefInfo2;
    }

    private String getSplitNameForActivityName(Activity activity) {
        String name = activity.getClass().getName();
        String splitNameForActivityName = this.splitActivityNameCache.get(name);
        if (splitNameForActivityName == null) {
            splitNameForActivityName = AABExtension.getInstance().getSplitNameForActivityName(name);
            if (splitNameForActivityName == null) {
                splitNameForActivityName = "base";
            }
            this.splitActivityNameCache.put(name, splitNameForActivityName);
        }
        return splitNameForActivityName;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        SplitBriefInfo splitBriefInfoForActivity = getSplitBriefInfoForActivity(activity);
        if (splitBriefInfoForActivity != null) {
            onSplitActivityCreated(splitBriefInfoForActivity, activity, bundle);
            SplitLog.i(TAG, "Activity %s of split %s is created.", activity.getClass().getName(), splitBriefInfoForActivity.toString());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void onActivityDestroyed(@NonNull Activity activity) {
        SplitBriefInfo splitBriefInfoForActivity = getSplitBriefInfoForActivity(activity);
        if (splitBriefInfoForActivity != null) {
            onSplitActivityDestroyed(splitBriefInfoForActivity, activity);
            SplitLog.i(TAG, "Activity %s of split %s is destroyed.", activity.getClass().getName(), splitBriefInfoForActivity.toString());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void onActivityPaused(@NonNull Activity activity) {
        SplitBriefInfo splitBriefInfoForActivity = getSplitBriefInfoForActivity(activity);
        if (splitBriefInfoForActivity != null) {
            onSplitActivityPaused(splitBriefInfoForActivity, activity);
            SplitLog.i(TAG, "Activity %s of split %s is paused.", activity.getClass().getName(), splitBriefInfoForActivity.toString());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void onActivityResumed(@NonNull Activity activity) {
        SplitBriefInfo splitBriefInfoForActivity = getSplitBriefInfoForActivity(activity);
        if (splitBriefInfoForActivity != null) {
            onSplitActivityResumed(splitBriefInfoForActivity, activity);
            SplitLog.i(TAG, "Activity %s of split %s is resumed.", activity.getClass().getName(), splitBriefInfoForActivity.toString());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        SplitBriefInfo splitBriefInfoForActivity = getSplitBriefInfoForActivity(activity);
        if (splitBriefInfoForActivity != null) {
            onSplitActivitySaveInstanceState(splitBriefInfoForActivity, activity, bundle);
            SplitLog.i(TAG, "Activity %s of split %s is saving state.", activity.getClass().getName(), splitBriefInfoForActivity.toString());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void onActivityStarted(@NonNull Activity activity) {
        SplitBriefInfo splitBriefInfoForActivity = getSplitBriefInfoForActivity(activity);
        if (splitBriefInfoForActivity != null) {
            onSplitActivityStarted(splitBriefInfoForActivity, activity);
            SplitLog.i(TAG, "Activity %s of split %s is started.", activity.getClass().getName(), splitBriefInfoForActivity.toString());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void onActivityStopped(@NonNull Activity activity) {
        SplitBriefInfo splitBriefInfoForActivity = getSplitBriefInfoForActivity(activity);
        if (splitBriefInfoForActivity != null) {
            onSplitActivityStopped(splitBriefInfoForActivity, activity);
            SplitLog.i(TAG, "Activity %s of split %s is stopped.", activity.getClass().getName(), splitBriefInfoForActivity.toString());
        }
    }

    public abstract void onSplitActivityCreated(@NonNull SplitBriefInfo splitBriefInfo, @NonNull Activity activity, @Nullable Bundle bundle);

    public abstract void onSplitActivityDestroyed(@NonNull SplitBriefInfo splitBriefInfo, @NonNull Activity activity);

    public abstract void onSplitActivityPaused(@NonNull SplitBriefInfo splitBriefInfo, @NonNull Activity activity);

    public abstract void onSplitActivityResumed(@NonNull SplitBriefInfo splitBriefInfo, @NonNull Activity activity);

    public abstract void onSplitActivitySaveInstanceState(@NonNull SplitBriefInfo splitBriefInfo, @NonNull Activity activity, @NonNull Bundle bundle);

    public abstract void onSplitActivityStarted(@NonNull SplitBriefInfo splitBriefInfo, @NonNull Activity activity);

    public abstract void onSplitActivityStopped(@NonNull SplitBriefInfo splitBriefInfo, @NonNull Activity activity);
}
