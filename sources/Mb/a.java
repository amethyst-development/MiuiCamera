package Mb;

import A.C0594m2;
import A.S;
import K2.j;
import android.view.KeyEvent;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5246a;
    public final KeyEvent b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5247c;
    public final int d;
    public final boolean e;

    public a(boolean z4, KeyEvent event, boolean z7, int i10, boolean z10) {
        l.f(event, "event");
        this.f5246a = z4;
        this.b = event;
        this.f5247c = z7;
        this.d = i10;
        this.e = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f5246a == aVar.f5246a && l.a(this.b, aVar.b) && this.f5247c == aVar.f5247c && this.d == aVar.d && this.e == aVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + C0594m2.a(this.d, j.e((this.b.hashCode() + (Boolean.hashCode(this.f5246a) * 31)) * 31, 31, this.f5247c), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyExternalBean(isRecordStarted=");
        sb2.append(this.f5246a);
        sb2.append(", event=");
        sb2.append(this.b);
        sb2.append(", isLongPress=");
        sb2.append(this.f5247c);
        sb2.append(", triggerMode=");
        sb2.append(this.d);
        sb2.append(", inAllRecordModeSet=");
        return S.j(sb2, this.e, ")");
    }
}
