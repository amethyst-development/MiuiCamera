package Tg;

import androidx.appcompat.app.AppCompatCallback;
import androidx.appcompat.app.AppCompatDelegate;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import lf.InterfaceC2906a;
import y8.LayoutInflaterFactory2C3699a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8699a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f8699a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f8699a) {
            case 0:
                Pg.a<?>[] aVarArrChildSerializers = ((t) this.b).b.childSerializers();
                return aVarArrChildSerializers == null ? u.f8710a : aVarArrChildSerializers;
            case 1:
                return new e5.d(((CameraMainViewModel) this.b).getApplication());
            default:
                LayoutInflaterFactory2C3699a this$0 = (LayoutInflaterFactory2C3699a) this.b;
                kotlin.jvm.internal.l.f(this$0, "this$0");
                return AppCompatDelegate.create(this$0.f30301a, (AppCompatCallback) null);
        }
    }
}
