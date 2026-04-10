package b0;

import A.C0644w3;
import P5.C0996g;
import W9.a;
import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import d6.C2215h;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class O extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11222a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f11223c;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        String str = com.android.camera.data.data.c.VALUE_OFF;
        this.f11223c = com.android.camera.data.data.c.VALUE_OFF;
        boolean z4 = false;
        this.f11222a = false;
        this.b = false;
        if (isSupportMode(i10)) {
            C0996g c0996g = tVar2.f12822c;
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.e;
            this.f11222a = c0996g.B0(j10.b());
            if (c0996g.B0(j10.b())) {
                Integer numJ = c0996g.J();
                if (i10 == 163) {
                    if ((numJ.intValue() & 1) == 1) {
                        z4 = true;
                    }
                } else if (i10 != 171) {
                    if (i10 != 173) {
                        if (i10 == 228) {
                        }
                    } else if (((numJ.intValue() >> 4) & 1) == 1) {
                    }
                } else if (((numJ.intValue() >> 2) & 1) == 1) {
                }
            }
            this.b = z4;
            if (c0996g.B0(j10.b())) {
                Integer numJ2 = c0996g.J();
                if (i10 == 163) {
                    if (((numJ2.intValue() >> 1) & 1) == 1) {
                        str = com.android.camera.data.data.c.VALUE_ON;
                    }
                } else if (i10 != 171) {
                    if (i10 != 173) {
                        if (i10 == 228) {
                        }
                    } else if (((numJ2.intValue() >> 5) & 1) == 1) {
                    }
                } else if (((numJ2.intValue() >> 3) & 1) == 1) {
                }
            }
            this.f11223c = str;
        }
    }

    public final void g(a.InterfaceC0129a interfaceC0129a) {
        if (this.f11223c.equals(com.android.camera.data.data.c.VALUE_ON)) {
            return;
        }
        String key = getKey(this.mCurrentMode);
        if (isSwitchOn(this.mCurrentMode)) {
            ((T9.a) interfaceC0129a).r(key);
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            String key4ExternalScreen = com.android.camera.data.data.c.getKey4ExternalScreen(key);
            if (isSwitchOn(this.mCurrentMode)) {
                ((T9.a) interfaceC0129a).r(key4ExternalScreen);
            }
        }
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return this.f11223c;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.config_name_portrait_repair;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        throw new UnsupportedOperationException("ComponentConfigPortraitRepair#getItems() not supported");
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        String strI = C0644w3.i("pref_portrait_repair_enabled_key_", i10);
        return com.android.camera.data.data.h.o0() ? com.android.camera.data.data.c.getKey4ExternalScreen(strI) : strI;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigPortraitRepair";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 163 || i10 == 171 || i10 == 173 || i10 == 228;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (this.f11222a) {
            return getComponentValue(i10).equals(com.android.camera.data.data.c.VALUE_ON);
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final void toSwitch(int i10, boolean z4) {
        setComponentValue(i10, z4 ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
    }
}
