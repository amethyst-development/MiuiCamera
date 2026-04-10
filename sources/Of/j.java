package Of;

import ag.C1199f;
import cg.C1456d;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import rg.AbstractC3250C;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends Lambda implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6311a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, int i10) {
        super(1);
        this.f6311a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        String str;
        switch (this.f6311a) {
            case 0:
                C1199f it = (C1199f) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return k.w((k) this.b, it);
            case 1:
                AbstractC3250C it2 = (AbstractC3250C) obj;
                kotlin.jvm.internal.l.e(it2, "it");
                return ((C1456d) this.b).Y(it2);
            default:
                com.xiaomi.cam.watermark.b it3 = (com.xiaomi.cam.watermark.b) obj;
                kotlin.jvm.internal.l.f(it3, "it");
                xc.d dVar = it3.l().f28812c.f30041g;
                Ag.a.l("WmMetaLimitation", "getValidation: " + dVar.f30050a);
                String str2 = dVar.f30050a;
                ArrayList arrayList = null;
                if (str2 != null && str2.length() != 0 && (str = dVar.f30050a) != null) {
                    List listH0 = Cg.p.h0(str, new String[]{"~"}, 0, 6);
                    arrayList = new ArrayList(Xe.m.y(listH0, 10));
                    Iterator it4 = listH0.iterator();
                    while (it4.hasNext()) {
                        arrayList.add(LocalDateTime.parse(Cg.p.n0((String) it4.next()).toString(), DateTimeFormatter.ISO_DATE_TIME));
                    }
                }
                if (arrayList == null || arrayList.size() != 2) {
                    return Boolean.FALSE;
                }
                ChronoLocalDateTime<?> chronoLocalDateTime = (ChronoLocalDateTime) arrayList.get(0);
                LocalDateTime localDateTime = (LocalDateTime) this.b;
                boolean z4 = localDateTime.isBefore(chronoLocalDateTime) || localDateTime.isAfter((ChronoLocalDateTime) arrayList.get(1));
                if (z4) {
                    Ag.a.l("LimitationUtil", "filterByTime: " + it3.z() + " is not valid");
                }
                return Boolean.valueOf(z4);
        }
    }
}
