package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;
import y6.InterfaceC3687k;
import z6.AbstractC3745f;

/* JADX INFO: renamed from: Z6.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1141l<T> extends P<T> implements X6.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f10462c;
    public final DateFormat d;
    public final AtomicReference<DateFormat> e;

    public AbstractC1141l(Class<T> cls, Boolean bool, DateFormat dateFormat) {
        super(cls);
        this.f10462c = bool;
        this.d = dateFormat;
        this.e = dateFormat == null ? null : new AtomicReference<>();
    }

    @Override // X6.i
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        TimeZone timeZoneC;
        Class<T> cls = this.f10442a;
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, cls);
        if (dVarK == null) {
            return this;
        }
        InterfaceC3687k.c cVar = dVarK.b;
        if (cVar.a()) {
            return q(Boolean.TRUE, null);
        }
        String str = dVarK.f30283a;
        boolean z4 = str != null && str.length() > 0;
        Locale locale = dVarK.f30284c;
        J6.A a10 = c6.f3931a;
        if (z4) {
            if (locale == null) {
                locale = a10.b.f4762f;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
            if (dVarK.d()) {
                timeZoneC = dVarK.c();
            } else {
                a10.b.getClass();
                timeZoneC = L6.a.f4759h;
            }
            simpleDateFormat.setTimeZone(timeZoneC);
            return q(Boolean.FALSE, simpleDateFormat);
        }
        boolean z7 = locale != null;
        boolean zD = dVarK.d();
        boolean z10 = cVar == InterfaceC3687k.c.f30279i;
        if (!z7 && !zD && !z10) {
            return this;
        }
        DateFormat dateFormat = a10.b.e;
        if (dateFormat instanceof b7.B) {
            b7.B b = (b7.B) dateFormat;
            if (locale != null && !locale.equals(b.b)) {
                b = new b7.B(b.f11391a, locale, b.f11392c, b.f11393f);
            }
            if (dVarK.d()) {
                TimeZone timeZoneC2 = dVarK.c();
                b.getClass();
                if (timeZoneC2 == null) {
                    timeZoneC2 = b7.B.f11386j;
                }
                TimeZone timeZone = b.f11391a;
                if (timeZoneC2 != timeZone && !timeZoneC2.equals(timeZone)) {
                    b = new b7.B(timeZoneC2, b.b, b.f11392c, b.f11393f);
                }
            }
            return q(Boolean.FALSE, b);
        }
        if (!(dateFormat instanceof SimpleDateFormat)) {
            c6.h(cls, "Configured `DateFormat` (" + dateFormat.getClass().getName() + ") not a `SimpleDateFormat`; cannot configure `Locale` or `TimeZone`");
            throw null;
        }
        SimpleDateFormat simpleDateFormat2 = (SimpleDateFormat) dateFormat;
        SimpleDateFormat simpleDateFormat3 = z7 ? new SimpleDateFormat(simpleDateFormat2.toPattern(), locale) : (SimpleDateFormat) simpleDateFormat2.clone();
        TimeZone timeZoneC3 = dVarK.c();
        if (timeZoneC3 != null && !timeZoneC3.equals(simpleDateFormat3.getTimeZone())) {
            simpleDateFormat3.setTimeZone(timeZoneC3);
        }
        return q(Boolean.FALSE, simpleDateFormat3);
    }

    @Override // J6.n
    public final boolean d(J6.C c6, T t10) {
        return false;
    }

    public final boolean o(J6.C c6) {
        Boolean bool = this.f10462c;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.d != null) {
            return false;
        }
        if (c6 == null) {
            throw new IllegalArgumentException("Null SerializerProvider passed for ".concat(this.f10442a.getName()));
        }
        return c6.f3931a.r(J6.B.WRITE_DATES_AS_TIMESTAMPS);
    }

    public final void p(Date date, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        DateFormat dateFormat = this.d;
        if (dateFormat == null) {
            c6.getClass();
            if (c6.f3931a.r(J6.B.WRITE_DATES_AS_TIMESTAMPS)) {
                abstractC3745f.x(date.getTime());
                return;
            } else {
                abstractC3745f.O(c6.m().format(date));
                return;
            }
        }
        AtomicReference<DateFormat> atomicReference = this.e;
        DateFormat andSet = atomicReference.getAndSet(null);
        if (andSet == null) {
            andSet = (DateFormat) dateFormat.clone();
        }
        abstractC3745f.O(andSet.format(date));
        while (!atomicReference.compareAndSet(null, andSet) && atomicReference.get() == null) {
        }
    }

    public abstract AbstractC1141l<T> q(Boolean bool, DateFormat dateFormat);
}
