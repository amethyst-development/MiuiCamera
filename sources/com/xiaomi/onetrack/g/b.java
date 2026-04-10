package com.xiaomi.onetrack.g;

import A.N;
import A.S;
import android.text.TextUtils;
import com.google.common.net.HttpHeaders;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.d.f;
import com.xiaomi.onetrack.util.o;
import com.xiaomi.onetrack.util.r;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f20240a = 30000;
    public static final int b = 30000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f20241c = "OT_SID";
    public static final String d = "OT_ts";
    public static final String e = "OT_net";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f20242f = "OT_sender";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f20243g = "OT_protocol";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f20244h = "Connection";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f20245i = 60000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f20246j = "HttpUtil";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f20247k = "GET";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f20248l = "POST";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f20249m = "&";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f20250n = "=";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f20251o = "UTF-8";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f20252p = "miui_sdkconfig_jafej!@#)(*e@!#";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f20253q = 3;

    private b() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(String str, byte[] bArr) throws IOException {
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        InputStream inputStream;
        String str2 = f20246j;
        StringBuilder sbI = N.i("doPost url=", str, ", len=");
        sbI.append(bArr.length);
        r.a(str2, sbI.toString());
        InputStream inputStream2 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        } catch (IOException e2) {
            e = e2;
            httpURLConnection = null;
            outputStream = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
            outputStream = null;
        }
        try {
            httpURLConnection.setConnectTimeout(30000);
            httpURLConnection.setReadTimeout(30000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod(f20248l);
            a(httpURLConnection);
            httpURLConnection.setRequestProperty("Content-Type", "application/octet-stream");
            httpURLConnection.setRequestProperty(f20241c, f.a().b()[1]);
            httpURLConnection.setRequestProperty(d, Long.toString(System.currentTimeMillis()));
            httpURLConnection.setRequestProperty(e, c.a(com.xiaomi.onetrack.f.a.b()).toString());
            httpURLConnection.setRequestProperty(f20242f, com.xiaomi.onetrack.f.a.e());
            httpURLConnection.setRequestProperty(f20243g, "3.0");
            outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bArr, 0, bArr.length);
                outputStream.flush();
                int responseCode = httpURLConnection.getResponseCode();
                inputStream = httpURLConnection.getInputStream();
                try {
                    try {
                        byte[] bArrB = o.b(inputStream);
                        r.a(f20246j, "HttpUtils POST 上传成功 url: " + str + ", code: " + responseCode);
                        String str3 = new String(bArrB, "UTF-8");
                        o.a(inputStream);
                        o.a(outputStream);
                        o.a(httpURLConnection);
                        return str3;
                    } catch (IOException e4) {
                        e = e4;
                        r.b(f20246j, "HttpUtils POST 上传失败, url: " + str + ", error: " + e.getMessage());
                        o.a(inputStream);
                        o.a(outputStream);
                        o.a(httpURLConnection);
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream2 = inputStream;
                    o.a(inputStream2);
                    o.a(outputStream);
                    o.a(httpURLConnection);
                    throw th;
                }
            } catch (IOException e7) {
                e = e7;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                o.a(inputStream2);
                o.a(outputStream);
                o.a(httpURLConnection);
                throw th;
            }
        } catch (IOException e10) {
            e = e10;
            outputStream = null;
            inputStream = outputStream;
            r.b(f20246j, "HttpUtils POST 上传失败, url: " + str + ", error: " + e.getMessage());
            o.a(inputStream);
            o.a(outputStream);
            o.a(httpURLConnection);
            return null;
        } catch (Throwable th5) {
            th = th5;
            outputStream = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(String str, Map<String, String> map) throws IOException {
        return b(str, map, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String b(String str, Map<String, String> map, boolean z4) throws IOException {
        return a(f20248l, str, map, z4);
    }

    public static boolean b(String str) throws Throwable {
        HttpURLConnection httpURLConnection;
        int responseCode;
        if (TextUtils.isEmpty(str)) {
            r.a(f20246j, "doGetAdMonitor dbUrl is null");
            return true;
        }
        HttpURLConnection httpURLConnection2 = null;
        int i10 = 0;
        int i11 = 0;
        while (i10 < 3) {
            try {
                try {
                    try {
                        if (i11 / 100 == 3) {
                            i10++;
                            str = httpURLConnection2.getHeaderField("Location");
                            r.a(f20246j, "redirect url is:" + str);
                        }
                        httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (ProtocolException e2) {
                    e = e2;
                } catch (Exception e4) {
                    e = e4;
                }
                try {
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setRequestMethod(f20247k);
                    httpURLConnection.setConnectTimeout(30000);
                    httpURLConnection.setReadTimeout(30000);
                    responseCode = httpURLConnection.getResponseCode();
                    r.a(f20246j, "AdMonitor get 请求url:" + str + "_ResponseCode：" + responseCode);
                } catch (ProtocolException e7) {
                    e = e7;
                    httpURLConnection2 = httpURLConnection;
                    if (TextUtils.isEmpty(e.getMessage()) && e.getMessage().contains("200 OK")) {
                        r.a(f20246j, "response code is 200, bug status line is invalid.");
                        try {
                            o.a(httpURLConnection2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                    o.a(httpURLConnection2);
                } catch (Exception e10) {
                    e = e10;
                    httpURLConnection2 = httpURLConnection;
                    r.b(f20246j, "HttpUtils doGetAdMonitor 上传异常:" + e.getMessage());
                    o.a(httpURLConnection2);
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection2 = httpURLConnection;
                    try {
                        o.a(httpURLConnection2);
                    } catch (Exception unused2) {
                    }
                    throw th;
                }
            } catch (Exception unused3) {
            }
            if (responseCode / 100 != 5 && responseCode / 100 != 3) {
                try {
                    o.a(httpURLConnection);
                } catch (Exception unused4) {
                }
                return true;
            }
            if (responseCode / 100 != 3) {
                o.a(httpURLConnection);
                return false;
            }
            i11 = responseCode;
            httpURLConnection2 = httpURLConnection;
        }
        r.a(f20246j, "redirectCount >= 3, return true");
        try {
            o.a(httpURLConnection2);
        } catch (Exception unused5) {
        }
        return true;
    }

    private static void a(HttpURLConnection httpURLConnection) {
        OneTrack.HttpRequestProperty httpReqPropConnection;
        if (httpURLConnection == null || (httpReqPropConnection = OneTrack.getHttpReqPropConnection()) == null) {
            return;
        }
        try {
            r.a(f20246j, "setCustomRequestProperty->connection: " + httpReqPropConnection.getType());
            httpURLConnection.setRequestProperty("Connection", httpReqPropConnection.getType());
        } catch (Exception e2) {
            S.m(e2, new StringBuilder("setCustomRequestProperty error: "), f20246j);
        }
    }

    public static String a(String str) throws IOException {
        return a(str, (Map<String, String>) null, false);
    }

    public static String a(String str, Map<String, String> map) throws IOException {
        return a(str, map, true);
    }

    public static String a(String str, Map<String, String> map, boolean z4) throws IOException {
        return a(f20247k, str, map, z4);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:41:0x00c8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x0082 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    private static String a(String str, String str2, Map<String, String> map, boolean z4) throws Throwable {
        ?? r11;
        ?? r10;
        String strA;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        String str3;
        ?? r42 = 0;
        r42 = 0;
        r42 = 0;
        try {
            if (map == null) {
                strA = null;
            } else {
                try {
                    strA = a(map, z4);
                } catch (Exception e2) {
                    e = e2;
                    outputStream = null;
                    httpURLConnection = null;
                    inputStream = null;
                    r.b(f20246j, "HttpUtils callRequest failed, url: " + str2 + ", e: ", e);
                    o.a(inputStream);
                    o.a(outputStream);
                    o.a(httpURLConnection);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    r10 = 0;
                    r11 = 0;
                    o.a((InputStream) r42);
                    o.a((OutputStream) r10);
                    o.a((HttpURLConnection) r11);
                    throw th;
                }
            }
            if (!f20247k.equals(str) || strA == null) {
                str3 = str2;
            } else {
                str3 = str2 + "? " + strA;
            }
            httpURLConnection = (HttpURLConnection) new URL(str3).openConnection();
            try {
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setReadTimeout(30000);
                a(httpURLConnection);
                try {
                    if (f20247k.equals(str)) {
                        httpURLConnection.setRequestMethod(f20247k);
                    } else {
                        if (f20248l.equals(str) && strA != null) {
                            httpURLConnection.setRequestMethod(f20248l);
                            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            httpURLConnection.setDoOutput(true);
                            byte[] bytes = strA.getBytes("UTF-8");
                            outputStream = httpURLConnection.getOutputStream();
                            try {
                                outputStream.write(bytes, 0, bytes.length);
                                outputStream.flush();
                                outputStream = outputStream;
                            } catch (Exception e4) {
                                e = e4;
                                inputStream = null;
                                r.b(f20246j, "HttpUtils callRequest failed, url: " + str2 + ", e: ", e);
                                o.a(inputStream);
                                o.a(outputStream);
                                o.a(httpURLConnection);
                                return null;
                            } catch (Throwable th3) {
                                th = th3;
                                r10 = outputStream;
                                r11 = httpURLConnection;
                                o.a((InputStream) r42);
                                o.a((OutputStream) r10);
                                o.a((HttpURLConnection) r11);
                                throw th;
                            }
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        inputStream = httpURLConnection.getInputStream();
                        byte[] bArrB = o.b(inputStream);
                        r.a(f20246j, "HttpUtils POST 上传成功 url: " + str2 + ", code: " + responseCode);
                        String str4 = new String(bArrB, "UTF-8");
                        o.a(inputStream);
                        o.a(outputStream);
                        o.a(httpURLConnection);
                        return str4;
                    }
                    byte[] bArrB2 = o.b(inputStream);
                    r.a(f20246j, "HttpUtils POST 上传成功 url: " + str2 + ", code: " + responseCode);
                    String str42 = new String(bArrB2, "UTF-8");
                    o.a(inputStream);
                    o.a(outputStream);
                    o.a(httpURLConnection);
                    return str42;
                } catch (Exception e7) {
                    e = e7;
                    r.b(f20246j, "HttpUtils callRequest failed, url: " + str2 + ", e: ", e);
                    o.a(inputStream);
                    o.a(outputStream);
                    o.a(httpURLConnection);
                    return null;
                }
                outputStream = null;
                int responseCode2 = httpURLConnection.getResponseCode();
                inputStream = httpURLConnection.getInputStream();
            } catch (Exception e10) {
                e = e10;
                outputStream = null;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                r10 = 0;
                r11 = httpURLConnection;
            }
        } catch (Throwable th5) {
            th = th5;
            r42 = f20248l;
            r10 = map;
            r11 = z4;
        }
    }

    private static String a(Map<String, String> map, boolean z4) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                if (!TextUtils.isEmpty(entry.getKey())) {
                    if (sb2.length() > 0) {
                        sb2.append(f20249m);
                    }
                    sb2.append(URLEncoder.encode(entry.getKey(), "UTF-8"));
                    sb2.append(f20250n);
                    sb2.append(URLEncoder.encode(entry.getValue() == null ? "null" : entry.getValue(), "UTF-8"));
                }
            } catch (UnsupportedEncodingException unused) {
                r.b(f20246j, "format params failed");
            }
        }
        if (z4) {
            String strA = a(map);
            if (sb2.length() > 0) {
                sb2.append(f20249m);
            }
            sb2.append(URLEncoder.encode("sign", "UTF-8"));
            sb2.append(f20250n);
            sb2.append(URLEncoder.encode(strA, "UTF-8"));
        }
        return sb2.toString();
    }

    public static String a(Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        if (map != null) {
            ArrayList<String> arrayList = new ArrayList(map.keySet());
            Collections.sort(arrayList);
            for (String str : arrayList) {
                if (!TextUtils.isEmpty(str)) {
                    sb2.append(str);
                    sb2.append(map.get(str));
                }
            }
        }
        sb2.append(f20252p);
        return com.xiaomi.onetrack.d.d.c(sb2.toString());
    }

    public static d a(String str, String str2, String str3) throws Throwable {
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        OutputStream outputStream2;
        d dVar;
        InputStream inputStream2;
        InputStream inputStream3 = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.setReadTimeout(60000);
                httpURLConnection.setRequestMethod(f20248l);
                httpURLConnection.setRequestProperty("accept", "*/*");
                httpURLConnection.setRequestProperty("connection", HttpHeaders.KEEP_ALIVE);
                httpURLConnection.setRequestProperty("Content-Type", "application/json");
                httpURLConnection.setRequestProperty("Authorization", str3);
                httpURLConnection.setDoOutput(true);
                byte[] bytes = str2.getBytes("UTF-8");
                outputStream = httpURLConnection.getOutputStream();
                try {
                    outputStream.write(bytes, 0, bytes.length);
                    outputStream.flush();
                    int responseCode = httpURLConnection.getResponseCode();
                    dVar = new d();
                    dVar.d = responseCode;
                    if (responseCode != 200) {
                        inputStream2 = httpURLConnection.getErrorStream();
                    } else {
                        inputStream2 = httpURLConnection.getInputStream();
                    }
                } catch (Exception e2) {
                    e = e2;
                    outputStream2 = outputStream;
                    inputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    dVar.a(new String(o.b(inputStream2), "UTF-8"));
                    if (dVar.d == 200) {
                        r.a(f20246j, "POST 成功 publishResponse:" + dVar.toString());
                    } else {
                        r.b(f20246j, "POST 失败 publishResponse:" + dVar.toString());
                    }
                    o.a(inputStream2);
                    o.a(outputStream);
                    o.a(httpURLConnection);
                    return dVar;
                } catch (Exception e4) {
                    inputStream = inputStream2;
                    e = e4;
                    outputStream2 = outputStream;
                    try {
                        r.b(f20246j, "HttpUtils post url:" + str + " ," + e.getMessage());
                        o.a(inputStream);
                        o.a(outputStream2);
                        o.a(httpURLConnection);
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream3 = inputStream;
                        outputStream = outputStream2;
                        o.a(inputStream3);
                        o.a(outputStream);
                        o.a(httpURLConnection);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    inputStream3 = inputStream2;
                    o.a(inputStream3);
                    o.a(outputStream);
                    o.a(httpURLConnection);
                    throw th;
                }
            } catch (Exception e7) {
                e = e7;
                inputStream = null;
                outputStream2 = null;
            } catch (Throwable th5) {
                th = th5;
                outputStream = null;
            }
        } catch (Exception e10) {
            e = e10;
            inputStream = null;
            outputStream2 = null;
            httpURLConnection = null;
        } catch (Throwable th6) {
            th = th6;
            outputStream = null;
            httpURLConnection = null;
        }
    }

    public static String a(String str, String str2, Map<String, String> map) throws Throwable {
        String strA;
        OutputStream outputStream;
        HttpURLConnection httpURLConnection;
        InputStream inputStream;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        InputStream inputStream2 = null;
        if (map == null) {
            strA = null;
        } else {
            try {
                strA = a(map, true);
            } catch (Exception e2) {
                e = e2;
                inputStream = null;
                outputStream = null;
                httpURLConnection = null;
                r.b(f20246j, "HttpUtils post token:" + str2 + " ," + e.getMessage());
                o.a(inputStream);
                o.a(outputStream);
                o.a(httpURLConnection);
                return null;
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
                httpURLConnection = null;
                o.a(inputStream2);
                o.a(outputStream);
                o.a(httpURLConnection);
                throw th;
            }
        }
        httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
        try {
            httpURLConnection.setConnectTimeout(60000);
            httpURLConnection.setReadTimeout(60000);
            httpURLConnection.setRequestMethod(f20248l);
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty("Authorization", "Bearer " + str);
            httpURLConnection.setDoOutput(true);
            byte[] bytes = strA.getBytes("UTF-8");
            outputStream = httpURLConnection.getOutputStream();
            try {
                outputStream.write(bytes, 0, bytes.length);
                outputStream.flush();
                int responseCode = httpURLConnection.getResponseCode();
                r.a(f20246j, "postGetToken responseData statusCode:" + responseCode);
                inputStream = httpURLConnection.getInputStream();
                try {
                    try {
                        String str3 = new String(o.b(inputStream), "UTF-8");
                        o.a(inputStream);
                        o.a(outputStream);
                        o.a(httpURLConnection);
                        return str3;
                    } catch (Exception e4) {
                        e = e4;
                        r.b(f20246j, "HttpUtils post token:" + str2 + " ," + e.getMessage());
                        o.a(inputStream);
                        o.a(outputStream);
                        o.a(httpURLConnection);
                        return null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream2 = inputStream;
                    o.a(inputStream2);
                    o.a(outputStream);
                    o.a(httpURLConnection);
                    throw th;
                }
            } catch (Exception e7) {
                e = e7;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                o.a(inputStream2);
                o.a(outputStream);
                o.a(httpURLConnection);
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            inputStream = null;
            outputStream = null;
        } catch (Throwable th5) {
            th = th5;
            outputStream = null;
        }
    }
}
