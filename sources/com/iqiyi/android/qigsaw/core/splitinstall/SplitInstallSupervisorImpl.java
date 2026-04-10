package com.iqiyi.android.qigsaw.core.splitinstall;

import A.C0644w3;
import A.O;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.SplitAABInfoProvider;
import com.iqiyi.android.qigsaw.core.common.SplitBaseInfoProvider;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.splitdownload.DownloadRequest;
import com.iqiyi.android.qigsaw.core.splitdownload.Downloader;
import com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallSupervisor;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManagerService;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitPathManager;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class SplitInstallSupervisorImpl extends SplitInstallSupervisor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "Split:SplitInstallSupervisorImpl";
    private final Context appContext;
    private final long downloadSizeThresholdValue;
    private final List<String> dynamicFeatures;
    private final Set<String> installedSplitForAAB;
    private final Class<?> obtainUserConfirmationActivityClass;
    private final SplitInstallSessionManager sessionManager;
    private final SplitInstaller splitInstaller;
    private final Downloader userDownloader;
    private final boolean verifySignature;

    public SplitInstallSupervisorImpl(Context context, SplitInstallSessionManager splitInstallSessionManager, Downloader downloader, Class<? extends Activity> cls, boolean z4) {
        this.appContext = context;
        this.sessionManager = splitInstallSessionManager;
        this.userDownloader = downloader;
        long downloadSizeThresholdWhenUsingMobileData = downloader.getDownloadSizeThresholdWhenUsingMobileData();
        this.downloadSizeThresholdValue = downloadSizeThresholdWhenUsingMobileData < 0 ? Long.MAX_VALUE : downloadSizeThresholdWhenUsingMobileData;
        this.installedSplitForAAB = new SplitAABInfoProvider(context).getInstalledSplitsForAAB();
        this.obtainUserConfirmationActivityClass = cls;
        this.splitInstaller = new SplitInstallerImpl(context, z4);
        this.verifySignature = z4;
        String[] dynamicFeatures = SplitBaseInfoProvider.getDynamicFeatures();
        List<String> listAsList = dynamicFeatures == null ? null : Arrays.asList(dynamicFeatures);
        this.dynamicFeatures = listAsList;
        if (listAsList == null) {
            SplitLog.w(TAG, "Can't read dynamicFeatures from SplitBaseInfoProvider", new Object[0]);
        }
    }

    private int checkInternalErrorCode() {
        SplitInfoManager splitInfoManagerService = SplitInfoManagerService.getInstance();
        if (splitInfoManagerService == null) {
            SplitLog.w(TAG, "Failed to fetch SplitInfoManager instance!", new Object[0]);
            return -100;
        }
        Collection<SplitInfo> allSplitInfo = splitInfoManagerService.getAllSplitInfo(this.appContext);
        if (allSplitInfo == null || allSplitInfo.isEmpty()) {
            SplitLog.w(TAG, "Failed to parse json file of split info!", new Object[0]);
            return -100;
        }
        String qigsawId = splitInfoManagerService.getQigsawId(this.appContext);
        String qigsawId2 = SplitBaseInfoProvider.getQigsawId();
        if (!TextUtils.isEmpty(qigsawId) && qigsawId.equals(qigsawId2)) {
            return 0;
        }
        SplitLog.w(TAG, "Failed to match base app qigsaw-version excepted %s but %s!", qigsawId2, qigsawId);
        return -100;
    }

    private int checkRequestErrorCode(List<String> list) {
        if (isRequestInvalid(list)) {
            return -3;
        }
        return !isModuleAvailable(list) ? -2 : 0;
    }

    private boolean checkSplitInfo(SplitInfo splitInfo) {
        return isCPUArchMatched(splitInfo) && isMinSdkVersionMatched(splitInfo);
    }

    private List<DownloadRequest> createDownloadRequests(Collection<SplitInfo> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (SplitInfo splitInfo : collection) {
            arrayList.add(DownloadRequest.newBuilder().url(splitInfo.getUrl()).fileDir(SplitPathManager.require().getSplitDir(splitInfo).getAbsolutePath()).fileName(splitInfo.getSplitName() + SplitConstants.DOT_APK).fileMD5(splitInfo.getMd5()).moduleName(splitInfo.getSplitName()).build());
        }
        return arrayList;
    }

    private void deferredDownloadSplits(List<SplitInfo> list, SplitInstallSupervisor.Callback callback) {
        try {
            long[] jArrOnPreDownloadSplits = onPreDownloadSplits(list);
            callback.onDeferredInstall(null);
            boolean z4 = true;
            long j10 = jArrOnPreDownloadSplits[1];
            int iCreateSessionId = SplitInstallSupervisor.createSessionId(list);
            SplitLog.d(TAG, "DeferredInstall session id: " + iCreateSessionId, new Object[0]);
            DeferredDownloadCallback deferredDownloadCallback = new DeferredDownloadCallback(this.splitInstaller, list);
            if (j10 == 0) {
                SplitLog.d(TAG, "Splits have been downloaded, install them directly!", new Object[0]);
                deferredDownloadCallback.onCompleted();
            } else {
                if (j10 >= this.downloadSizeThresholdValue || this.userDownloader.isDeferredDownloadOnlyWhenUsingWifiData()) {
                    z4 = false;
                }
                this.userDownloader.deferredDownload(iCreateSessionId, createDownloadRequests(list), deferredDownloadCallback, z4);
            }
        } catch (IOException e) {
            callback.onError(SplitInstallSupervisor.bundleErrorCode(-99));
            SplitLog.printErrStackTrace(TAG, e, "Failed to copy builtin split apks(%s)", "onDeferredInstall");
        }
    }

    private Set<String> getInstalledSplitForAAB() {
        return this.installedSplitForAAB;
    }

    private List<SplitInfo> getNeed2BeInstalledSplits(List<String> list) {
        SplitInfoManager splitInfoManagerService = SplitInfoManagerService.getInstance();
        List<SplitInfo> splitInfos = splitInfoManagerService.getSplitInfos(this.appContext, list);
        HashSet hashSet = new HashSet(0);
        for (SplitInfo splitInfo : splitInfos) {
            if (splitInfo.getDependencies() != null) {
                hashSet.addAll(splitInfo.getDependencies());
            }
        }
        if (hashSet.isEmpty()) {
            return splitInfos;
        }
        hashSet.removeAll(list);
        SplitLog.i(TAG, "Add dependencies %s automatically for install splits %s!", hashSet.toString(), list.toString());
        List<SplitInfo> splitInfos2 = splitInfoManagerService.getSplitInfos(this.appContext, hashSet);
        splitInfos2.addAll(splitInfos);
        return splitInfos2;
    }

    private boolean isAllSplitsBuiltIn(List<SplitInfo> list) {
        Iterator<SplitInfo> it = list.iterator();
        while (it.hasNext()) {
            if (!it.next().isBuiltIn()) {
                return false;
            }
        }
        return true;
    }

    private boolean isCPUArchMatched(SplitInfo splitInfo) {
        if (!splitInfo.hasLibs()) {
            return true;
        }
        try {
            splitInfo.getLibInfo();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean isMinSdkVersionMatched(SplitInfo splitInfo) {
        return splitInfo.getMinSdkVersion() <= Build.VERSION.SDK_INT;
    }

    private boolean isModuleAvailable(List<String> list) {
        Collection<SplitInfo> allSplitInfo = SplitInfoManagerService.getInstance().getAllSplitInfo(this.appContext);
        for (String str : list) {
            for (SplitInfo splitInfo : allSplitInfo) {
                if (splitInfo.getSplitName().equals(str) && !checkSplitInfo(splitInfo)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isRequestInvalid(List<String> list) {
        List<String> list2;
        return list == null || list.isEmpty() || (list2 = this.dynamicFeatures) == null || !list2.containsAll(list);
    }

    private long[] onPreDownloadSplits(Collection<SplitInfo> collection) throws IOException {
        long size = 0;
        long size2 = 0;
        for (SplitInfo splitInfo : collection) {
            File splitDir = SplitPathManager.require().getSplitDir(splitInfo);
            File file = splitInfo.getUrl().startsWith(SplitConstants.URL_NATIVE) ? new File(this.appContext.getApplicationInfo().nativeLibraryDir, System.mapLibraryName(SplitConstants.SPLIT_PREFIX + splitInfo.getSplitName())) : new File(splitDir, splitInfo.getSplitName() + SplitConstants.DOT_APK);
            SplitDownloadPreprocessor splitDownloadPreprocessor = new SplitDownloadPreprocessor(splitDir, file);
            try {
                splitDownloadPreprocessor.load(this.appContext, splitInfo, this.verifySignature);
                FileUtil.closeQuietly(splitDownloadPreprocessor);
                size += splitInfo.getSize();
                if (!file.exists()) {
                    size2 = splitInfo.getSize() + size2;
                }
            } catch (Throwable th2) {
                FileUtil.closeQuietly(splitDownloadPreprocessor);
                throw th2;
            }
        }
        return new long[]{size, size2};
    }

    private int onPreInstallSplits(List<String> list) {
        if (!getInstalledSplitForAAB().isEmpty()) {
            return !getInstalledSplitForAAB().containsAll(list) ? -3 : 0;
        }
        int iCheckInternalErrorCode = checkInternalErrorCode();
        return iCheckInternalErrorCode == 0 ? checkRequestErrorCode(list) : iCheckInternalErrorCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0097 A[Catch: IOException -> 0x00a2, TryCatch #0 {IOException -> 0x00a2, blocks: (B:18:0x0062, B:20:0x0097, B:23:0x00a4, B:25:0x00ac, B:27:0x00b2, B:29:0x00b6), top: B:33:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4 A[Catch: IOException -> 0x00a2, TryCatch #0 {IOException -> 0x00a2, blocks: (B:18:0x0062, B:20:0x0097, B:23:0x00a4, B:25:0x00ac, B:27:0x00b2, B:29:0x00b6), top: B:33:0x0062 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void startDownloadSplits(List<String> list, List<SplitInfo> list2, SplitInstallSupervisor.Callback callback) {
        boolean z4;
        long j10;
        if (this.sessionManager.isActiveSessionsLimitExceeded()) {
            SplitLog.w(TAG, "Start install request error code: ACTIVE_SESSIONS_LIMIT_EXCEEDED", new Object[0]);
            callback.onError(SplitInstallSupervisor.bundleErrorCode(-1));
            return;
        }
        int iCreateSessionId = SplitInstallSupervisor.createSessionId(list2);
        List<DownloadRequest> listCreateDownloadRequests = createDownloadRequests(list2);
        SplitLog.d(TAG, C0644w3.i("startInstall session id: ", iCreateSessionId), new Object[0]);
        SplitInstallInternalSessionState sessionState = this.sessionManager.getSessionState(iCreateSessionId);
        try {
            if (sessionState != null) {
                if (sessionState.status() == 8) {
                    z4 = true;
                }
                if (z4 && this.sessionManager.isIncompatibleWithExistingSession(list)) {
                    SplitLog.w(TAG, "Start install request error code: INCOMPATIBLE_WITH_EXISTING_SESSION", new Object[0]);
                    callback.onError(SplitInstallSupervisor.bundleErrorCode(-8));
                    return;
                }
                long[] jArrOnPreDownloadSplits = onPreDownloadSplits(list2);
                callback.onStartInstall(iCreateSessionId, null);
                this.sessionManager.setSessionState(iCreateSessionId, sessionState);
                long j11 = jArrOnPreDownloadSplits[0];
                j10 = jArrOnPreDownloadSplits[1];
                SplitLog.d(TAG, "totalBytesToDownload: %d, realTotalBytesNeedToDownload: %d ", Long.valueOf(j11), Long.valueOf(j10));
                sessionState.setTotalBytesToDownload(j11);
                StartDownloadCallback startDownloadCallback = new StartDownloadCallback(this.splitInstaller, iCreateSessionId, this.sessionManager, list2);
                if (j10 > 0) {
                    SplitLog.d(TAG, "Splits have been downloaded, install them directly!", new Object[0]);
                    startDownloadCallback.onCompleted();
                    return;
                } else {
                    if (SplitInstallSupervisor.isMobileAvailable(this.appContext) && j10 > this.downloadSizeThresholdValue) {
                        startUserConfirmationActivity(sessionState, j10, listCreateDownloadRequests);
                        return;
                    }
                    this.sessionManager.changeSessionState(iCreateSessionId, 1);
                    this.sessionManager.emitSessionState(sessionState);
                    this.userDownloader.startDownload(iCreateSessionId, listCreateDownloadRequests, startDownloadCallback);
                    return;
                }
            }
            sessionState = new SplitInstallInternalSessionState(iCreateSessionId, list, list2, listCreateDownloadRequests);
            long[] jArrOnPreDownloadSplits2 = onPreDownloadSplits(list2);
            callback.onStartInstall(iCreateSessionId, null);
            this.sessionManager.setSessionState(iCreateSessionId, sessionState);
            long j112 = jArrOnPreDownloadSplits2[0];
            j10 = jArrOnPreDownloadSplits2[1];
            SplitLog.d(TAG, "totalBytesToDownload: %d, realTotalBytesNeedToDownload: %d ", Long.valueOf(j112), Long.valueOf(j10));
            sessionState.setTotalBytesToDownload(j112);
            StartDownloadCallback startDownloadCallback2 = new StartDownloadCallback(this.splitInstaller, iCreateSessionId, this.sessionManager, list2);
            if (j10 > 0) {
            }
        } catch (IOException e) {
            SplitLog.w(TAG, "Failed to copy internal splits", e);
            callback.onError(SplitInstallSupervisor.bundleErrorCode(-99));
            return;
        }
        z4 = false;
        if (z4) {
        }
    }

    private void startUserConfirmationActivity(SplitInstallInternalSessionState splitInstallInternalSessionState, long j10, List<DownloadRequest> list) {
        Intent intent = new Intent();
        intent.putExtra("sessionId", splitInstallInternalSessionState.sessionId());
        intent.putParcelableArrayListExtra("downloadRequests", (ArrayList) list);
        intent.putExtra("realTotalBytesNeedToDownload", j10);
        intent.putStringArrayListExtra("moduleNames", (ArrayList) splitInstallInternalSessionState.moduleNames());
        intent.setClass(this.appContext, this.obtainUserConfirmationActivityClass);
        splitInstallInternalSessionState.setUserConfirmationIntent(PendingIntent.getActivity(this.appContext, 0, intent, 134217728));
        this.sessionManager.changeSessionState(splitInstallInternalSessionState.sessionId(), 8);
        this.sessionManager.emitSessionState(splitInstallInternalSessionState);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallSupervisor
    public void cancelInstall(int i10, SplitInstallSupervisor.Callback callback) {
        SplitLog.i(TAG, "start to cancel session id %d installation", Integer.valueOf(i10));
        SplitInstallInternalSessionState sessionState = this.sessionManager.getSessionState(i10);
        if (sessionState == null) {
            SplitLog.i(TAG, "Session id is not found!", new Object[0]);
            callback.onError(SplitInstallSupervisor.bundleErrorCode(-4));
        } else {
            if (sessionState.status() != 1 && sessionState.status() != 2) {
                callback.onError(SplitInstallSupervisor.bundleErrorCode(-3));
                return;
            }
            boolean zCancelDownloadSync = this.userDownloader.cancelDownloadSync(i10);
            SplitLog.d(TAG, O.b("result of cancel request : ", zCancelDownloadSync), new Object[0]);
            if (zCancelDownloadSync) {
                callback.onCancelInstall(i10, null);
            } else {
                callback.onError(SplitInstallSupervisor.bundleErrorCode(-3));
            }
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallSupervisor
    public boolean cancelInstallWithoutUserConfirmation(int i10) {
        SplitInstallInternalSessionState sessionState = this.sessionManager.getSessionState(i10);
        if (sessionState == null) {
            return false;
        }
        this.sessionManager.changeSessionState(sessionState.sessionId(), 7);
        this.sessionManager.emitSessionState(sessionState);
        return true;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallSupervisor
    public boolean continueInstallWithUserConfirmation(int i10) {
        SplitInstallInternalSessionState sessionState = this.sessionManager.getSessionState(i10);
        if (sessionState == null) {
            return false;
        }
        StartDownloadCallback startDownloadCallback = new StartDownloadCallback(this.splitInstaller, i10, this.sessionManager, sessionState.needInstalledSplits);
        this.sessionManager.changeSessionState(i10, 1);
        this.sessionManager.emitSessionState(sessionState);
        this.userDownloader.startDownload(sessionState.sessionId(), sessionState.downloadRequests, startDownloadCallback);
        return true;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallSupervisor
    public void deferredInstall(List<Bundle> list, SplitInstallSupervisor.Callback callback) {
        List<String> listUnBundleModuleNames = SplitInstallSupervisor.unBundleModuleNames(list);
        int iOnPreInstallSplits = onPreInstallSplits(listUnBundleModuleNames);
        if (iOnPreInstallSplits != 0) {
            callback.onError(SplitInstallSupervisor.bundleErrorCode(iOnPreInstallSplits));
        } else if (getInstalledSplitForAAB().isEmpty()) {
            deferredDownloadSplits(getNeed2BeInstalledSplits(listUnBundleModuleNames), callback);
        } else if (getInstalledSplitForAAB().containsAll(listUnBundleModuleNames)) {
            callback.onDeferredInstall(null);
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallSupervisor
    public void deferredUninstall(List<Bundle> list, SplitInstallSupervisor.Callback callback) {
        if (!getInstalledSplitForAAB().isEmpty()) {
            callback.onError(SplitInstallSupervisor.bundleErrorCode(-98));
            return;
        }
        List<String> listUnBundleModuleNames = SplitInstallSupervisor.unBundleModuleNames(list);
        int iCheckInternalErrorCode = checkInternalErrorCode();
        if (iCheckInternalErrorCode != 0) {
            callback.onError(SplitInstallSupervisor.bundleErrorCode(iCheckInternalErrorCode));
            return;
        }
        if (isRequestInvalid(listUnBundleModuleNames)) {
            callback.onError(SplitInstallSupervisor.bundleErrorCode(-3));
        } else if (new SplitPendingUninstallManager().recordPendingUninstallSplits(listUnBundleModuleNames)) {
            SplitLog.w(TAG, "Succeed to record pending uninstall splits %s!", listUnBundleModuleNames.toString());
            callback.onDeferredUninstall(null);
        } else {
            SplitLog.w(TAG, "Failed to record pending uninstall splits!", new Object[0]);
            callback.onError(SplitInstallSupervisor.bundleErrorCode(-100));
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallSupervisor
    public void getSessionState(int i10, SplitInstallSupervisor.Callback callback) {
        SplitInstallInternalSessionState sessionState = this.sessionManager.getSessionState(i10);
        if (sessionState == null) {
            callback.onError(SplitInstallSupervisor.bundleErrorCode(-4));
        } else {
            callback.onGetSession(i10, SplitInstallInternalSessionState.transform2Bundle(sessionState));
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallSupervisor
    public void getSessionStates(SplitInstallSupervisor.Callback callback) {
        List<SplitInstallInternalSessionState> sessionStates = this.sessionManager.getSessionStates();
        if (sessionStates.isEmpty()) {
            callback.onGetSessionStates(Collections.emptyList());
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator<SplitInstallInternalSessionState> it = sessionStates.iterator();
        while (it.hasNext()) {
            arrayList.add(SplitInstallInternalSessionState.transform2Bundle(it.next()));
        }
        callback.onGetSessionStates(arrayList);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitInstallSupervisor
    public void startInstall(List<Bundle> list, SplitInstallSupervisor.Callback callback) {
        List<String> listUnBundleModuleNames = SplitInstallSupervisor.unBundleModuleNames(list);
        int iOnPreInstallSplits = onPreInstallSplits(listUnBundleModuleNames);
        if (iOnPreInstallSplits != 0) {
            callback.onError(SplitInstallSupervisor.bundleErrorCode(iOnPreInstallSplits));
            return;
        }
        List<SplitInfo> need2BeInstalledSplits = getNeed2BeInstalledSplits(listUnBundleModuleNames);
        if (isAllSplitsBuiltIn(need2BeInstalledSplits) || SplitInstallSupervisor.isNetworkAvailable(this.appContext)) {
            startDownloadSplits(listUnBundleModuleNames, need2BeInstalledSplits, callback);
        } else {
            callback.onError(SplitInstallSupervisor.bundleErrorCode(-6));
        }
    }
}
