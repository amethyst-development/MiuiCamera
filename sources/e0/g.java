package e0;

import A.W;
import androidx.annotation.NonNull;
import com.android.camera.module.L;
import java.util.List;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class g extends com.android.camera.data.data.c {
    public static String g(String str) {
        if (!C3294f.t()) {
            return str;
        }
        return com.android.camera.data.data.c.getKey4ExternalScreen(str) + "_default";
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return C3294f.t() ? com.xiaomi.onetrack.util.a.f20365i : String.valueOf(Boolean.FALSE);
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
        return g("pref_suspend_shutter_button");
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentGlobalSuspendShutter";
    }

    public final int h() {
        return this.mParentDataItem.i(g("suspend_shutter_back"), C3294f.t() ? 2 : 1);
    }

    public final String i() {
        return this.mParentDataItem.l(g("key_camera_smart_shutter_position"), C3294f.t() ? "0.021109272x0.81429595" : "");
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return L.a(i10);
    }

    public final boolean j(int i10) {
        if (!L.a(i10) || C3294f.w()) {
            return false;
        }
        return this.mParentDataItem.g(g("pref_suspend_shutter_button"), C3294f.t());
    }

    public final void k(int i10) {
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.o(i10, "suspend_shutter_back");
        aVar.b();
    }

    public final void l(String str) {
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.q(g("key_camera_smart_shutter_position"), str);
        aVar.b();
    }
}
