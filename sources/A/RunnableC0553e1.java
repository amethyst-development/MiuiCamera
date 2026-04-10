package A;

import Te.a;
import V3.InterfaceC1065d0;
import com.android.camera.Camera;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.module.BaseModule;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import miuix.appcompat.app.AlertDialog;
import w7.C3593b;

/* JADX INFO: renamed from: A.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0553e1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f289a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A.h1.run():void, Hc.c.j():void, com.android.camera.module.BaseModule.exitAutoHibernation():void, com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker.await():void, com.xiaomi.camera.rx.CameraSchedulers.<clinit>():void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon.Td():void] */
    public /* synthetic */ RunnableC0553e1(int i10) {
        this.f289a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        char c6 = 1;
        switch (this.f289a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                boolean z4 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.f4()) {
                    V3.L0.impl().ifPresent(new F(c6 == true ? 1 : 0));
                }
                break;
            case 1:
                CameraSchedulers.lambda$static$1();
                break;
            case 2:
                ImagePrinterManger.f13154a.getClass();
                break;
            case 3:
                a.C0103a.f8632a.d.stopPreviewRecording();
                break;
            case 4:
                AlertDialog alertDialog = L9.q.f4847a;
                P.i("pref_camera_download_hint_check_on_wifi_checked_key", alertDialog != null && alertDialog.g());
                L9.q.f4847a = null;
                break;
            case 5:
                Z.a.i().m("pref_cinematic_intell_dolly_no_bokeh_tips", true);
                break;
            case 6:
                BaseModule.lambda$exitAutoHibernation$26();
                break;
            case 7:
                CrashlyticsWorker.lambda$await$6();
                break;
            default:
                CompositeDisposable compositeDisposable = FragmentFu2Emoticon.f19555W;
                InterfaceC1065d0.impl().ifPresent(new Wc.a(29));
                break;
        }
    }
}
