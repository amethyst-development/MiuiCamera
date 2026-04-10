package I2;

import android.content.Intent;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3677a;
    public final /* synthetic */ WmSettingFragment b;

    public /* synthetic */ m(WmSettingFragment wmSettingFragment, int i10) {
        this.f3677a = i10;
        this.b = wmSettingFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WmSettingFragment wmSettingFragment = this.b;
        switch (this.f3677a) {
            case 0:
                int i10 = WmSettingFragment.f15131B0;
                wmSettingFragment.wi();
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
