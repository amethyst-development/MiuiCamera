package Me;

import androidx.annotation.Nullable;
import com.xiaomi.renderengine.log.LogRE;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<De.d, t> f5557a = new HashMap<>();

    public final synchronized void a() {
        this.f5557a.clear();
        LogRE.d("RendererPool", "clearAllRenderer");
    }

    @Nullable
    public final synchronized t b(De.d dVar) {
        t tVarJ;
        tVarJ = this.f5557a.get(dVar);
        if (tVarJ == null && (tVarJ = Ag.a.j(dVar)) != null) {
            this.f5557a.put(dVar, tVarJ);
        }
        return tVarJ;
    }
}
