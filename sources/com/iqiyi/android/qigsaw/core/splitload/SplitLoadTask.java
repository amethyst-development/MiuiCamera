package com.iqiyi.android.qigsaw.core.splitload;

import A.N2;
import A3.H2;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.splitload.listener.OnSplitLoadListener;
import com.iqiyi.android.qigsaw.core.splitreport.SplitBriefInfo;
import com.iqiyi.android.qigsaw.core.splitreport.SplitLoadError;
import com.iqiyi.android.qigsaw.core.splitreport.SplitLoadReporter;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManagerService;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitPathManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class SplitLoadTask implements Runnable {
    private static final String TAG = "SplitLoadTask";
    private final SplitActivator activator;
    final Context appContext;
    private final OnSplitLoadListener loadListener;
    private final SplitLoadManager loadManager;
    private final List<Intent> splitFileIntents;
    private final Object mLock = new Object();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final SplitInfoManager infoManager = SplitInfoManagerService.getInstance();

    public SplitLoadTask(@NonNull SplitLoadManager splitLoadManager, @NonNull List<Intent> list, @Nullable OnSplitLoadListener onSplitLoadListener) {
        this.loadManager = splitLoadManager;
        this.splitFileIntents = list;
        this.loadListener = onSplitLoadListener;
        this.appContext = splitLoadManager.getContext();
        this.activator = new SplitActivator(splitLoadManager.getContext());
    }

    private boolean checkSplitLoaded(String str) {
        Iterator<Split> it = this.loadManager.getLoadedSplits().iterator();
        while (it.hasNext()) {
            if (it.next().splitName.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadSplitInternal() {
        long j10;
        SplitLoader splitLoader;
        ArrayList arrayList;
        boolean z4;
        SplitBriefInfo splitBriefInfo;
        String str;
        String str2;
        List<String> dependencies;
        SplitLoader splitLoader2;
        ArrayList arrayList2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SplitLoader splitLoaderCreateSplitLoader = createSplitLoader();
        HashSet hashSet = new HashSet();
        boolean z7 = false;
        ArrayList arrayList3 = new ArrayList(0);
        ArrayList arrayList4 = new ArrayList(this.splitFileIntents.size());
        for (Intent intent : this.splitFileIntents) {
            String stringExtra = intent.getStringExtra(SplitConstants.KET_NAME);
            SplitInfo splitInfo = this.infoManager.getSplitInfo(this.appContext, stringExtra);
            if (splitInfo == null) {
                if (stringExtra == null) {
                    stringExtra = "null";
                }
                SplitLog.w(TAG, "Unable to get info of %s, just skip!", stringExtra);
            } else {
                SplitBriefInfo splitBriefInfo2 = new SplitBriefInfo(splitInfo.getSplitName(), splitInfo.getSplitVersion(), splitInfo.isBuiltIn());
                String stringExtra2 = intent.getStringExtra(SplitConstants.KEY_APK);
                try {
                    splitLoaderCreateSplitLoader.loadResources(stringExtra2);
                    if (checkSplitLoaded(stringExtra)) {
                        SplitLog.i(TAG, "Split %s has been loaded!", stringExtra);
                    } else {
                        List<String> stringArrayListExtra = intent.getStringArrayListExtra(SplitConstants.KEY_ADDED_DEX);
                        File splitOptDir = SplitPathManager.require().getSplitOptDir(splitInfo);
                        File splitLibDir = splitInfo.hasLibs() ? SplitPathManager.require().getSplitLibDir(splitInfo) : null;
                        File splitDir = SplitPathManager.require().getSplitDir(splitInfo);
                        try {
                            dependencies = splitInfo.getDependencies();
                            splitLoader2 = splitLoaderCreateSplitLoader;
                            splitLoader = splitLoaderCreateSplitLoader;
                            j10 = jCurrentTimeMillis;
                            splitBriefInfo = splitBriefInfo2;
                            str = TAG;
                            arrayList2 = arrayList3;
                            str2 = stringExtra;
                        } catch (SplitLoadException e) {
                            e = e;
                            j10 = jCurrentTimeMillis;
                            splitLoader = splitLoaderCreateSplitLoader;
                            arrayList = arrayList3;
                            z4 = z7;
                            splitBriefInfo = splitBriefInfo2;
                            str = TAG;
                            str2 = stringExtra;
                        }
                        try {
                            ClassLoader classLoaderLoadCode = loadCode(splitLoader2, stringExtra, stringArrayListExtra, splitOptDir, splitLibDir, dependencies);
                            try {
                                this.activator.activate(classLoaderLoadCode, str2);
                                if (!splitDir.setLastModified(System.currentTimeMillis())) {
                                    SplitLog.w(str, N2.g("Failed to set last modified time for ", str2), new Object[0]);
                                }
                                arrayList4.add(splitBriefInfo);
                                hashSet.add(new Split(str2, stringExtra2));
                                arrayList3 = arrayList2;
                                splitLoaderCreateSplitLoader = splitLoader;
                                jCurrentTimeMillis = j10;
                                z7 = false;
                            } catch (SplitLoadException e2) {
                                z4 = false;
                                SplitLog.printErrStackTrace(str, e2, N2.g("Failed to activate ", str2), new Object[0]);
                                arrayList = arrayList2;
                                arrayList.add(new SplitLoadError(splitBriefInfo, e2.getErrorCode(), e2.getCause()));
                                onSplitActivateFailed(classLoaderLoadCode);
                                z7 = z4;
                                arrayList3 = arrayList;
                                splitLoaderCreateSplitLoader = splitLoader;
                                jCurrentTimeMillis = j10;
                            }
                        } catch (SplitLoadException e4) {
                            e = e4;
                            arrayList = arrayList2;
                            z4 = false;
                            SplitLog.printErrStackTrace(str, e, "Failed to load split %s code!", str2);
                            arrayList.add(new SplitLoadError(splitBriefInfo, e.getErrorCode(), e.getCause()));
                            z7 = z4;
                            arrayList3 = arrayList;
                            splitLoaderCreateSplitLoader = splitLoader;
                            jCurrentTimeMillis = j10;
                        }
                    }
                } catch (SplitLoadException e7) {
                    j10 = jCurrentTimeMillis;
                    splitLoader = splitLoaderCreateSplitLoader;
                    arrayList = arrayList3;
                    z4 = z7;
                    SplitLog.printErrStackTrace(TAG, e7, "Failed to load split %s resources!", stringExtra);
                    arrayList.add(new SplitLoadError(splitBriefInfo2, e7.getErrorCode(), e7.getCause()));
                }
            }
        }
        this.loadManager.putSplits(hashSet);
        reportLoadResult(arrayList4, arrayList3, System.currentTimeMillis() - jCurrentTimeMillis);
    }

    private void reportLoadResult(List<SplitBriefInfo> list, List<SplitLoadError> list2, long j10) {
        SplitLoadReporter loadReporter = SplitLoadReporterManager.getLoadReporter();
        if (list2.isEmpty()) {
            OnSplitLoadListener onSplitLoadListener = this.loadListener;
            if (onSplitLoadListener != null) {
                onSplitLoadListener.onCompleted();
            }
            if (loadReporter != null) {
                loadReporter.onLoadOK(this.loadManager.currentProcessName, list, j10);
                return;
            }
            return;
        }
        if (this.loadListener != null) {
            this.loadListener.onFailed(((SplitLoadError) H2.g(1, list2)).errorCode);
        }
        if (loadReporter != null) {
            loadReporter.onLoadFailed(this.loadManager.currentProcessName, list, list2, j10);
        }
    }

    public abstract SplitLoader createSplitLoader();

    public abstract ClassLoader loadCode(SplitLoader splitLoader, String str, List<String> list, File file, File file2, List<String> list2) throws SplitLoadException;

    public abstract void onSplitActivateFailed(ClassLoader classLoader);

    @Override // java.lang.Runnable
    public final void run() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            loadSplitInternal();
            return;
        }
        synchronized (this.mLock) {
            this.mainHandler.post(new Runnable() { // from class: com.iqiyi.android.qigsaw.core.splitload.SplitLoadTask.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (SplitLoadTask.this.mLock) {
                        SplitLoadTask.this.loadSplitInternal();
                        SplitLoadTask.this.mLock.notifyAll();
                    }
                }
            });
            try {
                this.mLock.wait();
            } catch (InterruptedException e) {
                SplitInfo splitInfo = this.infoManager.getSplitInfo(this.appContext, this.splitFileIntents.get(0).getStringExtra(SplitConstants.KET_NAME));
                if (splitInfo != null) {
                    reportLoadResult(Collections.emptyList(), Collections.singletonList(new SplitLoadError(new SplitBriefInfo(splitInfo.getSplitName(), splitInfo.getSplitVersion(), splitInfo.isBuiltIn()), -26, e)), 0L);
                }
            }
        }
    }
}
