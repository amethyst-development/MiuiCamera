package C3;

import A.C0591m;
import A.C0611q;
import A3.C0668c;
import A3.H0;
import P5.C0998h;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1092r0;
import V3.e1;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import f0.C2308j;
import java.util.Objects;
import java.util.Optional;
import lb.InterfaceC2898a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class V extends B3.j<Camera2Module> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final boolean f1408m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Byte f1409g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Byte f1412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Byte f1413k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1414l;

    static {
        f1408m = Wb.f.e("near_range_dbg", 0) == 1;
    }

    @JacocoForceIgnore
    public static void t(String str) {
        if (f1408m) {
            Log.d("NearRangeSimpleASD", str, new Object[0]);
        }
    }

    @Override // B3.d
    public final void a() {
        Byte b;
        Byte b4 = this.f1413k;
        if (b4 == null) {
            ((Camera2Module) this.f1067a).getModuleState().f(false);
        } else if (!Objects.equals(this.f1412j, b4)) {
            ((Camera2Module) this.f1067a).getModuleState().f((this.f1413k.byteValue() == 0 || this.f1413k.byteValue() == 1) ? false : true);
        }
        if (this.f1414l) {
            this.f1410h = false;
            Byte b10 = this.f1409g;
            if (b10 == null ? (b = this.f1413k) == null || b.byteValue() != 1 : b10.byteValue() != 1) {
                t("NearRangeMode:Not satisfied <fallback role id UW>!");
                this.f1410h = false;
                ((Camera2Module) this.f1067a).getModuleState().O(false);
                return;
            }
            Byte b11 = this.f1413k;
            ((Camera2Module) this.f1067a).getModuleState().O(b11 != null && b11.byteValue() == 1);
            Camera2Module camera2Module = (Camera2Module) this.f1067a;
            if (!camera2Module.isNeedNearRangeTip()) {
                t("NearRangeMode:isNeedNearRangeTip is false!");
                this.f1410h = false;
                return;
            }
            if (camera2Module.getModuleIndex() != 163) {
                t("NearRangeMode:Not satisfed <capture mode>!");
                this.f1410h = false;
                return;
            }
            Optional<U> map = a4.b.impl().map(new C0611q(14));
            Boolean bool = Boolean.FALSE;
            if (((Boolean) map.orElse(bool)).booleanValue()) {
                t("NearRangeMode:Not satisfed <zoom slide>!");
                this.f1410h = false;
                return;
            }
            if (((Boolean) InterfaceC1065d0.impl().map(new C0611q(5)).orElse(bool)).booleanValue()) {
                t("NearRangeMode:Not satisfed <beauty panel>!");
                this.f1410h = false;
                return;
            }
            if (((Boolean) InterfaceC1092r0.impl().map(new A.J(9)).orElse(bool)).booleanValue()) {
                t("NearRangeMode:Not satisfed <seek bar>!");
                this.f1410h = false;
            } else if (((Boolean) InterfaceC2898a.impl().map(new H0(9)).orElse(bool)).booleanValue()) {
                t("NearRangeMode:Not satisfed <OCR content page>!");
                this.f1410h = false;
            } else if (!((Boolean) InterfaceC1065d0.impl().map(new A.J(3)).orElse(bool)).booleanValue()) {
                this.f1410h = true;
            } else {
                t("NearRangeMode:Not satisfed <pro extra>!");
                this.f1410h = false;
            }
        }
    }

    @Override // B3.d
    public final void b() {
        if (o()) {
            this.f1411i = this.f1410h;
            this.f1412j = this.f1413k;
            t("showNearRangeMode = " + this.f1410h + "     fallBackRoleId = " + this.f1413k);
            if (this.f1410h) {
                t("NearRangeMode:Enter near range mode");
                boolean z4 = Z.a.i().f21957x;
                if (!com.android.camera.data.data.o.a0() || z4) {
                    InterfaceC1086o.impl().ifPresent(new A.F(19));
                } else {
                    Log.d("NearRangeSimpleASD", "NearRangeMode: fallBackRoll = " + this.f1413k, new Object[0]);
                    InterfaceC1086o.impl().ifPresent(new C0591m(this, 3));
                }
                f0.Y y10 = (f0.Y) Z.a.i().v(f0.Y.class);
                byte bByteValue = this.f1413k.byteValue();
                y10.b = true;
                y10.f21775a = bByteValue;
            } else {
                t("NearRangeMode: hide near range mode tip");
                InterfaceC1086o.impl().ifPresent(new A.H(16));
                f0.Y y11 = (f0.Y) Z.a.i().v(f0.Y.class);
                y11.b = false;
                y11.f21775a = 0;
            }
            e1.impl().ifPresent(new C0668c(18));
            ((C2308j) Z.a.i().v(C2308j.class)).f21874m0 = ((Camera2Module) this.f1067a).getModuleState().J();
        }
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
    @JacocoForceIgnore
    public final String f() {
        return "NearRangeSimpleASD";
    }

    @Override // B3.d
    @JacocoIgnore(ignore = false, key = "supportNearRangeMode", type = 2)
    public final boolean g() {
        boolean z4;
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (!C3593b.u()) {
            t("NearRangeMode:Not satisfed <sat device>!");
            return false;
        }
        if (((Camera2Module) this.f1067a).getCameraManager().G0() != 0) {
            t("NearRangeMode:Not satisfed <back facing>!");
            return false;
        }
        this.f1414l = true;
        if (!C0998h.S3(this.b)) {
            this.f1414l = false;
            t("NearRangeMode:Not satisfied <camera capabilities>!");
        } else if (!com.android.camera.data.data.o.a0()) {
            this.f1414l = false;
            t("NearRangeMode:Not support near range fallback!");
        }
        if (!C0998h.U3(this.b)) {
            t("NearRangeMode:Not satisfied <camera capabilities>!");
        } else {
            if (com.android.camera.data.data.o.b0(((Camera2Module) this.f1067a).getModuleIndex())) {
                z4 = true;
                return !this.f1414l || z4;
            }
            t("NearRangeMode:Not support near range fallback!");
        }
        z4 = false;
        if (this.f1414l) {
        }
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final boolean o() {
        return (this.f1410h == this.f1411i && Objects.equals(this.f1412j, this.f1413k)) ? false : true;
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20796g1.a());
        n(d6.I.f20792f1.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1409g = (Byte) r(0, null);
        this.f1413k = (Byte) r(1, null);
    }
}
