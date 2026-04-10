package V4;

import A.W;
import com.android.camera.fragment.beauty.C1497p;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8974a;
    public final C1497p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8975c;

    public e(boolean z4, C1497p beautyValues, String kaleidoscope) {
        l.f(beautyValues, "beautyValues");
        l.f(kaleidoscope, "kaleidoscope");
        this.f8974a = z4;
        this.b = beautyValues;
        this.f8975c = kaleidoscope;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f8974a == eVar.f8974a && l.a(this.b, eVar.b) && l.a(this.f8975c, eVar.f8975c);
    }

    public final int hashCode() {
        return this.f8975c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.f8974a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MiLiveRecordingTrackBean(isFrontCamera=");
        sb2.append(this.f8974a);
        sb2.append(", beautyValues=");
        sb2.append(this.b);
        sb2.append(", kaleidoscope=");
        return W.h(sb2, this.f8975c, ")");
    }
}
