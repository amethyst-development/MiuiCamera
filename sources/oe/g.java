package oe;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C2772a;
import ie.C2773b;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.regex.Pattern;
import le.EnumC2905b;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f27255c = Pattern.compile(".*\\\\|/([^\\\\|/|?]*)\\??");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f27256a;
    public ConnectivityManager b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile String f27257a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a() {
        }

        public final boolean equals(Object obj) {
            if (super.equals(obj)) {
                return true;
            }
            if (obj instanceof a) {
                return this.f27257a == null ? ((a) obj).f27257a == null : this.f27257a.equals(((a) obj).f27257a);
            }
            return false;
        }

        public final int hashCode() {
            if (this.f27257a == null) {
                return 0;
            }
            return this.f27257a.hashCode();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public a(@NonNull String str) {
            this.f27257a = str;
        }
    }

    @Nullable
    public static EnumC2905b a(int i10, boolean z4, @NonNull ke.c cVar, @Nullable String str) {
        String str2 = cVar.f23325c;
        if (i10 == 412) {
            return EnumC2905b.e;
        }
        if (!je.d.b(str2) && !je.d.b(str) && !str.equals(str2)) {
            return EnumC2905b.d;
        }
        if (i10 == 201 && z4) {
            return EnumC2905b.f23881f;
        }
        if (i10 == 205 && z4) {
            return EnumC2905b.f23882g;
        }
        return null;
    }

    public final void b() throws UnknownHostException {
        if (this.f27256a == null) {
            this.f27256a = Boolean.valueOf(C2773b.a().f22772h.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (this.f27256a.booleanValue()) {
            if (this.b == null) {
                this.b = (ConnectivityManager) C2773b.a().f22772h.getSystemService("connectivity");
            }
            ConnectivityManager connectivityManager = this.b;
            if (connectivityManager == null) {
                return;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                throw new UnknownHostException("network is not available!");
            }
        }
    }

    public final void c(@NonNull C2772a c2772a) throws IOException {
        if (this.f27256a == null) {
            this.f27256a = Boolean.valueOf(C2773b.a().f22772h.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        c2772a.getClass();
    }
}
