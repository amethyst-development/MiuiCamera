package e0;

import A.W;
import androidx.annotation.NonNull;
import com.google.mlkit.common.MlKitException;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class c extends com.android.camera.data.data.c {
    public final boolean g(int i10) {
        String str;
        String str2 = "";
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
            case 226:
            case 227:
            case 229:
                str = "pref_camera_gradienter_key";
                break;
            default:
                str = "";
                break;
        }
        if (str.equals("pref_camera_gradienter_key") && !Z.a.f().K()) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.A3()) {
                T9.a aVar = this.mParentDataItem;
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
                    case 226:
                    case 227:
                    case 229:
                        str2 = "pref_camera_gradienter_key";
                        break;
                }
                return aVar.g(str2, false);
            }
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return String.valueOf(Boolean.FALSE);
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_gradienter_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getItems() not supported"));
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
            case 226:
            case 227:
            case 229:
                return "pref_camera_gradienter_key";
            default:
                return "";
        }
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentGlobalGradienter";
    }

    public final void h(int i10, boolean z4) {
        String str;
        T9.a aVar = this.mParentDataItem;
        aVar.f();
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
            case 226:
            case 227:
            case 229:
                str = "pref_camera_gradienter_key";
                break;
            default:
                str = "";
                break;
        }
        aVar.m(str, z4);
        aVar.b();
    }
}
