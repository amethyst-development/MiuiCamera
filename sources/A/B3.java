package A;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.android.camera.ProximitySensorLock;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class B3 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProximitySensorLock f11a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B3(ProximitySensorLock proximitySensorLock, Looper looper) {
        super(looper);
        this.f11a = proximitySensorLock;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 1) {
            Ib.i iVar = new Ib.i();
            iVar.f3746a = "key_pocket_mode_keyguard_exit";
            Ib.g gVar = new Ib.g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("keyguard_exit_timeout", "attr_operate_state");
            iVar.d();
            this.f11a.d();
            return;
        }
        if (i10 != 2) {
            return;
        }
        removeMessages(2);
        if (this.f11a.f12152g == null) {
            Log.d("ProximitySensorLock", "delay check timeout, callback not returned, take it as far", new Object[0]);
            Ib.i iVar2 = new Ib.i();
            iVar2.f3746a = "key_pocket_mode_sensor_delay";
            Ib.g gVar2 = new Ib.g();
            gVar2.f3742a = new LinkedHashMap();
            gVar2.b = new LinkedHashMap();
            gVar2.e = new LinkedHashMap();
            iVar2.b = gVar2;
            iVar2.c(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, "attr_count");
            iVar2.d();
            ProximitySensorLock proximitySensorLock = this.f11a;
            proximitySensorLock.f12152g = Boolean.FALSE;
            if (proximitySensorLock.f12149a == null || !this.f11a.f12156k) {
                return;
            }
            this.f11a.g();
        }
    }
}
