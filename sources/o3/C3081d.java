package o3;

import A.W;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: renamed from: o3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@JacocoForceIgnore
public class C3081d implements X.f {
    public final int b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f27065f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27066g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27063a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27064c = 0;
    public int d = PsExtractor.VIDEO_STREAM_MASK;
    public int e = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f27067h = p.d;

    public C3081d(int i10) {
        this.b = i10;
    }

    @JacocoForceIgnore
    public final void b() {
        if (this.f27063a > 0) {
            throw new RuntimeException("already set!");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C3081d c3081d = (C3081d) obj;
        return this.f27063a == c3081d.f27063a && this.b == c3081d.b && this.f27064c == c3081d.f27064c && this.d == c3081d.d;
    }

    @JacocoForceIgnore
    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f27063a), Integer.valueOf(this.b), Integer.valueOf(this.f27064c), Integer.valueOf(this.d));
    }

    public String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("opt{o:");
        int i10 = this.f27063a;
        switch (i10) {
            case 1:
                str = com.android.camera.data.data.c.VALUE_SELECT_ADD;
                break;
            case 2:
                str = "REPLACE";
                break;
            case 3:
                str = "REMOVE_TARGET";
                break;
            case 4:
                str = "CLEAR";
                break;
            case 5:
                str = "HIDE";
                break;
            case 6:
                str = "SHOW";
                break;
            default:
                switch (i10) {
                    case 20:
                        str = "SHOW_CONTAINER";
                        break;
                    case 21:
                        str = "HIDE_CONTAINER";
                        break;
                    case 22:
                        str = "OPERATE_ADD_CONTAINER";
                        break;
                    case 23:
                        str = "OPERATE_REMOVE_CONTAINER";
                        break;
                    default:
                        str = "UNKNOWN";
                        break;
                }
                break;
        }
        sb2.append(str);
        sb2.append(",c:");
        sb2.append(X.e.a(this.b));
        sb2.append(",f:");
        String hexString = Integer.toHexString(this.f27064c);
        Locale locale = Locale.ROOT;
        sb2.append(hexString.toUpperCase(locale));
        if (this.d == 240) {
            str2 = ",sf:" + Integer.toHexString(this.d).toUpperCase(locale);
        } else {
            str2 = "";
        }
        return W.h(sb2, str2, "'}");
    }
}
