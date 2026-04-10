package Nc;

import V3.j1;
import android.view.View;
import b0.F;
import com.android.camera2.compat.theme.custom.mm.filter.FragmentMasterFilterMM;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5774a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f5774a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.filter.FragmentMasterFilterMM.ui(com.android.camera2.compat.theme.custom.mm.filter.FragmentMasterFilterMM, android.view.View):void */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f5774a) {
            case 0:
                FragmentVlogProProcess fragmentVlogProProcess = (FragmentVlogProProcess) this.b;
                if (fragmentVlogProProcess.f19111r.getVisibility() != 0) {
                    fragmentVlogProProcess.ti(false);
                    break;
                }
                break;
            case 1:
                ((FragmentMasterFilterMM) this.b).lambda$initOriginView$1(view);
                break;
            default:
                j1.impl().ifPresent(new com.android.camera.features.mode.capture.w(2, (F) this.b, view));
                break;
        }
    }
}
