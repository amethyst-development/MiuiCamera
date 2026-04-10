package P9;

import ag.C1199f;
import android.text.TextUtils;
import android.util.Log;
import cg.C1464l;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.imagecodec.ImagePool;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k9.C2841a;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.json.JSONArray;
import org.json.JSONObject;
import rg.AbstractC3275w;
import rg.J;
import sg.InterfaceC3354b;

/* JADX INFO: loaded from: classes4.dex */
public final class B implements F7.a {
    public static int b = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7674a;

    public static String a(int i10) {
        byte[] bArr = new byte[(i10 + 1) / 2];
        new SecureRandom().nextBytes(bArr);
        return c(bArr).replace(":", "").substring(0, i10);
    }

    public static String b(String str, byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.reset();
            messageDigest.update(bArr);
            return c(messageDigest.digest());
        } catch (NoSuchAlgorithmException e) {
            C2841a.d("DigestUtil", Log.getStackTraceString(e));
            return null;
        }
    }

    public static String c(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            String hexString = Integer.toHexString(bArr[i10]);
            int length = hexString.length();
            if (length == 1) {
                hexString = SessionDescription.SUPPORTED_SDP_VERSION.concat(hexString);
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb2.append(hexString);
            if (i10 < bArr.length - 1) {
                sb2.append(NameUtil.COLON);
            }
        }
        return sb2.toString();
    }

    public static int d(int i10, int i11) {
        return (i10 << 8) | i11;
    }

    public static synchronized int f() {
        int i10 = b;
        if (i10 != -1) {
            return i10;
        }
        b = 0;
        try {
            try {
                b = ((Integer) ImagePool.class.getMethod("getMiviMatrixVersion", null).invoke(null, null)).intValue();
            } catch (ClassNotFoundException e) {
                com.android.camera.log.Log.e("VersionControl", "ClassNotFoundException: " + e.getMessage(), new Object[0]);
            } catch (InvocationTargetException e2) {
                com.android.camera.log.Log.e("VersionControl", "InvocationTargetException: " + e2.getMessage(), new Object[0]);
            }
        } catch (IllegalAccessException e4) {
            com.android.camera.log.Log.e("VersionControl", "IllegalAccessException: " + e4.getMessage(), new Object[0]);
        } catch (NoSuchMethodException e7) {
            com.android.camera.log.Log.e("VersionControl", "NoSuchMethodException: " + e7.getMessage(), new Object[0]);
        }
        return b;
    }

    public static String g(int i10, String str) {
        String str2 = H8.b.f3324a.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        char[] charArray = str.toCharArray();
        for (int i11 = 0; i11 < charArray.length; i11++) {
            charArray[i11] = (char) (charArray[i11] ^ i10);
        }
        String strValueOf = String.valueOf(charArray);
        H8.b.f3324a.put(str, strValueOf);
        return strValueOf;
    }

    public static ArrayList h(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            arrayList.add(new Md.a(str, jSONObjectOptJSONObject.has("r") ? jSONObjectOptJSONObject.optInt("r") : 0, jSONObjectOptJSONObject.has("g") ? jSONObjectOptJSONObject.optInt("g") : 0, jSONObjectOptJSONObject.has("b") ? jSONObjectOptJSONObject.optInt("b") : 0, jSONObjectOptJSONObject.has("intensity") ? (float) jSONObjectOptJSONObject.optDouble("intensity") : 0.0f));
        }
        return arrayList;
    }

    public static final String i(C1199f c1199f) {
        kotlin.jvm.internal.l.f(c1199f, "<this>");
        String strB = c1199f.b();
        kotlin.jvm.internal.l.e(strB, "asString()");
        if (!C1464l.f11926a.contains(strB)) {
            for (int i10 = 0; i10 < strB.length(); i10++) {
                char cCharAt = strB.charAt(i10);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            String strB2 = c1199f.b();
            kotlin.jvm.internal.l.e(strB2, "asString()");
            return strB2;
        }
        StringBuilder sb2 = new StringBuilder();
        String strB3 = c1199f.b();
        kotlin.jvm.internal.l.e(strB3, "asString()");
        sb2.append("`".concat(strB3));
        sb2.append('`');
        return sb2.toString();
    }

    public static final String j(List list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1199f c1199f = (C1199f) it.next();
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(i(c1199f));
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static final String k(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        kotlin.jvm.internal.l.f(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.l.f(lowerPrefix, "lowerPrefix");
        kotlin.jvm.internal.l.f(upperRendered, "upperRendered");
        kotlin.jvm.internal.l.f(upperPrefix, "upperPrefix");
        kotlin.jvm.internal.l.f(foldedPrefix, "foldedPrefix");
        if (!Cg.m.P(lowerRendered, lowerPrefix, false) || !Cg.m.P(upperRendered, upperPrefix, false)) {
            return null;
        }
        String strSubstring = lowerRendered.substring(lowerPrefix.length());
        kotlin.jvm.internal.l.e(strSubstring, "this as java.lang.String).substring(startIndex)");
        String strSubstring2 = upperRendered.substring(upperPrefix.length());
        kotlin.jvm.internal.l.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
        String strConcat = foldedPrefix.concat(strSubstring);
        if (strSubstring.equals(strSubstring2)) {
            return strConcat;
        }
        if (!p(strSubstring, strSubstring2)) {
            return null;
        }
        return strConcat + '!';
    }

    public static int l(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    public static int m(float f10) {
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f10);
    }

    public static boolean n(InterfaceC3354b interfaceC3354b, ug.h hVar, ug.h hVar2) {
        if (interfaceC3354b.M(hVar) == interfaceC3354b.M(hVar2) && interfaceC3354b.k(hVar) == interfaceC3354b.k(hVar2)) {
            if ((interfaceC3354b.g0(hVar) == null) == (interfaceC3354b.g0(hVar2) == null) && interfaceC3354b.j(interfaceC3354b.X(hVar), interfaceC3354b.X(hVar2))) {
                if (interfaceC3354b.F(hVar, hVar2)) {
                    return true;
                }
                int iM = interfaceC3354b.M(hVar);
                for (int i10 = 0; i10 < iM; i10++) {
                    ug.j jVarV = interfaceC3354b.v(hVar, i10);
                    ug.j jVarV2 = interfaceC3354b.v(hVar2, i10);
                    if (interfaceC3354b.G(jVarV) != interfaceC3354b.G(jVarV2)) {
                        return false;
                    }
                    if (!interfaceC3354b.G(jVarV) && (interfaceC3354b.C(jVarV) != interfaceC3354b.C(jVarV2) || !o(interfaceC3354b, interfaceC3354b.d0(jVarV), interfaceC3354b.d0(jVarV2)))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static boolean o(InterfaceC3354b interfaceC3354b, ug.g gVar, ug.g gVar2) {
        if (gVar == gVar2) {
            return true;
        }
        J jH = interfaceC3354b.h(gVar);
        J jH2 = interfaceC3354b.h(gVar2);
        if (jH != null && jH2 != null) {
            return n(interfaceC3354b, jH, jH2);
        }
        AbstractC3275w abstractC3275wY = interfaceC3354b.y(gVar);
        AbstractC3275w abstractC3275wY2 = interfaceC3354b.y(gVar2);
        if (abstractC3275wY == null || abstractC3275wY2 == null) {
            return false;
        }
        return n(interfaceC3354b, interfaceC3354b.a0(abstractC3275wY), interfaceC3354b.a0(abstractC3275wY2)) && n(interfaceC3354b, interfaceC3354b.o(abstractC3275wY), interfaceC3354b.o(abstractC3275wY2));
    }

    public static final boolean p(String lower, String upper) {
        kotlin.jvm.internal.l.f(lower, "lower");
        kotlin.jvm.internal.l.f(upper, "upper");
        if (!lower.equals(Cg.m.N(upper, "?", "")) && (!Cg.m.H(upper, "?", false) || !kotlin.jvm.internal.l.a(lower.concat("?"), upper))) {
            if (!kotlin.jvm.internal.l.a("(" + lower + ")?", upper)) {
                return false;
            }
        }
        return true;
    }

    @Override // F7.a
    public boolean e(String str, String cloudValue) {
        kotlin.jvm.internal.l.f(cloudValue, "cloudValue");
        return !Cg.p.Q(cloudValue, str, false);
    }

    public String toString() {
        switch (this.f7674a) {
            case 7:
                return "Adobe XMP Core 5.1.0-jc003";
            default:
                return super.toString();
        }
    }
}
