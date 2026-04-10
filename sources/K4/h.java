package K4;

import A.C0594m2;
import P9.B;
import lf.InterfaceC2906a;
import w7.C3592a;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4234a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.TopEditorItemTouchHelperCallback.onSelectedChanged(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.onDestroy():void, w7.a.<clinit>():void] */
    public /* synthetic */ h(int i10) {
        this.f4234a = i10;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.util.Map] */
    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4234a) {
            case 0:
                return Boolean.valueOf(com.android.camera.data.data.o.i0(163));
            case 1:
                return C0594m2.b("pref_camera_dynamic_frame_rate_key", true);
            case 2:
                return C0594m2.b("pref_retain_camera_mode_key", false);
            case 3:
                e0.q qVarF = Z.a.f();
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.D();
                return Boolean.valueOf(qVarF.g("pref_camera_handle_equip_street", false));
            case 4:
                return "release";
            case 5:
                return We.s.f9920a;
            default:
                String str = C3594c.f29858a;
                kotlin.jvm.internal.l.c(str);
                x7.h hVar = (x7.h) C3592a.b.get(str);
                if (hVar == null) {
                    hVar = C3592a.f29845a;
                }
                String string = hVar.a(new StringBuilder(str)).toString();
                kotlin.jvm.internal.l.e(string, B.g(-1898253120, "\uf4b4\uf4af\uf493\uf4b4\uf4b2\uf4a9\uf4ae\uf4a7\uf4e8\uf4ee\uf4ee\uf4ee\uf4e9"));
                return string;
        }
    }
}
