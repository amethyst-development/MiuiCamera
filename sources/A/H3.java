package A;

import android.content.DialogInterface;
import com.android.camera.fragment.top.FragmentTopAlert;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H3 implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46a;
    public final /* synthetic */ Object b;

    public /* synthetic */ H3(Object obj, int i10) {
        this.f46a = i10;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f46a) {
            case 0:
                ((E1) this.b).run();
                break;
            default:
                ((FragmentTopAlert) this.b).lambda$onClick$21(dialogInterface);
                break;
        }
    }
}
