package A;

import com.android.camera.Camera;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.util.concurrent.atomic.AtomicBoolean;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: renamed from: A.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0541c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f270a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.h1.run():void, A3.Q0.v5():void, com.android.camera.ActivityBase.onCreate(android.os.Bundle):void, com.android.camera.Camera.Zc(boolean):void, hd.f.R4(android.graphics.Bitmap):void] */
    public /* synthetic */ RunnableC0541c(int i10) {
        this.f270a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f270a) {
            case 0:
                synchronized (C0550d3.f281a) {
                    C0550d3.f281a.c();
                    break;
                }
                return;
            case 1:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                F3.k.c().e(null);
                return;
            case 2:
                Log.v("ConfigChangeImpl", "[WTP]initShortcut: E");
                M3.a(Global.getApplication());
                Log.v("ConfigChangeImpl", "[WTP]initShortcut: X");
                return;
            case 3:
                AlertDialog alertDialog = L9.q.f4847a;
                P.i("pref_camera_download_hint_check_on_wifi_checked_key", alertDialog != null && alertDialog.g());
                L9.q.f4847a = null;
                return;
            default:
                V3.O0 o0A = V3.O0.a();
                if (o0A != null) {
                    o0A.xg();
                    return;
                }
                return;
        }
    }
}
