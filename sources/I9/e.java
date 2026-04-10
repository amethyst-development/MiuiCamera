package I9;

import Eg.C0833f;
import af.C1192i;
import com.xiaomi.camera.cloudconfig.mivi.data.entity.MiviInfo4Entity;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile MiviInfo4Entity f3737a;

    public final synchronized MiviInfo4Entity a() {
        MiviInfo4Entity miviInfo4Entity;
        miviInfo4Entity = this.f3737a;
        if (miviInfo4Entity == null) {
            miviInfo4Entity = (MiviInfo4Entity) C0833f.c(C1192i.f10857a, new d(2, null));
            if (miviInfo4Entity != null) {
                this.f3737a = miviInfo4Entity;
            } else {
                miviInfo4Entity = null;
            }
        }
        return miviInfo4Entity;
    }
}
