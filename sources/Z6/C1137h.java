package Z6;

import java.io.IOException;
import java.text.DateFormat;
import java.util.Calendar;
import z6.AbstractC3745f;

/* JADX INFO: renamed from: Z6.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class C1137h extends AbstractC1141l<Calendar> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1137h f10460f = new C1137h(null, null);

    public C1137h(Boolean bool, DateFormat dateFormat) {
        super(Calendar.class, bool, dateFormat);
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        Calendar calendar = (Calendar) obj;
        if (o(c6)) {
            abstractC3745f.x(calendar == null ? 0L : calendar.getTimeInMillis());
        } else {
            p(calendar.getTime(), abstractC3745f, c6);
        }
    }

    /* JADX DEBUG: Return type fixed from 'Z6.l' to match base method */
    @Override // Z6.AbstractC1141l
    public final AbstractC1141l<Calendar> q(Boolean bool, DateFormat dateFormat) {
        return new C1137h(bool, dateFormat);
    }
}
