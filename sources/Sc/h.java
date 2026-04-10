package Sc;

import androidx.view.ComponentActivity$activityResultRegistry$1;
import androidx.view.result.contract.ActivityResultContract;
import com.android.camera.log.FileLogger;
import com.xiaomi.milive.data.EffectItem;
import com.xiaomi.milive.ui.FragmentLiveTemplate;
import com.xiaomi.milive.ui.LiveEffectAdapter;
import pb.C3154a;
import rb.e;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8409a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8410c;
    public final /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ h(Object obj, int i10, int i11, Object obj2) {
        this.f8409a = i11;
        this.f8410c = obj;
        this.b = i10;
        this.d = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.activity.ComponentActivity$activityResultRegistry$1.c(androidx.activity.ComponentActivity$activityResultRegistry$1, int, androidx.activity.result.contract.ActivityResultContract$SynchronousResult):void */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8409a) {
            case 0:
                Boolean bool = Boolean.FALSE;
                LiveEffectAdapter liveEffectAdapter = (LiveEffectAdapter) this.f8410c;
                int i10 = this.b;
                liveEffectAdapter.notifyItemChanged(i10, bool);
                FragmentLiveTemplate fragmentLiveTemplate = liveEffectAdapter.f19333a;
                if (fragmentLiveTemplate.f19329p == ((EffectItem) this.d)) {
                    fragmentLiveTemplate.Zh(i10);
                    return;
                }
                return;
            case 1:
                ComponentActivity$activityResultRegistry$1.onLaunch$lambda$0((ComponentActivity$activityResultRegistry$1) this.f8410c, this.b, (ActivityResultContract.SynchronousResult) this.d);
                return;
            case 2:
                FileLogger.lambda$i$7((String) this.f8410c, this.b, (String) this.d);
                return;
            default:
                e.f fVar = (e.f) this.f8410c;
                C3154a c3154a = (C3154a) this.d;
                int i11 = this.b;
                synchronized (rb.e.this.f27929m) {
                    try {
                        for (rb.f fVar2 : rb.e.this.f27929m) {
                            if (fVar2 != null) {
                                fVar2.onEndpointFound(c3154a, i11);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ h(e.f fVar, C3154a c3154a, int i10) {
        this.f8409a = 3;
        this.f8410c = fVar;
        this.d = c3154a;
        this.b = i10;
    }
}
