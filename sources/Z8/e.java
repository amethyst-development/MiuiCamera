package Z8;

import A.M2;
import P5.Y;
import P9.B;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.GmsVersion;
import com.xiaomi.ai.core.XMDChannel;
import d9.C2230b;
import f9.E4;
import i9.AbstractC2763a;
import i9.C2766d;
import java.lang.reflect.GenericDeclaration;
import java.util.HashMap;
import java.util.Locale;
import k9.C2841a;
import m9.C2970d;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends a {
    public Nf.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f10508c;
    public f d;
    public b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AbstractC2763a f10509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HashMap f10510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Y f10511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f10512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public HandlerThread f10513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HandlerThread f10514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Context f10515l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public h f10516m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public E4 f10517n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public j f10518o;

    public final Y8.b a(Class<?> cls) {
        return (Y8.b) this.f10510g.get(cls);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i10, boolean z4) {
        AbstractC2763a abstractC2763a;
        String str;
        C2970d c2970d;
        String strC;
        String strC2;
        C2841a.b("EngineImpl", "changeChannel: channelType=" + i10 + ", isNeedTrackInfo=" + z4);
        AbstractC2763a abstractC2763a2 = this.f10509f;
        if (abstractC2763a2 != null) {
            abstractC2763a2.m();
        }
        if (z4) {
            this.f10518o.b(false);
        }
        W8.a aVar = new W8.a();
        aVar.f8779a = 6;
        aVar.f9856l = this;
        aVar.f9857m = "DAA-TOKEN-V1";
        aVar.f9858n = new OkHttpClient();
        Context context = this.f10515l;
        if (context == null) {
            C2841a.d("AnonymousProvider", "initProvider: failed, context is not set");
            throw new IllegalArgumentException("context is not set");
        }
        byte[] byteArray = null;
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
            if (signatureArr.length != 0) {
                byteArray = signatureArr[0].toByteArray();
            }
        } catch (PackageManager.NameNotFoundException e) {
            C2841a.d("PackageUtils", Log.getStackTraceString(e));
        }
        aVar.e = B.b("MD5", byteArray);
        aVar.f9850f = B.b("SHA256", byteArray);
        aVar.f9851g = this.f10517n.f22129a.a();
        Nf.j jVar = this.b;
        if (jVar.b("aivs.env", -1) == -1) {
            C2841a.d("AnonymousProvider", "initProvider: failed, KEY_ENV is not set");
            throw new IllegalArgumentException("KEY_ENV is not set");
        }
        String strC3 = jVar.c("auth.client_id");
        aVar.f9852h = strC3;
        if (TextUtils.isEmpty(strC3)) {
            C2841a.d("AnonymousProvider", "initProvider: failed, CLIENT_ID is not set");
            throw new IllegalArgumentException("CLIENT_ID is not set");
        }
        String strC4 = jVar.c("auth.anonymous.api_key");
        aVar.f9853i = strC4;
        if (TextUtils.isEmpty(strC4)) {
            C2841a.d("AnonymousProvider", "initProvider: failed, API_KEY is not set");
            throw new IllegalArgumentException("API_KEY is not set");
        }
        String strC5 = jVar.c("auth.anonymous.sign_secret");
        aVar.f9854j = strC5;
        if (TextUtils.isEmpty(strC5)) {
            C2841a.d("AnonymousProvider", "initProvider: failed, SIGN_SECRET is not set");
            throw new IllegalArgumentException("SIGN_SECRET is not set");
        }
        int i11 = aVar.f8779a;
        Context context2 = this.f10515l;
        if (i11 == 5) {
            aVar.f9855k = context2.getPackageName();
        } else {
            String strC6 = jVar.c("auth.anonymous.device_name");
            aVar.f9855k = strC6;
            if (TextUtils.isEmpty(strC6)) {
            }
        }
        if (i10 == 0) {
            Nf.j jVar2 = this.b;
            C2766d c2766d = new C2766d(jVar2, this.f10517n, aVar, this.e);
            c2766d.f22735k = new OkHttpClient.Builder().build();
            if (c2766d.f22721a.a("connection.enable_lite_crypt", false)) {
                String strA = c2766d.f22722c.a("wss_expire_at");
                if (M2.b(strA)) {
                    c2766d.f22734j = false;
                    str = "checkWssMode:not in wss mode";
                } else if (System.currentTimeMillis() / 1000 > Long.parseLong(strA)) {
                    c2766d.f22734j = false;
                    c2766d.f22722c.i("wss_expire_at");
                    str = "checkWssMode:wss mode expired, try ws mode";
                } else {
                    c2766d.f22734j = true;
                    str = "checkWssMode:in wss mode";
                }
                C2841a.c("WSChannel", str);
            } else {
                c2766d.f22734j = true;
                C2841a.b("WSChannel", "checkWssMode:use wss by config");
            }
            if (c2766d.f22734j) {
                if (((HashMap) jVar2.f5872a).containsKey("connection.external_connect_url")) {
                    strC2 = jVar2.c("connection.external_connect_url");
                } else {
                    int iB = jVar2.b("aivs.env", 0);
                    strC2 = iB == 2 ? "ws://speech-staging.ai.xiaomi.com/speech/v1.0/longaccess" : iB == 1 ? "wss://speech-preview.ai.xiaomi.com/speech/v1.0/longaccess" : iB == 3 ? "wss://preview4test-access-speech.ai.xiaomi.com/speech/v1.0/longaccess" : jVar2.a("connection.enable_abroad_url", false) ? "wss://tw.speech.ai.xiaomi.com/speech/v1.0/longaccess" : "wss://speech.ai.xiaomi.com/speech/v1.0/longaccess";
                }
                c2970d = new C2970d(c2766d, strC2);
            } else {
                if (((HashMap) jVar2.f5872a).containsKey("connection.external_connect_url")) {
                    strC = jVar2.c("connection.external_connect_url");
                } else {
                    int iB2 = jVar2.b("aivs.env", 0);
                    strC = iB2 == 2 ? "ws://staging.access.speech.ai.xiaomi.com/speech/v1.0/longaccess" : iB2 == 1 ? "ws://preview.access.speech.ai.xiaomi.com/speech/v1.0/longaccess" : iB2 == 3 ? "ws://preview4test.access.speech.ai.xiaomi.com/speech/v1.0/longaccess" : jVar2.a("connection.enable_abroad_url", false) ? "ws://tw.access.speech.ai.xiaomi.com/speech/v1.0/longaccess" : "ws://access.speech.ai.xiaomi.com/speech/v1.0/longaccess";
                }
                c2970d = new C2970d(c2766d, strC);
            }
            c2766d.f22723f = c2970d;
            abstractC2763a = c2766d;
        } else {
            XMDChannel xMDChannel = new XMDChannel(this.b, this.f10517n, aVar, this.e);
            xMDChannel.f18223m = 1000000;
            xMDChannel.f18224n = 3000000;
            xMDChannel.f18225o = GmsVersion.VERSION_LONGHORN;
            xMDChannel.f18226p = GmsVersion.VERSION_ORLA;
            xMDChannel.f18227q = 0L;
            xMDChannel.r();
            abstractC2763a = xMDChannel;
        }
        aVar.b = abstractC2763a;
        this.f10509f = abstractC2763a;
        if (z4 && this.b.a("track.enable", false)) {
            j jVar3 = this.f10518o;
            if (jVar3.f10537c.b.a("track.enable", false)) {
                jVar3.b.obtainMessage(5).sendToTarget();
            }
            abstractC2763a.f22725h = this.f10518o.d;
        }
    }

    public final int c() {
        long j10;
        Nf.j jVar = this.b;
        int iB = jVar.b("connection.default_channel_type", 0);
        int iB2 = jVar.b("connection.channel_type", -1);
        if (iB2 == -1) {
            String strA = C2230b.a(this.f10515l, "aivs_cloud_control", "link_mode");
            if (TextUtils.isEmpty(strA)) {
                strA = this.e.a("link_mode");
            }
            C2841a.b("EngineImpl", "use cloud control link mode " + strA);
            if ("ws-wss".equals(strA)) {
                jVar.e("connection.enable_lite_crypt", true);
            } else if ("wss".equals(strA)) {
                jVar.e("connection.enable_lite_crypt", false);
                C2841a.b("EngineImpl", "use wss link mode");
            } else {
                iB2 = "xmd".equals(strA) ? 1 : iB;
            }
            iB2 = 0;
        }
        if (iB2 == 0) {
            return 0;
        }
        String strA2 = this.e.a("xmd_ws_expire_at");
        if (TextUtils.isEmpty(strA2)) {
            return 1;
        }
        try {
            j10 = Long.parseLong(strA2);
        } catch (NumberFormatException e) {
            C2841a.d("EngineImpl", Log.getStackTraceString(e));
            j10 = 0;
        }
        if (j10 - (System.currentTimeMillis() / 1000) >= 0) {
            C2841a.c("EngineImpl", "createChannel: use websocket channel in xmd mode");
            jVar.e("connection.enable_lite_crypt", false);
            return 0;
        }
        C2841a.b("EngineImpl", "createChannel: clear wss expire time in xmd mode");
        this.e.i("xmd_ws_expire_at");
        jVar.e("connection.enable_lite_crypt", true);
        return iB2;
    }

    public final void d() {
        E4 e4 = this.f10517n;
        String strA = (e4 == null || !e4.f22131f.b()) ? " " : this.f10517n.f22131f.a();
        Locale locale = Locale.US;
        C2841a.c("EngineImpl", "versionName=1.39.1, versionCode=20220629, engineId=" + strA + ",GIT_COMMIT=61a6466, spec version=0.0.468");
    }

    public final void e(Y8.b bVar) {
        HashMap map;
        GenericDeclaration genericDeclaration;
        if (bVar instanceof Y8.a) {
            map = this.f10510g;
            genericDeclaration = Y8.a.class;
        } else if (bVar instanceof Y8.c) {
            map = this.f10510g;
            genericDeclaration = Y8.c.class;
        } else if (bVar instanceof Y8.d) {
            map = this.f10510g;
            genericDeclaration = Y8.d.class;
        } else if (bVar instanceof Y8.e) {
            map = this.f10510g;
            genericDeclaration = Y8.e.class;
        } else if (bVar instanceof Y8.f) {
            map = this.f10510g;
            genericDeclaration = Y8.f.class;
        } else if (bVar instanceof Y8.g) {
            map = this.f10510g;
            genericDeclaration = Y8.g.class;
        } else {
            if (!(bVar instanceof Y8.h)) {
                C2841a.d("EngineImpl", "registerCapability: unknown Capability " + bVar);
                return;
            }
            map = this.f10510g;
            genericDeclaration = Y8.h.class;
        }
        map.put(genericDeclaration, bVar);
    }
}
