package n9;

import java.util.ArrayList;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends Lambda implements lf.l<com.xiaomi.cam.watermark.b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f26734a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str) {
        super(1);
        this.f26734a = str;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(com.xiaomi.cam.watermark.b bVar) {
        com.xiaomi.cam.watermark.b it = bVar;
        kotlin.jvm.internal.l.f(it, "it");
        ArrayList arrayList = it.l().f28812c.f30041g.b;
        if (arrayList.isEmpty()) {
            return Boolean.FALSE;
        }
        boolean z4 = !arrayList.contains(this.f26734a);
        Boolean boolValueOf = Boolean.valueOf(z4);
        Ag.a.l("LimitationUtil", "filterByDevice: " + z4 + " is not valid");
        return boolValueOf;
    }
}
