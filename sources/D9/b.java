package D9;

import A.C0594m2;
import E9.d;
import J9.f;
import We.s;
import com.android.camera.data.data.o;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1910a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [D9.c.<clinit>():void, J9.n.<init>():void, K4.u.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.TopEditorItemTouchHelperCallback.onSelectedChanged(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.initView(android.view.View):void] */
    public /* synthetic */ b(int i10) {
        this.f1910a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f1910a) {
            case 0:
                return new d();
            case 1:
                return new f();
            case 2:
                return C0594m2.b("pref_camera_tap_shoot_key", false);
            case 3:
                return Boolean.valueOf(o.N());
            case 4:
                return Boolean.valueOf(o.Z());
            case 5:
                return String.valueOf(Z.a.j().i("pref_camera_street_workspace_sum_key", 3));
            case 6:
                return "initViewModel END";
            default:
                return s.f9920a;
        }
    }
}
