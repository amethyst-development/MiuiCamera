package h;

import com.xiaomi.onetrack.util.ae;
import i.C2730g;
import i.C2732i;
import java.util.SimpleTimeZone;

/* JADX INFO: renamed from: h.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2665g {
    /* JADX WARN: Removed duplicated region for block: B:151:0x0284  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2732i a(String str) throws C2661c {
        int i10;
        int i11;
        int i12;
        if (str == null || str.length() == 0) {
            throw new C2661c("Empty convert-string", 5);
        }
        C2732i c2732i = new C2732i();
        int iC = 0;
        c2732i.f22522a = 0;
        c2732i.b = 0;
        c2732i.f22523c = 0;
        c2732i.d = 0;
        c2732i.e = 0;
        c2732i.f22524f = 0;
        c2732i.f22525g = null;
        c2732i.f22527i = false;
        c2732i.f22528j = false;
        c2732i.f22529k = false;
        if (str.length() != 0) {
            C2730g c2730g = new C2730g();
            c2730g.b = 0;
            c2730g.f22520a = str;
            if (c2730g.b(0) == '-') {
                c2730g.e();
            }
            int iC2 = c2730g.c(9999, "Invalid year in date string");
            if (c2730g.d() && c2730g.a() != '-') {
                throw new C2661c("Invalid date string, after year", 5);
            }
            if (c2730g.b(0) == '-') {
                iC2 = -iC2;
            }
            c2732i.f22522a = Math.min(Math.abs(iC2), 9999);
            c2732i.f22527i = true;
            if (c2730g.d()) {
                c2730g.e();
                int iC3 = c2730g.c(12, "Invalid month in date string");
                if (c2730g.d() && c2730g.a() != '-') {
                    throw new C2661c("Invalid date string, after month", 5);
                }
                if (iC3 < 1) {
                    c2732i.b = 1;
                } else if (iC3 > 12) {
                    c2732i.b = 12;
                } else {
                    c2732i.b = iC3;
                }
                c2732i.f22527i = true;
                if (c2730g.d()) {
                    c2730g.e();
                    int iC4 = c2730g.c(31, "Invalid day in date string");
                    if (c2730g.d() && c2730g.a() != 'T') {
                        throw new C2661c("Invalid date string, after day", 5);
                    }
                    if (iC4 < 1) {
                        c2732i.f22523c = 1;
                    } else if (iC4 > 31) {
                        c2732i.f22523c = 31;
                    } else {
                        c2732i.f22523c = iC4;
                    }
                    c2732i.f22527i = true;
                    if (c2730g.d()) {
                        c2730g.e();
                        c2732i.d = Math.min(Math.abs(c2730g.c(23, "Invalid hour in date string")), 23);
                        c2732i.f22528j = true;
                        if (c2730g.d()) {
                            if (c2730g.a() == ':') {
                                c2730g.e();
                                int iC5 = c2730g.c(59, "Invalid minute in date string");
                                if (c2730g.d() && c2730g.a() != ':' && c2730g.a() != 'Z' && c2730g.a() != '+' && c2730g.a() != '-') {
                                    throw new C2661c("Invalid date string, after minute", 5);
                                }
                                c2732i.e = Math.min(Math.abs(iC5), 59);
                                c2732i.f22528j = true;
                            }
                            if (c2730g.d()) {
                                if (c2730g.d() && c2730g.a() == ':') {
                                    c2730g.e();
                                    int iC6 = c2730g.c(59, "Invalid whole seconds in date string");
                                    if (c2730g.d() && c2730g.a() != '.' && c2730g.a() != 'Z' && c2730g.a() != '+' && c2730g.a() != '-') {
                                        throw new C2661c("Invalid date string, after whole seconds", 5);
                                    }
                                    c2732i.f22524f = Math.min(Math.abs(iC6), 59);
                                    c2732i.f22528j = true;
                                    if (c2730g.a() == '.') {
                                        c2730g.e();
                                        int i13 = c2730g.b;
                                        int iC7 = c2730g.c(999999999, "Invalid fractional seconds in date string");
                                        if (c2730g.d() && c2730g.a() != 'Z' && c2730g.a() != '+' && c2730g.a() != '-') {
                                            throw new C2661c("Invalid date string, after fractional second", 5);
                                        }
                                        int i14 = c2730g.b - i13;
                                        while (i14 > 9) {
                                            iC7 /= 10;
                                            i14--;
                                        }
                                        while (i14 < 9) {
                                            iC7 *= 10;
                                            i14++;
                                        }
                                        c2732i.f22526h = iC7;
                                        c2732i.f22528j = true;
                                    }
                                } else if (c2730g.a() != 'Z' && c2730g.a() != '+' && c2730g.a() != '-') {
                                    throw new C2661c("Invalid date string, after time", 5);
                                }
                                if (c2730g.d()) {
                                    if (c2730g.a() == 'Z') {
                                        c2730g.e();
                                    } else {
                                        if (c2730g.d()) {
                                            if (c2730g.a() == '+') {
                                                i10 = 1;
                                            } else {
                                                if (c2730g.a() != '-') {
                                                    throw new C2661c("Time zone must begin with 'Z', '+', or '-'", 5);
                                                }
                                                i10 = -1;
                                            }
                                            c2730g.e();
                                            int iC8 = c2730g.c(23, "Invalid time zone hour in date string");
                                            if (c2730g.d()) {
                                                if (c2730g.a() != ':') {
                                                    throw new C2661c("Invalid date string, after time zone hour", 5);
                                                }
                                                c2730g.e();
                                                iC = c2730g.c(59, "Invalid time zone minute in date string");
                                            }
                                            int i15 = i10;
                                            i11 = iC;
                                            iC = iC8;
                                            i12 = i15;
                                        }
                                        c2732i.f22525g = new SimpleTimeZone(((i11 * 60000) + (iC * ae.d)) * i12, "");
                                        c2732i.f22528j = true;
                                        c2732i.f22529k = true;
                                        if (c2730g.d()) {
                                            throw new C2661c("Invalid date string, extra chars at end", 5);
                                        }
                                    }
                                    i11 = 0;
                                    i12 = 0;
                                    c2732i.f22525g = new SimpleTimeZone(((i11 * 60000) + (iC * ae.d)) * i12, "");
                                    c2732i.f22528j = true;
                                    c2732i.f22529k = true;
                                    if (c2730g.d()) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return c2732i;
    }
}
