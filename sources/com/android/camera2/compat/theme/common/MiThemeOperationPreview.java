package com.android.camera2.compat.theme.common;

import android.content.Context;
import com.android.camera.ui.C1572c0;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/android/camera2/compat/theme/common/MiThemeOperationPreview;", "Lcom/android/camera2/compat/theme/common/MiThemeOperationPreviewInterface;", "<init>", "()V", "getRadius", "", "context", "Landroid/content/Context;", "getBorder", "getColor", "", "updatePreviewIndicatorView", "", al.f19795ah, "Lcom/android/camera/ui/PreviewIndicatorView;", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MiThemeOperationPreview implements MiThemeOperationPreviewInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPreviewInterface
    public float getBorder() {
        return 0.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPreviewInterface
    public int getColor() {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPreviewInterface
    public float getRadius(Context context) {
        return 0.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPreviewInterface
    public void updatePreviewIndicatorView(Context context, C1572c0 view) {
        l.f(view, "view");
        view.f16849h = getRadius(context);
    }
}
