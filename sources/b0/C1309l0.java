package b0;

import A.C0644w3;
import P5.C0998h;
import java.util.ArrayList;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: renamed from: b0.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1309l0 extends f0.q0 {
    public C1309l0(W0 w02) {
        super(null);
        this.mParentDataItem = w02;
        this.mItems = new ArrayList();
    }

    @Override // f0.q0
    public final void g(int i10) {
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.r(getKey(i10));
        aVar.b();
    }

    @Override // f0.q0, com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (i10 != 171) {
            return (i10 == 225 || i10 == 229) ? "pref_camera_zoom_running_key_225" : super.getKey(i10);
        }
        if (!C3294f.t() && !C3294f.w()) {
            return C0644w3.i("pref_camera_zoom_running_key_", i10);
        }
        return com.android.camera.data.data.c.getKey4ExternalScreen("pref_camera_zoom_running_key_" + i10);
    }

    @Override // f0.q0, com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigZoom";
    }

    public final boolean l(String str) {
        return this.mParentDataItem.e(str);
    }

    @Override // com.android.camera.data.data.c
    public final void setComponentValue(int i10, String str) {
        if (i10 != 225 && i10 != 229) {
            super.setComponentValue(i10, str);
            return;
        }
        if (Z.a.i().g("pref_street_viewfinder_animation", false)) {
            return;
        }
        float f10 = Float.parseFloat(str);
        if (C0998h.K2() && com.android.camera.data.data.j.v()) {
            C3593b.C0436b.f29857a.b();
            throw null;
        }
        if (!C0998h.K2() && f10 > 2.0f) {
            f10 = Float.parseFloat(getDefaultValue(225));
        }
        super.setComponentValue(225, String.valueOf(f10));
    }
}
