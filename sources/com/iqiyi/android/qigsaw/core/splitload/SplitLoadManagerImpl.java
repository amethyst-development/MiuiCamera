package com.iqiyi.android.qigsaw.core.splitload;

import A.O;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.concurrent.futures.a;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.OEMCompat;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.splitload.listener.OnSplitLoadListener;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManager;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoManagerService;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitPathManager;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class SplitLoadManagerImpl extends SplitLoadManager {
    private final String[] forbiddenWorkProcesses;
    private final boolean qigsawMode;
    private final String[] workProcesses;

    public SplitLoadManagerImpl(Context context, int i10, boolean z4, boolean z7, String str, String[] strArr, String[] strArr2) {
        super(context, str, i10);
        this.qigsawMode = z4;
        this.workProcesses = strArr;
        this.forbiddenWorkProcesses = strArr2;
        SplitInfoManagerService.install(context, z7);
        SplitPathManager.install(context);
    }

    private boolean canBeWorkedInThisProcessForSplit(SplitInfo splitInfo) {
        List<String> workProcesses = splitInfo.getWorkProcesses();
        if (workProcesses == null || workProcesses.isEmpty()) {
            return true;
        }
        return workProcesses.contains(this.currentProcessName.replace(getContext().getPackageName(), ""));
    }

    private List<Intent> createInstalledSplitFileIntents(@NonNull Collection<SplitInfo> collection) {
        ArrayList arrayList = new ArrayList();
        for (SplitInfo splitInfo : collection) {
            if (canBeWorkedInThisProcessForSplit(splitInfo)) {
                if (getLoadedSplitNames().contains(splitInfo.getSplitName())) {
                    SplitLog.i("SplitLoadManager", "Split %s has been loaded, ignore it!", splitInfo.getSplitName());
                }
                Intent intentCreateLastInstalledSplitFileIntent = createLastInstalledSplitFileIntent(splitInfo);
                if (intentCreateLastInstalledSplitFileIntent != null) {
                    arrayList.add(intentCreateLastInstalledSplitFileIntent);
                }
                SplitLog.i("SplitLoadManager", "Split %s will work in process %s, %s it is %s", splitInfo.getSplitName(), this.currentProcessName, intentCreateLastInstalledSplitFileIntent == null ? "but" : "and", intentCreateLastInstalledSplitFileIntent == null ? "not installed" : "installed");
            } else {
                SplitLog.i("SplitLoadManager", "Split %s do not need work in process %s", splitInfo.getSplitName(), this.currentProcessName);
            }
        }
        return arrayList;
    }

    private Intent createLastInstalledSplitFileIntent(SplitInfo splitInfo) {
        String splitName = splitInfo.getSplitName();
        File splitDir = SplitPathManager.require().getSplitDir(splitInfo);
        File splitMarkFile = SplitPathManager.require().getSplitMarkFile(splitInfo);
        File splitSpecialMarkFile = SplitPathManager.require().getSplitSpecialMarkFile(splitInfo);
        File file = (splitInfo.isBuiltIn() && splitInfo.getUrl().startsWith(SplitConstants.URL_NATIVE)) ? new File(getContext().getApplicationInfo().nativeLibraryDir, System.mapLibraryName(SplitConstants.SPLIT_PREFIX + splitInfo.getSplitName())) : new File(splitDir, a.g(splitName, SplitConstants.DOT_APK));
        if (splitSpecialMarkFile.exists() && !splitMarkFile.exists()) {
            SplitLog.v("SplitLoadManager", "In vivo & oppo, we need to check oat file when split is going to be loaded.", new Object[0]);
            File oatFilePath = OEMCompat.getOatFilePath(file, SplitPathManager.require().getSplitOptDir(splitInfo));
            if (FileUtil.isLegalFile(oatFilePath)) {
                boolean zCheckOatFile = OEMCompat.checkOatFile(oatFilePath);
                SplitLog.v("SplitLoadManager", O.b("Check result of oat file %s is ", zCheckOatFile), oatFilePath.getAbsoluteFile());
                File splitSpecialLockFile = SplitPathManager.require().getSplitSpecialLockFile(splitInfo);
                if (zCheckOatFile) {
                    try {
                        FileUtil.createFileSafelyLock(splitMarkFile, splitSpecialLockFile);
                    } catch (IOException unused) {
                        SplitLog.w("SplitLoadManager", "Failed to create installed mark file " + oatFilePath.exists(), new Object[0]);
                    }
                } else {
                    try {
                        FileUtil.deleteFileSafelyLock(oatFilePath, splitSpecialLockFile);
                    } catch (IOException unused2) {
                        SplitLog.w("SplitLoadManager", "Failed to delete corrupted oat file " + oatFilePath.exists(), new Object[0]);
                    }
                }
            } else {
                SplitLog.v("SplitLoadManager", "Oat file %s is still not exist in vivo & oppo, system continue to use interpreter mode.", oatFilePath.getAbsoluteFile());
            }
        }
        ArrayList<String> arrayList = null;
        if (!splitMarkFile.exists() && !splitSpecialMarkFile.exists()) {
            return null;
        }
        List<String> dependencies = splitInfo.getDependencies();
        if (dependencies != null) {
            SplitLog.i("SplitLoadManager", "Split %s has dependencies %s !", splitName, dependencies);
            for (String str : dependencies) {
                if (!SplitPathManager.require().getSplitMarkFile(SplitInfoManagerService.getInstance().getSplitInfo(getContext(), str)).exists()) {
                    SplitLog.i("SplitLoadManager", "Dependency %s mark file is not existed!", str);
                    return null;
                }
            }
        }
        if (splitInfo.hasDex()) {
            arrayList = new ArrayList<>();
            arrayList.add(file.getAbsolutePath());
            File[] fileArrListFiles = SplitPathManager.require().getSplitCodeCacheDir(splitInfo).listFiles(new FilenameFilter() { // from class: com.iqiyi.android.qigsaw.core.splitload.SplitLoadManagerImpl.2
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str2) {
                    return str2.endsWith(SplitConstants.DOT_ZIP);
                }
            });
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    arrayList.add(file2.getAbsolutePath());
                }
            }
        }
        Intent intent = new Intent();
        intent.putExtra(SplitConstants.KET_NAME, splitName);
        intent.putExtra(SplitConstants.KEY_APK, file.getAbsolutePath());
        if (arrayList != null) {
            intent.putStringArrayListExtra(SplitConstants.KEY_ADDED_DEX, arrayList);
        }
        return intent;
    }

    private void deferredLoadInstalledSplitsIfNeed() {
        if (this.splitLoadMode == 1) {
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.iqiyi.android.qigsaw.core.splitload.SplitLoadManagerImpl.1
                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    SplitLoadManagerImpl.this.loadInstalledSplits();
                    return false;
                }
            });
        } else {
            loadInstalledSplits();
        }
    }

    private Context getBaseContext() {
        Context context = getContext();
        while (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    private String getCompleteProcessName(@Nullable String str) {
        String packageName = getContext().getPackageName();
        return TextUtils.isEmpty(str) ? packageName : str.startsWith(packageName) ? str : a.g(packageName, str);
    }

    private void injectClassLoader(ClassLoader classLoader) {
        try {
            SplitDelegateClassloader.inject(classLoader, getBaseContext());
        } catch (Exception e) {
            SplitLog.printErrStackTrace("SplitLoadManager", e, "Failed to hook PathClassloader", new Object[0]);
        }
    }

    private boolean isInjectPathClassloaderNeeded() {
        return !(getContext().getClassLoader() instanceof SplitDelegateClassloader) && this.qigsawMode;
    }

    private boolean isProcessAllowedToWork() {
        if ((this.workProcesses == null && this.forbiddenWorkProcesses == null) || getContext().getPackageName().equals(this.currentProcessName)) {
            return true;
        }
        String[] strArr = this.forbiddenWorkProcesses;
        if (strArr != null) {
            for (String str : strArr) {
                if (getCompleteProcessName(str).equals(this.currentProcessName)) {
                    return false;
                }
            }
        }
        String[] strArr2 = this.workProcesses;
        if (strArr2 != null) {
            int length = strArr2.length;
            for (int i10 = 0; i10 < length && !getCompleteProcessName(strArr2[i10]).equals(this.currentProcessName); i10++) {
            }
            return true;
        }
        return true;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoadManager
    public Runnable createSplitLoadTask(List<Intent> list, @Nullable OnSplitLoadListener onSplitLoadListener) {
        return this.splitLoadMode == 1 ? new SplitLoadTaskImpl(this, list, onSplitLoadListener) : new SplitLoadTaskImpl2(this, list, onSplitLoadListener);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoadManager
    public void getResources(Resources resources) {
        try {
            SplitCompatResourcesLoader.loadResources(getContext(), resources);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoadManager
    public void injectPathClassloader() {
        if (isInjectPathClassloaderNeeded() && isProcessAllowedToWork()) {
            injectClassLoader(getContext().getClassLoader());
        }
        ClassLoader classLoader = getContext().getClassLoader();
        if (classLoader instanceof SplitDelegateClassloader) {
            ((SplitDelegateClassloader) classLoader).setClassNotFoundInterceptor(new DefaultClassNotFoundInterceptor(getContext(), SplitLoadManagerImpl.class.getClassLoader(), this.splitLoadMode));
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoadManager
    public void loadInstalledSplits() {
        SplitInfoManager splitInfoManagerService = SplitInfoManagerService.getInstance();
        if (splitInfoManagerService == null) {
            SplitLog.w("SplitLoadManager", "Failed to get SplitInfoManager instance, have you invoke Qigsaw#install(...) method?", new Object[0]);
            return;
        }
        Collection<SplitInfo> allSplitInfo = splitInfoManagerService.getAllSplitInfo(getContext());
        if (allSplitInfo == null) {
            SplitLog.w("SplitLoadManager", "Failed to get Split-Info list!", new Object[0]);
            return;
        }
        List<Intent> listCreateInstalledSplitFileIntents = createInstalledSplitFileIntents(allSplitInfo);
        if (listCreateInstalledSplitFileIntents.isEmpty()) {
            SplitLog.w("SplitLoadManager", "There are no installed splits!", new Object[0]);
        } else {
            createSplitLoadTask(listCreateInstalledSplitFileIntents, null).run();
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoadManager
    public void loadInstalledSplitsWhenAppLaunches() {
        if (this.qigsawMode && isProcessAllowedToWork()) {
            deferredLoadInstalledSplitsIfNeed();
        }
    }
}
