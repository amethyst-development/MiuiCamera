package Qa;

import Cg.m;
import Xe.k;
import af.InterfaceC1188e;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.location.BaiduAddress;
import com.xiaomi.camera.location.internal.BaseResponse;
import com.xiaomi.onetrack.b.l;
import com.xiaomi.onetrack.util.ab;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import zj.f;
import zj.u;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b`\u0018\u0000 \n2\u00020\u0001:\u0001\nJ0\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0014\b\u0001\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007H§@¢\u0006\u0002\u0010\t¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/xiaomi/camera/location/internal/LocationApi;", "", "getLocation", "Lretrofit2/Response;", "Lcom/xiaomi/camera/location/internal/BaseResponse;", "Lcom/xiaomi/camera/location/BaiduAddress;", "map", "", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "reverse-geocoding_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8039a = a.f8040a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f8040a = new a();

        static {
            k.V(new String[]{"ar", "bg", "bn", "ca", "cs", "da", "de", "el", com.xiaomi.onetrack.h.d.a.f20309r, "es", "fa", "fi", "fr", "hi", "hr", "hu", TtmlNode.ATTR_ID, "it", "ja", "ko", "lt", "lv", "nl", "pl", "pt", "ro", "ru", "sk", "sl", "sr", l.f20006f, "ta", "th", com.xiaomi.onetrack.h.d.a.e, "uk", "vi"});
        }

        public static LinkedHashMap a(double d, double d10, String str, String str2) throws UnsupportedEncodingException {
            String string;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ak", str);
            linkedHashMap.put("output", "json");
            linkedHashMap.put("coordtype", "wgs84ll");
            linkedHashMap.put("extensions_poi", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            linkedHashMap.put("location", d + ab.b + d10);
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                sb2.append(str3 + "=");
                String strEncode = URLEncoder.encode(str4, "UTF-8");
                kotlin.jvm.internal.l.e(strEncode, "encode(...)");
                sb2.append(m.N(strEncode, "+", "%20").concat("&"));
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            String string2 = sb2.toString();
            kotlin.jvm.internal.l.e(string2, "toString(...)");
            String strEncode2 = URLEncoder.encode("/reverse_geocoding/v3?" + string2 + str2, "UTF-8");
            kotlin.jvm.internal.l.c(strEncode2);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                byte[] bytes = strEncode2.getBytes(Cg.a.b);
                kotlin.jvm.internal.l.e(bytes, "getBytes(...)");
                byte[] bArrDigest = messageDigest.digest(bytes);
                StringBuilder sb3 = new StringBuilder();
                for (byte b : bArrDigest) {
                    String hexString = Integer.toHexString((b & 255) | 256);
                    kotlin.jvm.internal.l.e(hexString, "toHexString(...)");
                    String strSubstring = hexString.substring(1, 3);
                    kotlin.jvm.internal.l.e(strSubstring, "substring(...)");
                    sb3.append(strSubstring);
                }
                string = sb3.toString();
            } catch (NoSuchAlgorithmException unused) {
                string = null;
            }
            if (string == null) {
                string = "";
            }
            linkedHashMap.put("sn", string);
            return linkedHashMap;
        }
    }

    @f("reverse_geocoding/v3")
    Object a(@u Map<String, String> map, InterfaceC1188e<? super vj.u<BaseResponse<BaiduAddress>>> interfaceC1188e);
}
