package K4;

import A.C0594m2;
import android.app.Application;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4240a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, Nf.j.onRenderBefore(com.faceunity.core.entity.FURenderInputData):void, Nf.j.onSurfaceChanged(int, int):void, Y9.d.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.initData.2.onItemRangeMoved(int, int, int):void] */
    public /* synthetic */ n(int i10) {
        this.f4240a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4240a) {
            case 0:
                return C0594m2.b("pref_camera_edge_wide_ldc_key", false);
            case 1:
                return Boolean.valueOf(com.android.camera.data.data.o.E());
            case 2:
                return C0594m2.b("pref_retain_filter_key", false);
            case 3:
                return Boolean.valueOf(com.android.camera.data.data.o.n0());
            case 4:
                Application application = Y9.d.f10293a;
                if (application != null) {
                    return new Y9.b(new X9.d(application, "camera_settings_global", 0));
                }
                kotlin.jvm.internal.l.n("app");
                throw null;
            case 5:
                return "saveHeadCover";
            case 6:
                return "onSurfaceChanged";
            default:
                return We.s.f9920a;
        }
    }
}
