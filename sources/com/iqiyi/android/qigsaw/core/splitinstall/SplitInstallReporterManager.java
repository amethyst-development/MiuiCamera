package com.iqiyi.android.qigsaw.core.splitinstall;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.splitreport.SplitInstallReporter;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SplitInstallReporterManager {
    private static final AtomicReference<SplitInstallReporter> sInstallReporterRef = new AtomicReference<>();

    @Nullable
    public static SplitInstallReporter getInstallReporter() {
        return sInstallReporterRef.get();
    }

    public static void install(@NonNull SplitInstallReporter splitInstallReporter) {
        AtomicReference<SplitInstallReporter> atomicReference = sInstallReporterRef;
        while (!atomicReference.compareAndSet(null, splitInstallReporter) && atomicReference.get() == null) {
        }
    }
}
