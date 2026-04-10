package g4;

import android.hardware.camera2.CaptureResult;
import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import io.reactivex.functions.Function;

/* JADX INFO: renamed from: g4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2631a implements Function<CaptureResult, CaptureResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f22210a = Wb.f.c("MI_ALGO_ASD_SCENE", false);

    @JacocoForceIgnore
    public static void a(String str) {
        if (!f22210a || TextUtils.isEmpty(str)) {
            return;
        }
        Log.d("MI_ALGO_ASD_SCENE", str, new Object[0]);
    }
}
