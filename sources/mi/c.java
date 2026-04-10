package mi;

import Ih.l;
import android.content.Context;
import android.text.format.DateFormat;
import java.util.HashMap;
import java.util.TimeZone;
import li.h;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l.e f24181a;

    public class a extends l.c<C2989a> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // Ih.l.c
        public final C2989a a() {
            return new C2989a();
        }
    }

    static {
        a aVar = new a();
        HashMap<Class<?>, l.d<?>> map = l.f3827a;
        f24181a = new l.e(aVar, 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public static String a(Context context, long j10, int i10) {
        int i11;
        int i12;
        int i13;
        l.e eVar = l.b;
        StringBuilder sb2 = (StringBuilder) eVar.a();
        int i14 = ((i10 & 16) == 0 && (i10 & 32) == 0) ? i10 | (DateFormat.is24HourFormat(context) ? 32 : 16) : i10;
        String string = context.getString((i14 & 1024) == 1024 ? (i14 & 896) != 0 ? (i14 & 15) != 0 ? (i14 & 2048) == 2048 ? h.fmt_weekday_date_time_timezone : h.fmt_weekday_date_time : (i14 & 2048) == 2048 ? h.fmt_weekday_date_timezone : h.fmt_weekday_date : (i14 & 15) != 0 ? (i14 & 2048) == 2048 ? h.fmt_weekday_time_timezone : h.fmt_weekday_time : (i14 & 2048) == 2048 ? h.fmt_weekday_timezone : h.fmt_weekday : (i14 & 896) != 0 ? (i14 & 15) != 0 ? (i14 & 2048) == 2048 ? h.fmt_date_time_timezone : h.fmt_date_time : (i14 & 2048) == 2048 ? h.fmt_date_timezone : h.fmt_date : (i14 & 15) != 0 ? (i14 & 2048) == 2048 ? h.fmt_time_timezone : h.fmt_time : (i14 & 2048) == 2048 ? h.fmt_timezone : h.empty);
        StringBuilder sb3 = (StringBuilder) eVar.a();
        l.e eVar2 = f24181a;
        C2989a c2989a = (C2989a) eVar2.a();
        TimeZone timeZone = TimeZone.getDefault();
        TimeZone timeZone2 = c2989a.b;
        if (timeZone2 == null || !timeZone2.getID().equals(timeZone.getID())) {
            c2989a.b = timeZone;
            c2989a.k();
        }
        c2989a.f24178a = j10;
        c2989a.k();
        int length = string.length();
        for (int i15 = 0; i15 < length; i15++) {
            char cCharAt = string.charAt(i15);
            if (cCharAt == 'D') {
                if ((i14 & 32768) == 32768) {
                    if ((i14 & 512) == 512) {
                        i11 = (i14 & 256) == 256 ? (i14 & 128) == 128 ? h.fmt_date_numeric_year_month_day : h.fmt_date_numeric_year_month : h.fmt_date_numeric_year;
                    } else if ((i14 & 256) == 256) {
                        i11 = (i14 & 128) == 128 ? h.fmt_date_numeric_month_day : h.fmt_date_numeric_month;
                    } else {
                        if ((i14 & 128) != 128) {
                            throw new IllegalArgumentException("no any time date");
                        }
                        i11 = h.fmt_date_numeric_day;
                    }
                } else if ((i14 & 4096) == 4096) {
                    if ((i14 & 512) == 512) {
                        i11 = (i14 & 256) == 256 ? (i14 & 128) == 128 ? h.fmt_date_short_year_month_day : h.fmt_date_short_year_month : h.fmt_date_year;
                    } else if ((i14 & 256) == 256) {
                        i11 = (i14 & 128) == 128 ? h.fmt_date_short_month_day : h.fmt_date_short_month;
                    } else {
                        if ((i14 & 128) != 128) {
                            throw new IllegalArgumentException("no any time date");
                        }
                        i11 = h.fmt_date_day;
                    }
                } else if ((i14 & 512) == 512) {
                    i11 = (i14 & 256) == 256 ? (i14 & 128) == 128 ? h.fmt_date_long_year_month_day : h.fmt_date_long_year_month : h.fmt_date_year;
                } else if ((i14 & 256) == 256) {
                    i11 = (i14 & 128) == 128 ? h.fmt_date_long_month_day : h.fmt_date_long_month;
                } else {
                    if ((i14 & 128) != 128) {
                        throw new IllegalArgumentException("no any time date");
                    }
                    i11 = h.fmt_date_day;
                }
                sb3.append(context.getString(i11));
            } else if (cCharAt == 'T') {
                if ((i14 & 16384) != 16384 || (((i14 & 1) == 1 && c2989a.w(22) != 0) || (i14 & 14) == 0)) {
                    i12 = i14;
                } else {
                    i12 = i14 & (-2);
                    if (((i14 & 2) != 2 || c2989a.w(21) == 0) && (i14 & 12) != 0) {
                        i12 = i14 & (-4);
                        if (c2989a.w(20) == 0 && (i14 & 8) != 0) {
                            i12 = i14 & (-8);
                        }
                    }
                }
                if ((i12 & 8) == 8) {
                    i13 = (i12 & 16) == 16 ? (i12 & 64) == 64 ? (i12 & 4) == 4 ? (i12 & 2) == 2 ? (i12 & 1) == 1 ? h.fmt_time_12hour_minute_second_millis : h.fmt_time_12hour_minute_second : h.fmt_time_12hour_minute : h.fmt_time_12hour : (i12 & 4) == 4 ? (i12 & 2) == 2 ? (i12 & 1) == 1 ? h.fmt_time_12hour_minute_second_millis_pm : h.fmt_time_12hour_minute_second_pm : h.fmt_time_12hour_minute_pm : h.fmt_time_12hour_pm : (i12 & 4) == 4 ? (i12 & 2) == 2 ? (i12 & 1) == 1 ? h.fmt_time_24hour_minute_second_millis : h.fmt_time_24hour_minute_second : h.fmt_time_24hour_minute : h.fmt_time_24hour;
                } else if ((i12 & 4) == 4) {
                    i13 = (i12 & 2) == 2 ? (i12 & 1) == 1 ? h.fmt_time_minute_second_millis : h.fmt_time_minute_second : h.fmt_time_minute;
                } else if ((i12 & 2) == 2) {
                    i13 = (i12 & 1) == 1 ? h.fmt_time_second_millis : h.fmt_time_second;
                } else {
                    if ((i12 & 1) != 1) {
                        throw new IllegalArgumentException("no any time date");
                    }
                    i13 = h.fmt_time_millis;
                }
                sb3.append(context.getString(i13));
            } else if (cCharAt != 'W') {
                sb3.append(cCharAt);
            } else {
                sb3.append(context.getString((i14 & 8192) == 8192 ? h.fmt_weekday_short : h.fmt_weekday_long));
            }
        }
        c2989a.v(context, sb2, sb3);
        l.e eVar3 = l.b;
        eVar3.b(sb3);
        eVar2.b(c2989a);
        String string2 = sb2.toString();
        eVar3.b(sb2);
        return string2;
    }
}
