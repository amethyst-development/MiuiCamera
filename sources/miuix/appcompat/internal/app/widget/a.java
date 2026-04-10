package miuix.appcompat.internal.app.widget;

import V3.InterfaceC1064d;
import V3.c1;
import android.app.Application;
import android.content.ComponentName;
import com.android.camera.R;
import com.android.camera.fragment.settings.common.OtherSettingFragments;
import com.android.camera.fragment.top.C1527n;
import com.android.camera.log.LogU;
import com.android.camera.storage.PriorityStorageBroadcastReceiver;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import com.xiaomi.camera.basic.Global;
import f0.t0;
import java.util.ArrayList;
import qb.c;
import y9.C3706c;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25216a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f25216a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25216a) {
            case 0:
                ((b) this.b).o();
                return;
            case 1:
                c.i iVar = (c.i) this.b;
                synchronized (qb.c.this.f27684l) {
                    try {
                        for (qb.b bVar : qb.c.this.f27684l) {
                            if (bVar != null) {
                                bVar.onServiceBind();
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 2:
                InterfaceC1064d.impl().ifPresent(new com.android.camera.features.mode.capture.f(8));
                c1.impl().ifPresent(new C1527n(29));
                ((t0) this.b).f21966i = false;
                return;
            case 3:
                ArrayList arrayList = OtherSettingFragments.f14599f0;
                OtherSettingFragments otherSettingFragments = (OtherSettingFragments) this.b;
                otherSettingFragments.getClass();
                G4.a.b(1, "attr_restore");
                LogU.i("OtherSettingFragments", "restorePreferences onClick positive");
                OtherSettingFragments.vi(false);
                boolean z4 = otherSettingFragments.getResources().getBoolean(R.bool.b75);
                int i10 = PriorityStorageBroadcastReceiver.f15887a;
                Application application = Global.getApplication();
                application.getPackageManager().setComponentEnabledSetting(new ComponentName(application, (Class<?>) PriorityStorageBroadcastReceiver.class), z4 ? 1 : 2, 1);
                otherSettingFragments.Yf();
                LogU.i("OtherSettingFragments", "restorePreferences onClick positive");
                return;
            default:
                C3706c c3706c = (C3706c) this.b;
                StreamTextureView streamTextureView = c3706c.f30314o;
                if (streamTextureView != null) {
                    streamTextureView.onRemoteRecodingState(c3706c.f30317r.d);
                    StringBuilder sb2 = c3706c.f30318s;
                    sb2.setLength(0);
                    byte b = c3706c.f30317r.b;
                    String str = "UNKNOWN";
                    sb2.append(b == 0 ? "720P" : b == 1 ? "1080P" : b == 2 ? "4K" : b == 3 ? "8K" : "UNKNOWN");
                    sb2.append("/");
                    byte b4 = c3706c.f30317r.f30327c;
                    if (b4 == 0) {
                        str = "24FPS";
                    } else if (b4 == 1) {
                        str = "30FPS";
                    } else if (b4 == 2) {
                        str = "60FPS";
                    } else if (b4 == 3) {
                        str = "120FPS";
                    }
                    sb2.append(str);
                    c3706c.f30314o.onRemoteCameraParam(sb2.toString());
                    return;
                }
                return;
        }
    }
}
