package Bd;

import A.C0618r2;
import A.Z0;
import We.s;
import X2.h;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.DownloadException;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.Progress;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.c;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.net.HttpHeaders;
import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.functions.BiConsumer;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.Callable;
import lf.l;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Okio;
import okio.Okio__JvmOkioKt;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import zd.e;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1097a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1098c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(int i10, Object obj, Object obj2, Object obj3) {
        this.f1097a = i10;
        this.b = obj;
        this.f1098c = obj2;
        this.d = obj3;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f1097a) {
            case 0:
                HashMap<e, zd.b> map = ((c) this.b).b;
                zd.b bVar = zd.b.f30762c;
                e eVar = (e) this.f1098c;
                map.put(eVar, bVar);
                ((T0.b) this.d).c(eVar);
                return s.f9920a;
            default:
                Boolean it = (Boolean) obj;
                kotlin.jvm.internal.l.f(it, "it");
                boolean zBooleanValue = it.booleanValue();
                final Response response = (Response) this.b;
                if (zBooleanValue) {
                    return Observable.just(new Progress(Bg.l.h(response), Bg.l.h(response), false, 4, null));
                }
                final com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.c cVar = (com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.c) this.f1098c;
                final ResponseBody responseBody = cVar.d;
                if (responseBody == null) {
                    kotlin.jvm.internal.l.n(TtmlNode.TAG_BODY);
                    throw null;
                }
                final Progress progress = new Progress(0L, Bg.l.h(response), kotlin.jvm.internal.l.a(Response.header$default(response, HttpHeaders.TRANSFER_ENCODING, null, 2, null), "chunked"), 1, null);
                Callable callable = new Callable() { // from class: R2.c
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        BufferedSource source = responseBody.getSource();
                        File file = cVar.b;
                        if (file != null) {
                            return new c.a(source, Okio.buffer(Okio__JvmOkioKt.sink$default(file, false, 1, null)));
                        }
                        kotlin.jvm.internal.l.n("shadowFile");
                        throw null;
                    }
                };
                final h hVar = (h) this.d;
                Observable observableGenerate = Observable.generate(callable, new BiConsumer() { // from class: R2.d
                    @Override // io.reactivex.functions.BiConsumer
                    public final void accept(Object obj2, Object obj3) {
                        com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.c cVar2 = cVar;
                        Progress progress2 = progress;
                        h hVar2 = hVar;
                        Response response2 = response;
                        c.a aVar = (c.a) obj2;
                        Emitter emitter = (Emitter) obj3;
                        try {
                            long j10 = aVar.f15322a.read(aVar.f15323c, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER);
                            BufferedSink bufferedSink = aVar.b;
                            if (j10 != -1) {
                                bufferedSink.emit();
                                progress2.setDownloadSize(progress2.getDownloadSize() + j10);
                                emitter.onNext(progress2);
                                Log.d(cVar2.f15320a, " " + progress2.percentStr(), new Object[0]);
                                return;
                            }
                            bufferedSink.flush();
                            Log.d(cVar2.f15320a, "download finish", new Object[0]);
                            File file = cVar2.b;
                            if (file == null) {
                                kotlin.jvm.internal.l.n("shadowFile");
                                throw null;
                            }
                            if (!Eh.a.j(file, hVar2, response2)) {
                                if (cVar2.e) {
                                    return;
                                }
                                Log.e(cVar2.f15320a, "validate failed, download onError", new Object[0]);
                                emitter.onError(new DownloadException("Validate failed", DownloadException.a.h.f15317a));
                                return;
                            }
                            Log.d(cVar2.f15320a, "validate success", new Object[0]);
                            File file2 = cVar2.b;
                            if (file2 == null) {
                                kotlin.jvm.internal.l.n("shadowFile");
                                throw null;
                            }
                            File file3 = cVar2.f15321c;
                            if (file3 == null) {
                                kotlin.jvm.internal.l.n("destinationfile");
                                throw null;
                            }
                            if (file2.renameTo(file3)) {
                                Log.d(cVar2.f15320a, "rename success", new Object[0]);
                                emitter.onComplete();
                            } else {
                                if (cVar2.e) {
                                    return;
                                }
                                emitter.onError(new DownloadException("downloaded file rename failed", DownloadException.a.C0213a.f15310a));
                            }
                        } catch (IOException e) {
                            if (cVar2.e) {
                                return;
                            }
                            emitter.onError(e);
                        }
                    }
                }, new Z0(1));
                kotlin.jvm.internal.l.e(observableGenerate, "generate(...)");
                return observableGenerate.doOnDispose(new C0618r2(cVar, 1));
        }
    }
}
