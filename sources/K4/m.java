package K4;

import A.C0594m2;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4239a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, Nf.j.onSurfaceDestroy():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.initData.2.onItemRangeMoved(int, int, int):void] */
    public /* synthetic */ m(int i10) {
        this.f4239a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4239a) {
            case 0:
                return Boolean.valueOf(com.android.camera.data.data.o.D());
            case 1:
                return com.android.camera.data.data.o.n();
            case 2:
                return C0594m2.b("pref_retain_portrait_zoom_key", true);
            case 3:
                return "releaseFURenderKit";
            default:
                return We.s.f9920a;
        }
    }
}
