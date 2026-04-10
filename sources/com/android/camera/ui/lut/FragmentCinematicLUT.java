package com.android.camera.ui.lut;

import P9.B;
import androidx.annotation.NonNull;
import b0.AbstractC1286a;
import b0.C1306k;
import com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment;
import e0.q;
import f0.C2317t;
import g0.C2619b;
import java.lang.reflect.GenericDeclaration;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentCinematicLUT extends BaseVideoFilterFragment {
    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final AbstractC1286a getComponentConfigFilter() {
        T9.b bVarI;
        GenericDeclaration genericDeclaration;
        if (C1306k.b.contains(Integer.valueOf(this.mCurrentMode))) {
            bVarI = Z.a.a();
            genericDeclaration = C1306k.class;
        } else {
            bVarI = Z.a.i();
            genericDeclaration = C2317t.class;
        }
        return (AbstractC1286a) bVarI.v(genericDeclaration);
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment
    public final int getFilterCategory() {
        return 18;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final String getFilterValue() {
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        this.mCurrentMode = iB;
        boolean zContains = C1306k.b.contains(Integer.valueOf(iB));
        String componentValue = this.mComponentFilter.getComponentValue(this.mCurrentMode);
        this.mDataItemConfig = Z.a.a();
        this.mDataItemRunning = Z.a.i();
        if ((Integer.valueOf(componentValue).intValue() >> 8) != 7) {
            return componentValue;
        }
        String strZ = C2619b.z(this.mCurrentMode);
        String strValueOf = String.valueOf(B.d(18, 0));
        return zContains ? this.mDataItemConfig.l(strZ, strValueOf) : this.mDataItemRunning.l(strZ, strValueOf);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentCinematicLUT";
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment
    public final int getMuxerFilterCategory() {
        return 7;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseFilterFragment
    public final boolean isCinematicLUTs() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.custom.mm.filter.BaseVideoFilterFragment
    public final boolean isNeedPersistent() {
        return C1306k.b.contains(Integer.valueOf(this.mCurrentMode));
    }
}
