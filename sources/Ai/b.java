package Ai;

import ci.C1470b;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1020a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1021c;

    public /* synthetic */ b(Object obj, int i10, int i11) {
        this.f1020a = i11;
        this.f1021c = obj;
        this.b = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.sidesheet.SideSheetBehavior.b(com.google.android.material.sidesheet.SideSheetBehavior, int):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1020a) {
            case 0:
                c cVar = (c) this.f1021c;
                cVar.getClass();
                C1470b.a().getClass();
                C1470b.c(this.b, cVar);
                break;
            case 1:
                ((BaseWorkspaceFragment) this.f1021c).lambda$updateView4Pad$2(this.b);
                break;
            default:
                ((SideSheetBehavior) this.f1021c).lambda$setState$0(this.b);
                break;
        }
    }
}
