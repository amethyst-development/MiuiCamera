package Z8;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import c9.C1431a;
import c9.C1433c;
import com.xiaomi.ai.android.utils.NetworkUtils;
import f9.C2366b5;
import f9.C2509r5;
import fc.C2588a;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import k9.C2841a;
import l9.C2895a;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HandlerThread f10536a;
    public Handler b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f10537c;
    public C1431a d;
    public C1433c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ConcurrentHashMap f10538f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CopyOnWriteArraySet f10539g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ConcurrentHashMap f10540h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ConcurrentHashMap f10541i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CopyOnWriteArraySet f10542j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f10543k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f10544l;

    public final void a(String str) {
        C2895a c2895a;
        if (!this.f10537c.b.a("track.enable", false) || str == null || (c2895a = (C2895a) this.f10538f.get(str)) == null) {
            return;
        }
        if (c2895a.b("v5.sdk.wakeup.send.first.binary.in") != 0 && c2895a.b("v5.sdk.asr.send.recognizer.recognize.out") == 0) {
            c2895a.e(System.currentTimeMillis(), c2895a.b("v5.sdk.wakeup.send.first.binary.out") != 0 ? "v5.sdk.wakeup.send.last.binary.out" : "v5.sdk.wakeup.send.first.binary.out");
            return;
        }
        c2895a.e(System.currentTimeMillis(), c2895a.b("v5.sdk.asr.send.first.binary.out") != 0 ? "v5.sdk.asr.send.last.binary.out" : "v5.sdk.asr.send.first.binary.out");
        if (this.f10543k == 0) {
            this.f10543k = System.currentTimeMillis();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f10543k;
        this.f10543k = System.currentTimeMillis();
        String str2 = this.f10544l ? "v5.sdk.asr.send.binary.include.event.interval.out" : "v5.sdk.asr.send.binary.exclude.event.interval.out";
        if (jCurrentTimeMillis > c2895a.b(str2)) {
            c2895a.e(jCurrentTimeMillis, str2);
        }
        this.f10544l = false;
    }

    public final void b(boolean z4) {
        synchronized (j.class) {
            try {
                if (!this.f10537c.b.a("track.enable", false)) {
                    C2841a.c("TrackManager", "postTrackInfo: track not enable");
                    return;
                }
                C2841a.b("TrackManager", "postTrackInfo " + z4);
                this.b.obtainMessage(0, Boolean.valueOf(z4)).sendToTarget();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        if (NetworkUtils.a(this.f10537c.f10515l)) {
            this.b.obtainMessage(1).sendToTarget();
        }
    }

    public final void d(g9.f fVar) {
        C2588a<String> c2588aD;
        C2895a c2895a;
        Object obj;
        String str;
        e eVar = this.f10537c;
        if (eVar.b.a("track.enable", false) && (c2588aD = fVar.d()) != null && c2588aD.b()) {
            g9.i iVar = (g9.i) fVar.b;
            ((g9.g) iVar).getClass();
            C2588a<?> c2588a = C2588a.b;
            CopyOnWriteArraySet copyOnWriteArraySet = this.f10542j;
            ConcurrentHashMap concurrentHashMap = this.f10538f;
            if (c2588a == null || !c2588a.b()) {
                c2895a = (C2895a) concurrentHashMap.get(c2588aD.a());
            } else if (copyOnWriteArraySet.contains((String) c2588a.a())) {
                c2895a = (C2895a) concurrentHashMap.get((String) c2588a.a());
                Objects.toString(c2588aD.a());
            } else {
                C2895a c2895a2 = (C2895a) concurrentHashMap.get(c2588aD.a());
                if (c2895a2 == null) {
                    Objects.toString(c2588aD.a());
                    c2895a2 = new C2895a(this.d);
                    concurrentHashMap.put(c2588aD.a(), c2895a2);
                    String strC = NetworkUtils.c(eVar.f10515l);
                    c2895a2.d("network", strC);
                    boolean zEquals = "WIFI".equals(strC);
                    Context context = eVar.f10515l;
                    if (zEquals) {
                        c2895a2.c("network.wifi.signal.level", NetworkUtils.d(context));
                    } else {
                        c2895a2.d("network.data.carrier.type", NetworkUtils.e(context));
                    }
                    c2895a2.d("request.id", fVar.d().a());
                    c2895a2.d("transaction.id", (String) c2588a.a());
                    c2895a2.d("request.cmd", "ASR");
                }
                c2895a = c2895a2;
            }
            C2841a.b("TrackManager", "handleInstruction0: " + iVar.a() + ", " + ((Object) c2588aD.a()));
            if (c2895a == null) {
                return;
            }
            String strA = iVar.a();
            strA.getClass();
            obj = fVar.f22227c;
            switch (strA) {
                case "System.TruncationNotification":
                    str = "v5.sdk.asr.recv.system.truncationnotification.in";
                    break;
                case "Nlp.FinishAnswer":
                    str = "v5.sdk.nlp.recv.finishanswer.in";
                    break;
                case "SpeechSynthesizer.Speak":
                    C2509r5 c2509r5 = (C2509r5) obj;
                    if (c2509r5 == null || !c2509r5.f22136a.b()) {
                        str = "v5.sdk.nlp.recv.speak.stream.in";
                        if (c2895a.b("v5.sdk.nlp.recv.speak.stream.in") != 0) {
                            return;
                        }
                    } else {
                        str = "v5.sdk.nlp.recv.speak.url.in";
                        if (c2895a.b("v5.sdk.nlp.recv.speak.url.in") != 0) {
                            return;
                        }
                    }
                    break;
                case "Dialog.Finish":
                    c2895a.e(System.currentTimeMillis(), "v5.sdk.dialog.finish.in");
                    if (c2588a == null || !c2588a.b()) {
                        return;
                    }
                    copyOnWriteArraySet.remove((String) c2588a.a());
                    Objects.toString(c2588aD.a());
                    return;
                case "SpeechSynthesizer.FinishSpeakStream":
                    str = "v5.sdk.tts.recv.synthesizer.finishspeakstream.in";
                    break;
                case "Nlp.StartAnswer":
                    str = "v5.sdk.nlp.recv.startanswer.in";
                    break;
                case "SpeechRecognizer.RecognizeResult":
                    ((C2366b5) obj).getClass();
                    throw null;
                default:
                    return;
            }
            c2895a.e(System.currentTimeMillis(), str);
        }
    }
}
