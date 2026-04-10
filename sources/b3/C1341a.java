package b3;

import com.android.camera.module.pano.PanoramaModule;
import io.reactivex.functions.Consumer;

/* JADX INFO: renamed from: b3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1341a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11346a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.module.pano.PanoramaModule.launchShootingTask():io.reactivex.disposables.Disposable] */
    public /* synthetic */ C1341a(int i10) {
        this.f11346a = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.pano.PanoramaModule.K9(java.lang.Throwable):void */
    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        Throwable th2 = (Throwable) obj;
        switch (this.f11346a) {
            case 0:
                th2.printStackTrace();
                break;
            default:
                PanoramaModule.lambda$launchShootingTask$4(th2);
                break;
        }
    }
}
