package Gd;

import A.W;
import A.X;
import A3.H2;
import Bg.l;
import Ef.F;
import J6.t;
import Jg.i;
import Nf.j;
import P5.Y;
import P9.B;
import V1.A;
import W6.s;
import Z8.e;
import Z8.f;
import Z8.g;
import Z8.h;
import Z8.k;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import be.C1370a;
import c9.C1431a;
import c9.C1433c;
import com.android.camera.log.Log;
import com.android.camera.module.LongExposureModule;
import com.android.camera2.compat.theme.custom.mm.top.P0;
import com.faceunity.core.avatar.model.Avatar;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.xiaomi.ai.android.codec.AudioEncoder;
import com.xiaomi.ai.android.utils.NetworkUtils;
import com.xiaomi.ai.android.vad.Vad;
import com.xiaomi.ai.android.vad.Vad2;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.mimoji.common.bean.AvatarBean;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import d9.C2229a;
import f9.E4;
import fc.C2588a;
import g9.C2639a;
import i9.AbstractC2763a;
import id.C2770a;
import id.C2771b;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import k9.C2841a;
import m9.C2969c;
import okhttp3.OkHttpClient;
import org.apache.poi.ss.usermodel.DateUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final d f3091h = new d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final CompositeDisposable f3092i = new CompositeDisposable();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Jd.d f3093a;
    public final Nd.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Nd.a f3094c;
    public Avatar d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rd.a f3096g = new Rd.a();
    public final ReentrantLock e = new ReentrantLock(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f3095f = new AtomicBoolean(false);

    public d() {
        Nd.b bVar = new Nd.b();
        this.b = bVar;
        this.f3094c = new Nd.a(bVar);
        this.f3093a = new Jd.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x05d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x05a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(id.d dVar) {
        String strB;
        C2588a<String> c2588aC;
        String str;
        C2588a<String> c2588a;
        String str2;
        String str3;
        U8.a aVar;
        String str4;
        int i10 = 0;
        if (!Eh.a.d()) {
            Log.d("FUDataCenter", "downVersionJson: network is unavailable", new Object[0]);
            b();
            return;
        }
        File file = new File(i.A(i.n()));
        boolean z4 = C2770a.f22739a;
        if (!z4 && file.exists() && System.currentTimeMillis() - file.lastModified() < DateUtil.DAY_MILLISECONDS) {
            b();
            return;
        }
        String strConcat = ((z4 || C2770a.b) ? "https://preview4test.i.ai.mi.com" : C2770a.f22740c ? "https://preview.i.ai.mi.com" : "https://i.ai.mi.com").concat("/api/mengpai/materials");
        Cc.b.b(2, "FUDataCenter", "version json url:" + strConcat);
        C2771b c2771b = new C2771b(strConcat);
        j jVar = new j();
        jVar.f5872a = new HashMap();
        jVar.f("aivs.env", 0);
        jVar.f("auth.req_token_mode", 0);
        jVar.e("auth.support_multiply_client_id", false);
        jVar.f("connection.connect_timeout", 15);
        jVar.f("connection.max_reconnect_interval", 1800);
        jVar.f("connection.http_dns_expire_in", 604800);
        jVar.f("connection.refresh_http_dns_interval", 30);
        jVar.f("connection.keep_alive_type", 1);
        jVar.f("connection.max_keep_alive_time", 900);
        jVar.f("connection.ping_interval", 90);
        jVar.f("connection.xmd_ping_interval", 30);
        jVar.e("connection.quit_if_new_token_invalid", false);
        jVar.e("connection.enable_http_dns", true);
        jVar.e("connection.enable_abroad_url", false);
        jVar.e("connection.enable_instruction_ack", true);
        jVar.e("connection.enable_refresh_token_limit", true);
        jVar.f("connection.refresh_token_min_interval", 10);
        jVar.f("connection.max_refresh_times_during_limit", 3);
        jVar.e("connection.enable_refresh_token_ahead", true);
        jVar.e("connection.enable_ipv6_http_dns", false);
        jVar.e("connection.enable_cloud_control", true);
        jVar.e("connection.enable_horse_race", true);
        jVar.f("connection.tcp_horse_num", 3);
        jVar.f("connection.horse_race_timeout", 5000);
        jVar.f("connection.horse_race_interval", 300);
        jVar.f("connection.xmd_event_resend_count", 10);
        jVar.f("connection.xmd_binary_resend_count", 8);
        jVar.f("connection.xmd_resend_delay", 300);
        jVar.f("connection.xmd_stream_wait_time", 5000);
        jVar.f("connection.xmd_conn_resend_count", 10);
        jVar.f("connection.xmd_conn_resend_delay", 200);
        jVar.e("connection.enable_lite_crypt", true);
        jVar.f("connection.xmd_ws_expire_in", DateUtil.SECONDS_PER_DAY);
        jVar.f("connection.net_available_wait_time", 3000);
        jVar.f("connection.dns_fail_count", 4);
        jVar.f("connection.dns_fail_time", 2000);
        jVar.e("connection.xmd_enable_mtu_detect", true);
        jVar.f("connection.xmd_slice_size", 1320);
        jVar.f("connection.try_again_threshold", 3000);
        jVar.e("auth.device.id.use.imei", true);
        jVar.g("asr.codec", "OPUS");
        jVar.f("asr.bits", 16);
        jVar.f("asr.bitrate", AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND);
        jVar.f("asr.channel", 1);
        jVar.f("asr.vad_type", 1);
        jVar.e("asr.enable_new_vad", false);
        jVar.f("asr.recv_timeout", 6);
        jVar.f("asr.minvoice", 25);
        jVar.f("asr.minsil", 50);
        jVar.f("asr.maxvoice", 1500);
        jVar.f("asr.max_length_reset", PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
        jVar.g("asr.lang", "zh-CN");
        jVar.e("asr.enable_partial_result", true);
        jVar.e("asr.remove_end_punctuation", true);
        jVar.e("asr.enable_smart_volume", false);
        jVar.g("tts.codec", "MP3");
        jVar.g("tts.lang", "zh-CN");
        jVar.g("tts.audio_type", "stream");
        jVar.e("tts.enable_internal_player", true);
        jVar.f("tts.recv_timeout", 5);
        jVar.e("track.enable", true);
        jVar.f("track.max_track_data_size", 95);
        jVar.f("track.max_track_internal_data_size", 10);
        ((HashMap) jVar.f5872a).put("track.max_local_track_length", 2097152L);
        jVar.f("track.max_track_times", 100);
        jVar.f("track.max_wait_time", 10);
        jVar.f("track.cache_period_check_interval", 10);
        jVar.f("track.disk_period_check_interval", 1200);
        jVar.f("continuousdialog.head_timeout", 3);
        jVar.f("continuousdialog.pause_timeout", 3);
        jVar.f("continuousdialog.max_cache_size", 9600);
        jVar.f("continuousdialog.max_segment_num", 2);
        jVar.e("continuousdialog.enable_timeout", true);
        jVar.e("logupload.enable", false);
        jVar.f("logupload.max_track_data_size", 1000);
        jVar.f("logupload.max_data_track_times", 100);
        jVar.f("logupload.max_entrance_track_times", 300);
        jVar.f("logupload.period_check_interval", 10);
        jVar.f("logupload.disk_period_check_interval", 1200);
        ((HashMap) jVar.f5872a).put("logupload.max_local_track_length", 2097152L);
        jVar.f("general_track.max_track_data_size", 45);
        jVar.f("general_track.max_track_times", 100);
        jVar.f("general_track.period_check_interval", 10);
        jVar.f("general_track.disk_period_check_interval", 120);
        ((HashMap) jVar.f5872a).put("general_track.max_local_track_length", 2097152L);
        jVar.e("LimitedDiskCache.enable", false);
        jVar.f("LimitedDiskCache.max_disk_save_times", LongExposureModule.NEXT_UPDATE_DELAY);
        jVar.g(B.g(-1898253120, "\uf4a1\uf4b5\uf4b4\uf4a8\uf4ee\uf4a3\uf4ac\uf4a9\uf4a5\uf4ae\uf4b4\uf49f\uf4a9\uf4a4"), B.g(-1898253120, "\uf4f8\uf4f6\uf4f5\uf4f3\uf4f3\uf4f0\uf4f6\uf4f1\uf4f0\uf4f6\uf4f8\uf4f2\uf4f4\uf4f6\uf4f3\uf4f2\uf4f3\uf4f2"));
        jVar.g(B.g(-1898253120, "\uf4a1\uf4b5\uf4b4\uf4a8\uf4ee\uf4a1\uf4ae\uf4af\uf4ae\uf4b9\uf4ad\uf4af\uf4b5\uf4b3\uf4ee\uf4b3\uf4a9\uf4a7\uf4ae\uf49f\uf4b3\uf4a5\uf4a3\uf4b2\uf4a5\uf4b4"), B.g(-1898253120, "\uf48b\uf489\uf488\uf488\uf497\uf4b7\uf497\uf486\uf4a3\uf4b1\uf4f6\uf4f0\uf4b2\uf4b0\uf4b1\uf4f4\uf481\uf488\uf4f8\uf48c\uf4ab\uf4f4\uf4a3\uf4ba\uf4ae\uf4f4\uf4b2\uf4b1\uf489\uf4a6\uf4a4\uf4a6\uf4b3\uf4ad\uf4f5\uf4a6\uf483\uf4ba\uf48e\uf4f3\uf4b1\uf48d\uf4a4\uf4aa\uf4b2\uf499\uf497\uf481\uf48f\uf4b0\uf4a7\uf4f1\uf4a5\uf488\uf486\uf48c\uf489\uf481\uf488\uf4aa\uf48b\uf4f9\uf48e\uf4ab\uf49f\uf481\uf4ed\uf48b\uf4af\uf486\uf4b3\uf4f8\uf4a5\uf481\uf4ed\uf4f1\uf4f8\uf4f9\uf483\uf498\uf4ac\uf4b2\uf488\uf4ad\uf499\uf481"));
        Application application = Global.getApplication();
        if (Ti.b.m(application, application.getPackageName())) {
            jVar.g(B.g(-1898253120, "\uf4a1\uf4b5\uf4b4\uf4a8\uf4ee\uf4a1\uf4ae\uf4af\uf4ae\uf4b9\uf4ad\uf4af\uf4b5\uf4b3\uf4ee\uf4a1\uf4b0\uf4a9\uf49f\uf4ab\uf4a5\uf4b9"), B.g(-1898253120, "\uf482\uf4a6\uf48c\uf482\uf491\uf4a5\uf48b\uf483\uf4ba\uf488\uf490\uf482\uf489\uf48b\uf4f7\uf482\uf481\uf491\uf4f7\uf4b1\uf4f9\uf4a2\uf4b8\uf4ab\uf4b4\uf4b1\uf497\uf4aa\uf493\uf481\uf48e\uf483\uf4b0\uf487\uf482\uf481\uf491\uf4a2\uf484\uf4f2\uf49a\uf4b4\uf499"));
        } else {
            jVar.g(B.g(-1898253120, "\uf4a1\uf4b5\uf4b4\uf4a8\uf4ee\uf4a1\uf4ae\uf4af\uf4ae\uf4b9\uf4ad\uf4af\uf4b5\uf4b3\uf4ee\uf4a1\uf4b0\uf4a9\uf49f\uf4ab\uf4a5\uf4b9"), B.g(-1898253120, "\uf497\uf4b3\uf4a2\uf494\uf4a5\uf498\uf484\uf4a2\uf4f7\uf483\uf48f\uf4aa\uf4b2\uf4b7\uf4f9\uf483\uf484\uf4b7\uf4f2\uf4f2\uf4ae\uf499\uf4a6\uf498\uf4b2\uf497\uf4f0\uf4b1\uf497\uf4ad\uf4a2\uf4b0\uf493\uf485\uf485\uf488\uf48a\uf4b5\uf48f\uf489\uf48a\uf48c\uf481"));
        }
        E4 e4 = new E4();
        int i11 = Z8.a.f10495a;
        e eVar = new e();
        eVar.b = jVar;
        Context applicationContext = application.getApplicationContext();
        eVar.f10515l = applicationContext;
        C2841a.f23289a = new l();
        if (!e4.d.b()) {
            e4.d = C2588a.c(TimeZone.getDefault().getID());
        }
        if (!e4.e.b()) {
            e4.e = C2588a.c(NetworkUtils.b(applicationContext));
        }
        if (!jVar.a("auth.support_multiply_client_id", false)) {
            HashSet hashSet = C2229a.f21506a;
            synchronized (C2229a.class) {
                strB = C2229a.b(applicationContext);
            }
            c2588aC = C2588a.c(strB);
            e4.f22129a = c2588aC;
        } else {
            if (!e4.f22129a.b()) {
                C2841a.d("EngineImpl", "error: device id not set!!!");
                throw new IllegalArgumentException("device id not set!!!");
            }
            c2588aC = e4.f22129a;
        }
        c2588aC.a();
        e4.f22129a.a();
        eVar.f10517n = e4;
        eVar.f10510g = new HashMap();
        eVar.e(new a9.b(eVar, jVar.b("aivs.env", 0)));
        eVar.e(new a9.c(eVar));
        if (jVar.a("LimitedDiskCache.enable", false)) {
            c9.e eVarB = c9.e.b();
            int iB = jVar.b("LimitedDiskCache.max_disk_save_times", 0);
            if (eVarB.d) {
                C2841a.c("LimitedDiskCacheManager", "setMaxDiskSaveTimes fail,has been init");
            } else {
                eVarB.f11745c = iB;
            }
        }
        t tVar = C2639a.f22223a;
        f fVar = new f();
        fVar.f10519a = new ConcurrentHashMap();
        new ConcurrentHashMap();
        HashSet hashSet2 = new HashSet();
        fVar.f10520c = hashSet2;
        HashSet hashSet3 = new HashSet();
        fVar.d = hashSet3;
        A.k(hashSet2, "SpeechRecognizer.Cancel", "System.Ack", "Settings.GlobalConfig", "General.ContextUpdate");
        hashSet3.add("General.Push");
        eVar.d = fVar;
        eVar.f10508c = new g(eVar);
        Z8.b bVar = new Z8.b();
        bVar.b = 0;
        HashSet hashSet4 = new HashSet();
        bVar.e = hashSet4;
        bVar.f10496a = eVar;
        hashSet4.add("SpeechSynthesizer.Speak");
        hashSet4.add("SpeechSynthesizer.FinishSpeakStream");
        eVar.e = bVar;
        HandlerThread handlerThread = new HandlerThread("DownloadThread");
        eVar.f10513j = handlerThread;
        handlerThread.start();
        Y y10 = new Y(eVar.f10513j.getLooper());
        y10.b = eVar;
        eVar.f10511h = y10;
        HandlerThread handlerThread2 = new HandlerThread("UploadThread");
        eVar.f10514k = handlerThread2;
        handlerThread2.start();
        k kVar = new k(eVar.f10514k.getLooper());
        kVar.f10547f = new LinkedList<>();
        kVar.f10545a = eVar;
        String strD = jVar.d("asr.codec", "PCM");
        kVar.e = strD;
        String str5 = null;
        if (!jVar.a("asr.encoded_by_client", false) && (strD.equals("BV32_FLOAT") || strD.equals("OPUS"))) {
            AudioEncoder audioEncoder = new AudioEncoder();
            audioEncoder.f18192a = eVar;
            kVar.b = audioEncoder;
            if (!audioEncoder.b()) {
                audioEncoder.c();
                kVar.b = null;
            }
        }
        boolean z7 = jVar.b("asr.vad_type", 0) == 1;
        kVar.d = z7;
        if (z7) {
            if (jVar.a("asr.enable_new_vad", false)) {
                int iB2 = jVar.b("asr.minvoice", 0);
                int iB3 = jVar.b("asr.minsil", 0);
                int iB4 = jVar.b("asr.maxvoice", 0);
                int iB5 = jVar.b("asr.max_length_reset", 0);
                Vad2 vad2 = new Vad2();
                vad2.f18206c = new int[8];
                vad2.d = new byte[640];
                vad2.e = 0;
                vad2.f18208g = -1;
                vad2.f18209h = 1;
                vad2.f18210i = false;
                vad2.f18211j = iB2;
                vad2.f18212k = iB3;
                vad2.f18213l = iB4;
                vad2.f18214m = iB5;
                kVar.f10546c = vad2;
                str4 = "use new vad";
            } else {
                Vad vad = new Vad();
                vad.e = new byte[AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND];
                vad.f18200h = 600;
                vad.f18201i = 200;
                vad.f18202j = 4.0f;
                kVar.f10546c = vad;
                str4 = "use default vad";
            }
            C2841a.b("UploadHandler", str4);
        }
        eVar.f10512i = kVar;
        eVar.b(eVar.c(), false);
        Z8.j jVar2 = new Z8.j();
        jVar2.f10538f = new ConcurrentHashMap();
        jVar2.f10539g = new CopyOnWriteArraySet();
        jVar2.f10540h = new ConcurrentHashMap();
        jVar2.f10541i = new ConcurrentHashMap();
        jVar2.f10542j = new CopyOnWriteArraySet();
        jVar2.f10543k = 0L;
        jVar2.f10544l = false;
        jVar2.f10537c = eVar;
        AbstractC2763a abstractC2763a = eVar.f10509f;
        C1431a c1431a = new C1431a();
        j jVar3 = abstractC2763a.f22721a;
        t tVar2 = C2639a.f22223a;
        s sVarK = tVar2.k();
        c1431a.b = sVarK;
        sVarK.F("app_id", jVar3.c("auth.client_id"));
        E4 e42 = abstractC2763a.e;
        if (e42.f22129a.b()) {
            ((s) c1431a.b).F("did", e42.f22129a.a());
        }
        s sVarK2 = tVar2.k();
        ((s) c1431a.b).I("env", sVarK2);
        sVarK2.F("log.version", "3.0");
        int iB6 = jVar3.b("aivs.env", 0);
        if (iB6 == 2) {
            str = "staging";
        } else if (iB6 == 1) {
            str = "preview";
        } else {
            if (iB6 != 0) {
                if (iB6 == 3) {
                    str = "preview4test";
                }
                sVarK2.D(abstractC2763a.b.f8779a, "authmode");
                sVarK2.F("sdk.type", "java");
                sVarK2.D(jVar3.b("asr.vad_type", 0), "sdk.vad.type");
                c2588a = e42.f22131f;
                if (c2588a.b()) {
                    sVarK2.F("engine.id", c2588a.a());
                }
                ((s) c1431a.b).I("data", tVar2.j());
                c1431a.f11731c = eVar;
                c1431a.a("sdk.type", "android");
                c1431a.a("sdk.version", "1.39.1");
                int i12 = Build.VERSION.SDK_INT;
                synchronized (c1431a) {
                    ((s) ((s) c1431a.b).A("env")).D(i12, "android.androidsdk.version");
                }
                c1431a.a("android.app.package", applicationContext.getPackageName());
                AbstractC2763a abstractC2763a2 = eVar.f10509f;
                if (abstractC2763a2 != null) {
                    c1431a.a("channel.type", abstractC2763a2.c());
                }
                try {
                    str2 = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException e) {
                    C2841a.d("AndroidTrackInfo", android.util.Log.getStackTraceString(e));
                    str2 = null;
                }
                if (str2 != null) {
                    c1431a.a("android.app.version", str2);
                }
                String strC = eVar.b.c("track.device");
                if (TextUtils.isEmpty(strC)) {
                    c1431a.a("android.device", Build.MODEL);
                } else {
                    c1431a.a("android.device", strC);
                }
                jVar2.d = c1431a;
                jVar2.e = new C1433c(jVar2.f10537c, c1431a, new F(jVar2));
                if (jVar2.f10537c.b.a("track.enable", false)) {
                    HandlerThread handlerThread3 = new HandlerThread("TrackThread");
                    jVar2.f10536a = handlerThread3;
                    handlerThread3.start();
                    jVar2.b = new Handler(handlerThread3.getLooper(), new Z8.i(jVar2));
                    jVar2.c();
                }
                eVar.f10518o = jVar2;
                h hVar = new h();
                hVar.b = eVar;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
                hVar.f10523a = scheduledThreadPoolExecutor;
                scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
                j jVar4 = eVar.b;
                hVar.f10524c = jVar4.b("asr.recv_timeout", 5);
                hVar.d = jVar4.b("tts.recv_timeout", 5);
                hVar.e = new ConcurrentHashMap();
                hVar.f10525f = new ConcurrentHashMap();
                eVar.f10516m = hVar;
                Z8.d dVar2 = new Z8.d();
                dVar2.f10505h = 0;
                dVar2.f10507j = new SecureRandom();
                dVar2.f10501a = eVar;
                dVar2.b = eVar.f10515l;
                j jVar5 = eVar.b;
                dVar2.d = jVar5.c("auth.client_id");
                dVar2.f10503f = jVar5.c("user_id");
                dVar2.e = eVar.f10517n.f22129a.b() ? eVar.f10517n.f22129a.a() : "";
                dVar2.f10504g = new OkHttpClient.Builder().addInterceptor(new C2969c()).connectTimeout(jVar5.b("connection.connect_timeout", 0), TimeUnit.SECONDS).build();
                dVar2.f10502c = new Z8.c(dVar2);
                eVar.f10515l.registerReceiver(new NetworkUtils.a(eVar), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                eVar.d();
                C2841a.b("EngineImpl", "getAuthorization ");
                AbstractC2763a abstractC2763a3 = eVar.f10509f;
                if (abstractC2763a3 == null || (aVar = abstractC2763a3.b) == null) {
                    str3 = "getAuthorization: AuthProvider not set";
                } else {
                    String strB2 = aVar.b(false, false, null);
                    if (!TextUtils.isEmpty(strB2)) {
                        str5 = strB2;
                        String strG = B.g(-1898253120, "\uf4b2\uf4a5\uf4b1\uf4b5\uf4a5\uf4b3\uf4b4\uf4ed\uf4a9\uf4a4");
                        String strG2 = B.g(-1898253120, "\uf4f3\uf4f2\uf4f8\uf4f8\uf4f9");
                        if (c2771b.e == null) {
                            c2771b.e = new HashMap();
                        }
                        c2771b.e.put(strG, strG2);
                        String strG3 = B.g(-1898253120, "\uf481\uf4b5\uf4b4\uf4a8\uf4af\uf4b2\uf4a9\uf4ba\uf4a1\uf4b4\uf4a9\uf4af\uf4ae");
                        if (c2771b.e == null) {
                            c2771b.e = new HashMap();
                        }
                        c2771b.e.put(strG3, str5);
                        Yc.b.impl().ifPresent(new P0(c2771b, 9));
                        f3092i.add(c2771b.g(id.c.class).subscribe(new a(i10, this, dVar), new b(i10)));
                        return;
                    }
                    str3 = "getAuthorization: failed to getAuthHeader";
                }
                C2841a.d("EngineImpl", str3);
                String strG4 = B.g(-1898253120, "\uf4b2\uf4a5\uf4b1\uf4b5\uf4a5\uf4b3\uf4b4\uf4ed\uf4a9\uf4a4");
                String strG22 = B.g(-1898253120, "\uf4f3\uf4f2\uf4f8\uf4f8\uf4f9");
                if (c2771b.e == null) {
                }
                c2771b.e.put(strG4, strG22);
                String strG32 = B.g(-1898253120, "\uf481\uf4b5\uf4b4\uf4a8\uf4af\uf4b2\uf4a9\uf4ba\uf4a1\uf4b4\uf4a9\uf4af\uf4ae");
                if (c2771b.e == null) {
                }
                c2771b.e.put(strG32, str5);
                Yc.b.impl().ifPresent(new P0(c2771b, 9));
                f3092i.add(c2771b.g(id.c.class).subscribe(new a(i10, this, dVar), new b(i10)));
                return;
            }
            str = "production";
        }
        sVarK2.F("cloud", str);
        sVarK2.D(abstractC2763a.b.f8779a, "authmode");
        sVarK2.F("sdk.type", "java");
        sVarK2.D(jVar3.b("asr.vad_type", 0), "sdk.vad.type");
        c2588a = e42.f22131f;
        if (c2588a.b()) {
        }
        ((s) c1431a.b).I("data", tVar2.j());
        c1431a.f11731c = eVar;
        c1431a.a("sdk.type", "android");
        c1431a.a("sdk.version", "1.39.1");
        int i122 = Build.VERSION.SDK_INT;
        synchronized (c1431a) {
        }
    }

    public final void b() {
        String strL;
        String strA = i.A("config/version.json");
        if (H2.l(strA)) {
            try {
                strL = Xb.t.l(new File(strA));
            } catch (IOException e) {
                Log.e("FUDataCenter", X.h(e, new StringBuilder("fillLocalUrlJson: ")), new Object[0]);
                strL = null;
            }
            Ag.c.p(strL, this.f3096g);
            m();
        }
    }

    public final int c(String str) {
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (this.f3095f.get()) {
                return this.f3094c.d(str);
            }
            Cc.b.b(4, "FUDataCenter", "getAge Uninitialized");
            reentrantLock.unlock();
            return -1;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Kd.a d(Avatar avatar) {
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (!this.f3095f.get()) {
                Cc.b.b(4, "FUDataCenter", "getAnimationParseBeanByAge Uninitialized");
                return null;
            }
            if (avatar != null) {
                return this.f3094c.e(avatar);
            }
            Cc.b.b(4, "FUDataCenter", "getAnimationParseBeanByAge avatar isEmpty");
            return null;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final Avatar e(AvatarItem avatarItem) {
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (!this.f3095f.get()) {
                Cc.b.b(4, "FUDataCenter", "getAvatarByAvatarItem Uninitialized");
                return null;
            }
            if (avatarItem != null) {
                return this.f3094c.g(avatarItem);
            }
            Cc.b.b(4, "FUDataCenter", "getAvatarByAvatarItem AvatarItem isEmpty");
            return null;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final String f() {
        Nd.b bVar = this.b;
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (!this.f3095f.get()) {
                Cc.b.b(4, "FUDataCenter", "getAvatarData Uninitialized");
                return null;
            }
            if (Hg.g.v(bVar.f5802g)) {
                Cc.b.b(4, "FUDataCenter", "getAvatarData mAvatarPathMap isEmpty");
                return null;
            }
            Cc.b.b(0, "FUDataCenter", "getAvatarData name:others/controller_config.bundle");
            String str = (String) bVar.f5802g.get("others/controller_config.bundle");
            Cc.b.b(1, "FUDataCenter", "getAvatarData name:others/controller_config.bundle bundlePath:" + str);
            return str;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final ArrayList<AvatarItem> g() {
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (this.f3095f.get()) {
                return this.f3094c.h();
            }
            Cc.b.b(4, "FUDataCenter", "getAvatarModels Uninitialized");
            reentrantLock.unlock();
            return null;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final int h() {
        ArrayList<AvatarItem> arrayListG = g();
        for (int i10 = 0; i10 < arrayListG.size(); i10++) {
            AvatarItem avatarItem = arrayListG.get(i10);
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if ((C3593b.i1() ? "cyberpunk_human" : "spacesuit_human").equals(avatarItem.f15870id)) {
                return i10;
            }
        }
        return (arrayListG.size() <= 2 || !arrayListG.get(2).f19361m) ? 0 : 2;
    }

    public final String i(String str) {
        Nd.b bVar = this.b;
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (!this.f3095f.get()) {
                Cc.b.b(4, "FUDataCenter", "getJsonData Uninitialized");
                return null;
            }
            if (Hg.g.v(bVar.f5806k)) {
                Cc.b.b(4, "FUDataCenter", "getJsonData mJsonMap isEmpty");
                return null;
            }
            Cc.b.b(0, "FUDataCenter", "getJsonData name:".concat(str));
            String str2 = bVar.f5806k.get(str);
            Cc.b.b(1, "FUDataCenter", "getJsonData name:" + str + " jsonPath:" + str2);
            return str2;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final String j(String str) {
        Nd.b bVar = this.b;
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (!this.f3095f.get()) {
                Cc.b.b(4, "FUDataCenter", "getNaMaSDKData Uninitialized");
                return null;
            }
            if (Hg.g.v(bVar.e)) {
                Cc.b.b(4, "FUDataCenter", "getNaMaSDKData mNaMaSdkPathMap isEmpty");
                return null;
            }
            Cc.b.b(0, "FUDataCenter", "getNaMaSDKData name:" + str);
            String str2 = (String) bVar.e.get(str);
            Cc.b.b(1, "FUDataCenter", "getNaMaSDKData name:" + str + " bundlePath:" + str2);
            return str2;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void k(String str) {
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            this.b.a(str);
            this.f3094c.j();
            this.f3095f.set(true);
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void l() {
        JSONArray jSONArrayOptJSONArray;
        Nd.b bVar = this.b;
        bVar.f5808m.clear();
        bVar.f5809n.clear();
        String strH = W.h(new StringBuilder(), i.f4109a, "human.json");
        if (TextUtils.isEmpty(strH)) {
            Cc.b.b(3, "FUDataCenter", "loadAvatarLists localAvatarListPath isEmpty");
            return;
        }
        ArrayList<AvatarItem> arrayList = bVar.f5808m;
        this.f3093a.getClass();
        Cc.b.b(0, "AvatarListJsonParse", "parseAvatarListJson avatarListJsonPath:" + strH + " isPrefab:false");
        try {
            String strB = C1370a.b(strH);
            if (strB == null || (jSONArrayOptJSONArray = new JSONObject(strB).optJSONArray("data")) == null || jSONArrayOptJSONArray.length() <= 0) {
                return;
            }
            ArrayList arrayListA = Jd.d.a(jSONArrayOptJSONArray);
            String strReplace = strH.replace("human.json", "");
            for (int i10 = 0; i10 < arrayListA.size(); i10++) {
                AvatarBean.FUDataBean fUDataBean = (AvatarBean.FUDataBean) arrayListA.get(i10);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strReplace);
                sb2.append(fUDataBean.f15870id);
                String str = File.separator;
                sb2.append(str);
                String string = sb2.toString();
                String uuId = fUDataBean.getUuId();
                String str2 = Id.a.f3747a + fUDataBean.f15870id + str;
                String str3 = string + "avatar.png";
                String str4 = string + "avatarIcon.png";
                String str5 = string + "avatar.json";
                fUDataBean.isPrefab();
                String str6 = fUDataBean.f15870id;
                boolean zIsDownloadState = fUDataBean.isDownloadState();
                AvatarItem avatarItem = new AvatarItem();
                avatarItem.b = uuId;
                avatarItem.f19353c = 0;
                avatarItem.d = str5;
                avatarItem.e = false;
                avatarItem.f19355g = str3;
                avatarItem.f19358j = str2;
                avatarItem.f19359k = str4;
                avatarItem.f19360l = false;
                avatarItem.f15870id = str6;
                avatarItem.f19361m = zIsDownloadState;
                arrayList.add(avatarItem);
            }
        } catch (JSONException e) {
            Cc.b.b(4, "AvatarListJsonParse", "readAvatarListJson JSONException:" + e.getMessage());
        }
    }

    public final void m() {
        HashMap<String, Hd.b> map = this.f3096g.b;
        ReentrantLock reentrantLock = this.e;
        reentrantLock.lock();
        try {
            if (!this.f3095f.get()) {
                Cc.b.b(4, "FUDataCenter", "setFileSourceMap Uninitialized");
                return;
            }
            boolean zV = Hg.g.v(map);
            Nd.b bVar = this.b;
            if (!zV) {
                bVar.f5807l = map;
            } else {
                bVar.f5807l.clear();
                Cc.b.b(4, "FUDataCenter", "setFileSourceMap map isEmpty");
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
