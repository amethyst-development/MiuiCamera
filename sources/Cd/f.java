package Cd;

import A3.B2;
import com.faceunity.toolbox.async.FUSerialScheduler;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1716a;
    public Object b;

    public void a() {
        FUSerialScheduler fUSerialScheduler;
        FUSerialScheduler fUSerialScheduler2;
        e eVar = (e) this.f1716a;
        if (eVar != null && (fUSerialScheduler2 = eVar.b) != null) {
            fUSerialScheduler2.execute(new B2(eVar, 1));
        }
        e eVar2 = (e) this.f1716a;
        if (eVar2 != null) {
            eVar2.b = null;
        }
        this.f1716a = null;
        e eVar3 = (e) this.b;
        if (eVar3 != null && (fUSerialScheduler = eVar3.b) != null) {
            fUSerialScheduler.execute(new B2(eVar3, 1));
        }
        e eVar4 = (e) this.b;
        if (eVar4 != null) {
            eVar4.b = null;
        }
        this.b = null;
    }
}
