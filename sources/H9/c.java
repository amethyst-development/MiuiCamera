package H9;

import A.C0639v3;
import P8.y;
import P9.B;
import Wb.f;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviAppWhiteList;
import lf.InterfaceC2906a;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3327a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, Nf.j.onSurfaceCreated():void, com.xiaomi.camera.base.viewmodels.CameraMainViewModel.<init>(android.app.Application):void, z9.a.<clinit>():void] */
    public /* synthetic */ c(int i10) {
        this.f3327a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f3327a) {
            case 0:
                return new y(new y.a()).b(MiviAppWhiteList.class, Q8.c.f8026a, null);
            case 1:
                return Boolean.valueOf(h.v0());
            case 2:
                return Boolean.valueOf(o.Y());
            case 3:
                boolean z4 = C3593b.f29847h;
                return Boolean.valueOf(C3593b.C0436b.f29857a.e.S5() && Z.a.f().g("pref_feature_auto_download_key", false));
            case 4:
                return "bindFURenderKit";
            case 5:
                return new C0639v3();
            default:
                return Boolean.valueOf(f.c(B.g(-1898253120, "\uf4a3\uf4a1\uf4ad\uf4a5\uf4b2\uf4a1\uf4ee\uf4a3\uf4ac\uf4af\uf4b5\uf4a4\uf4a3\uf4af\uf4ae\uf4a6\uf4a9\uf4a7\uf4ee\uf4a5\uf4ae\uf4a1\uf4a2\uf4ac\uf4a5"), true));
        }
    }
}
