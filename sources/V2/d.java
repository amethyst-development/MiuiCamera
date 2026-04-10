package V2;

import A.A2;
import A.W0;
import A3.C0671c2;
import Bg.n;
import Nc.w;
import P2.a;
import S2.a;
import Tb.i;
import V3.InterfaceC1098u0;
import V3.c1;
import We.s;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.MarketDownloadInfo;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.MarketResponse;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.z;
import lf.l;
import z8.C3763c;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8952a;
    public final /* synthetic */ String b;

    public /* synthetic */ d(String str, int i10) {
        this.f8952a = i10;
        this.b = str;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = 3;
        int i11 = 4;
        int i12 = 0;
        int i13 = 2;
        int i14 = 1;
        switch (this.f8952a) {
            case 0:
                String str = this.b;
                MarketResponse it = (MarketResponse) obj;
                kotlin.jvm.internal.l.f(it, "it");
                String fileHash = ((MarketDownloadInfo) it.getApiData()).getFileHash();
                kotlin.jvm.internal.l.c(fileHash);
                if (fileHash.length() != 40) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                byte[] bArr = new byte[fileHash.length() / 2];
                int length = fileHash.length();
                for (int i15 = 0; i15 < length; i15++) {
                    char cCharAt = fileHash.charAt(i15);
                    C0671c2.d(16);
                    int iDigit = Character.digit((int) cCharAt, 16);
                    Integer numValueOf = Integer.valueOf(iDigit);
                    if (iDigit < 0) {
                        numValueOf = null;
                    }
                    int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
                    if (iIntValue == -1) {
                        throw new IllegalArgumentException(fileHash.concat(" is not a hex string").toString());
                    }
                    int i16 = i15 / 2;
                    bArr[i16] = (byte) (((byte) (iIntValue << (i15 % 2 == 0 ? 4 : 0))) | bArr[i16]);
                }
                a.C0085a c0085a = new a.C0085a(bArr);
                String downloadUrl = ((MarketDownloadInfo) it.getApiData()).getDownloadUrl();
                kotlin.jvm.internal.l.e(downloadUrl, "getDownloadUrl(...)");
                X2.a aVar = new X2.a(downloadUrl, str, c0085a);
                Map<String, String> map = R2.a.f8141a;
                R2.e eVar = new R2.e(3, 1000L);
                S2.b bVar = S2.b.f8380a;
                ThreadPoolExecutor threadPoolExecutor = R2.a.b;
                kotlin.jvm.internal.l.f(threadPoolExecutor, "threadPoolExecutor");
                LinkedHashMap linkedHashMap = S2.b.b;
                if (linkedHashMap.get(threadPoolExecutor) == null) {
                    synchronized (bVar) {
                        try {
                            if (linkedHashMap.get(threadPoolExecutor) == null) {
                                linkedHashMap.put(threadPoolExecutor, new S2.a(threadPoolExecutor.getCorePoolSize(), threadPoolExecutor));
                            }
                            s sVar = s.f9920a;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                Object obj2 = linkedHashMap.get(threadPoolExecutor);
                kotlin.jvm.internal.l.c(obj2);
                S2.a aVar2 = (S2.a) obj2;
                com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.a aVar3 = com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.a.f15318a;
                final X2.h hVar = new X2.h(aVar, aVar2, eVar);
                String str2 = aVar.f10028c;
                a.b bVar2 = hVar.f10040c;
                Log.d(str2, "start with retry config " + eVar + " " + aVar + " \nwith scheduler" + bVar2 + " \nPriorityScheduler " + aVar2, new Object[0]);
                final z zVar = new z();
                final B b = new B();
                final B b4 = new B();
                Observable observableDoFinally = Observable.just(aVar).observeOn(bVar2).flatMap(new G3.c(new X2.b(i12, b, hVar), i13)).doOnNext(new F1.z(new Tb.h(i14, hVar, zVar, b4), i10)).flatMap(new w(new i(hVar, i14), i14)).retryWhen(new W0(new X2.g(i12, hVar, zVar), 5)).doOnError(new A2(new n(hVar, i14), i11)).doOnComplete(new Action() { // from class: X2.e
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        long jCurrentTimeMillis = System.currentTimeMillis() - b.f23409a;
                        String str3 = hVar.f10039a.f10028c;
                        B b10 = b4;
                        Log.d(str3, "\n----------\n    download success!\n    [total length]: " + Ag.a.p(b10.f23409a) + " \n    [total time]: " + jCurrentTimeMillis + " ms \n    [average speed]:" + (b10.f23409a / jCurrentTimeMillis) + " kps\n----------\n", new Object[0]);
                    }
                }).doFinally(new Action() { // from class: X2.f
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        if (zVar.f23421a) {
                            h hVar2 = hVar;
                            hVar2.getClass();
                            com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.a.f15318a.a(hVar2);
                        }
                    }
                });
                kotlin.jvm.internal.l.e(observableDoFinally, "doFinally(...)");
                return new C3763c(observableDoFinally);
            case 1:
                InterfaceC1098u0 it2 = (InterfaceC1098u0) obj;
                kotlin.jvm.internal.l.f(it2, "it");
                it2.fd(this.b);
                return s.f9920a;
            default:
                return TopConfigItemUtil.getApertureItemBuilder$lambda$83$lambda$81$lambda$77(this.b, (c1) obj);
        }
    }
}
