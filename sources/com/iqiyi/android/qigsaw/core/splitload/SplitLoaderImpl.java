package com.iqiyi.android.qigsaw.core.splitload;

import android.content.Context;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class SplitLoaderImpl extends SplitLoader {
    public SplitLoaderImpl(Context context) {
        super(context);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitload.SplitLoader
    public SplitDexClassLoader loadCode(String str, @Nullable List<String> list, File file, @Nullable File file2, @Nullable List<String> list2) throws SplitLoadException {
        try {
            return SplitDexClassLoader.create(str, list, file, file2, list2);
        } catch (Throwable th2) {
            throw new SplitLoadException(-27, th2);
        }
    }
}
