package P5;

import android.hardware.camera2.CaptureRequest;
import j6.C2797b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class Z0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f6947c = C2797b.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0996g f6948a;
    public final HashMap b = new HashMap();

    public Z0(C0996g c0996g) {
        this.f6948a = c0996g;
    }

    public final synchronized <T> void a(d6.J<CaptureRequest.Key<T>> j10, T t10) {
        if (j10 == null || t10 == null) {
            throw new IllegalArgumentException("Both key and value are must not be null");
        }
        if (C0998h.y3(this.f6948a, j10.b())) {
            this.b.put(j10, t10);
        }
    }
}
