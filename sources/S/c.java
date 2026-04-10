package S;

import S.c.a;
import S.d;
import We.n;
import com.android.camera.SensorStateManager;
import com.xiaomi.camera.utils.lifecycle.FreshLiveData;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SensorStateManager f8327a;
    public final FreshLiveData<d> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f8328c;
    public final n d;

    public static final class a implements SensorStateManager.m {
        public a() {
        }

        @Override // com.android.camera.SensorStateManager.m
        public final void a(int i10) {
            c.this.b.setValue(new d.c(i10));
        }

        @Override // com.android.camera.SensorStateManager.m
        public final void b(int i10) {
            c.this.b.setValue(new d.a(i10));
        }
    }

    public c(SensorStateManager sensorStateManager) {
        l.f(sensorStateManager, "sensorStateManager");
        this.f8327a = sensorStateManager;
        this.b = new FreshLiveData<>();
        this.f8328c = Ag.a.w(new InterfaceC2906a() { // from class: S.a
            @Override // lf.InterfaceC2906a
            public final Object invoke() {
                return this.f8325a.new a();
            }
        });
        this.d = Ag.a.w(new G9.a(this, 1));
    }
}
