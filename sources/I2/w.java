package I2;

import A.X;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.log.Log;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w implements Consumer {
    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i10 = WmSettingFragment.f15131B0;
        Log.e("WmSettingFragment", X.j((Throwable) obj, new StringBuilder("showLocationPermissionDialog: ")), new Object[0]);
    }
}
