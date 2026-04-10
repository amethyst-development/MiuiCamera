package com.iqiyi.android.qigsaw.core.splitload;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iqiyi.android.qigsaw.core.splitload.listener.OnSplitLoadListener;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class SplitLoadTaskImpl extends SplitLoadTask {
    public SplitLoadTaskImpl(@NonNull SplitLoadManager splitLoadManager, @NonNull List<Intent> list, @Nullable OnSplitLoadListener onSplitLoadListener) {
        super(splitLoadManager, list, onSplitLoadListener);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoadTask
    public SplitLoader createSplitLoader() {
        return new SplitLoaderImpl(this.appContext);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoadTask
    public ClassLoader loadCode(SplitLoader splitLoader, String str, List<String> list, File file, File file2, List<String> list2) throws SplitLoadException {
        SplitDexClassLoader classLoader = SplitApplicationLoaders.getInstance().getClassLoader(str);
        if (classLoader != null) {
            return classLoader;
        }
        SplitDexClassLoader splitDexClassLoaderLoadCode = splitLoader.loadCode(str, list, file, file2, list2);
        SplitApplicationLoaders.getInstance().addClassLoader(splitDexClassLoaderLoadCode);
        return splitDexClassLoaderLoadCode;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoadTask
    public void onSplitActivateFailed(ClassLoader classLoader) {
        if (classLoader instanceof SplitDexClassLoader) {
            SplitApplicationLoaders.getInstance().removeClassLoader((SplitDexClassLoader) classLoader);
        }
    }
}
