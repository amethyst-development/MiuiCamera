package com.xiaomi.onetrack.d;

import android.util.Base64;
import com.xiaomi.onetrack.util.o;
import com.xiaomi.onetrack.util.r;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f20159a = b();
    private static final String b = "AES";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20160c = "AES/ECB/PKCS5Padding";
    private static final String d = "AES";
    private static KeyGenerator e;

    static {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            e = keyGenerator;
            keyGenerator.init(128);
        } catch (Exception e2) {
            r.b(r.a("AES"), "AesUtil e", e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static byte[] a() {
        return e.generateKey().getEncoded();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static byte[] b(byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance(f20160c);
            cipher.init(2, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e2) {
            r.b("AES", "decrypt exception:", e2);
            r.b("AES", "content len=" + bArr.length + ", passwd len=" + bArr2.length);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static byte[] c(String str) {
        if (str != null) {
            return str.getBytes();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static byte[] d(String str) {
        if (str == null || str.length() < 1) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i10 = 0; i10 < str.length() / 2; i10++) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            bArr[i10] = (byte) ((Integer.parseInt(str.substring(i11, i12), 16) * 16) + Integer.parseInt(str.substring(i12, i11 + 2), 16));
        }
        return bArr;
    }

    private static byte[] e(String str, String str2) {
        return a(str.getBytes(), str2.getBytes());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static byte[] a(byte[] bArr, byte[] bArr2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance(f20160c);
            cipher.init(1, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e2) {
            r.b(r.a("AES"), "encrypt exception:", e2);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String c(String str, String str2) {
        return new String(a(d(str), str2));
    }

    private static byte[] a(byte[] bArr, String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(c(str), "AES");
            Cipher cipher = Cipher.getInstance(f20160c);
            cipher.init(2, secretKeySpec);
            return cipher.doFinal(bArr);
        } catch (Exception e2) {
            r.b(r.a("AES"), "decrypt exception:", e2);
            return null;
        }
    }

    public static String b(String str, String str2) {
        return Base64.encodeToString(e(str, str2), 10);
    }

    public static String d(String str, String str2) {
        return new String(a(Base64.decode(str, 10), str2));
    }

    private static String b() {
        try {
            return new String("6AiSfshj3pD/9r91".getBytes(), "UTF-8");
        } catch (Exception e2) {
            r.b("AES", e2.getMessage());
            return "";
        }
    }

    public static byte[] b(String str) {
        return a(str.getBytes(), d.a(c.a(), true).getBytes());
    }

    public static String a(String str, String str2) {
        return o.a(e(str, str2));
    }

    public static String a(String str) {
        try {
            char[] charArray = (str + b.f20161a).toCharArray();
            for (int i10 = 0; i10 < charArray.length; i10++) {
                for (int i11 = 0; i11 < charArray.length - 1; i11++) {
                    char c6 = charArray[i10];
                    char c10 = charArray[i11];
                    if (c6 < c10) {
                        charArray[i10] = c10;
                        charArray[i11] = c6;
                    }
                }
            }
            return d.h(new String(charArray));
        } catch (Exception unused) {
            r.b("AES", "encodeFromSalt ");
            return "";
        }
    }

    public static String a(byte[] bArr) {
        return new String(b(bArr, d.a(c.a(), true).getBytes()));
    }
}
