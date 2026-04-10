package b0;

import A.C0542c0;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public final class S extends f0.N {
    public S(W0 w02) {
        super(null);
        this.mParentDataItem = w02;
        this.f21769a = P0.d.f6466Y;
    }

    @Override // f0.N, f0.M, com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        int i11 = this.f21769a;
        W0.y yVar = W0.y.d;
        return (i11 == 1114275 || i11 == 1114276) ? "60" : "100";
    }

    @Override // f0.M, com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.street_camera_portrait_style_title;
    }

    @Override // f0.N, f0.M, com.android.camera.data.data.c
    public final String getKey(int i10) {
        return C0542c0.k(new StringBuilder(), "_portrait_style_slide", this.f21769a);
    }

    @Override // f0.N, f0.M, com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigPortraitStyleSlide";
    }

    public final boolean j() {
        return !getComponentValue(this.mCurrentMode).equals(getDefaultValue(this.mCurrentMode));
    }
}
