package B2;

import A.N2;
import A.S;
import A.W;
import C2.a;
import Ib.g;
import Ib.i;
import P9.B;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.android.camera.fragment.subtitle.FragmentSubtitle;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import io.reactivex.CompletableEmitter;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.transform.OutputKeys;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public C2.a b;
    public WebSocket d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f1040f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f1042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FragmentSubtitle.b f1043i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f1046l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1047m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1048n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1049o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f1050p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f1051q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f1052r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f1053s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1054t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CompletableEmitter f1055u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1038a = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1039c = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f1041g = B.g(-1898253120, "");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final StringBuilder f1044j = new StringBuilder();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1045k = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a f1056v = new a();

    public class a implements a.InterfaceC0013a {
        public a() {
        }

        @Override // C2.a.InterfaceC0013a
        public final void a() {
            b bVar = b.this;
            bVar.f1038a = true;
            Log.d("VoiceOnlineRecog", "onRecordReleased ", new Object[0]);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("status", 2);
                jSONObject2.put(OutputKeys.ENCODING, "raw");
                jSONObject.put("data", jSONObject2);
            } catch (JSONException e) {
                Log.e("VoiceOnlineRecog", "onRecordReleased: " + e.getMessage(), new Object[0]);
            }
            bVar.d.send(jSONObject.toString());
            bVar.f1039c = 0;
        }

        @Override // C2.a.InterfaceC0013a
        public final void b() {
            b.this.f1038a = false;
        }

        @Override // C2.a.InterfaceC0013a
        public final void c(int i10, byte[] bArr) {
            b bVar = b.this;
            try {
                if (bArr == null) {
                    Log.e("VoiceOnlineRecog", "onRecordBuffer data was null", new Object[0]);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                if (bVar.f1039c == 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    Log.d("VoiceOnlineRecog", "onRecordBuffer accessAppID: 5dafc190", new Object[0]);
                    jSONObject3.put("app_id", "5dafc190");
                    jSONObject2.put("aue", "raw");
                    jSONObject2.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, "cn_en");
                    jSONObject2.put("accent", "mandarin");
                    jSONObject2.put("domain", "xiaomi");
                    jSONObject2.put("rf", "deserted");
                    jSONObject2.put("dwa", "wpgs");
                    jSONObject2.put("rate", "16000");
                    jSONObject2.put("vgap", 15);
                    jSONObject.put("common", jSONObject3);
                    jSONObject.put("business", jSONObject2);
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("status", bVar.f1039c);
                jSONObject4.put("audio", Base64.getEncoder().encodeToString(Arrays.copyOf(bArr, i10)));
                jSONObject.put("data", jSONObject4);
                bVar.d.send(jSONObject.toString());
                bVar.f1039c = 1;
            } catch (Exception e) {
                Log.e("VoiceOnlineRecog", W.d(e, "onRecordBuffer Exception: "), new Object[0]);
            }
        }

        @Override // C2.a.InterfaceC0013a
        @JacocoForceIgnore
        public final void onError() {
            b.this.f1038a = false;
        }
    }

    /* JADX INFO: renamed from: B2.b$b, reason: collision with other inner class name */
    public static class C0007b extends WebSocketListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<b> f1058a;

        public C0007b(b bVar) {
            this.f1058a = new WeakReference<>(bVar);
        }

        @Override // okhttp3.WebSocketListener
        @JacocoForceIgnore
        public final void onClosed(@NonNull WebSocket webSocket, int i10, @NonNull String str) {
            super.onClosed(webSocket, i10, str);
            Log.d("Listener", N2.g("onClosed: ", str), new Object[0]);
        }

        @Override // okhttp3.WebSocketListener
        @JacocoForceIgnore
        public final void onClosing(@NonNull WebSocket webSocket, int i10, @NonNull String str) {
            super.onClosing(webSocket, i10, str);
            Log.d("Listener", N2.g("onClosing: ", str), new Object[0]);
        }

        @Override // okhttp3.WebSocketListener
        @JacocoForceIgnore
        public final void onFailure(@NonNull WebSocket webSocket, @NonNull Throwable th2, Response response) {
            super.onFailure(webSocket, th2, response);
            Log.d("Listener", "onFailure: throwable " + th2, new Object[0]);
            b bVar = this.f1058a.get();
            if (bVar == null) {
                Log.w("Listener", "onFailure: recog is null, returning.", new Object[0]);
                return;
            }
            if (bVar.f1054t) {
                bVar.d();
            }
            if (bVar.f1049o) {
                return;
            }
            FragmentSubtitle.b bVar2 = bVar.f1043i;
            if (bVar2 != null) {
                FragmentSubtitle fragmentSubtitle = FragmentSubtitle.this;
                fragmentSubtitle.oa();
                if (fragmentSubtitle.f14656i) {
                    fragmentSubtitle.f14658k.sendEmptyMessageDelayed(102, 500L);
                } else {
                    i iVar = new i();
                    iVar.f3746a = "key_common";
                    g gVar = new g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.a("subtitle_network_interruption");
                    iVar.d();
                }
            }
            if (response == null) {
                return;
            }
            try {
                Log.d("Listener", response.code() + "", new Object[0]);
                Log.d("Listener", response.body().string(), new Object[0]);
            } catch (IOException e) {
                Log.e("Listener", "IOException: " + e, new Object[0]);
            }
        }

        @Override // okhttp3.WebSocketListener
        public final void onMessage(@NonNull WebSocket webSocket, @NonNull String str) {
            String string;
            super.onMessage(webSocket, str);
            b bVar = this.f1058a.get();
            if (bVar == null) {
                Log.w("Listener", "onMessage: recog is null, returning.", new Object[0]);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                string = null;
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string2 = jSONObject.getString(B.g(-1898253120, "\uf4b3\uf4a9\uf4a4"));
                    if (!TextUtils.isEmpty(string2) && !string2.equals(bVar.f1052r)) {
                        Log.d(B.g(-1898253120, "\uf496\uf4af\uf4a9\uf4a3\uf4a5\uf48f\uf4ae\uf4ac\uf4a9\uf4ae\uf4a5\uf492\uf4a5\uf4a3\uf4af\uf4a7"), B.g(-1898253120, "\uf4b3\uf4b5\uf4a2\uf4b4\uf4a9\uf4b4\uf4ac\uf4a5\uf4e0\uf4b3\uf4a9\uf4a4\uf4e0\uf4fa\uf4e0") + string2, new Object[0]);
                        bVar.f1052r = string2;
                    }
                    JSONObject jSONObject2 = jSONObject.getJSONObject(B.g(-1898253120, "\uf4a4\uf4a1\uf4b4\uf4a1")).getJSONObject(B.g(-1898253120, "\uf4b2\uf4a5\uf4b3\uf4b5\uf4ac\uf4b4")).getJSONObject(B.g(-1898253120, "\uf4a3\uf4ae")).getJSONObject(B.g(-1898253120, "\uf4b3\uf4b4"));
                    bVar.f1041g = jSONObject2.getString(B.g(-1898253120, "\uf4b4\uf4b9\uf4b0\uf4a5"));
                    bVar.e = jSONObject2.getString(B.g(-1898253120, "\uf4a2\uf4a7"));
                    bVar.f1040f = jSONObject2.getString(B.g(-1898253120, "\uf4a5\uf4a4"));
                    JSONArray jSONArray = jSONObject2.getJSONArray(B.g(-1898253120, "\uf4b2\uf4b4")).optJSONObject(0).getJSONArray(B.g(-1898253120, "\uf4b7\uf4b3"));
                    StringBuilder sb2 = new StringBuilder();
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        sb2.append(jSONArray.optJSONObject(i10).getJSONArray(B.g(-1898253120, "\uf4a3\uf4b7")).optJSONObject(0).getString(B.g(-1898253120, "\uf4b7")));
                    }
                    string = sb2.toString();
                } catch (Exception e) {
                    Log.e(B.g(-1898253120, "\uf496\uf4af\uf4a9\uf4a3\uf4a5\uf48f\uf4ae\uf4ac\uf4a9\uf4ae\uf4a5\uf492\uf4a5\uf4a3\uf4af\uf4a7"), B.g(-1898253120, "\uf4a7\uf4a5\uf4b4\uf483\uf4af\uf4ae\uf4b4\uf4a5\uf4ae\uf4b4\uf4fa\uf4e0\uf485\uf4b8\uf4a3\uf4a5\uf4b0\uf4b4\uf4a9\uf4af\uf4ae\uf4e0") + e, new Object[0]);
                    string = null;
                }
            }
            if (TextUtils.isEmpty(string)) {
                Log.e("Listener", N2.g("data is empty , original message is: ", str), new Object[0]);
                return;
            }
            if (SessionDescription.SUPPORTED_SDP_VERSION.equals(bVar.f1041g)) {
                long j10 = bVar.f1046l;
                long j11 = bVar.f1050p;
                long j12 = j10 - j11;
                long j13 = bVar.f1051q - j11;
                long j14 = Long.parseLong(bVar.f1040f);
                long j15 = Long.parseLong(bVar.e);
                if ((bVar.f1048n && j15 > j12) || j14 < j13) {
                    Log.e("Listener", "Subtitles in pause: ", new Object[0]);
                    return;
                }
            }
            String strTrim = string.trim();
            String strReplaceAll = strTrim.replaceAll("[^a-z^A-Z^0-9]", "");
            int length = strReplaceAll.isEmpty() ? 30 : (strTrim.length() - strReplaceAll.length()) + strTrim.split("\\s+").length == 30 ? strTrim.length() : 53;
            if (strTrim.length() > length) {
                strTrim = strTrim.substring(0, length);
            }
            String strReplace = strTrim.replace("。", "");
            if (strReplace.endsWith(".")) {
                strReplace = S.i(strReplace, 1, 0);
            }
            if (strReplace.startsWith(".")) {
                strReplace = strReplace.substring(1);
            }
            String str2 = bVar.f1052r;
            if (str2 != null && !str2.equals(bVar.f1053s)) {
                if (bVar.f1048n) {
                    Log.e(B.g(-1898253120, "\uf496\uf4af\uf4a9\uf4a3\uf4a5\uf48f\uf4ae\uf4ac\uf4a9\uf4ae\uf4a5\uf492\uf4a5\uf4a3\uf4af\uf4a7"), B.g(-1898253120, "\uf4b3\uf4a8\uf4af\uf4b7\uf493\uf4b5\uf4a2\uf4b4\uf4a9\uf4b4\uf4ac\uf4a5\uf483\uf4af\uf4ae\uf4b4\uf4a5\uf4ae\uf4b4\uf4e0\uf4a6\uf4a1\uf4a9\uf4ac\uf4e0\uf4ec\uf4e0\uf4a9\uf4b3\uf490\uf4a1\uf4b5\uf4b3\uf4a5\uf492\uf4a5\uf4a3\uf4af\uf4b2\uf4a4\uf4a9\uf4ae\uf4a7\uf4e0") + bVar.f1048n, new Object[0]);
                } else {
                    ((Activity) bVar.f1042h).runOnUiThread(new B2.a(0, bVar, strReplace));
                }
            }
            if (SessionDescription.SUPPORTED_SDP_VERSION.equals(bVar.f1041g)) {
                i iVar = new i();
                iVar.f3746a = "key_common";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.a("trigger_subtitle");
                iVar.d();
                String strA = b.a(bVar, bVar.e);
                String strA2 = b.a(bVar, bVar.f1040f);
                int i11 = bVar.f1045k;
                bVar.f1045k = i11 + 1;
                StringBuilder sb3 = bVar.f1044j;
                sb3.append(i11);
                sb3.append("\n");
                sb3.append(strA + " --> " + strA2 + "\n");
                StringBuilder sb4 = new StringBuilder();
                sb4.append(strReplace);
                sb4.append("\n");
                sb3.append(sb4.toString());
                sb3.append("\n");
                if (bVar.f1049o && bVar.f1054t) {
                    Log.d("Listener", "final message return, stop recording: ", new Object[0]);
                    bVar.d();
                }
            }
        }
    }

    static {
        Ec.a.l("\uf496\uf4af\uf4a9\uf4a3\uf4a5\uf48f\uf4ae\uf4ac\uf4a9\uf4ae\uf4a5\uf492\uf4a5\uf4a3\uf4af\uf4a7");
        Ec.a.l("\uf4f0");
    }

    public b(Context context) {
        this.f1042h = context;
    }

    public static String a(b bVar, String str) {
        long j10 = Long.parseLong(str);
        long j11 = bVar.f1047m;
        if (j10 > j11) {
            j10 -= j11;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(B.g(-1898253120, "\uf488\uf488\uf4fa\uf4ad\uf4ad\uf4fa\uf4b3\uf4b3\uf4ec\uf493\uf493\uf493"), Locale.ENGLISH);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(B.g(-1898253120, "\uf487\uf48d\uf494\uf4eb\uf4f0\uf4f0\uf4fa\uf4f0\uf4f0")));
        return simpleDateFormat.format(Long.valueOf(j10));
    }

    public final String b() {
        StringBuilder sb2 = this.f1044j;
        String string = sb2.toString();
        sb2.delete(0, sb2.length());
        return TextUtils.isEmpty(string) ? Z.a.g().f20608k : string;
    }

    public final void c() {
        String str;
        String strG = B.g(-1898253120, "\uf4f1\uf4f6\uf4a5\uf4a3\uf4a5\uf4f9\uf4f5\uf4f5\uf4a3\uf4f5\uf4f4\uf4a4\uf4f9\uf4a2\uf4f7\uf4f7\uf4f1\uf4f6\uf4f9\uf4f1\uf4f2\uf4f1\uf4f4\uf4f3\uf4f6\uf4f2\uf4a6\uf4f2\uf4a4\uf4f0\uf4a2\uf4a5");
        String strG2 = B.g(-1898253120, "\uf4f5\uf4f8\uf4a4\uf4a5\uf4f9\uf4f1\uf4a2\uf4a3\uf4a5\uf4f1\uf4f6\uf4f3\uf4a2\uf4a2\uf4a1\uf4a2\uf4f5\uf4f8\uf4f2\uf4a6\uf4a1\uf4f2\uf4a4\uf4f3\uf4f8\uf4f7\uf4a2\uf4f5\uf4f9\uf4a6\uf4a2\uf4a3");
        String strG3 = B.g(-1898253120, "\uf4b7\uf4b3\uf4b3\uf4fa\uf4ef\uf4ef\uf4b8\uf4a9\uf4a1\uf4af\uf4ad\uf4a9\uf4ed\uf4a9\uf4b3\uf4b4\uf4ed\uf4a1\uf4b0\uf4a9\uf4ee\uf4b8\uf4a6\uf4b9\uf4b5\uf4ae\uf4ee\uf4a3\uf4ae\uf4ef\uf4b6\uf4f2\uf4ef\uf4a9\uf4b3\uf4b4");
        try {
            URL url = new URL(strG3.replace("ws://", "http://").replace("wss://", "https://"));
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            String str2 = simpleDateFormat.format(new Date());
            String host = url.getHost();
            StringBuilder sb2 = new StringBuilder("host: ");
            sb2.append(host);
            sb2.append("\ndate: ");
            sb2.append(str2);
            sb2.append("\nGET ");
            sb2.append(url.getPath());
            sb2.append(" HTTP/1.1");
            Charset charset = StandardCharsets.UTF_8;
            Mac mac = Mac.getInstance("hmacsha256");
            Log.d("AuthUtils", sb2.toString(), new Object[0]);
            mac.init(new SecretKeySpec(strG2.getBytes(charset), "hmacsha256"));
            str = strG3 + "?authorization=" + URLEncoder.encode(Base64.getEncoder().encodeToString(("hmac username=\"" + strG + "\", algorithm=\"hmac-sha256\", headers=\"host date request-line\", signature=\"" + Base64.getEncoder().encodeToString(mac.doFinal(sb2.toString().getBytes(charset))) + "\"").getBytes(charset))) + "&host=" + URLEncoder.encode(host) + "&date=" + URLEncoder.encode(str2);
        } catch (Exception e) {
            Log.e("AuthUtils", W.d(e, "assembleRequestUrl: "), new Object[0]);
            str = "";
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.d = builder.connectTimeout(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, timeUnit).readTimeout(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US, timeUnit).build().newWebSocket(new Request.Builder().url(str).build(), new C0007b(this));
    }

    public final void d() {
        Log.d(B.g(-1898253120, "\uf496\uf4af\uf4a9\uf4a3\uf4a5\uf48f\uf4ae\uf4ac\uf4a9\uf4ae\uf4a5\uf492\uf4a5\uf4a3\uf4af\uf4a7"), B.g(-1898253120, "\uf4b3\uf4b4\uf4af\uf4b0\uf490\uf4a3\uf4ad\uf492\uf4a5\uf4a3\uf4af\uf4b2\uf4a4\uf4a5\uf4b2\uf4e0"), new Object[0]);
        this.f1054t = false;
        WebSocket webSocket = this.d;
        if (webSocket != null) {
            webSocket.cancel();
        }
        C2.a aVar = this.b;
        if (aVar != null) {
            synchronized (aVar) {
                try {
                    aVar.e = true;
                    if (aVar.d == null) {
                        aVar.d = aVar.f1303c;
                    }
                    aVar.f1303c = null;
                    if (aVar.b != null) {
                        Log.d("PcmRecorder", "stopRecord...release", new Object[0]);
                        if (3 == aVar.b.getRecordingState() && 1 == aVar.b.getState()) {
                            Log.d("PcmRecorder", "stopRecord releaseRecording ing...", new Object[0]);
                            aVar.b.release();
                            Log.d("PcmRecorder", "stopRecord releaseRecording end...", new Object[0]);
                            aVar.b = null;
                        }
                        WeakReference<a.InterfaceC0013a> weakReference = aVar.d;
                        if (weakReference != null) {
                            a.InterfaceC0013a interfaceC0013a = weakReference.get();
                            if (interfaceC0013a != null) {
                                interfaceC0013a.a();
                            }
                            aVar.d = null;
                        }
                    }
                    Log.d("PcmRecorder", "stop record", new Object[0]);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.b = null;
        }
        CompletableEmitter completableEmitter = this.f1055u;
        if (completableEmitter != null) {
            completableEmitter.onComplete();
        }
    }
}
