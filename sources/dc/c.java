package dc;

import android.content.DialogInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.xiaomi.camera.videocast.WaitingActivity;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WaitingActivity f21517a;

    public c(WaitingActivity waitingActivity) {
        this.f21517a = waitingActivity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    @JacocoForceIgnore
    public final void onCancel(DialogInterface dialogInterface) {
        WaitingActivity waitingActivity = this.f21517a;
        if (waitingActivity.isFinishing()) {
            return;
        }
        waitingActivity.finish();
    }
}
