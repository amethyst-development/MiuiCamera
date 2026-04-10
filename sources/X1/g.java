package X1;

import android.view.View;
import com.android.camera.fragment.dialog.KitTwoTypeGuideDialogFragment;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.CinePopupConnectView;
import com.google.android.material.search.SearchView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10022a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f10022a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f10022a) {
            case 0:
                KitTwoTypeGuideDialogFragment kitTwoTypeGuideDialogFragment = (KitTwoTypeGuideDialogFragment) this.b;
                kitTwoTypeGuideDialogFragment.getClass();
                if (kitTwoTypeGuideDialogFragment.isAdded() && !kitTwoTypeGuideDialogFragment.isDetached()) {
                    kitTwoTypeGuideDialogFragment.dismissAllowingStateLoss();
                    break;
                }
                break;
            case 1:
                ((CinePopupConnectView) this.b).lambda$initListener$2(view);
                break;
            case 2:
                ((SearchView) this.b).lambda$setUpBackButton$1(view);
                break;
            default:
                ((com.xiaomi.mimoji.common.module.e) this.b).getClass();
                Yc.b bVarA = Yc.b.a();
                if (bVarA != null) {
                    bVarA.Ic();
                }
                break;
        }
    }
}
