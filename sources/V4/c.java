package V4;

import A.W;
import A3.H2;
import K2.j;
import com.android.camera.fragment.beauty.C1497p;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8967a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1497p f8968c;
    public final boolean d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f8969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f8970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f8971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f8972i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f8973j;

    public c(String str, boolean z4, C1497p c1497p, boolean z7, boolean z10, long j10, boolean z11, String str2, String pageId, String operateState) {
        l.f(pageId, "pageId");
        l.f(operateState, "operateState");
        this.f8967a = str;
        this.b = z4;
        this.f8968c = c1497p;
        this.d = z7;
        this.e = z10;
        this.f8969f = j10;
        this.f8970g = z11;
        this.f8971h = str2;
        this.f8972i = pageId;
        this.f8973j = operateState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return l.a(this.f8967a, cVar.f8967a) && this.b == cVar.b && l.a(this.f8968c, cVar.f8968c) && this.d == cVar.d && this.e == cVar.e && this.f8969f == cVar.f8969f && this.f8970g == cVar.f8970g && l.a(this.f8971h, cVar.f8971h) && l.a(this.f8972i, cVar.f8972i) && l.a(this.f8973j, cVar.f8973j);
    }

    public final int hashCode() {
        return this.f8973j.hashCode() + H2.b(H2.b(j.e(j.d(j.e(j.e((this.f8968c.hashCode() + j.e(this.f8967a.hashCode() * 31, 31, this.b)) * 31, 31, this.d), 31, this.e), 31, this.f8969f), 31, this.f8970g), 31, this.f8971h), 31, this.f8972i);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MiLiveMasterRecordingTrackBean(effectName=");
        sb2.append(this.f8967a);
        sb2.append(", loop=");
        sb2.append(this.b);
        sb2.append(", beautyValues=");
        sb2.append(this.f8968c);
        sb2.append(", isFrontCamera=");
        sb2.append(this.d);
        sb2.append(", espDisplayOn=");
        sb2.append(this.e);
        sb2.append(", duration=");
        sb2.append(this.f8969f);
        sb2.append(", hasOriginal=");
        sb2.append(this.f8970g);
        sb2.append(", musicTypeValue=");
        sb2.append(this.f8971h);
        sb2.append(", pageId=");
        sb2.append(this.f8972i);
        sb2.append(", operateState=");
        return W.h(sb2, this.f8973j, ")");
    }
}
