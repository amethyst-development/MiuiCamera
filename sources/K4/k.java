package K4;

import f0.n0;
import lf.InterfaceC2906a;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4237a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.initData.2.onItemRangeMoved(int, int, int):void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.onResume():void] */
    public /* synthetic */ k(int i10) {
        this.f4237a = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // lf.InterfaceC2906a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        boolean z4;
        switch (this.f4237a) {
            case 0:
                return Boolean.valueOf(com.android.camera.data.data.h.h1());
            case 1:
                kotlin.jvm.internal.l.c(Z.a.i().v(n0.class));
                return Integer.valueOf(((n0) r2).h(180).getList().size() - 2);
            case 2:
                if (Z.a.f().g("pref_camera_ai_detect_doc", true)) {
                    boolean z7 = C3593b.f29847h;
                    z4 = C3593b.C0436b.f29857a.l0();
                }
                return Boolean.valueOf(z4);
            case 3:
                return "updateMinorCategoryIcon";
            default:
                return We.s.f9920a;
        }
    }
}
