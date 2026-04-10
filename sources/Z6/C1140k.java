package Z6;

import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import z6.AbstractC3745f;

/* JADX INFO: renamed from: Z6.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class C1140k extends AbstractC1141l<Date> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1140k f10461f = new C1140k(null, null);

    public C1140k(Boolean bool, DateFormat dateFormat) {
        super(Date.class, bool, dateFormat);
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        Date date = (Date) obj;
        if (o(c6)) {
            abstractC3745f.x(date == null ? 0L : date.getTime());
        } else {
            p(date, abstractC3745f, c6);
        }
    }

    /* JADX DEBUG: Return type fixed from 'Z6.l' to match base method */
    @Override // Z6.AbstractC1141l
    public final AbstractC1141l<Date> q(Boolean bool, DateFormat dateFormat) {
        return new C1140k(bool, dateFormat);
    }
}
