package d9;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.UUID;
import k9.C2841a;

/* JADX INFO: renamed from: d9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2229a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f21506a;

    static {
        HashSet hashSet = new HashSet();
        f21506a = hashSet;
        hashSet.add("ad921d60486366258809553a3db49a4a");
    }

    public static String a(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals("unknown")) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
                StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
                for (byte b : bArrDigest) {
                    int i10 = b & 255;
                    if (i10 < 16) {
                        sb2.append(SessionDescription.SUPPORTED_SDP_VERSION);
                    }
                    sb2.append(Integer.toHexString(i10));
                }
                return sb2.toString();
            } catch (UnsupportedEncodingException unused) {
                C2841a.d("DeviceUtils", "UnsupportedEncodingException");
                return null;
            } catch (NoSuchAlgorithmException unused2) {
                C2841a.d("DeviceUtils", "NoSuchAlgorithmException");
            }
        }
        return null;
    }

    public static synchronized String b(Context context) {
        String strA;
        boolean z4;
        try {
            strA = C2230b.a(context, "aivs_did.xml", "device_id");
            if (TextUtils.isEmpty(strA) || f21506a.contains(strA)) {
                if (TextUtils.isEmpty(strA)) {
                    try {
                        strA = a(Build.getSerial());
                    } catch (Exception e) {
                        C2841a.b("DeviceUtils", "getSerial: " + e.getMessage());
                    }
                }
                if (TextUtils.isEmpty(strA) || "02:00:00:00:00:00".equals(strA) || "00:00:00:00:00:00".equals(strA) || "ff:ff:ff:ff:ff:ff".equals(strA) || "FF:FF:FF:FF:FF:FF".equals(strA)) {
                    strA = a(UUID.randomUUID().toString());
                }
                z4 = false;
            } else {
                z4 = true;
            }
            if (!TextUtils.isEmpty(strA) && !z4) {
                C2230b.b(context, "aivs_did.xml", "device_id", strA);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return strA;
    }
}
