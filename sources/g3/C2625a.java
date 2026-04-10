package g3;

import Bg.l;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.microfilm.vlog.vv.s;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: renamed from: g3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2625a extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2626b f22198a;

    public C2625a(C2626b c2626b) {
        this.f22198a = c2626b;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        InterfaceC2629e interfaceC2629e;
        if (intent != null && TextUtils.equals(intent.getAction(), "miui.intent.action.ACTION_HANDLE_STATE_CHANGED")) {
            int intExtra = intent.getIntExtra("miui.intent.extra.EXTRA_HANDLE_CONNECT_STATE", 0);
            String stringExtra = intent.getStringExtra("ColorNumber");
            String stringExtra2 = intent.getStringExtra("LiteColorNumber");
            if (intExtra != -1) {
                C2626b c2626b = this.f22198a;
                Log.d("HandleDetectorImpl", "onDeviceStateChanged stage=" + intExtra + ", pro = " + stringExtra + ", lite = " + stringExtra2, new Object[0]);
                boolean z4 = intExtra == 1;
                boolean z7 = stringExtra != null && stringExtra2 == null;
                boolean z10 = stringExtra == null && stringExtra2 != null;
                if (z7) {
                    c2626b.f22199a = z4;
                    if (!z4) {
                        stringExtra = null;
                    }
                    c2626b.f22200c = stringExtra;
                    if (z4) {
                        l.u(Schedulers.single(), new s(c2626b, 5));
                    }
                    InterfaceC2629e interfaceC2629e2 = c2626b.f22204i;
                    if (interfaceC2629e2 != null) {
                        if (z4) {
                            if (c2626b.b) {
                                interfaceC2629e2.W3(false);
                            }
                            c2626b.f22204i.W3(true);
                        } else {
                            interfaceC2629e2.W3(false);
                            if (c2626b.b) {
                                c2626b.f22204i.W3(true);
                            }
                        }
                    }
                }
                if (z10) {
                    c2626b.b = z4;
                    if (!z4) {
                        stringExtra2 = null;
                    }
                    c2626b.d = stringExtra2;
                    if (c2626b.f22199a || (interfaceC2629e = c2626b.f22204i) == null) {
                        return;
                    }
                    interfaceC2629e.W3(c2626b.b);
                }
            }
        }
    }
}
