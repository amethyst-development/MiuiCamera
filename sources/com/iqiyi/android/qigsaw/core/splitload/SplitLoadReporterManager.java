package com.iqiyi.android.qigsaw.core.splitload;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.splitreport.SplitLoadReporter;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SplitLoadReporterManager {
    private static final AtomicReference<SplitLoadReporter> sLoadReporterRef = new AtomicReference<>();

    @Nullable
    public static SplitLoadReporter getLoadReporter() {
        return sLoadReporterRef.get();
    }

    public static void install(@NonNull SplitLoadReporter splitLoadReporter) {
        AtomicReference<SplitLoadReporter> atomicReference = sLoadReporterRef;
        while (!atomicReference.compareAndSet(null, splitLoadReporter) && atomicReference.get() == null) {
        }
    }
}
