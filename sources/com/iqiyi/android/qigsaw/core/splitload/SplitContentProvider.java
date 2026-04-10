package com.iqiyi.android.qigsaw.core.splitload;

import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.extension.ContentProviderProxy;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class SplitContentProvider extends ContentProviderProxy {
    @Override // com.iqiyi.android.qigsaw.core.extension.ContentProviderProxy
    public boolean checkRealContentProviderInstallStatus(String str) {
        if (getRealContentProvider() != null) {
            return true;
        }
        if (!SplitLoadManagerService.hasInstance()) {
            return false;
        }
        SplitLoadManagerService.getInstance().loadInstalledSplits();
        return getRealContentProvider() != null;
    }
}
