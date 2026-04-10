package com.iqiyi.android.qigsaw.core.splitload;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iqiyi.android.qigsaw.core.splitload.listener.OnSplitLoadListener;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class SplitLoadTaskImpl2 extends SplitLoadTask {
    public SplitLoadTaskImpl2(@NonNull SplitLoadManager splitLoadManager, @NonNull List<Intent> list, @Nullable OnSplitLoadListener onSplitLoadListener) {
        super(splitLoadManager, list, onSplitLoadListener);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoadTask
    public SplitLoader createSplitLoader() {
        return new SplitLoaderImpl2(this.appContext);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoadTask
    public ClassLoader loadCode(SplitLoader splitLoader, String str, List<String> list, File file, File file2, List<String> list2) throws SplitLoadException {
        splitLoader.loadCode2(list, file, file2);
        return SplitLoadTask.class.getClassLoader();
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoadTask
    public void onSplitActivateFailed(ClassLoader classLoader) {
        try {
            SplitCompatDexLoader.unLoad(classLoader);
        } catch (Throwable unused) {
        }
    }
}
