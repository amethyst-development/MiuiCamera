package miuix.autodensity;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f25592a;

    static {
        f25592a = TextUtils.equals(Build.DEVICE, "zizhan") ? 0.85f : 0.8f;
    }
}
