package Pa;

import K2.j;
import com.xiaomi.camera.location.BaiduAddress;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7927a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f7928c;
    public boolean d;
    public BaiduAddress e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f7927a == dVar.f7927a && this.b == dVar.b && this.f7928c == dVar.f7928c && this.d == dVar.d && l.a(this.e, dVar.e);
    }

    public final int hashCode() {
        int iE = j.e(j.d(j.d(Boolean.hashCode(this.f7927a) * 31, 31, this.b), 31, this.f7928c), 31, this.d);
        BaiduAddress baiduAddress = this.e;
        return iE + (baiduAddress == null ? 0 : baiduAddress.hashCode());
    }

    public final String toString() {
        List<BaiduAddress.Poi> pois;
        boolean z4 = this.f7927a;
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH).format(Long.valueOf(this.b));
        long j10 = this.f7928c;
        boolean z7 = this.d;
        BaiduAddress baiduAddress = this.e;
        return "{success:" + z4 + ", requestStartTime:" + str + ", costTime:" + j10 + "ms, hitCache:" + z7 + ", pois.size:" + ((baiduAddress == null || (pois = baiduAddress.getPois()) == null) ? null : Integer.valueOf(pois.size())) + "}";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public d(int i10) {
        this.f7927a = false;
        this.b = 0L;
        this.f7928c = 0L;
        this.d = false;
        this.e = null;
    }
}
