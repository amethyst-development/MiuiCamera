package W8;

import A.M2;
import A.S;
import A.X;
import A3.C0671c2;
import J6.l;
import P9.B;
import W6.s;
import Y8.g;
import Z8.b;
import Z8.e;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.iqiyi.android.qigsaw.core.common.SplitElfFile;
import com.xiaomi.ai.android.utils.SecurityUtil;
import com.xiaomi.onetrack.api.al;
import g9.C2639a;
import i9.AbstractC2763a;
import j9.C2807a;
import java.io.IOException;
import java.util.HashMap;
import java.util.Locale;
import k9.C2841a;
import l9.C2895a;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends U8.a {
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f9851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f9852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f9853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f9854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f9855k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f9856l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f9857m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public OkHttpClient f9858n;

    public static String h(String str, String str2) {
        return Base64.encodeToString(SecurityUtil.a((str + str2).getBytes()), 11).trim();
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r11v31 */
    @Override // U8.a
    public final String a(boolean z4, boolean z7) {
        String str;
        String strH;
        C2807a c2807a;
        String string;
        C2895a c2895a;
        int iB = this.b.f22721a.b("auth.req_token_mode", 0);
        if (z4 && iB == 2) {
            AbstractC2763a abstractC2763a = this.b;
            abstractC2763a.f22722c.m(abstractC2763a);
            if (TextUtils.isEmpty(null)) {
                this.f8780c = new C2807a(40110023, "token is null");
            }
            return null;
        }
        String strA = B.a(8);
        String strH2 = h(strA, this.f9853i);
        String str2 = this.f9852h;
        String str3 = this.f9853i;
        String str4 = this.f9851g;
        String strB = B.b("SHA1", (strA + str2 + str3 + str4 + this.f9854j).getBytes());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(B.a(3));
        sb2.append(strA);
        sb2.append(B.a(5));
        sb2.append(strB);
        sb2.append(B.a(2));
        byte[] bytes = (strA + str4).getBytes();
        int length = bytes.length;
        int i10 = 0;
        int i11 = 1;
        for (int i12 = 0; i12 < length; i12++) {
            i11 = (i11 + bytes[i12]) % SplitElfFile.SectionHeader.SHN_ABS;
            i10 = (i10 + i11) % SplitElfFile.SectionHeader.SHN_ABS;
        }
        sb2.append(String.format("%08x", Integer.valueOf((i10 << 16) | i11)));
        sb2.append(B.a(3));
        String strReplace = sb2.toString().toLowerCase().replace(":", "");
        FormBody.Builder builder = new FormBody.Builder();
        e eVar = this.f9856l;
        String strA2 = ((g) eVar.a(g.class)).a("refresh_token");
        if (z4 || TextUtils.isEmpty(strA2)) {
            builder.add("grant_type", "app_token");
        } else {
            builder.add("grant_type", "refresh_token");
            builder.add("refresh_token", strA2);
        }
        builder.add("client_id", this.f9852h);
        builder.add("api_key", strH2);
        builder.add("device_id", this.f9851g);
        builder.add("package_name", this.f9855k);
        builder.add("md5_sign", this.e.toLowerCase());
        builder.add("sha256_sign", this.f9850f.toLowerCase());
        builder.add("signature", strReplace);
        this.e.toLowerCase();
        this.f9850f.toLowerCase();
        FormBody formBodyBuild = builder.build();
        String str5 = "https://account-preview.ai.xiaomi.com";
        if (z4) {
            int iB2 = eVar.b.b("aivs.env", 0);
            if (iB2 == 2) {
                str5 = "http://account-staging.ai.xiaomi.com";
            } else if (iB2 != 1 && iB2 != 3) {
                str5 = "https://account.ai.xiaomi.com";
            }
            str = "/anonymous/app/auth/token";
        } else {
            int iB3 = eVar.b.b("aivs.env", 0);
            if (iB3 == 2) {
                str5 = "http://account-staging.ai.xiaomi.com";
            } else if (iB3 != 1 && iB3 != 3) {
                str5 = "https://account.ai.xiaomi.com";
            }
            str = "/anonymous/app/refresh/token";
        }
        String strConcat = str5.concat(str);
        C2841a.b("AnonymousProvider", "requestToken: requestUrl :" + strConcat);
        try {
            Response responseExecute = this.f9858n.newCall(new Request.Builder().url(strConcat).post(formBodyBuild).addHeader("Date", C0671c2.b()).addHeader("Content-type", "application/x-www-form-urlencoded").build()).execute();
            if (responseExecute == null || !responseExecute.isSuccessful()) {
                if (responseExecute != null) {
                    if (responseExecute.code() == 401 || responseExecute.code() == 400) {
                        this.b.b();
                    }
                    string = responseExecute.toString();
                    if (responseExecute.headers() != null) {
                        string = string + "headers=" + responseExecute.headers().toString();
                    }
                    if (responseExecute.body() != null) {
                        string = string + ", body=" + responseExecute.body().string();
                    }
                    int iCode = responseExecute.code();
                    if (z7) {
                        AbstractC2763a abstractC2763a2 = this.b;
                        if (abstractC2763a2.f22721a.a("track.enable", false) && (c2895a = abstractC2763a2.f22724g) != null) {
                            c2895a.c("sdk.connect.error.code", iCode);
                        }
                    }
                } else {
                    string = "response is null";
                }
                C2841a.d("AnonymousProvider", "requestToken: " + string);
                g(string, false, z7);
                e(al.f19774N, -1, true, z7);
                f("sdk.connect.error.msg", string, z7);
                return null;
            }
            String strString = responseExecute.body().string();
            s sVar = (s) C2639a.f22223a.l(strString);
            l lVarA = sVar.A(com.xiaomi.onetrack.g.a.d);
            if (lVarA.x() && lVarA.g() == 0) {
                l lVarA2 = sVar.A(al.f19774N);
                lVarA2.getClass();
                if (!(lVarA2 instanceof s)) {
                    String str6 = "no result object in app anonymous body " + strString;
                    C2841a.d("AnonymousProvider", "requestToken: " + str6);
                    this.f8780c = new C2807a(401, str6);
                    g(str6, false, z7);
                    e(al.f19774N, -1, true, z7);
                    f("sdk.connect.error.msg", str6, z7);
                    return null;
                }
                s sVar2 = (s) sVar.A(al.f19774N);
                if (!sVar2.A("access_token").y() || !sVar2.A("refresh_token").y() || !sVar2.A("expires_in").x()) {
                    String str7 = "invalid tokens in app anonymous body " + strString;
                    C2841a.d("AnonymousProvider", "requestToken:" + str7);
                    this.f8780c = new C2807a(401, str7);
                    g(str7, false, z7);
                    e(al.f19774N, -1, true, z7);
                    f("sdk.connect.error.msg", str7, z7);
                    return null;
                }
                String strL = sVar2.A("access_token").l();
                String strL2 = sVar2.A("refresh_token").l();
                long jI = sVar2.A("expires_in").i();
                g gVar = (g) eVar.a(g.class);
                gVar.c("access_token", strL);
                gVar.c("refresh_token", strL2);
                long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + jI;
                Locale locale = Locale.US;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(jCurrentTimeMillis);
                gVar.c("expire_at", sb3.toString());
                if (TextUtils.isEmpty(strL)) {
                    e(al.f19774N, -1, false, z7);
                    g("access token is null or empty", true, z7);
                } else {
                    e(al.f19774N, 0, true, z7);
                }
                return strL;
            }
            String str8 = "invalid code in app anonymous body " + strString;
            this.f8780c = new C2807a(401, str8);
            g(str8, false, z7);
            e(al.f19774N, -1, true, z7);
            f("sdk.connect.error.msg", str8, z7);
            return null;
        } catch (IOException e) {
            C2841a.d("AnonymousProvider", Log.getStackTraceString(e));
            strH = X.h(e, new StringBuilder("network connect failed, "));
            c2807a = new C2807a(40010006, strH);
            this.f8780c = c2807a;
            g(strH, false, z7);
            e(al.f19774N, -1, true, z7);
            f("sdk.connect.error.msg", strH, z7);
            return null;
        } catch (Exception e2) {
            C2841a.d("AnonymousProvider", Log.getStackTraceString(e2));
            strH = S.h(e2, new StringBuilder("app anonymous auth exception "));
            c2807a = new C2807a(401, strH);
            this.f8780c = c2807a;
            g(strH, false, z7);
            e(al.f19774N, -1, true, z7);
            f("sdk.connect.error.msg", strH, z7);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0118 A[Catch: all -> 0x004b, TryCatch #1 {, blocks: (B:4:0x0024, B:6:0x0033, B:7:0x0048, B:12:0x0050, B:14:0x0074, B:19:0x00a1, B:23:0x00ab, B:25:0x00b1, B:27:0x00bc, B:29:0x00c2, B:30:0x00c8, B:33:0x00cd, B:35:0x00d2, B:36:0x00e2, B:38:0x00f2, B:39:0x010b, B:40:0x0112, B:42:0x0118, B:44:0x0125, B:43:0x011f, B:17:0x007a), top: B:56:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011f A[Catch: all -> 0x004b, TryCatch #1 {, blocks: (B:4:0x0024, B:6:0x0033, B:7:0x0048, B:12:0x0050, B:14:0x0074, B:19:0x00a1, B:23:0x00ab, B:25:0x00b1, B:27:0x00bc, B:29:0x00c2, B:30:0x00c8, B:33:0x00cd, B:35:0x00d2, B:36:0x00e2, B:38:0x00f2, B:39:0x010b, B:40:0x0112, B:42:0x0118, B:44:0x0125, B:43:0x011f, B:17:0x007a), top: B:56:0x0024, inners: #0 }] */
    @Override // U8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b(boolean z4, boolean z7, HashMap map) {
        String strA;
        String strA2;
        String strA3;
        String strA4;
        C2841a.b("AnonymousProvider", "getAuthHeader: forceRefresh : " + z4 + " isTrack : " + z7);
        synchronized (U8.a.class) {
            strA = null;
            if (this.b.f22721a.b("auth.req_token_mode", 0) == 1) {
                this.b.f22722c.g();
                c(5, -1, "callback return null or empty token", z7);
                f("sdk.connect.error.msg", "callback return null or empty token", z7);
            } else {
                try {
                    strA2 = this.b.f22722c.a("access_token");
                    strA3 = this.b.f22722c.a("refresh_token");
                    strA4 = this.b.f22722c.a("expire_at");
                } catch (Exception e) {
                    this.b.f22722c.i("access_token");
                    this.b.f22722c.i("refresh_token");
                    this.b.f22722c.i("expire_at");
                    C2841a.d("AuthProvider", C2841a.e(e));
                    strA2 = null;
                    strA3 = null;
                }
                long j10 = !M2.b(strA4) ? Long.parseLong(strA4) : 0L;
                if (M2.b(strA2) || j10 <= 0 || M2.b(strA3)) {
                    if (M2.b(strA3)) {
                        e("status", 4, false, z7);
                    } else {
                        e("status", 3, false, z7);
                    }
                    strA = a(true, z7);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    if (z4 || j10 - jCurrentTimeMillis <= 300) {
                        if (!z4 && j10 - jCurrentTimeMillis < 300) {
                            ((b) this.b.f22722c).getClass();
                            C2841a.b("ChannelManager", "onAuthExpired");
                        }
                        e("status", 2, false, z7);
                        strA = a(false, z7);
                        if (M2.b(strA)) {
                            C2841a.d("AuthProvider", "getToken: refresh token failed");
                            if (M2.b(strA3)) {
                            }
                            strA = a(true, z7);
                        } else {
                            C2841a.b("AuthProvider", "getToken: refresh token success");
                            ((b) this.b.f22722c).getClass();
                            C2841a.b("ChannelManager", "onAuthRefreshed");
                        }
                    } else {
                        c(1, 0, null, z7);
                        d(j10);
                        strA = strA2;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(strA)) {
            C2841a.d("AnonymousProvider", "getAuthHeader: get access token failed");
            return null;
        }
        String strA5 = B.a(8);
        String strH = h(strA5, this.f9853i);
        String lowerCase = (B.a(3) + strA5 + B.a(5) + B.b("SHA1", (strA5 + this.f9852h + this.f9853i).getBytes()).replace(":", "") + B.a(2) + B.a(3)).toLowerCase();
        String str = this.f9852h;
        StringBuilder sb2 = new StringBuilder();
        X.o(sb2, this.f9857m, " client_id:", str, ",api_key:");
        X.o(sb2, strH, ",access_token:", strA, ",signature:");
        sb2.append(lowerCase);
        return sb2.toString();
    }
}
