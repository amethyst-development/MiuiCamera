package B2;

import A.N2;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.video.z;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import j3.C2791b;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.TimeoutException;
import org.jcodec.containers.mp4.boxes.MsrtBox;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements CompletableObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f1059a;
    public final /* synthetic */ b b;

    public c(b bVar, z zVar) {
        this.b = bVar;
        this.f1059a = zVar;
    }

    @Override // io.reactivex.CompletableObserver
    public final void onComplete() {
        Log.d("VoiceOnlineRecog", "onComplete ", new Object[0]);
        this.f1059a.a(this.b.b());
    }

    @Override // io.reactivex.CompletableObserver
    @JacocoForceIgnore
    public final void onError(@NonNull Throwable th2) {
        Log.d("VoiceOnlineRecog", "onError " + th2, new Object[0]);
        z zVar = this.f1059a;
        if (th2 instanceof TimeoutException) {
            String strP7 = zVar.f15824c.p7();
            Log.e("SubtitleAndVideoTagCont", N2.g("onTimeout, sub title  ", strP7), new Object[0]);
            boolean zIsEmpty = TextUtils.isEmpty(strP7);
            List<C2791b.a> list = zVar.f15823a;
            if (zIsEmpty) {
                Log.e("SubtitleAndVideoTagCont", "video subtitle is empty ", new Object[0]);
            } else {
                list.add(new C2791b.a("com.xiaomi.support_subtitle", MsrtBox.fourcc(), strP7.getBytes(StandardCharsets.UTF_8)));
            }
            zVar.b.a(list);
        }
        this.b.d();
    }

    @Override // io.reactivex.CompletableObserver
    public final void onSubscribe(@NonNull Disposable disposable) {
    }
}
