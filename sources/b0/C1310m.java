package b0;

import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.log.Log;
import java.util.List;

/* JADX INFO: renamed from: b0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1310m implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11299a = 0;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1327v f11300c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C1310m(C1327v c1327v, List list) {
        this.f11300c = c1327v;
        this.b = list;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f11299a) {
            case 0:
                return C1327v.r(this.f11300c, this.b, (d0.d) obj);
            default:
                ComponentRunningTiltValue it = (ComponentRunningTiltValue) obj;
                kotlin.jvm.internal.l.f(it, "it");
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12814z = 0;
                dVar.f12804p = "228";
                dVar.f12793c = O9.c.ic_vector_config_tilt_top_mm;
                dVar.f12799k = O9.f.config_name_tilt;
                this.b.add(dVar);
                Log.d(this.f11300c.TAG, "addTiltItem", new Object[0]);
                return We.s.f9920a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C1310m(List list, C1327v c1327v) {
        this.b = list;
        this.f11300c = c1327v;
    }
}
