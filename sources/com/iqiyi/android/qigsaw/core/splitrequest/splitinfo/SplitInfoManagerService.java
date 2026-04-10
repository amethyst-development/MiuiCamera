package com.iqiyi.android.qigsaw.core.splitrequest.splitinfo;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SplitInfoManagerService {
    private static final AtomicReference<SplitInfoManager> sReference = new AtomicReference<>();

    private static SplitInfoManagerImpl createSplitInfoManager(Context context, boolean z4) {
        SplitInfoVersionManager splitInfoVersionManagerCreateSplitInfoVersionManager = SplitInfoVersionManagerImpl.createSplitInfoVersionManager(context, z4);
        SplitInfoManagerImpl splitInfoManagerImpl = new SplitInfoManagerImpl();
        splitInfoManagerImpl.attach(splitInfoVersionManagerCreateSplitInfoVersionManager);
        return splitInfoManagerImpl;
    }

    @Nullable
    public static SplitInfoManager getInstance() {
        return sReference.get();
    }

    public static void install(Context context, boolean z4) {
        AtomicReference<SplitInfoManager> atomicReference = sReference;
        SplitInfoManagerImpl splitInfoManagerImplCreateSplitInfoManager = createSplitInfoManager(context, z4);
        while (!atomicReference.compareAndSet(null, splitInfoManagerImplCreateSplitInfoManager) && atomicReference.get() == null) {
        }
    }
}
