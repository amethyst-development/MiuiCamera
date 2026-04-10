package C3;

import A.Z2;
import A3.C0727t;
import V3.InterfaceC1086o;
import V3.InterfaceC1088p;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import com.xiaomi.milive.ui.FragmentLiveMasterReview;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1506a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1507c;
    public final /* synthetic */ Object d;

    public /* synthetic */ j0(Object obj, boolean z4, boolean z7, int i10) {
        this.f1506a = i10;
        this.d = obj;
        this.b = z4;
        this.f1507c = z7;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f1506a) {
            case 0:
                InterfaceC1086o interfaceC1086o = (InterfaceC1086o) obj;
                k0 k0Var = (k0) this.d;
                if (!this.b) {
                    boolean z4 = k0Var.f1511j;
                    interfaceC1086o.ib(7, z4, this.f1507c, new Object[0]);
                } else {
                    k0Var.getClass();
                }
                interfaceC1086o.ib(7, z4, this.f1507c, new Object[0]);
                break;
            default:
                InterfaceC1088p interfaceC1088p = (InterfaceC1088p) obj;
                FragmentLiveMasterReview fragmentLiveMasterReview = (FragmentLiveMasterReview) this.d;
                LiveWorkspaceItem currentWorkspaceItem = fragmentLiveMasterReview.f19304u.getCurrentWorkspaceItem();
                fragmentLiveMasterReview.f19306x = currentWorkspaceItem;
                if (this.b) {
                    interfaceC1088p.onReviewDoneClicked();
                    fragmentLiveMasterReview.f19306x.removeSelf(this.f1507c);
                } else {
                    currentWorkspaceItem.saveWorkspace();
                    Z.a.f().Z(true);
                    interfaceC1088p.onReviewCancelClicked();
                }
                Z2.a(fragmentLiveMasterReview.getActivity());
                Rc.f.impl().ifPresent(new C0727t(19));
                break;
        }
    }
}
