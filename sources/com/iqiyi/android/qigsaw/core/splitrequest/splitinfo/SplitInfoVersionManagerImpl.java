package com.iqiyi.android.qigsaw.core.splitrequest.splitinfo;

import A.N2;
import A.Q;
import Mf.f;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.ProcessUtil;
import com.iqiyi.android.qigsaw.core.common.SplitBaseInfoProvider;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.splitreport.SplitUpdateReporter;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class SplitInfoVersionManagerImpl implements SplitInfoVersionManager {
    private static final String TAG = "SplitInfoVersionManager";
    private String currentVersion;
    private String defaultVersion;
    private boolean isMainProcess;
    private File rootDir;

    private SplitInfoVersionManagerImpl(Context context, boolean z4, String str, String str2) {
        this.defaultVersion = str;
        this.isMainProcess = z4;
        this.rootDir = new File(new File(context.getDir(SplitConstants.QIGSAW, 0), str2), SplitInfoVersionManager.SPLIT_ROOT_DIR_NAME);
        processVersionData(context);
        reportNewSplitInfoVersionLoaded();
    }

    public static SplitInfoVersionManager createSplitInfoVersionManager(Context context, boolean z4) {
        return new SplitInfoVersionManagerImpl(context, z4, SplitBaseInfoProvider.getDefaultSplitInfoVersion(), SplitBaseInfoProvider.getQigsawId());
    }

    private void processVersionData(Context context) {
        SplitInfoVersionData versionData = readVersionData();
        if (versionData == null) {
            SplitLog.i(TAG, "No new split info version, just use default version.", new Object[0]);
            this.currentVersion = this.defaultVersion;
            return;
        }
        String str = versionData.oldVersion;
        String str2 = versionData.newVersion;
        if (str.equals(str2)) {
            SplitLog.i(TAG, "Splits have been updated, so we use new split info version %s.", str2);
            this.currentVersion = str2;
        } else {
            if (!this.isMainProcess) {
                this.currentVersion = str;
                return;
            }
            if (!updateVersionData(new SplitInfoVersionData(str2, str2))) {
                this.currentVersion = str;
                SplitLog.w(TAG, N2.g("Failed to update new split info version: ", str2), new Object[0]);
            } else {
                this.currentVersion = str2;
                ProcessUtil.killAllOtherProcess(context);
                SplitLog.i(TAG, "Splits have been updated, start to kill other processes!", new Object[0]);
            }
        }
    }

    private SplitInfoVersionData readVersionData() {
        try {
            SplitInfoVersionDataStorageImpl splitInfoVersionDataStorageImpl = new SplitInfoVersionDataStorageImpl(this.rootDir);
            SplitInfoVersionData versionData = splitInfoVersionDataStorageImpl.readVersionData();
            FileUtil.closeQuietly(splitInfoVersionDataStorageImpl);
            return versionData;
        } catch (IOException unused) {
            return null;
        }
    }

    private void reportNewSplitInfoVersionLoaded() {
        SplitUpdateReporter updateReporter;
        if (!this.isMainProcess || TextUtils.equals(this.currentVersion, this.defaultVersion) || (updateReporter = SplitUpdateReporterManager.getUpdateReporter()) == null) {
            return;
        }
        updateReporter.onNewSplitInfoVersionLoaded(this.currentVersion);
    }

    private boolean updateVersionData(SplitInfoVersionData splitInfoVersionData) {
        try {
            SplitInfoVersionDataStorageImpl splitInfoVersionDataStorageImpl = new SplitInfoVersionDataStorageImpl(this.rootDir);
            boolean zUpdateVersionData = splitInfoVersionDataStorageImpl.updateVersionData(splitInfoVersionData);
            FileUtil.closeQuietly(splitInfoVersionDataStorageImpl);
            return zUpdateVersionData;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoVersionManager
    @NonNull
    public String getCurrentVersion() {
        return this.currentVersion;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoVersionManager
    @NonNull
    public String getDefaultVersion() {
        return this.defaultVersion;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoVersionManager
    public File getRootDir() {
        return this.rootDir;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfoVersionManager
    public boolean updateVersion(Context context, String str, File file) {
        boolean z4;
        boolean z7;
        if (!this.rootDir.exists() && !this.rootDir.mkdirs()) {
            SplitLog.w(TAG, "Failed to make dir for split info file!", new Object[0]);
            return false;
        }
        try {
            FileUtil.copyFile(file, new File(this.rootDir, Q.e(SplitConstants.QIGSAW_PREFIX, str, SplitConstants.DOT_JSON)));
            if (updateVersionData(new SplitInfoVersionData(this.currentVersion, str))) {
                SplitLog.i(TAG, "Success to update split info version, current version %s, new version %s", this.currentVersion, str);
                z7 = true;
            } else {
                z7 = false;
            }
        } catch (IOException e) {
            e = e;
            z4 = false;
        }
        try {
            if (!file.exists() || file.delete()) {
                return z7;
            }
            SplitLog.w(TAG, "Failed to delete temp split info file: " + file.getAbsolutePath(), new Object[0]);
            return z7;
        } catch (IOException e2) {
            z4 = z7;
            e = e2;
            SplitLog.printErrStackTrace(TAG, e, f.e(file, new StringBuilder("Failed to rename file : ")), new Object[0]);
            return z4;
        }
    }
}
