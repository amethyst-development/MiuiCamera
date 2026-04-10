package A;

import P5.AbstractC0984a;
import com.android.camera.BatteryDetector;
import java.util.function.Consumer;
import l5.C2883c;

/* JADX INFO: renamed from: A.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0612q0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f367a;
    public final /* synthetic */ int b;

    public /* synthetic */ C0612q0(int i10, int i11) {
        this.f367a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.b;
        switch (this.f367a) {
            case 0:
                boolean z4 = BatteryDetector.f12065j;
                ((BatteryDetector.b) obj).V(i10);
                break;
            case 1:
                ((AbstractC0984a) obj).b(i10);
                break;
            case 2:
                ((V3.B) obj).i7(i10);
                break;
            case 3:
                ((V3.e1) obj).updateConfigItem(i10);
                break;
            default:
                T3.a.impl().ifPresent(new C2883c(3));
                ((V3.a1) obj).Qb();
                Z.a.g().t(s4.e.class).ifPresent(new M5.d(i10, 1));
                break;
        }
    }
}
