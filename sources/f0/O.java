package f0;

import A.C0644w3;
import androidx.annotation.NonNull;
import com.android.camera.data.data.compat.ComponentThemeCompat;
import com.android.camera.data.data.compat.common.IComponentThemeFlare;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O extends com.android.camera.data.data.c {
    public final void g(int i10, boolean z4) {
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.m("pref_cinematic_asd_key_" + i10, z4);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return i10 == 227 ? SessionDescription.SUPPORTED_SDP_VERSION : "-1";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.module_name_cinematic;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            IComponentThemeFlare componentThemeFlare = ComponentThemeCompat.getImpl().getComponentThemeFlare();
            e0.q qVarF = Z.a.f();
            this.mItems = componentThemeFlare.initItems(qVarF.B(qVarF.f21573r));
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return C0644w3.i("pref_cinematic_mode_key_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningFlare";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return !getComponentValue(i10).equals("-1");
    }
}
