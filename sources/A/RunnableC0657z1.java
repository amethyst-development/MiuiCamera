package A;

import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import com.android.camera.Camera;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: A.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0657z1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f431a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f432c;

    public /* synthetic */ RunnableC0657z1(KeyEvent.Callback callback, int i10, int i11) {
        this.f431a = i11;
        this.f432c = callback;
        this.b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f431a) {
            case 0:
                Camera camera = (Camera) this.f432c;
                String str = camera.f12097W0;
                Log.v(str, "[WTP]notifyCameraResume: E");
                Context applicationContext = camera.getApplicationContext();
                if (applicationContext != null) {
                    StringBuilder sb2 = new StringBuilder("notify external(status: start_foreground, displayId: ");
                    int i10 = this.b;
                    Log.d("SendBroadcastNotifyExternal", C0542c0.k(sb2, ")", i10), new Object[0]);
                    Intent intent = new Intent("com.android.camera.action.camera_status");
                    intent.putExtra("status", "start_foreground");
                    intent.putExtra("displayId", i10);
                    applicationContext.sendBroadcast(intent, "com.android.camera.permission.CAMERA_STATUS");
                }
                Log.v(str, "[WTP]notifyCameraResume: X");
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) this.f432c;
                boolean zC = Zh.h.c(frameLayout);
                int i11 = this.b;
                if (!zC) {
                    frameLayout.setPadding(0, 0, i11, 0);
                } else {
                    frameLayout.setPadding(i11, 0, 0, 0);
                }
                break;
        }
    }
}
