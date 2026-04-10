package C3;

import V3.InterfaceC1060b;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.aiwatermark.AIWaterModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import f0.C2300b;
import w7.C3593b;

/* JADX INFO: renamed from: C3.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0782j extends B3.j<AIWaterModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1505j;

    @Override // B3.d
    public final void a() {
        this.f1503h = this.f1502g;
    }

    @Override // B3.d
    public final void b() {
        if (o()) {
            ((AIWaterModule) this.f1067a).onASDChange(this.f1505j);
        }
    }

    @Override // B3.d
    public final boolean c() {
        if (((AIWaterModule) this.f1067a).isDoingAction()) {
            return false;
        }
        C2300b c2300b = (C2300b) Z.a.i().v(C2300b.class);
        if (((AIWaterModule) this.f1067a).getAiSceneManager().f28944c) {
            return true;
        }
        boolean zG = c2300b.g();
        boolean z4 = c2300b.e;
        if (zG && z4) {
            return true;
        }
        this.f1503h = 0;
        return false;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "AiWaterSceneMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.M2();
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // B3.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o() {
        boolean z4;
        InterfaceC1060b interfaceC1060bA;
        if (System.currentTimeMillis() - this.f1504i <= 300 || (interfaceC1060bA = InterfaceC1060b.a()) == null) {
            z4 = false;
        } else {
            int iJ4 = interfaceC1060bA.J4();
            int i10 = this.f1503h;
            if (iJ4 != i10) {
                this.f1505j = i10;
                z4 = true;
            }
        }
        if (z4) {
            this.f1504i = System.currentTimeMillis();
        }
        return z4;
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20741P.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1502g = ((Integer) r(0, 0)).intValue();
    }
}
