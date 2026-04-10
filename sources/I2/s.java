package I2;

import android.content.DialogInterface;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.log.LogU;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3683a = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ s() {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        switch (this.f3683a) {
            case 0:
                int i11 = WmSettingFragment.f15131B0;
                LogU.i("WmSettingFragment", "on cancel click.");
                break;
            default:
                dialogInterface.cancel();
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ s(W2.b bVar) {
    }
}
