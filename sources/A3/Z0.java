package A3;

import S3.g;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.android.camera.Camera;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import j6.C2796a;

/* JADX INFO: loaded from: classes2.dex */
public final class Z0 extends BroadcastReceiver implements V3.W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Camera f631a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent != null && System.currentTimeMillis() >= 400 && "com.miui.gallery.ACTION_CHANGE_PHOTO_PAGE_BACKGROUND_ALPHA".equals(intent.getAction())) {
            boolean booleanExtra = intent.getBooleanExtra("is_translucent", false);
            Log.e("GalleryConnect", A.O.b("onReceive: ", booleanExtra), new Object[0]);
            Camera camera = this.f631a;
            if (booleanExtra) {
                camera.Rj();
            } else {
                camera.Lj();
            }
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(V3.W.class, this);
        Application application = Global.getApplication();
        if (application == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.miui.gallery.ACTION_CHANGE_PHOTO_PAGE_BACKGROUND_ALPHA");
        application.registerReceiver(this, intentFilter, C2796a.d());
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(V3.W.class, this);
        Application application = Global.getApplication();
        if (application == null) {
            return;
        }
        application.unregisterReceiver(this);
    }
}
