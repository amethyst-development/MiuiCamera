package Me;

import androidx.annotation.WorkerThread;
import com.xiaomi.renderengine.log.LogRE;

/* JADX INFO: loaded from: classes6.dex */
public final class G extends AbstractC0940g {
    @Override // Me.t
    public final De.d a() {
        return De.d.f1971w;
    }

    @Override // Me.AbstractC0940g, Me.t
    @WorkerThread
    public final void b(Be.k kVar) throws Throwable {
        super.b(kVar);
        LogRE.w("VibranceFilterRenderer", "start onAttach");
    }

    @Override // Me.AbstractC0940g, Me.t
    @WorkerThread
    public final void d() {
        super.d();
        LogRE.w("VibranceFilterRenderer", "start onDetach");
    }
}
