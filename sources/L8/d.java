package L8;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final TimeZone f4820g = TimeZone.getTimeZone("GMT+8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4821a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4822c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4823f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d() {
        this(new Date());
    }

    public final String a() {
        return String.format("%04d-%02d-%02d", Integer.valueOf(this.f4821a), Integer.valueOf(this.b), Integer.valueOf(this.f4822c));
    }

    public final String b() {
        return a() + " " + String.format("%02d:%02d:%02d", Integer.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f4823f));
    }

    public final String toString() {
        return a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public d(int i10, int i11, int i12) {
        if (1582 == i10 && 10 == i11 && i12 > 4 && i12 < 15) {
            throw new IllegalArgumentException(String.format("wrong solar year %d month %d day %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12)));
        }
        if (i11 < 1 || i11 > 12) {
            throw new IllegalArgumentException(String.format("wrong month %d", Integer.valueOf(i11)));
        }
        if (i12 < 1) {
            throw new IllegalArgumentException(String.format("wrong day %d", Integer.valueOf(i12)));
        }
        int iB = M8.c.b(i10, i11);
        if (i12 > iB) {
            throw new IllegalArgumentException(String.format("only %d days in solar year %d month %d", Integer.valueOf(iB), Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        this.f4821a = i10;
        this.b = i11;
        this.f4822c = i12;
        this.d = 12;
        this.e = 0;
        this.f4823f = 0;
    }

    public d(Date date) {
        Calendar calendar = Calendar.getInstance(f4820g);
        calendar.setTime(date);
        calendar.set(14, 0);
        this.f4821a = calendar.get(1);
        this.b = calendar.get(2) + 1;
        this.f4822c = calendar.get(5);
        this.d = calendar.get(11);
        this.e = calendar.get(12);
        this.f4823f = calendar.get(13);
    }

    public d(double d) {
        int i10;
        int i11;
        double d10 = d + 0.5d;
        int i12 = (int) d10;
        double d11 = i12;
        double d12 = d10 - d11;
        if (i12 >= 2299161) {
            int i13 = (int) ((d11 - 1867216.25d) / 36524.25d);
            i12 += (i13 + 1) - ((int) ((((double) i13) * 1.0d) / 4.0d));
        }
        int i14 = i12 + 1524;
        int i15 = (int) ((((double) i14) - 122.1d) / 365.25d);
        int i16 = i14 - ((int) (((double) i15) * 365.25d));
        int i17 = (int) ((((double) i16) * 1.0d) / 30.601d);
        int i18 = i16 - ((int) (((double) i17) * 30.601d));
        if (i17 > 13) {
            i10 = i17 - 13;
            i11 = i15 - 4715;
        } else {
            i10 = i17 - 1;
            i11 = i15 - 4716;
        }
        double d13 = d12 * 24.0d;
        int i19 = (int) d13;
        double d14 = (d13 - ((double) i19)) * 60.0d;
        int i20 = (int) d14;
        int iRound = (int) Math.round((d14 - ((double) i20)) * 60.0d);
        if (iRound > 59) {
            iRound -= 60;
            i20++;
        }
        if (i20 > 59) {
            i20 -= 60;
            i19++;
        }
        if (i19 > 23) {
            i19 -= 24;
            i18++;
        }
        this.f4821a = i11;
        this.b = i10;
        this.f4822c = i18;
        this.d = i19;
        this.e = i20;
        this.f4823f = iRound;
    }
}
