package je;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C2772a;
import java.io.File;

/* JADX INFO: renamed from: je.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC2819a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final File f23073a = new File("");

    public final boolean a(C2772a c2772a) {
        if (!h().equals(c2772a.f22741c) || h().equals("") || e().equals(f23073a)) {
            return false;
        }
        if (f().equals(c2772a.f22753q)) {
            return true;
        }
        if (!e().equals(c2772a.f22754r)) {
            return false;
        }
        String strB = b();
        String str = c2772a.f22752p.f27257a;
        return (str == null || strB == null || !str.equals(strB)) ? false : true;
    }

    @Nullable
    public abstract String b();

    public abstract int c();

    @NonNull
    public abstract File e();

    @NonNull
    public abstract File f();

    @NonNull
    public abstract String h();
}
