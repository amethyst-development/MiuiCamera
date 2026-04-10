package c1;

import Xb.G;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStoreOwner;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import com.xiaomi.onetrack.api.al;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: android.app.Activity */
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, String qrResult) {
        kotlin.jvm.internal.l.f(activity, "<this>");
        kotlin.jvm.internal.l.f(qrResult, "qrResult");
        Intent intent = new Intent("com.xiaomi.scanner.receiver.senderbarcodescanner");
        intent.addFlags(268435488);
        intent.setPackage("com.xiaomi.scanner");
        intent.setComponent(new ComponentName("com.xiaomi.scanner", "com.xiaomi.scanner.module.code.app.BarCodeScannerReceiver"));
        intent.putExtra(al.f19774N, qrResult);
        activity.sendBroadcast(intent);
        G.a();
        CameraMainViewModel cameraMainViewModel = (CameraMainViewModel) new ViewModelProvider((ViewModelStoreOwner) activity).get(CameraMainViewModel.class);
        cameraMainViewModel.d().a(M9.c.f5196g);
        ((ba.d) cameraMainViewModel.f18263f.getValue()).d(ya.g.class);
    }
}
