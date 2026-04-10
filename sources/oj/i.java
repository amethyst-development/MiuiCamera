package oj;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f27269a;

    static {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        calendar.set(1904, 0, 1, 0, 0, 0);
        calendar.set(14, 0);
        f27269a = calendar.getTimeInMillis();
    }

    public static long a(int i10) {
        return (((long) i10) * 1000) + f27269a;
    }

    public static int b(long j10) {
        return (int) ((j10 - f27269a) / 1000);
    }
}
