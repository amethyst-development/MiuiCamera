package e0;

import A.W;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.android.camera.data.data.c {
    public final String g() {
        return !this.mParentDataItem.g("pref_camera_referenceline_function_key", false) ? "off" : this.mParentDataItem.l("pref_camera_referenceline_type_key", "");
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return String.valueOf(Boolean.FALSE);
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getItems() not supported"));
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_referenceline_type_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentGlobalReference";
    }

    public final void h(boolean z4) {
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.m("pref_camera_referenceline_function_key", z4);
        aVar.b();
    }

    public final void i(String str) {
        T9.a aVar = this.mParentDataItem;
        aVar.q("pref_camera_referenceline_type_key", str);
        aVar.b();
    }
}
