package H1;

import A.C0563g1;
import A.P1;
import A3.r;
import V3.B;
import V3.InterfaceC1065d0;
import V3.j1;
import android.view.View;
import b0.V;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.screen.ScanScreen;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.google.android.material.datepicker.MaterialDatePicker;
import f0.l0;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3262a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f3262a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f3262a) {
            case 0:
                ((h) this.b).getClass();
                InterfaceC1065d0.impl().ifPresent(new C0563g1(21));
                break;
            case 1:
                ((ScanScreen) this.b).lambda$onTimeReached$1(view);
                break;
            case 2:
                ((FragmentTopAlert) this.b).lambda$addViewToTipLayout$12(view);
                break;
            case 3:
                TopBarUtils.lambda$getRawItemBuilder$102((V) this.b, view);
                break;
            case 4:
                ((MaterialDatePicker) this.b).lambda$initHeaderToggle$0(view);
                break;
            case 5:
                FragmentCosmeticMirror fragmentCosmeticMirror = (FragmentCosmeticMirror) this.b;
                fragmentCosmeticMirror.getClass();
                B.impl().ifPresent(new P1(fragmentCosmeticMirror, 25));
                break;
            default:
                j1.impl().ifPresent(new r(4, (l0) this.b, view));
                break;
        }
    }
}
