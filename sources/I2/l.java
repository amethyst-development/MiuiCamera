package I2;

import android.content.Intent;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3676a;
    public final /* synthetic */ WmSettingFragment b;

    public /* synthetic */ l(WmSettingFragment wmSettingFragment, int i10) {
        this.f3676a = i10;
        this.b = wmSettingFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WmSettingFragment wmSettingFragment = this.b;
        switch (this.f3676a) {
            case 0:
                int i10 = WmSettingFragment.f15131B0;
                wmSettingFragment.getClass();
                wmSettingFragment.f15132A0.launch(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                break;
            default:
                int i11 = WmSettingFragment.f15131B0;
                wmSettingFragment.getClass();
                wmSettingFragment.f15132A0.launch(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                break;
        }
    }
}
