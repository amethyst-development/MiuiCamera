package com.android.camera2.compat.theme.common;

import android.content.Context;
import com.android.camera.ui.C1572c0;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/android/camera2/compat/theme/common/MiThemeOperationPreviewInterface;", "", "getRadius", "", "context", "Landroid/content/Context;", "getBorder", "getColor", "", "updatePreviewIndicatorView", "", al.f19795ah, "Lcom/android/camera/ui/PreviewIndicatorView;", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MiThemeOperationPreviewInterface {
    float getBorder();

    int getColor();

    float getRadius(Context context);

    void updatePreviewIndicatorView(Context context, C1572c0 c1572c0);
}
