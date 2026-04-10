package k;

import com.google.android.material.internal.ViewUtils;
import h.C2661c;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {
    @Override // k.c
    public final void a(int i10) throws C2661c {
        if ((i10 & 256) > 0 && (i10 & 512) > 0) {
            throw new C2661c("IsStruct and IsArray options are mutually exclusive", 103);
        }
        if ((i10 & 2) > 0 && (i10 & ViewUtils.EDGE_TO_EDGE_FLAGS) > 0) {
            throw new C2661c("Structs and arrays can't have \"value\" options", 103);
        }
    }

    @Override // k.c
    public final int d() {
        return -2147475470;
    }

    public final boolean f() {
        return (this.f23122a & ViewUtils.EDGE_TO_EDGE_FLAGS) > 0;
    }

    public final void g(boolean z4) {
        e(256, z4);
    }
}
