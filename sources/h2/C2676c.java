package h2;

import V3.InterfaceC1063c0;
import com.android.camera.Camera;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import w7.C3593b;

/* JADX INFO: renamed from: h2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public final class C2676c implements InterfaceC1063c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Camera f22306a;

    public static void a(BaseFragmentV2 baseFragmentV2, int i10) {
        if (baseFragmentV2 != null && baseFragmentV2.getB() != i10) {
            throw new IllegalArgumentException(String.format("invalid fragment id:%d for fragment info:%d", Integer.valueOf(i10), Integer.valueOf(baseFragmentV2.getB())));
        }
    }

    public final boolean b() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        return Z.a.f().O();
    }
}
