package com.iqiyi.android.qigsaw.core.splitinstall.remote;

import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitPathManager;
import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class SplitDeleteRedundantVersionTask implements Runnable {
    private static final int MAX_SPLIT_CACHE_SIZE = 1;
    private static final String TAG = "SplitDeleteRedundantVersionTask";
    private final Collection<SplitInfo> allSplits;

    public SplitDeleteRedundantVersionTask(Collection<SplitInfo> collection) {
        this.allSplits = collection;
    }

    private void deleteRedundantSplitVersionDirs(final File file, File file2, final File file3) {
        final String name = file2.getName();
        File[] fileArrListFiles = file2.listFiles(new FileFilter() { // from class: com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitDeleteRedundantVersionTask.1
            @Override // java.io.FileFilter
            public boolean accept(File file4) {
                if (!file4.isDirectory() || file4.equals(file)) {
                    return false;
                }
                SplitLog.i(SplitDeleteRedundantVersionTask.TAG, "Split %s version %s has been installed!", name, file4.getName());
                return file3.exists();
            }
        });
        if (fileArrListFiles != null) {
            if (fileArrListFiles.length > 1) {
                Arrays.sort(fileArrListFiles, new Comparator<File>() { // from class: com.iqiyi.android.qigsaw.core.splitinstall.remote.SplitDeleteRedundantVersionTask.2
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                    /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
                    @Override // java.util.Comparator
                    public int compare(File file4, File file5) {
                        if (file4.lastModified() < file5.lastModified()) {
                            return 1;
                        }
                        return file4.lastModified() == file5.lastModified() ? 0 : -1;
                    }
                });
                for (int i10 = 1; i10 < fileArrListFiles.length; i10++) {
                    SplitLog.i(TAG, "Split %s version %s is redundant, so we try to delete it", name, fileArrListFiles[i10].getName());
                    FileUtil.deleteDir(fileArrListFiles[i10]);
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        Collection<SplitInfo> collection = this.allSplits;
        if (collection != null) {
            for (SplitInfo splitInfo : collection) {
                deleteRedundantSplitVersionDirs(SplitPathManager.require().getSplitDir(splitInfo), SplitPathManager.require().getSplitRootDir(splitInfo), SplitPathManager.require().getSplitMarkFile(splitInfo));
            }
        }
    }
}
