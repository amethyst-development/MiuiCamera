package com.iqiyi.android.qigsaw.core.splitload;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.splitload.listener.OnSplitLoadListener;
import java.io.File;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class SplitLoadManager {
    protected static final String TAG = "SplitLoadManager";
    private final Context context;
    final String currentProcessName;
    final int splitLoadMode;
    private final Set<Split> loadedSplits = new HashSet(0);
    private final Set<String> loadedSplitNames = new HashSet(0);
    private final Set<String> loadedSplitApkPaths = new HashSet(0);

    public SplitLoadManager(Context context, String str, int i10) {
        this.context = context;
        this.currentProcessName = str;
        this.splitLoadMode = i10;
    }

    public abstract Runnable createSplitLoadTask(List<Intent> list, @Nullable OnSplitLoadListener onSplitLoadListener);

    public Context getContext() {
        return this.context;
    }

    public Set<String> getLoadedSplitApkPaths() {
        HashSet hashSet;
        synchronized (this) {
            try {
                hashSet = new HashSet(this.loadedSplitApkPaths.size());
                for (String str : this.loadedSplitApkPaths) {
                    File file = new File(str);
                    if (file.exists() && file.isFile()) {
                        hashSet.add(str);
                    } else {
                        SplitLog.w(TAG, "Split has been loaded, but its file %s is not exist!", str);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hashSet;
    }

    public Set<String> getLoadedSplitNames() {
        Set<String> set;
        synchronized (this) {
            set = this.loadedSplitNames;
        }
        return set;
    }

    public final Set<Split> getLoadedSplits() {
        Set<Split> set;
        synchronized (this) {
            set = this.loadedSplits;
        }
        return set;
    }

    public abstract void getResources(Resources resources);

    public abstract void injectPathClassloader();

    public abstract void loadInstalledSplits();

    public abstract void loadInstalledSplitsWhenAppLaunches();

    public final void putSplits(Collection<Split> collection) {
        synchronized (this) {
            try {
                this.loadedSplits.addAll(collection);
                for (Split split : collection) {
                    this.loadedSplitNames.add(split.splitName);
                    this.loadedSplitApkPaths.add(split.splitApkPath);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int splitLoadMode() {
        return this.splitLoadMode;
    }
}
