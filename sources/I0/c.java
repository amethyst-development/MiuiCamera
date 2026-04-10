package I0;

import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import org.json.JSONObject;
import tb.C3377a;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f3632j = C3377a.a("RemoteDevice");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3633a;

    @NonNull
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final String f3634c;

    @Nullable
    public String d;

    @Nullable
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3635f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3636g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3638i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(@NonNull String str, @NonNull String str2) {
        this.b = "NA";
        this.f3633a = -1;
        this.d = str2;
        this.f3634c = "N/A";
        this.f3637h = 2;
        this.f3638i = 0;
        this.e = str;
        this.f3635f = -1;
        this.f3636g = SystemClock.elapsedRealtime();
    }

    @Nullable
    public static String a(@NonNull String str) {
        try {
            Objects.requireNonNull(str);
            return new JSONObject(str).getString("idhash");
        } catch (Exception unused) {
            Log.println(3, f3632j, "Failed to extract 'idhash' form '" + str + "'");
            return null;
        }
    }

    @Nullable
    public static String b(@NonNull String str) {
        try {
            Objects.requireNonNull(str);
            return new JSONObject(str).getString("name");
        } catch (Exception unused) {
            Log.println(3, f3632j, "Failed to extract 'name' form '" + str + "'");
            return null;
        }
    }

    @Nullable
    public final String c() {
        int i10;
        String str = this.e;
        if (str == null || str.length() == 0 || (i10 = this.f3635f) < 0 || i10 > 65535) {
            return null;
        }
        return "rtsp://" + this.e + ":" + this.f3635f;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass() && super.equals(obj)) {
            return Objects.equals(((c) obj).f3634c, this.f3634c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3634c.hashCode();
    }

    @NonNull
    public final String toString() {
        return this.b + ":" + this.f3633a + ": " + this.d + "/" + this.f3634c + "/" + this.f3636g + "/" + this.f3637h + "/" + this.f3638i;
    }

    public c(int i10, @NonNull String str) {
        Objects.requireNonNull(str, "endpointInfo must not be null");
        this.f3633a = i10;
        this.b = "NA";
        this.d = b(str);
        String strA = a(str);
        Objects.requireNonNull(strA, "idhash must not be null");
        this.f3634c = strA;
        this.f3637h = 1;
        this.f3638i = 0;
        this.e = null;
        this.f3635f = -1;
        this.f3636g = SystemClock.elapsedRealtime();
    }

    public c(String str, String str2, String str3) {
        this.b = str2;
        this.f3633a = -1;
        this.d = str3;
        this.f3634c = "N/A";
        this.f3637h = 1;
        this.f3638i = 0;
        this.e = str;
        this.f3635f = -1;
        this.f3636g = SystemClock.elapsedRealtime();
    }
}
