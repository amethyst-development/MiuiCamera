package com.android.camera.fragment.beauty;

import android.text.TextUtils;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import f0.C2304f;

/* JADX INFO: loaded from: classes2.dex */
public class AmbientLightingFragment extends TemplateMakeupsFragment implements InterfaceC1498q {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f13530m;

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final String G3() {
        return "15";
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final boolean L2() {
        if (TextUtils.isEmpty(this.f13530m)) {
            return false;
        }
        return !this.f13530m.equals("pref_ambient_lighting_none");
    }

    @Override // com.android.camera.fragment.beauty.TemplateMakeupsFragment
    public final String Yf() {
        return com.android.camera.data.data.v.b(com.android.camera.module.L.f15593a);
    }

    @Override // com.android.camera.fragment.beauty.TemplateMakeupsFragment
    public final String ah() {
        return "15";
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final void v4(int i10, boolean z4) {
        if (this.f13530m == null) {
            this.f13530m = com.android.camera.data.data.v.b(com.android.camera.module.L.f15593a);
        }
        if (this.f13530m == "pref_ambient_lighting_none") {
            return;
        }
        this.f13530m = "pref_ambient_lighting_none";
        TemplateMakeupsAdapter templateMakeupsAdapter = this.b;
        if (templateMakeupsAdapter != null) {
            this.e = 0;
            templateMakeupsAdapter.setSelectedIndex(0);
            notifyItemChanged(this.e, 0);
        }
        String str = this.f13530m;
        ((C2304f) Z.a.i().v(C2304f.class)).setComponentValue(com.android.camera.module.L.f15593a, str);
        F.a(true);
    }

    @Override // com.android.camera.fragment.beauty.InterfaceC1498q
    public final String[] x2() {
        return new String[]{"FrontMakeupsCapture", "7"};
    }

    @Override // com.android.camera.fragment.beauty.TemplateMakeupsFragment
    public final BaseImageTextAdapter.a zh() {
        return new L2.k(this, 6);
    }
}
