package com.xiaomi.onetrack.util;

import A.C0589l2;
import A.S;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;
import org.apache.poi.ss.usermodel.DateUtil;

/* JADX INFO: loaded from: classes6.dex */
public class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f20408a = 604800000;
    public static final int b = 86400000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f20409c = 43200000;
    public static final int d = 3600000;
    public static final int e = 1800000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f20410f = 60000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f20411g = 1000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f20412h = "TimeUtil";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f20413i = 300000;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long a() {
        return System.currentTimeMillis();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long b() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static int c() {
        try {
            return Calendar.getInstance(TimeZone.getTimeZone("Asia/Shanghai")).get(5);
        } catch (Exception e2) {
            r.c(f20412h, "getDayOfMonth error: " + e2.getMessage());
            return -1;
        }
    }

    public static int d() {
        try {
            int i10 = Calendar.getInstance(TimeZone.getTimeZone("Asia/Shanghai")).get(7);
            if (i10 == 1) {
                return 7;
            }
            return i10 - 1;
        } catch (Exception e2) {
            r.c(f20412h, "getDayOfWeek error: " + e2.getMessage());
            return -1;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static boolean a(long j10, long j11) {
        return Math.abs(System.currentTimeMillis() - j10) >= j11;
    }

    public static boolean a(long j10) {
        r.a(f20412h, "inTodayClientTime,current ts :" + System.currentTimeMillis());
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        long j11 = timeInMillis + DateUtil.DAY_MILLISECONDS;
        StringBuilder sbC = C0589l2.c(timeInMillis, "[start]:", "\n[end]:");
        sbC.append(j11);
        sbC.append("duration");
        sbC.append((j11 - timeInMillis) - DateUtil.DAY_MILLISECONDS);
        r.a(f20412h, sbC.toString());
        StringBuilder sb2 = new StringBuilder("is in today:");
        sb2.append(timeInMillis <= j10 && j10 < j11);
        r.a(f20412h, sb2.toString());
        return timeInMillis <= j10 && j10 < j11;
    }

    public static boolean b(long j10) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar2.setTimeInMillis(j10);
        return calendar2.get(1) == calendar.get(1) && calendar2.get(2) == calendar.get(2) && calendar2.get(5) == calendar.get(5);
    }

    public static int a(int i10) {
        Calendar calendar;
        try {
            calendar = Calendar.getInstance(TimeZone.getTimeZone(s.c()));
        } catch (Exception unused) {
            calendar = Calendar.getInstance();
        }
        calendar.set(6, calendar.get(6) - i10);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        try {
            return Integer.parseInt(new SimpleDateFormat("yyyyMMdd").format(calendar.getTime()));
        } catch (Exception e2) {
            S.m(e2, new StringBuilder("getDate error: "), f20412h);
            return -1;
        }
    }

    public static long a(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+8"));
        try {
            return simpleDateFormat.parse(str).getTime() + DateUtil.DAY_MILLISECONDS;
        } catch (ParseException e2) {
            r.c(f20412h, "getMidnightTime error: " + e2.getMessage());
            return -1L;
        }
    }
}
