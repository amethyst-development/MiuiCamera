package com.iqiyi.android.qigsaw.core.splitinstall;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.splitreport.SplitUninstallReporter;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SplitUninstallReporterManager {
    private static final AtomicReference<SplitUninstallReporter> sUninstallReporterRef = new AtomicReference<>();

    @Nullable
    public static SplitUninstallReporter getUninstallReporter() {
        return sUninstallReporterRef.get();
    }

    public static void install(@NonNull SplitUninstallReporter splitUninstallReporter) {
        AtomicReference<SplitUninstallReporter> atomicReference = sUninstallReporterRef;
        while (!atomicReference.compareAndSet(null, splitUninstallReporter) && atomicReference.get() == null) {
        }
    }
}
