package b0;

import A.C0644w3;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.mlkit.common.MlKitException;
import java.util.List;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class E extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11200a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        this.f11200a = tVar2.b;
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return !isSupportMode(i10) ? com.android.camera.data.data.c.VALUE_OFF : super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_gradienter_title;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        throw new UnsupportedOperationException("ComponentConfigGradienter#getItems() not supported");
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        switch (i10) {
            case 161:
            case 162:
            case 163:
            case 164:
            case 167:
            case 169:
            case 171:
            case 172:
            case 173:
            case 175:
            case 179:
            case 180:
            case 183:
            case 184:
            case 186:
            case 187:
            case 188:
            case 190:
            case 191:
            case 203:
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
            case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
            case 208:
            case 209:
            case 211:
            case 212:
            case 214:
            case 217:
            case 219:
            case 220:
            case 225:
            case 227:
            case 229:
                return "pref_camera_gradienter_key";
            case 226:
                return C0644w3.i("pref_camera_gradienter_key_", i10);
            default:
                return "pref_camera_gradienter_key_unsupported";
        }
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigGradienter";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        boolean z4 = C3593b.f29847h;
        return (!C3593b.C0436b.f29857a.e.A3() || this.f11200a == 1 || C3290b.Z() || getKey(i10).endsWith("unsupported")) ? false : true;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void setComponentValue(int i10, String str) {
        if (this.f11200a == 1 || getKey(i10).endsWith("unsupported")) {
            return;
        }
        super.setComponentValue(i10, str);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void toSwitch(int i10, boolean z4) {
        setComponentValue(i10, z4 ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
    }
}
