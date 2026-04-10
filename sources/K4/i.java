package K4;

import A.C0594m2;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4235a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.TopEditorItemTouchHelperCallback.onSelectedChanged(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void] */
    public /* synthetic */ i(int i10) {
        this.f4235a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f4235a) {
            case 0:
                return C0594m2.b("pref_beautify_makeup_male_switch", true);
            case 1:
                return C0594m2.b("pref_wind_denoise", false);
            case 2:
                return C0594m2.b("pref_retain_beauty_key", true);
            case 3:
                return Boolean.valueOf(com.android.camera.data.data.o.J());
            default:
                return We.s.f9920a;
        }
    }
}
