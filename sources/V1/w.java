package V1;

import android.content.DialogInterface;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;
import com.android.camera.fragment.fastmotion.FragmentFastMotionPro;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8945a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ w(BaseFragment baseFragment, int i10) {
        this.f8945a = i10;
        this.b = baseFragment;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.f8945a) {
            case 0:
                ((FragmentBottomAction) this.b).f13788a0 = null;
                break;
            default:
                ((FragmentFastMotionPro) this.b).f14160h = null;
                break;
        }
    }
}
