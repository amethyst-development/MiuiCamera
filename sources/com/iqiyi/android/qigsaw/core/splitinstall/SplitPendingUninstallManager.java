package com.iqiyi.android.qigsaw.core.splitinstall;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitPathManager;
import com.xiaomi.onetrack.util.ab;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class SplitPendingUninstallManager {
    private static final String PENDING_UNINSTALL_SPLITS = "pendingUninstallSplits";
    private static final String TAG = "PendingUninstallSplitsManager";
    private static final String VERSION_DATA_NAME = "uninstallsplits.info";
    private static final Object sLock = new Object();
    private final File pendingUninstallSplitsFile = new File(SplitPathManager.require().getUninstallSplitsDir(), VERSION_DATA_NAME);

    private List<String> readPendingUninstallSplitsInternal(File file) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th2;
        ArrayList arrayList;
        IOException e;
        ArrayList arrayList2 = null;
        int i10 = 0;
        boolean z4 = false;
        while (i10 < 3 && !z4) {
            i10++;
            Properties properties = new Properties();
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        properties.load(fileInputStream);
                        String property = properties.getProperty(PENDING_UNINSTALL_SPLITS);
                        if (property != null) {
                            String[] strArrSplit = property.split(ab.b);
                            arrayList = new ArrayList();
                            try {
                                Collections.addAll(arrayList, strArrSplit);
                                arrayList2 = arrayList;
                            } catch (IOException e2) {
                                e = e2;
                                SplitLog.w(TAG, "read property failed, e:" + e, new Object[0]);
                                FileUtil.closeQuietly(fileInputStream);
                                arrayList2 = arrayList;
                            }
                        }
                        FileUtil.closeQuietly(fileInputStream);
                        z4 = true;
                    } catch (Throwable th3) {
                        th2 = th3;
                        FileUtil.closeQuietly(fileInputStream);
                        throw th2;
                    }
                } catch (IOException e4) {
                    e = e4;
                    arrayList = arrayList2;
                    e = e;
                    SplitLog.w(TAG, "read property failed, e:" + e, new Object[0]);
                    FileUtil.closeQuietly(fileInputStream);
                    arrayList2 = arrayList;
                }
            } catch (IOException e7) {
                e = e7;
                fileInputStream = null;
            } catch (Throwable th4) {
                fileInputStream = null;
                th2 = th4;
            }
        }
        return arrayList2;
    }

    private boolean recordPendingUninstallSplitsInternal(File file, List<String> list) throws Throwable {
        FileOutputStream fileOutputStream;
        List<String> pendingUninstallSplits;
        if (file == null || list == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList(list);
        SplitLog.i(TAG, "recordSplitUninstallInfo file path:" + file.getAbsolutePath() + " , uninstalls splits: " + arrayList.toString(), new Object[0]);
        if (file.exists() && (pendingUninstallSplits = readPendingUninstallSplits()) != null) {
            if (pendingUninstallSplits.containsAll(arrayList)) {
                SplitLog.i(TAG, "Splits %s have been marked to uninstall!", arrayList.toString());
                return true;
            }
            arrayList.addAll(pendingUninstallSplits);
            HashSet hashSet = new HashSet(arrayList);
            arrayList.clear();
            arrayList.addAll(hashSet);
            SplitLog.i(TAG, "Splits which need to be uninstalled have been updated, new pending uninstall splits: " + arrayList.toString(), new Object[0]);
        }
        int i10 = 0;
        boolean z4 = false;
        while (i10 < 3 && !z4) {
            i10++;
            Properties properties = new Properties();
            properties.put(PENDING_UNINSTALL_SPLITS, TextUtils.join(ab.b, arrayList));
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    file.setReadOnly();
                    fileOutputStream = new FileOutputStream(file, false);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                properties.store(fileOutputStream, "splits need to be uninstalled: " + arrayList.toString());
                FileUtil.closeQuietly(fileOutputStream);
            } catch (Exception e2) {
                e = e2;
                fileOutputStream2 = fileOutputStream;
                SplitLog.w(TAG, "write property failed, e:" + e, new Object[0]);
                FileUtil.closeQuietly(fileOutputStream2);
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                FileUtil.closeQuietly(fileOutputStream2);
                throw th;
            }
            List<String> pendingUninstallSplits2 = readPendingUninstallSplits();
            z4 = pendingUninstallSplits2 != null && pendingUninstallSplits2.containsAll(arrayList);
            if (!z4) {
                file.delete();
            }
        }
        return z4;
    }

    public boolean deletePendingUninstallSplitsRecord() {
        synchronized (sLock) {
            try {
                if (!this.pendingUninstallSplitsFile.exists()) {
                    return true;
                }
                return FileUtil.deleteFileSafely(this.pendingUninstallSplitsFile);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public List<String> readPendingUninstallSplits() {
        synchronized (sLock) {
            try {
                if (!this.pendingUninstallSplitsFile.exists()) {
                    return null;
                }
                return readPendingUninstallSplitsInternal(this.pendingUninstallSplitsFile);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean recordPendingUninstallSplits(@NonNull List<String> list) {
        boolean zRecordPendingUninstallSplitsInternal;
        synchronized (sLock) {
            zRecordPendingUninstallSplitsInternal = recordPendingUninstallSplitsInternal(this.pendingUninstallSplitsFile, list);
        }
        return zRecordPendingUninstallSplitsInternal;
    }
}
