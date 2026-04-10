package X2;

import Cg.p;
import P2.a;
import com.android.camera.log.Log;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Pattern;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10027a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10028c;
    public final int d;
    public final P2.a e;

    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a(String str, String savePath, a.C0085a c0085a) {
        String strSubstring;
        String strSubstring2;
        if (str.length() > 0) {
            int iA0 = p.a0(str, '#', 0, 6);
            if (iA0 > 0) {
                strSubstring = str.substring(0, iA0);
                l.e(strSubstring, "substring(...)");
            } else {
                strSubstring = str;
            }
            int iA02 = p.a0(strSubstring, '?', 0, 6);
            if (iA02 > 0) {
                strSubstring = strSubstring.substring(0, iA02);
                l.e(strSubstring, "substring(...)");
            }
            int iA03 = p.a0(strSubstring, '/', 0, 6);
            if (iA03 >= 0) {
                strSubstring2 = strSubstring.substring(iA03 + 1);
                l.e(strSubstring2, "substring(...)");
            } else {
                strSubstring2 = strSubstring;
            }
            if (strSubstring2.length() <= 0 || !Pattern.matches("[a-zA-Z_0-9.\\-()%]+", strSubstring2)) {
            }
            l.f(savePath, "savePath");
            this.f10027a = str;
            this.b = savePath;
            this.f10028c = strSubstring2;
            this.d = 0;
            this.e = c0085a;
        }
        strSubstring = str;
        strSubstring = savePath != null ? savePath : strSubstring;
        if (strSubstring.length() <= 0) {
            strSubstring2 = "";
        } else {
            int iA04 = p.a0(strSubstring, '/', 0, 6);
            if (iA04 >= 0) {
                strSubstring = strSubstring.substring(iA04 + 1);
                l.e(strSubstring, "substring(...)");
            }
            strSubstring2 = strSubstring;
            if (strSubstring2.length() <= 0 || !Pattern.matches("[a-zA-Z_0-9.\\-()%]+", strSubstring2)) {
            }
        }
        l.f(savePath, "savePath");
        this.f10027a = str;
        this.b = savePath;
        this.f10028c = strSubstring2;
        this.d = 0;
        this.e = c0085a;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return l.a(this.f10027a, ((a) obj).f10027a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10027a.hashCode();
    }

    public final String toString() {
        MessageDigest messageDigest;
        String str = "\n---------------------------\n    [current task]: " + this.f10028c + " \n    [download url]:" + this.f10027a + " \n    [save path]:" + this.b + " \n    [priority]:" + this.d;
        if (this.e != null) {
            try {
                messageDigest = MessageDigest.getInstance("SHA-1");
            } catch (NoSuchAlgorithmException e) {
                Log.w("Verifier", e);
                messageDigest = null;
            }
            str = str + " \n    [verifier]:" + messageDigest;
        }
        return androidx.concurrent.futures.a.g(str, "\n---------------------------\n");
    }
}
