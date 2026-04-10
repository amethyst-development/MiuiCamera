package i1;

import A.W;
import V3.InterfaceC1064d;
import V3.c1;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import com.android.camera.features.mode.cosmeticmirror.ui.ZoomSeekBarCompat;
import com.android.camera.fragment.settings.CameraCommonPreferenceFragment;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.util.Iterator;
import java.util.Timer;
import jc.AbstractServiceC2814a;
import l2.C2863a;
import miuix.appcompat.internal.app.widget.ActionBarView;
import ob.C3107a;
import ob.k;
import ob.l;
import ob.m;
import ob.q;
import org.json.JSONObject;
import rb.e;
import v3.C3479w;
import wh.C3607a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22566a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ f(Object obj, int i10) {
        this.f22566a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22566a) {
            case 0:
                int i10 = ZoomSeekBarCompat.f13120g0;
                ZoomSeekBarCompat zoomSeekBarCompat = (ZoomSeekBarCompat) this.b;
                if ((zoomSeekBarCompat.f13145t & 1) != 0) {
                    zoomSeekBarCompat.f13145t = 1;
                    zoomSeekBarCompat.invalidate();
                    return;
                }
                return;
            case 1:
                ((AbstractServiceC2814a.BinderC0316a) this.b).b.a();
                return;
            case 2:
                C3607a c3607a = ((ActionBarView) this.b).f25002C0;
                if (c3607a != null) {
                    c3607a.d.setTextSize(0, c3607a.a());
                    return;
                }
                return;
            case 3:
                m mVar = (m) this.b;
                if (mVar.d.get() != null) {
                    mVar.b = (ConnectivityManager) Global.getApplication().getSystemService("connectivity");
                    mVar.f27191c = new l();
                    ConnectivityManager connectivityManager = mVar.b;
                    if (connectivityManager != null) {
                        try {
                            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), mVar.f27191c);
                            return;
                        } catch (Exception e) {
                            Log.d("SocketController", W.d(e, "registerWifiState: "), new Object[0]);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                q qVar = (q) this.b;
                C3107a c3107a = qVar.d;
                if (c3107a != null && c3107a.a() && !qVar.f27199g) {
                    C3107a c3107a2 = qVar.d;
                    c3107a2.getClass();
                    JSONObject jSONObject = new JSONObject();
                    C3107a.b(jSONObject, "type", 5);
                    c3107a2.e(jSONObject.toString());
                }
                Iterator it = qVar.b.iterator();
                while (it.hasNext()) {
                    ((k) it.next()).onClientHeartbeat();
                }
                return;
            case 5:
                e.f fVar = (e.f) this.b;
                synchronized (fVar.f27941a.f27929m) {
                    try {
                        for (rb.f fVar2 : fVar.f27941a.f27929m) {
                            if (fVar2 != null) {
                                fVar2.onServiceUnbind();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 6:
                ((c1) this.b).hideAlert();
                return;
            case 7:
                sd.c cVar = (sd.c) this.b;
                Timer timer = cVar.f28336c;
                if (timer != null) {
                    timer.cancel();
                    cVar.f28336c = null;
                    return;
                }
                return;
            case 8:
                int i11 = CameraCommonPreferenceFragment.f14565i0;
                CameraCommonPreferenceFragment cameraCommonPreferenceFragment = (CameraCommonPreferenceFragment) this.b;
                cameraCommonPreferenceFragment.f14555Y = true;
                cameraCommonPreferenceFragment.f14570h0.launch(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                return;
            default:
                ((C3479w) this.b).getClass();
                C3479w.d();
                InterfaceC1064d.impl().ifPresent(new C2863a(4));
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ f(AbstractServiceC2814a.BinderC0316a binderC0316a, Intent intent) {
        this.f22566a = 1;
        this.b = binderC0316a;
    }
}
