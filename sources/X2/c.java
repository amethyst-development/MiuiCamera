package X2;

import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.DownloadException;
import com.android.camera.log.Log;
import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.z;
import lf.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f10031a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f10032c;

    public /* synthetic */ c(AtomicInteger atomicInteger, h hVar, z zVar) {
        this.f10031a = atomicInteger;
        this.b = hVar;
        this.f10032c = zVar;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        Throwable it = (Throwable) obj;
        kotlin.jvm.internal.l.f(it, "it");
        if (it instanceof DownloadException) {
            DownloadException downloadException = (DownloadException) it;
            if ((downloadException.getError() instanceof DownloadException.a.d) || (downloadException.getError() instanceof DownloadException.a.g)) {
                AtomicInteger atomicInteger = this.f10031a;
                int andIncrement = atomicInteger.getAndIncrement();
                h hVar = this.b;
                if (andIncrement < hVar.b.f8147a) {
                    z zVar = this.f10032c;
                    if (zVar.f23421a) {
                        com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.a.f15318a.a(hVar);
                        zVar.f23421a = false;
                    }
                    String str = hVar.f10039a.f10028c;
                    int i10 = atomicInteger.get();
                    R2.e eVar = hVar.b;
                    Log.d(str, "delay retry " + i10 + " times by " + eVar.b + " ms", new Object[0]);
                    return Observable.timer(eVar.b, TimeUnit.MILLISECONDS);
                }
            }
        }
        return Observable.error(it);
    }
}
