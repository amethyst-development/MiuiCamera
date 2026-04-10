package d0;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.android.camera.data.data.t;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final /* bridge */ /* synthetic */ void c(t tVar) {
    }

    @Override // com.android.camera.data.data.c
    public final Pair<Integer, String> getComponentValueJudgeSelect(int i10, String str) {
        int[] iArr = X.i.b;
        int i11 = 0;
        int i12 = iArr[0];
        int i13 = iArr[1];
        int iIntValue = Integer.valueOf(str).intValue();
        if (iIntValue < i12) {
            i11 = 3;
        } else if (iIntValue > i13) {
            i11 = 2;
            i12 = i13;
        } else {
            i12 = iIntValue;
        }
        return new Pair<>(Integer.valueOf(i11), String.valueOf(i12));
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "5";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.timer_burst_param_interval;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return Collections.emptyList();
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_timer_burst_interval";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentLiveTimerBurstInterval";
    }
}
