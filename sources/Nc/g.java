package Nc;

import V3.B;
import V3.InterfaceC1065d0;
import android.view.View;
import android.widget.CheckBox;
import com.android.camera.fragment.top.FragmentTopMenu;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ListScreen;
import com.google.android.exoplayer2.ui.StyledPlayerControlView;
import u1.C3404a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5775a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f5775a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5775a) {
            case 0:
                ((CheckBox) this.b).setChecked(!r1.isChecked());
                break;
            case 1:
                ((ListScreen) this.b).lambda$onResume$0(view);
                break;
            case 2:
                ((FragmentTopMenu) this.b).onBackEvent(6);
                break;
            case 3:
                ((StyledPlayerControlView) this.b).onFullScreenButtonClicked(view);
                break;
            case 4:
                ((com.xiaomi.milive.mode.a) this.b).getClass();
                T4.a.b("mi_live_click_speed");
                InterfaceC1065d0.impl().ifPresent(new Y1.d(26));
                break;
            default:
                ((C3404a) this.b).getClass();
                B bA = B.a();
                if (bA != null) {
                    bA.Cg();
                }
                break;
        }
    }
}
