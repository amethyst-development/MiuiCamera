package Jc;

import A.W;
import K2.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4069a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4070c;

    public a(long j10, String deviceType, boolean z4) {
        l.f(deviceType, "deviceType");
        this.f4069a = j10;
        this.b = z4;
        this.f4070c = deviceType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f4069a == aVar.f4069a && this.b == aVar.b && l.a(this.f4070c, aVar.f4070c);
    }

    public final int hashCode() {
        return this.f4070c.hashCode() + j.e(Long.hashCode(this.f4069a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FrontBackTrackInfo(videoRecordTime=");
        sb2.append(this.f4069a);
        sb2.append(", hasMiniComposeType=");
        sb2.append(this.b);
        sb2.append(", deviceType=");
        return W.h(sb2, this.f4070c, ")");
    }
}
