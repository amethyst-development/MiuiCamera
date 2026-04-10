package n9;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends Lambda implements lf.l<com.xiaomi.cam.watermark.b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<String> f26732a;
    public final /* synthetic */ ArrayList b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(List list, ArrayList arrayList) {
        super(1);
        this.f26732a = list;
        this.b = arrayList;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(com.xiaomi.cam.watermark.b bVar) {
        com.xiaomi.cam.watermark.b it = bVar;
        kotlin.jvm.internal.l.f(it, "it");
        String strB = it.l().f28812c.b();
        boolean zContains = this.f26732a.contains(strB);
        boolean z4 = !zContains;
        if (!zContains) {
            this.b.add(it);
            Ag.a.l("LimitationUtil", "filterById: " + strB + " is not valid");
        }
        return Boolean.valueOf(z4);
    }
}
