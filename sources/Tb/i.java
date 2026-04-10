package Tb;

import A.N2;
import Nc.x;
import We.s;
import X2.h;
import android.content.SharedPreferences;
import b0.O;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.DownloadException;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import lf.l;
import okhttp3.Response;
import okhttp3.ResponseBody;
import r2.h;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8533a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f8533a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f8533a) {
            case 0:
                long jCurrentTimeMillis = System.currentTimeMillis();
                SharedPreferences sharedPreferences = (SharedPreferences) this.b;
                kotlin.jvm.internal.l.f(sharedPreferences, "<this>");
                SharedPreferences.Editor editor = sharedPreferences.edit();
                kotlin.jvm.internal.l.e(editor, "editor");
                editor.putLong("update_last_delay_date", jCurrentTimeMillis);
                editor.apply();
                return s.f9920a;
            case 1:
                final Response it = (Response) obj;
                kotlin.jvm.internal.l.f(it, "it");
                final X2.h hVar = (X2.h) this.b;
                X2.a aVar = hVar.f10039a;
                final com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.c cVar = new com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.c();
                String str = aVar.f10028c;
                cVar.f15320a = str;
                Log.d(str, N2.g("start NormalDownload in ", Thread.currentThread().getName()), new Object[0]);
                Observable observableFlatMap = Observable.create(new ObservableOnSubscribe() { // from class: R2.b
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter emitter) {
                        ResponseBody responseBodyBody;
                        com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.c cVar2 = cVar;
                        h hVar2 = hVar;
                        Response response = it;
                        kotlin.jvm.internal.l.f(emitter, "emitter");
                        try {
                            File fileA = com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.b.a(hVar2.f10039a);
                            cVar2.f15321c = fileA;
                            cVar2.b = com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.b.c(fileA);
                            responseBodyBody = response.body();
                        } catch (DownloadException e) {
                            emitter.onError(e);
                        }
                        if (responseBodyBody == null) {
                            throw new DownloadException("Response body is NULL", DownloadException.a.b.f15311a);
                        }
                        cVar2.d = responseBodyBody;
                        emitter.onNext(Boolean.valueOf(cVar2.a(hVar2, response)));
                        emitter.onComplete();
                    }
                }).flatMap(new x(new Bd.a(1, it, cVar, hVar), 2));
                kotlin.jvm.internal.l.e(observableFlatMap, "flatMap(...)");
                return observableFlatMap;
            default:
                return TopConfigItemUtil.getPortraitRepairItemBuilder$lambda$302$lambda$300((h.a) this.b, (O) obj);
        }
    }
}
