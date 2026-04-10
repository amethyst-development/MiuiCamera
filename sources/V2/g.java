package V2;

import com.android.camera.log.Log;
import com.android.camera.module.pano.PanoramaModule;
import com.miui.mediaeditor.apiservice.exception.ApiException;
import io.reactivex.functions.Consumer;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8955a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f8956c;

    public /* synthetic */ g(Object obj, Serializable serializable, int i10) {
        this.f8955a = i10;
        this.b = obj;
        this.f8956c = serializable;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        switch (this.f8955a) {
            case 0:
                Log.e("MarketFontRequestManager", "download error", (ApiException) obj);
                ((W2.d) this.b).b((String) this.f8956c);
                break;
            default:
                ((PanoramaModule) this.b).lambda$launchShootingTask$3((AtomicReference) this.f8956c, (Boolean) obj);
                break;
        }
    }
}
