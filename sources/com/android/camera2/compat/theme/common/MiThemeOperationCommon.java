package com.android.camera2.compat.theme.common;

import com.android.camera.R;
import kotlin.Metadata;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\u000f\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/android/camera2/compat/theme/common/MiThemeOperationCommon;", "Lcom/android/camera2/compat/theme/common/MiThemeOperationCommonInterface;", "<init>", "()V", "supportCustomThemeColor", "", "supportThemeOxanium", "getCustomFont", "", "supportHandleRing", "getZoomGuideAnim", "", "()Ljava/lang/Integer;", "getBarEditorGuideAnim", "getMoonGuideAnim", "getPixelGuideAnim", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MiThemeOperationCommon implements MiThemeOperationCommonInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationCommonInterface
    public int getBarEditorGuideAnim() {
        return R.raw.guide_topbar_editor_anim;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationCommonInterface
    public String getCustomFont() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationCommonInterface
    public int getMoonGuideAnim() {
        return R.raw.guide_capture_merge_moon_anim;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationCommonInterface
    public int getPixelGuideAnim() {
        return R.raw.guide_capture_merge_pixel_anim;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationCommonInterface
    public Integer getZoomGuideAnim() {
        return null;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationCommonInterface
    public boolean supportCustomThemeColor() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationCommonInterface
    public boolean supportHandleRing() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationCommonInterface
    public boolean supportThemeOxanium() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.v1();
    }
}
