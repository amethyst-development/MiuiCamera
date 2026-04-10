package d0;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.data.data.t;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final /* bridge */ /* synthetic */ void c(t tVar) {
    }

    @Override // com.android.camera.data.data.c
    public final Pair<Integer, String> getComponentValueJudgeSelect(int i10, String str) {
        int i11;
        str.getClass();
        int i12 = 0;
        if (str.equals(com.android.camera.data.data.c.VALUE_SELECT_MAX)) {
            i11 = 214748364;
        } else {
            int[] iArr = X.i.f9982a;
            i11 = iArr[0] * 10;
            int i13 = iArr[1] * 10;
            int iIntValue = Integer.valueOf(str).intValue();
            if (iIntValue < i11) {
                i12 = 3;
            } else if (iIntValue > i13) {
                i12 = 2;
                i11 = i13;
            } else {
                i11 = iIntValue / 10;
            }
        }
        return new Pair<>(Integer.valueOf(i12), String.valueOf(i11));
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return ExifInterface.GPS_MEASUREMENT_3D;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.timer_burst_param_total_count;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return Collections.emptyList();
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_timer_burst_total_count";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentLiveTimerBurstCount";
    }
}
