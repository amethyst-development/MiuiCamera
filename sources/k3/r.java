package k3;

import A.C0627t1;
import android.graphics.Rect;
import com.android.camera.log.Log;
import java.util.Optional;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends t {
    @Override // k3.t
    public final void o(i iVar) {
        Optional.ofNullable(iVar.f23196a.getDisplay()).flatMap(new C0627t1(26)).ifPresent(new com.xiaomi.microfilm.dualcam.mode.g(this, 8));
        Log.d("ReversalSimpleLayout", "initSimpleLayout " + this.f23246q, new Object[0]);
        Rect rect = this.f23163a;
        this.f23245p = new Rect(rect.left, rect.top, this.f23246q.left, rect.bottom);
    }

    @Override // k3.t, k3.g
    public final k s() {
        return k.f23211l;
    }
}
