package I2;

import android.content.Intent;
import android.net.Uri;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.log.LogU;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3679a;
    public final /* synthetic */ WmSettingFragment b;

    public /* synthetic */ o(WmSettingFragment wmSettingFragment, int i10) {
        this.f3679a = i10;
        this.b = wmSettingFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WmSettingFragment wmSettingFragment = this.b;
        switch (this.f3679a) {
            case 0:
                int i10 = WmSettingFragment.f15131B0;
                wmSettingFragment.getClass();
                LogU.i("WmSettingFragment", "onClick PermissionNotAskDialog allow");
                wmSettingFragment.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + wmSettingFragment.getActivity().getPackageName())));
                wmSettingFragment.f14555Y = true;
                wmSettingFragment.ri();
                break;
            default:
                int i11 = WmSettingFragment.f15131B0;
                wmSettingFragment.getClass();
                wmSettingFragment.f15132A0.launch(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                break;
        }
    }
}
