package Pa;

import Cd.f;
import Qa.b;
import Qa.c;
import We.k;
import We.l;
import We.n;
import androidx.collection.LruCache;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import com.android.camera.log.Log;
import com.xiaomi.camera.location.BaiduAddress;
import com.xiaomi.camera.location.internal.BaseResponse;
import com.xiaomi.onetrack.util.ab;
import java.util.LinkedHashMap;
import org.apache.poi.ss.usermodel.DateUtil;
import vj.u;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Qa.b<String, BaiduAddress> f7925c = new Qa.b<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f7926a;
    public final n b = Ag.a.w(new Cd.d(6));

    public c(f fVar) {
        this.f7926a = fVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(c cVar, double d, double d10, AbstractC1446c abstractC1446c) {
        b bVar;
        f fVar;
        d dVar;
        String str;
        Object objA;
        BaiduAddress baiduAddress;
        cVar.getClass();
        if (abstractC1446c instanceof b) {
            bVar = (b) abstractC1446c;
            int i10 = bVar.e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(cVar, abstractC1446c);
            }
        }
        Object obj = bVar.f7924c;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = bVar.e;
        f fVar2 = cVar.f7926a;
        Qa.b<String, BaiduAddress> bVar2 = f7925c;
        if (i11 == 0) {
            l.b(obj);
            d dVar2 = new d(0);
            dVar2.b = System.currentTimeMillis();
            double dPow = (int) Math.pow(10.0d, 4);
            String key = ((d * dPow) / dPow) + ab.b + ((d10 * dPow) / dPow);
            bVar2.getClass();
            kotlin.jvm.internal.l.f(key, "key");
            LruCache<String, b.a<BaiduAddress>> lruCache = bVar2.f8037a;
            b.a<BaiduAddress> aVar = lruCache.get(key);
            if (aVar != null) {
                fVar = fVar2;
                if (System.currentTimeMillis() - aVar.b <= DateUtil.DAY_MILLISECONDS) {
                    b.a<BaiduAddress> aVar2 = lruCache.get(key);
                    dVar2.e = aVar2 != null ? aVar2.f8038a : null;
                    dVar2.d = true;
                    dVar2.f7927a = true;
                    dVar2.f7928c = System.currentTimeMillis() - dVar2.b;
                    Log.d("MiGeocoder", "getFromLocation: hitCache with responseInfo - " + dVar2, new Object[0]);
                    return dVar2;
                }
            } else {
                fVar = fVar2;
            }
            Qa.c cVar2 = (Qa.c) cVar.b.getValue();
            try {
                c.a aVar3 = Qa.c.f8039a;
                f fVar3 = fVar;
                String str2 = (String) fVar3.b;
                String str3 = (String) fVar3.f1716a;
                aVar3.getClass();
                LinkedHashMap linkedHashMapA = c.a.a(d, d10, str2, str3);
                bVar.f7923a = dVar2;
                bVar.b = key;
                bVar.e = 1;
                Object objA2 = cVar2.a(linkedHashMapA, bVar);
                if (objA2 == enumC1371a) {
                    return enumC1371a;
                }
                dVar = dVar2;
                str = key;
                obj = objA2;
            } catch (Throwable th2) {
                th = th2;
                dVar = dVar2;
                str = key;
                objA = l.a(th);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = bVar.b;
            dVar = bVar.f7923a;
            try {
                l.b(obj);
            } catch (Throwable th3) {
                th = th3;
                objA = l.a(th);
            }
        }
        u uVar = (u) obj;
        Log.d("MiGeocoder", "getFromLocation: response code is " + uVar.f29770a.code() + ", msg is " + uVar.f29770a.message(), new Object[0]);
        objA = (BaseResponse) uVar.b;
        String key2 = str;
        d dVar3 = dVar;
        boolean z4 = objA instanceof k.a;
        BaseResponse baseResponse = (BaseResponse) (z4 ? null : objA);
        if (baseResponse != null && (baiduAddress = (BaiduAddress) baseResponse.getResult()) != null) {
            dVar3.e = baiduAddress;
            bVar2.getClass();
            kotlin.jvm.internal.l.f(key2, "key");
            bVar2.f8037a.put(key2, new b.a<>(baiduAddress, System.currentTimeMillis()));
        }
        dVar3.f7927a = !z4;
        dVar3.f7928c = System.currentTimeMillis() - dVar3.b;
        Log.d("MiGeocoder", "getFromLocation: new request with responseInfo - " + dVar3, new Object[0]);
        return dVar3;
    }
}
