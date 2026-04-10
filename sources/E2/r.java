package E2;

import android.content.DialogInterface;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterEdit;
import com.android.camera.ui.lut.FragmentLut;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2122a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ r(BaseFragment baseFragment, int i10) {
        this.f2122a = i10;
        this.b = baseFragment;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int i11 = this.f2122a;
        BaseFragment baseFragment = this.b;
        switch (i11) {
            case 0:
                FragmentVideoPrompterEdit.ud((FragmentVideoPrompterEdit) baseFragment);
                break;
            default:
                FragmentLut.Cf((FragmentLut) baseFragment);
                break;
        }
    }
}
