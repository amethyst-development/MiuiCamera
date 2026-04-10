package J9;

import A.C0624s3;
import P9.B;
import Xb.C;
import Xb.C1116f;
import com.android.camera.R;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.cloudfilter.FilterDataSource;
import com.xiaomi.camera.rx.CameraSchedulers;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4047a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [J9.f.<init>():void, K4.u.<clinit>():void, aa.e.<clinit>():void, com.xiaomi.camera.base.viewmodels.CameraMainViewModel.<init>(android.app.Application):void, com.xiaomi.camera.cloudfilter.FilterDataSource.<init>():void] */
    public /* synthetic */ c(int i10) {
        this.f4047a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.camera.cloudfilter.FilterDataSource.a():java.util.concurrent.ConcurrentHashMap */
    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4047a) {
            case 0:
                return Boolean.valueOf(Wb.f.c(B.g(-1898253120, "\uf4a3\uf4a1\uf4ad\uf4a5\uf4b2\uf4a1\uf4ee\uf4b3\uf4ab\uf4b9\uf4a3\uf4af\uf4ae\uf4a6\uf4a9\uf4a7\uf4ee\uf4a3\uf4ac\uf4af\uf4b5\uf4a4\uf4b7\uf4ad\uf4b4\uf4a5\uf4b3\uf4b4\uf4ee\uf4a4\uf4a5\uf4a2\uf4b5\uf4a7"), false));
            case 1:
                return Boolean.valueOf(com.android.camera.data.data.h.t0());
            case 2:
                return Boolean.valueOf(C0624s3.c());
            case 3:
                return Z.a.f().l("pref_camera_volume_function_key163", Global.getApplication().getString(R.string.gcb));
            case 4:
                return new C(aa.e.e, CameraSchedulers.sSDKScheduler);
            case 5:
                return FilterDataSource.downloadInfoMap_delegate$lambda$0();
            default:
                return new C1116f();
        }
    }
}
