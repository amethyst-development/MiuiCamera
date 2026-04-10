package i;

import Eg.E0;
import h.InterfaceC2659a;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: i.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2732i implements InterfaceC2659a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22522a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22523c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TimeZone f22525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f22526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f22527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f22528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f22529k;

    public C2732i(Calendar calendar) {
        this.f22522a = 0;
        this.b = 0;
        this.f22523c = 0;
        this.d = 0;
        this.e = 0;
        this.f22524f = 0;
        this.f22525g = null;
        this.f22527i = false;
        this.f22528j = false;
        this.f22529k = false;
        Date time = calendar.getTime();
        TimeZone timeZone = calendar.getTimeZone();
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        gregorianCalendar.setTimeZone(timeZone);
        gregorianCalendar.setTime(time);
        this.f22522a = gregorianCalendar.get(1);
        this.b = gregorianCalendar.get(2) + 1;
        this.f22523c = gregorianCalendar.get(5);
        this.d = gregorianCalendar.get(11);
        this.e = gregorianCalendar.get(12);
        this.f22524f = gregorianCalendar.get(13);
        this.f22526h = gregorianCalendar.get(14) * 1000000;
        this.f22525g = gregorianCalendar.getTimeZone();
        this.f22529k = true;
        this.f22528j = true;
        this.f22527i = true;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long timeInMillis = getCalendar().getTimeInMillis() - ((InterfaceC2659a) obj).getCalendar().getTimeInMillis();
        return (int) Math.signum(timeInMillis != 0 ? timeInMillis : this.f22526h - r5.d());
    }

    @Override // h.InterfaceC2659a
    public final int d() {
        return this.f22526h;
    }

    @Override // h.InterfaceC2659a
    public final GregorianCalendar getCalendar() {
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        if (this.f22529k) {
            gregorianCalendar.setTimeZone(this.f22525g);
        }
        gregorianCalendar.set(1, this.f22522a);
        gregorianCalendar.set(2, this.b - 1);
        gregorianCalendar.set(5, this.f22523c);
        gregorianCalendar.set(11, this.d);
        gregorianCalendar.set(12, this.e);
        gregorianCalendar.set(13, this.f22524f);
        gregorianCalendar.set(14, this.f22526h / 1000000);
        return gregorianCalendar;
    }

    @Override // h.InterfaceC2659a
    public final int getDay() {
        return this.f22523c;
    }

    @Override // h.InterfaceC2659a
    public final int getHour() {
        return this.d;
    }

    @Override // h.InterfaceC2659a
    public final int getMinute() {
        return this.e;
    }

    @Override // h.InterfaceC2659a
    public final int getMonth() {
        return this.b;
    }

    @Override // h.InterfaceC2659a
    public final int getSecond() {
        return this.f22524f;
    }

    @Override // h.InterfaceC2659a
    public final TimeZone getTimeZone() {
        return this.f22525g;
    }

    @Override // h.InterfaceC2659a
    public final int getYear() {
        return this.f22522a;
    }

    @Override // h.InterfaceC2659a
    public final boolean hasDate() {
        return this.f22527i;
    }

    @Override // h.InterfaceC2659a
    public final boolean hasTime() {
        return this.f22528j;
    }

    @Override // h.InterfaceC2659a
    public final boolean hasTimeZone() {
        return this.f22529k;
    }

    public final String toString() {
        return E0.o(this);
    }
}
