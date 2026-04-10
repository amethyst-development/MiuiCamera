package k;

import com.google.android.exoplayer2.C;
import h.C2661c;

/* JADX INFO: loaded from: classes.dex */
public final class f extends c {
    public int b = 2048;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23123c = "\n";
    public String d = "  ";

    public final Object clone() throws CloneNotSupportedException {
        try {
            f fVar = new f(this.f23122a);
            fVar.b = 2048;
            fVar.f23123c = "\n";
            fVar.d = "  ";
            fVar.d = this.d;
            fVar.f23123c = this.f23123c;
            fVar.b = this.b;
            return fVar;
        } catch (C2661c unused) {
            return null;
        }
    }

    @Override // k.c
    public final int d() {
        return 13168;
    }

    public final String f() {
        int i10 = this.f23122a;
        return (i10 & 3) == 2 ? "UTF-16BE" : (i10 & 3) == 3 ? C.UTF16LE_NAME : "UTF-8";
    }
}
