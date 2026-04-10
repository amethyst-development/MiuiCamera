package J2;

import android.view.View;
import com.android.camera.features.mode.cosmeticmirror.ui.FragmentCosmeticMirror;
import com.android.camera.fragment.dialog.TrueColourNewbieDialogFragment;
import com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomEditActivity;
import com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardFragment;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import f0.C2311m;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3861a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f3861a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardFragment.tb(com.android.camera2.compat.theme.custom.mm.friend.wizad.FriendWizardFragment, android.view.View):void */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.b;
        switch (this.f3861a) {
            case 0:
                int i10 = WmCustomEditActivity.f15159r;
                WmCustomEditActivity wmCustomEditActivity = (WmCustomEditActivity) obj;
                wmCustomEditActivity.Ji();
                wmCustomEditActivity.Ni();
                break;
            case 1:
                ((TrueColourNewbieDialogFragment) obj).dismiss();
                break;
            case 2:
                ((FriendWizardFragment) obj).lambda$initTitleView$0(view);
                break;
            case 3:
                TopBarUtils.lambda$getCarPanningItemBuilder$48((C2311m) obj, view);
                break;
            default:
                FragmentCosmeticMirror.wc((FragmentCosmeticMirror) obj, view);
                break;
        }
    }
}
