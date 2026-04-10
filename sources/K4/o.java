package K4;

import A.C0594m2;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4241a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, Nf.j.onRenderBefore(com.faceunity.core.entity.FURenderInputData):void, Nf.j.onSurfaceCreated():void, Y9.d.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.initData.2.onItemRangeMoved(int, int, int):void] */
    public /* synthetic */ o(int i10) {
        this.f4241a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4241a) {
            case 0:
                return Boolean.valueOf(com.android.camera.data.data.o.j());
            case 1:
                return Boolean.valueOf(com.android.camera.data.data.o.e0());
            case 2:
                return C0594m2.b("pref_retain_manually_ev_key", false);
            case 3:
                return Boolean.valueOf(Wb.f.c("debug.check.upgrade", false));
            case 4:
                return new Y9.c(new X9.c());
            case 5:
                return "saveHeadCover failed";
            case 6:
                return "onSurfaceCreated";
            default:
                return We.s.f9920a;
        }
    }
}
