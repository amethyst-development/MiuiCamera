package A3;

import S3.g;
import androidx.annotation.NonNull;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.log.Log;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class u2 implements V3.K0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap f828a;

    @Override // V3.K0
    public final void B0(@NonNull BasePanelFragment basePanelFragment, @NonNull String str) {
        Log.d("PopPanelStateImpl", "unRegister key " + str + ", expandable " + basePanelFragment, new Object[0]);
        List list = (List) this.f828a.get(str);
        if (list != null) {
            list.remove(basePanelFragment);
        }
    }

    @Override // V3.K0
    public final void Qh(@NonNull BasePanelFragment basePanelFragment, @NonNull String str) {
        Log.d("PopPanelStateImpl", "register key " + str + ", expandable " + basePanelFragment, new Object[0]);
        ((List) this.f828a.computeIfAbsent(str, new H0(2))).add(basePanelFragment);
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(V3.K0.class, this);
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(V3.K0.class, this);
        this.f828a.clear();
    }
}
