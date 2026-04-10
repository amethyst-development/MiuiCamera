package com.iqiyi.android.qigsaw.core.splitrequest.splitinfo;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.iqiyi.android.qigsaw.core.splitreport.SplitUpdateReporter;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SplitUpdateReporterManager {
    private static final AtomicReference<SplitUpdateReporter> sUpdateReporterRef = new AtomicReference<>();

    @Nullable
    public static SplitUpdateReporter getUpdateReporter() {
        return sUpdateReporterRef.get();
    }

    public static void install(@NonNull SplitUpdateReporter splitUpdateReporter) {
        AtomicReference<SplitUpdateReporter> atomicReference = sUpdateReporterRef;
        while (!atomicReference.compareAndSet(null, splitUpdateReporter) && atomicReference.get() == null) {
        }
    }
}
