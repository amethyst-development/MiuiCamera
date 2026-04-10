package m9;

import A.C0644w3;
import A.M2;
import A3.H2;
import J6.l;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.util.MimeTypes;
import com.xiaomi.onetrack.util.ae;
import f9.E4;
import g9.C2639a;
import h9.C2692a;
import i9.AbstractC2763a;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.zip.CRC32;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import k9.C2841a;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Cookie;
import okhttp3.FormBody;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;

/* JADX INFO: renamed from: m9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2967a implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2763a f24117a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f24118c;
    public final OkHttpClient d = new OkHttpClient();

    /* JADX INFO: renamed from: m9.a$a, reason: collision with other inner class name */
    public class C0339a implements Callback {
        public C0339a() {
        }

        @Override // okhttp3.Callback
        public final void onFailure(Call call, IOException iOException) {
            C2841a.d("LiteCryptInterceptor", C2841a.e(iOException));
        }

        @Override // okhttp3.Callback
        public final void onResponse(Call call, Response response) {
            C2967a c2967a = C2967a.this;
            try {
                if (!response.isSuccessful()) {
                    C2841a.d("LiteCryptInterceptor", "refreshPublicKeyInfo: " + response + ", body=" + response.body().string());
                    throw new Exception(response.toString());
                }
                String strString = response.body().string();
                l lVarL = C2639a.f22223a.l(strString);
                if (!lVarL.v("key_id") || !lVarL.v("expire_at") || !lVarL.v("public_key")) {
                    C2841a.d("LiteCryptInterceptor", "refreshPublicKeyInfo: invalid body ".concat(strString));
                    throw new Exception("invalid body ".concat(strString));
                }
                String strL = lVarL.A("public_key").l();
                c2967a.getClass();
                C2967a.b(strL);
                C2841a.b("LiteCryptInterceptor", "new public key is valid");
                c2967a.f24117a.f22722c.f("pubkey_info", lVarL.toString());
            } catch (Exception e) {
                C2841a.d("LiteCryptInterceptor", C2841a.e(e));
            }
        }
    }

    /* JADX INFO: renamed from: m9.a$b */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f24120a;
        public String b;
    }

    public C2967a(AbstractC2763a abstractC2763a) {
        this.f24117a = abstractC2763a;
    }

    public static String a(byte[] bArr) {
        CRC32 crc32 = new CRC32();
        crc32.update(bArr);
        long value = crc32.getValue();
        Formatter formatter = new Formatter();
        for (int i10 = 0; i10 < 4; i10++) {
            formatter.format("%02x", Byte.valueOf((byte) value));
            value >>= 8;
        }
        return formatter.toString();
    }

    public static PublicKey b(String str) {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(C2692a.a(0, str.replace("-----BEGIN PUBLIC KEY-----\n", "").replace("-----END PUBLIC KEY-----", "").replace("\n", "").getBytes())));
    }

    public static byte[] l() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        SecureRandom secureRandom = new SecureRandom();
        secureRandom.setSeed(UUID.randomUUID().toString().getBytes());
        keyGenerator.init(128, secureRandom);
        return keyGenerator.generateKey().getEncoded();
    }

    public final b c() {
        b bVar;
        synchronized ("aes_key_info") {
            try {
                try {
                    bVar = new b();
                    String strA = this.f24117a.f22722c.a("aes_key");
                    String strA2 = this.f24117a.f22722c.a("aes_token");
                    String strA3 = this.f24117a.f22722c.a("aes_expire_at");
                    long j10 = M2.b(strA3) ? 0L : Long.parseLong(strA3);
                    if (strA == null || (strA2 != null && j10 - System.currentTimeMillis() < WorkRequest.MIN_BACKOFF_MILLIS)) {
                        C2841a.b("LiteCryptInterceptor", "getCurrentAesKeyOrToken: expireAt=" + j10 + " , refresh aes key");
                        bVar.f24120a = l();
                        h();
                        this.f24117a.f22722c.f("aes_key", C2692a.b(0, bVar.f24120a));
                    } else {
                        C2841a.b("LiteCryptInterceptor", "getCurrentAesKeyOrToken: expireAt=" + j10 + " , use cached aes key");
                        bVar.f24120a = C2692a.a(0, strA.getBytes());
                        bVar.b = strA2;
                    }
                } catch (Exception e) {
                    C2841a.d("LiteCryptInterceptor", C2841a.e(e));
                    throw new IOException(e.toString());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }

    public final Request d(Request request, String str) throws IOException {
        RequestBody requestBodyBuild;
        byte[] bArr = this.b.f24120a;
        Request.Builder builderNewBuilder = request.newBuilder();
        String url = request.url().getUrl();
        int iIndexOf = url.indexOf(63);
        if (iIndexOf > 0) {
            String strSubstring = url.substring(0, iIndexOf);
            String strSubstring2 = url.substring(iIndexOf + 1);
            StringBuilder sbI = H2.i(strSubstring, "?data=");
            sbI.append(g(strSubstring2));
            url = sbI.toString();
        }
        Request.Builder builderAddHeader = builderNewBuilder.url(url).removeHeader("Date").addHeader("Date", str);
        String str2 = this.b.b;
        if (str2 == null) {
            builderAddHeader.addHeader("AIVS-Encryption-Key", j()).addHeader("AIVS-Encryption-CRC", a(bArr));
        } else {
            builderAddHeader.addHeader("AIVS-Encryption-Token", str2);
        }
        List<String> listHeaders = request.headers("Authorization");
        builderAddHeader.removeHeader("Authorization");
        Iterator<String> it = listHeaders.iterator();
        while (it.hasNext()) {
            builderAddHeader.addHeader("Authorization", g(it.next()));
        }
        if (request.method().equals("GET")) {
            builderAddHeader.get();
        } else if (request.method().equals("POST")) {
            RequestBody requestBodyBody = request.body();
            MediaType contentType = requestBodyBody.getContentType();
            if (MimeTypes.BASE_TYPE_APPLICATION.equals(contentType.type()) && "json".equals(contentType.subtype())) {
                Buffer buffer = new Buffer();
                requestBodyBody.writeTo(buffer);
                requestBodyBuild = RequestBody.create(contentType, "{ \"data\": \"" + g(buffer.readUtf8()) + "\"}");
            } else if (requestBodyBody instanceof FormBody) {
                FormBody.Builder builder = new FormBody.Builder();
                Buffer buffer2 = new Buffer();
                requestBodyBody.writeTo(buffer2);
                builder.add("data", g(buffer2.readUtf8()));
                requestBodyBuild = builder.build();
            }
            builderAddHeader.post(requestBodyBuild);
        }
        return builderAddHeader.build();
    }

    public final Response e(Response response) {
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            for (Cookie cookie : Cookie.parseAll(response.request().url(), response.headers())) {
                if (cookie.name().equals("AIVS-Encryption-Token")) {
                    m(cookie.expiresAt(), cookie.value());
                }
            }
            if (response.header("AIVS-Encryption-Body", "false").equals(com.xiaomi.onetrack.util.a.f20365i)) {
                return response.newBuilder().body(ResponseBody.create(responseBodyBody.get$contentType(), new String(f(2, C2692a.a(8, responseBodyBody.string().getBytes())), Charset.forName("UTF-8")))).build();
            }
        }
        return response;
    }

    public final byte[] f(int i10, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(i10, new SecretKeySpec(this.b.f24120a, "AES"), new IvParameterSpec(this.f24118c));
        return cipher.doFinal(bArr);
    }

    public final String g(String str) {
        return C2692a.b(10, f(1, str.getBytes(Charset.forName("UTF-8"))));
    }

    public final void h() {
        synchronized ("aes_key_info") {
            this.f24117a.f22722c.i("aes_key");
            this.f24117a.f22722c.i("aes_token");
            this.f24117a.f22722c.i("aes_expire_at");
        }
    }

    public final void i() {
        synchronized ("pubkey_info") {
            this.f24117a.f22722c.i("pubkey_info");
        }
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws IOException {
        byte[] bArrDigest;
        this.b = c();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String str = simpleDateFormat.format(new Date());
        try {
            bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
        } catch (NoSuchAlgorithmException e) {
            C2841a.d("LiteCryptInterceptor", C2841a.e(e));
            bArrDigest = null;
        }
        this.f24118c = bArrDigest;
        try {
            return e(chain.proceed(d(chain.request(), str)));
        } catch (Exception e2) {
            C2841a.d("LiteCryptInterceptor", C2841a.e(e2));
            this.h();
            this.i();
            C2841a.d("LiteCryptInterceptor", "clear all auth info");
            throw new IOException(e2);
        }
    }

    public final String j() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        l lVarL;
        synchronized ("pubkey_info") {
            try {
                String strA = this.f24117a.f22722c.a("pubkey_info");
                if (M2.b(strA)) {
                    lVarL = null;
                } else {
                    lVarL = C2639a.f22223a.l(strA);
                    if (lVarL != null && lVarL.v("expire_at") && lVarL.v("public_key")) {
                        long jI = lVarL.A("expire_at").i();
                        SecureRandom secureRandom = new SecureRandom();
                        secureRandom.setSeed(UUID.randomUUID().toString().getBytes());
                        long jNextInt = ((long) secureRandom.nextInt(ae.e)) + WorkRequest.MIN_BACKOFF_MILLIS;
                        C2841a.b("LiteCryptInterceptor", "getPubkeyInfo: expireAt:" + jI + ", now:" + System.currentTimeMillis() + " , aheadTime:" + jNextInt);
                        if (jI - System.currentTimeMillis() < jNextInt) {
                            C2841a.c("LiteCryptInterceptor", "getPubkeyInfo: public key expired");
                        }
                    }
                }
                l lVarK = k();
                if (lVarK != null) {
                    lVarL = lVarK;
                } else {
                    if (lVarL == null) {
                        throw new Exception("refreshPublicKeyInfo failed!");
                    }
                    C2841a.c("LiteCryptInterceptor", "getPubkeyInfo: get public key failed, use expired key");
                }
            } finally {
            }
        }
        byte[] bArr = this.b.f24120a;
        PublicKey publicKeyB = b(lVarL.A("public_key").l());
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKeyB);
        return "pubkeyid:" + lVarL.A("key_id").l() + ",key:" + C2692a.b(10, cipher.doFinal(bArr));
    }

    public final l k() {
        C2841a.b("LiteCryptInterceptor", "refreshPublicKeyInfo");
        Request.Builder builder = new Request.Builder();
        StringBuilder sb2 = new StringBuilder();
        AbstractC2763a abstractC2763a = this.f24117a;
        int iB = abstractC2763a.f22721a.b("aivs.env", 0);
        if (iB == 2) {
            sb2.append("http://account-staging.ai.xiaomi.com/ws/session/rsa/public");
        } else {
            if (iB != 1) {
            }
            sb2.append("https://account.ai.xiaomi.com/ws/session/rsa/public");
        }
        String strC = abstractC2763a.f22721a.c("auth.client_id");
        E4 e4 = abstractC2763a.e;
        if (!e4.f22129a.b()) {
            throw new IllegalArgumentException("device id not set");
        }
        this.d.newCall(builder.url(C0644w3.l(sb2, "?client_id=", strC, "&key_length=2048&device_id=", e4.f22129a.a())).get().build()).enqueue(new C0339a());
        try {
            return abstractC2763a.f22721a.b("aivs.env", 0) == 2 ? C2639a.f22223a.l("{\"key_id\": \"iJne1qqnSWxYsjJq54vnKg==\",\"public_key\": \"-----BEGIN PUBLIC KEY-----\\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAoHVeIxKvdR/x6jljxTrk\\nWEh1pAEj1ZQy1m+myMfxOeRMuYd9OTOE60UC79lx2qt5qmUZegBqVM3Oorcurzy7\\ndCVtWOJE8AuXrlRtMbGGeitpKD8pc3keOXJKEwZ/I47Ara/5isjYfZ0aWxBVyhYj\\nNXku/JT0VjzgYWAc5a1almaPSPG4WY76K8qSvJIvvB4nOC0YzEPtX2WPk7/cU8k9\\n91Wn0wK7n+0xVxhrSn00iNu8cvChXP6ePjL5869z2P5Gv3YONvSiDbcDlW+cxKZM\\nabaRLxqDH6zoiUE/3aTwb80M3QCuqBW1/857yv8QcA/C+JdHPwpZheOLj4rd8ST7\\nVQIDAQAB\\n-----END PUBLIC KEY-----\\n\"}") : C2639a.f22223a.l("{\"key_id\": \"CZWhJoB4ihbNyMcTTbWh/g==\",\"public_key\": \"-----BEGIN PUBLIC KEY-----\\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAsca6B9KeE39zsuIuE+iH\\nXPR0QDjb7Tq0nBYP9USiWFfPE+ER1CwmIXPEHMpN2YumgzatonnScJJs3d1ZyuTH\\nlIpe6bjmQl7TaQGlMBhjKAhsSSFfIud62nW7UCNsBpqBaW4XmQ6DKUc9OorNA2ME\\ngsNtW9b9L8VFXfH0vrEH8gKjSwUOkBQNAg8H9vPh5bUY+JN/ELNsFDMMTzCxJy7K\\n+/o/bLvkOt137knMeR1kCNzBwcVZusnn3CsQ89+P4YU6AaE6MTDJqDOpud1MMwDH\\nnzXGHK3GFhp0uDjFdE374tOrNp/A8y8IYkfKNJoRA+mRQnvp+X6H79wj9/jIXxrn\\nHwIDAQAB\\n-----END PUBLIC KEY-----\\n\"}");
        } catch (IOException e) {
            C2841a.d("LiteCryptInterceptor", C2841a.e(e));
            return null;
        }
    }

    public final void m(long j10, String str) {
        synchronized ("aes_key_info") {
            C2841a.b("LiteCryptInterceptor", "update aes token");
            this.f24117a.f22722c.f("aes_token", str);
            this.f24117a.f22722c.f("aes_expire_at", Long.toString(j10));
        }
    }
}
