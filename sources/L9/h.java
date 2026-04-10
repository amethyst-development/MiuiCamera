package L9;

import A3.C0690h1;
import A3.C0740x0;
import L9.i;
import android.content.Context;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import n9.C3012E;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements i.b<List<K9.a>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f4834a;
    public final /* synthetic */ p b;

    public h(Context context, p pVar) {
        this.f4834a = context;
        this.b = pVar;
    }

    @Override // L9.i.b
    public final void a(Serializable serializable) {
        List<K9.a> list = (List) serializable;
        i.b = list;
        i.f4835a = new AtomicInteger(0);
        i.f4836c = new AtomicLong(0L);
        Context context = this.f4834a;
        list.forEach(new C0740x0(context, 3));
        C3012E c3012e = C3012E.f26691a;
        List listE = C3012E.e();
        List<K9.a> list2 = i.b;
        ArrayList arrayList = new ArrayList();
        list2.forEach(new C0690h1(arrayList, 4));
        boolean zEquals = new HashSet(listE).equals(new HashSet(arrayList));
        if (i.f4835a.get() != 0) {
            list.forEach(new f(0, this, context, this.b));
        } else {
            if (zEquals) {
                return;
            }
            i.d();
            Ag.a.l("WmManager", "notifyDataChange: ");
            C3012E.f26701n = true;
        }
    }
}
