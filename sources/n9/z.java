package n9;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;
import n9.r;

/* JADX INFO: loaded from: classes4.dex */
public final class z extends Lambda implements lf.l<com.xiaomi.cam.watermark.b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r.a f26737a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(r.a aVar) {
        super(1);
        this.f26737a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    @Override // lf.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean invoke(com.xiaomi.cam.watermark.b bVar) {
        boolean z4;
        boolean z7;
        com.xiaomi.cam.watermark.b it = bVar;
        kotlin.jvm.internal.l.f(it, "it");
        xc.d dVar = it.l().f28812c.f30041g;
        String str = dVar.f30052f;
        ArrayList arrayList = dVar.f30053g;
        int length = str.length();
        r.a aVar = this.f26737a;
        if (length <= 0) {
            z4 = false;
        } else {
            if (!str.equalsIgnoreCase(aVar != null ? aVar.d : null)) {
                z4 = true;
            }
        }
        if (arrayList.isEmpty() || arrayList.isEmpty()) {
            z7 = false;
        } else {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (Cg.m.I((String) it2.next(), aVar != null ? aVar.d : null, true)) {
                    z7 = true;
                    break;
                }
            }
            z7 = false;
        }
        boolean z10 = z4 || z7;
        if (z10) {
            Ag.a.l("LimitationUtil", "filterByTheme: " + it.z() + " is not valid");
        }
        return Boolean.valueOf(z10);
    }
}
