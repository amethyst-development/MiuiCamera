package n9;

import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends Lambda implements lf.l<com.xiaomi.cam.watermark.b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f26733a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String str) {
        super(1);
        this.f26733a = str;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(com.xiaomi.cam.watermark.b bVar) {
        com.xiaomi.cam.watermark.b it = bVar;
        kotlin.jvm.internal.l.f(it, "it");
        ArrayList arrayList = it.l().f28812c.f30041g.f30051c;
        if (arrayList.isEmpty()) {
            return Boolean.FALSE;
        }
        boolean zContains = arrayList.contains(this.f26733a);
        Boolean boolValueOf = Boolean.valueOf(zContains);
        Ag.a.l("LimitationUtil", "filterByDevice: " + zContains + " is not valid");
        return boolValueOf;
    }
}
