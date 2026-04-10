package r9;

import android.os.Environment;

/* JADX INFO: renamed from: r9.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3232c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f27877a = 0;

    static {
        Environment.getExternalStorageDirectory().toString();
    }

    public static boolean a(int i10) {
        return i10 == 12 || i10 == 15 || i10 == 13 || i10 == 14 || i10 == 16;
    }

    public static boolean b(int i10) {
        return i10 == 26 || i10 == 25;
    }

    public static boolean c(int i10) {
        return i10 == 12 || i10 == 15;
    }

    public static boolean d(int i10) {
        return 16 == i10 || 14 == i10;
    }
}
