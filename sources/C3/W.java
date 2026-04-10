package C3;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.module.Camera2Module;

/* JADX INFO: loaded from: classes2.dex */
public final class W extends B3.l<Integer, Camera2Module> {
    @Override // B3.d
    public final void a() {
        int iIntValue = u(0).intValue();
        if (iIntValue != 0) {
            switch (iIntValue & 15) {
                case 0:
                    long j10 = iIntValue >> 4;
                    L3.l.g().a(L3.a.f4680h0, j10, new String[0]);
                    L3.l.g().l(j10, "DROP_FRAME");
                    D4.i.f1856j++;
                    break;
                case 1:
                    L3.l.g().a(L3.a.f4682i0, 2000L, new String[0]);
                    L3.l.g().l(2000L, "CONTINUE_DROP_FRAME");
                    D4.i.f1856j++;
                    break;
                case 2:
                    L3.l.g().a(L3.a.f4684j0, 2000L, new String[0]);
                    break;
                case 3:
                    L3.l.g().a(L3.a.f4686k0, 2000L, new String[0]);
                    break;
                case 4:
                    L3.l.g().a(L3.a.f4690m0, 2000L, new String[0]);
                    break;
                case 5:
                    L3.l.g().a(L3.a.f4694o0, 2000L, new String[0]);
                    break;
                case 6:
                    L3.l.g().a(L3.a.f4648E0, 2000L, new String[0]);
                    break;
            }
        }
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "NeedPerformanceDumpSimpleASD";
    }

    @Override // B3.d
    public final boolean g() {
        return L3.l.k() || L3.l.f4732s;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.I1.a();
    }
}
