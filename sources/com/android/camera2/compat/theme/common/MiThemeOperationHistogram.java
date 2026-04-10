package com.android.camera2.compat.theme.common;

import com.android.camera.ui.HistogramView;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/android/camera2/compat/theme/common/MiThemeOperationHistogram;", "Lcom/android/camera2/compat/theme/common/MiThemeOperationHistogramInterface;", "<init>", "()V", "initThemeCompat", "", al.f19795ah, "Lcom/android/camera/ui/HistogramView;", "needDrawBorder", "", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MiThemeOperationHistogram implements MiThemeOperationHistogramInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationHistogramInterface
    public void initThemeCompat(HistogramView view) {
        l.f(view, "view");
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationHistogramInterface
    public boolean needDrawBorder() {
        return true;
    }
}
