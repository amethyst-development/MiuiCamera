package d5;

import A.B2;
import A.O;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import d6.K;
import d6.s;

/* JADX INFO: renamed from: d5.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2199c {
    @JacocoForceIgnore
    public C2199c() {
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static void a(CaptureRequest.Builder builder, boolean z4) {
        Log.d("RequestVendorTag", O.b("applyCancelTouchTackAF enable ", z4), new Object[0]);
        K.d(builder, s.f21355f4, Integer.valueOf(z4 ? 1 : 0));
    }

    public static void b(CaptureRequest.Builder builder, Rect rect) {
        Log.d("RequestVendorTag", B2.f(rect, "applyCropRegion: rect = "), new Object[0]);
        K.d(builder, s.f21341c4, rect);
    }

    @JacocoIgnore(ignore = false, key = "isSupportTrackFocus", type = 2)
    public static void c(CaptureRequest.Builder builder, boolean z4) {
        Log.d("RequestVendorTag", O.b("applyTrackFocusEnable: value = ", z4), new Object[0]);
        K.d(builder, s.f21320Y3, Boolean.valueOf(z4));
    }
}
