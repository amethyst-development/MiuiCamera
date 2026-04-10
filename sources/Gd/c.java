package Gd;

import Qc.a;
import Te.a;
import com.xiaomi.milab.videosdk.AudioExtraction;
import com.xiaomi.milab.videosdk.XmsContext;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3090a;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.f3090a) {
            case 0:
                Cc.b.b(2, "FUDataCenter", ((Throwable) obj).getMessage());
                break;
            default:
                Qc.a aVar = a.b.f8046a;
                AudioExtraction audioExtraction = aVar.f8043a;
                if (audioExtraction != null) {
                    audioExtraction.stop();
                    aVar.f8043a.release();
                    aVar.f8043a = null;
                }
                XmsContext.getInstance().setAudioExtractCallback(null);
                Te.a aVar2 = a.C0103a.f8632a;
                aVar2.d();
                aVar2.f8631g = false;
                break;
        }
    }
}
