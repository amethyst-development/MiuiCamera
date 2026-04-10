package n9;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Lambda;
import n9.r;

/* JADX INFO: loaded from: classes4.dex */
public final class w extends Lambda implements lf.l<com.xiaomi.cam.watermark.b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r.a f26735a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(r.a aVar) {
        super(1);
        this.f26735a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(com.xiaomi.cam.watermark.b bVar) {
        boolean z4;
        boolean z7;
        com.xiaomi.cam.watermark.b it = bVar;
        kotlin.jvm.internal.l.f(it, "it");
        xc.d dVar = it.l().f28812c.f30041g;
        ArrayList arrayList = dVar.f30054h;
        ArrayList arrayList2 = dVar.f30055i;
        boolean zIsEmpty = arrayList.isEmpty();
        r.a aVar = this.f26735a;
        if (zIsEmpty) {
            z4 = false;
            break;
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (Cg.m.I((String) it2.next(), aVar != null ? aVar.b : null, true)) {
                    z4 = false;
                    break;
                }
            }
        }
        z4 = true;
        if (arrayList2.isEmpty() || arrayList2.isEmpty()) {
            z7 = false;
        } else {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (Cg.m.I((String) it3.next(), aVar != null ? aVar.b : null, true)) {
                    z7 = true;
                    break;
                }
            }
            z7 = false;
        }
        boolean z10 = z4 || z7;
        if (z10) {
            Ag.a.l("LimitationUtil", "filterByDeviceType: " + it.z() + " is not valid");
        }
        return Boolean.valueOf(z10);
    }
}
