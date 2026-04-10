package K4;

import com.android.camera.R;
import com.xiaomi.camera.basic.Global;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4232a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.TopEditorItemTouchHelperCallback.onSelectedChanged(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.onClick(android.view.View):void] */
    public /* synthetic */ f(int i10) {
        this.f4232a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4232a) {
            case 0:
                return Boolean.valueOf(com.android.camera.data.data.o.L());
            case 1:
                return Boolean.valueOf(com.android.camera.data.data.h.b1());
            case 2:
                return Boolean.valueOf(com.android.camera.data.data.o.U(163));
            case 3:
                return Z.a.a().l("pref_camera_jpegquality_key", Global.getApplication().getString(R.string.g_l));
            case 4:
                return "saveMaterial";
            default:
                return We.s.f9920a;
        }
    }
}
