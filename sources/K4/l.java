package K4;

import A.C0594m2;
import lf.InterfaceC2906a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4238a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, Nf.j.onRenderBefore(com.faceunity.core.entity.FURenderInputData):void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.initData.2.onItemRangeMoved(int, int, int):void, yd.c.a.a():void] */
    public /* synthetic */ l(int i10) {
        this.f4238a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4238a) {
            case 0:
                return Boolean.valueOf(com.android.camera.data.data.h.C0());
            case 1:
                return C0594m2.b("pref_camera_near_range_key", true);
            case 2:
                boolean z4 = C3593b.f29847h;
                return C0594m2.b("pref_retain_live_shot", !C3593b.C0436b.f29857a.e.Z1());
            case 3:
                return "saveCurrentAvatar";
            case 4:
                return We.s.f9920a;
            default:
                return "onPlayingEnd";
        }
    }
}
