package com.iqiyi.android.qigsaw.core.splitload;

import android.content.Context;
import androidx.annotation.Nullable;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class SplitLoader {
    final Context context;

    public SplitLoader(Context context) {
        this.context = context;
    }

    public SplitDexClassLoader loadCode(String str, @Nullable List<String> list, File file, @Nullable File file2, @Nullable List<String> list2) throws SplitLoadException {
        return null;
    }

    public void loadCode2(@Nullable List<String> list, File file, @Nullable File file2) throws SplitLoadException {
    }

    public final void loadResources(String str) throws SplitLoadException {
        try {
            Context context = this.context;
            SplitCompatResourcesLoader.loadResources(context, context.getResources(), str);
        } catch (Throwable th2) {
            throw new SplitLoadException(-21, th2);
        }
    }
}
