package P5;

import Z8.h;
import a9.C1169a;
import android.content.Context;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.android.camera.log.Log;
import com.android.camera.ui.V6EffectCropView;
import com.xiaomi.ai.android.utils.NetworkUtils;
import com.xiaomi.onetrack.util.ab;
import f9.C2366b5;
import f9.C2509r5;
import f9.D5;
import f9.U5;
import fc.C2588a;
import g9.C2639a;
import i9.AbstractC2763a;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import k9.C2841a;
import l9.C2895a;

/* JADX INFO: loaded from: classes2.dex */
public final class Y extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6860a;
    public Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(Looper looper) {
        super(looper);
        this.f6860a = 1;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        switch (this.f6860a) {
            case 2:
                long jCurrentTimeMillis = System.currentTimeMillis();
                V6EffectCropView v6EffectCropView = (V6EffectCropView) this.b;
                long j10 = jCurrentTimeMillis - v6EffectCropView.f16725W;
                int i10 = message.what;
                float interpolation = 1.0f;
                if (i10 == 1) {
                    if (j10 < 600) {
                        interpolation = v6EffectCropView.f16731d0.getInterpolation(j10 / v6EffectCropView.f16730c0);
                        sendEmptyMessageDelayed(1, 30L);
                    } else {
                        com.android.camera.ui.v0 v0Var = v6EffectCropView.f16742j0;
                        if (v0Var != null) {
                            v0Var.sendEmptyMessage(2);
                        }
                    }
                    v6EffectCropView.f16758u = v6EffectCropView.f16727a0 + ((int) (v6EffectCropView.f16732e0 * interpolation));
                    v6EffectCropView.g();
                    break;
                } else if (i10 == 2) {
                    if (j10 < 600) {
                        interpolation = v6EffectCropView.f16731d0.getInterpolation(j10 / v6EffectCropView.f16730c0);
                        sendEmptyMessageDelayed(2, 30L);
                    } else {
                        com.android.camera.ui.v0 v0Var2 = v6EffectCropView.f16742j0;
                        if (v0Var2 != null) {
                            v0Var2.sendEmptyMessage(2);
                        }
                    }
                    RectF rectF = v6EffectCropView.d;
                    float fCenterX = rectF.centerX();
                    float fCenterY = rectF.centerY();
                    int i11 = v6EffectCropView.f16728b0 + ((int) (v6EffectCropView.f16734f0 * interpolation));
                    v6EffectCropView.f16759w = i11;
                    float f10 = i11;
                    v6EffectCropView.b.set(fCenterX - f10, fCenterY - f10, fCenterX + f10, fCenterY + f10);
                    v6EffectCropView.g();
                    break;
                }
                break;
            default:
                super.dispatchMessage(message);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x054a A[PHI: r6
      0x054a: PHI (r6v7 l9.a) = (r6v6 l9.a), (r6v12 l9.a) binds: [B:195:0x0527, B:201:0x0546] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05b6 A[PHI: r2
      0x05b6: PHI (r2v60 java.lang.String) = 
      (r2v47 java.lang.String)
      (r2v48 java.lang.String)
      (r2v49 java.lang.String)
      (r2v52 java.lang.String)
      (r2v59 java.lang.String)
      (r2v61 java.lang.String)
     binds: [B:257:0x0615, B:256:0x0612, B:254:0x060f, B:251:0x0602, B:240:0x05be, B:238:0x05b4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        String str;
        StringBuilder sb2;
        char c6;
        C2588a<String> c2588aD;
        int size;
        C2588a<String> c2588aD2;
        byte b;
        String str2;
        D5 d52;
        Z8.h hVar;
        g9.d dVar;
        ConcurrentHashMap concurrentHashMap;
        h.a aVar;
        switch (this.f6860a) {
            case 0:
                int i10 = message.what;
                Z z4 = (Z) this.b;
                if (i10 == 1) {
                    Log.e("MiCamera2", "waiting af lock timeOut", new Object[0]);
                    z4.G2();
                    return;
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    Log.d("MiCamera2", A.O.b("handleMessage: MSG_WAITING_LOCAL_PARALLEL_SERVICE_READY updateDeferPreviewSession result = ", z4.s1(z4.f6868D.f6535n)), new Object[0]);
                    return;
                }
            case 1:
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 != 3) {
                        return;
                    }
                    Y8.d dVar2 = (Y8.d) ((Z8.e) this.b).a(Y8.d.class);
                    if (dVar2 == null) {
                        C2841a.d("DownloadHandler", "handleMessage:ErrorCapability not register");
                        return;
                    }
                    dVar2.a();
                    Z8.e eVar = (Z8.e) this.b;
                    eVar.getClass();
                    C2841a.b("EngineImpl", "restart");
                    eVar.f10512i.b();
                    eVar.f10511h.removeCallbacksAndMessages(null);
                    Z8.f fVar = eVar.d;
                    StringBuilder sb3 = new StringBuilder("release: recorded event count=");
                    ConcurrentHashMap concurrentHashMap2 = fVar.f10519a;
                    sb3.append(concurrentHashMap2.size());
                    C2841a.b("EventManager", sb3.toString());
                    concurrentHashMap2.clear();
                    fVar.b = null;
                    Z8.g gVar = eVar.f10508c;
                    synchronized (gVar) {
                        try {
                            C1169a c1169a = gVar.f10522c;
                            if (c1169a != null) {
                                c1169a.b();
                            }
                        } finally {
                        }
                        break;
                    }
                    Z8.h hVar2 = eVar.f10516m;
                    Iterator it = hVar2.e.values().iterator();
                    while (it.hasNext()) {
                        hVar2.a((h.a) it.next());
                    }
                    hVar2.e.clear();
                    synchronized (hVar2) {
                        try {
                            ScheduledFuture<?> scheduledFuture = hVar2.f10526g;
                            if (scheduledFuture != null) {
                                scheduledFuture.cancel(true);
                                hVar2.f10526g = null;
                            }
                        } finally {
                        }
                        break;
                    }
                    AbstractC2763a abstractC2763a = eVar.f10509f;
                    if (abstractC2763a != null) {
                        abstractC2763a.m();
                        eVar.e.B(true);
                        return;
                    }
                    return;
                }
                Z8.g gVar2 = ((Z8.e) this.b).f10508c;
                g9.f fVar2 = (g9.f) message.obj;
                gVar2.getClass();
                String strA = fVar2.d().b() ? fVar2.d().a() : "";
                if ("System.Exception".equals(((g9.i) fVar2.b).a()) || "System.Abort".equals(((g9.i) fVar2.b).a())) {
                    str = "InstructionManager";
                    sb2 = new StringBuilder("handleInstruction: ");
                    sb2.append(fVar2);
                } else {
                    str = "InstructionManager";
                    sb2 = new StringBuilder("handleInstruction:");
                    sb2.append(((g9.i) fVar2.b).a());
                    sb2.append(ab.b);
                    sb2.append(strA);
                }
                C2841a.b(str, sb2.toString());
                if (gVar2.b.b.a("connection.enable_instruction_ack", true) && (!gVar2.f10521a || !"SpeechRecognizer.StopCapture".equals(((g9.i) fVar2.b).a()))) {
                    if (fVar2.d().b()) {
                        String strA2 = fVar2.d().a();
                        if ("System.Ping".equals(((g9.i) fVar2.b).a())) {
                            d52 = new D5();
                            ((U5) fVar2.f22227c).getClass();
                        } else if ("General.Push".equals(((g9.i) fVar2.b).a()) || "Dialog.Finish".equals(((g9.i) fVar2.b).a())) {
                            d52 = new D5();
                            String str3 = ((g9.g) ((g9.i) fVar2.b)).f22225c;
                        } else {
                            d52 = null;
                        }
                        if (d52 != null) {
                            J6.t tVar = C2639a.f22223a;
                            g9.j jVar = (g9.j) D5.class.getAnnotation(g9.j.class);
                            if (jVar == null) {
                                throw new UnsupportedOperationException("Cannot find NamespaceName");
                            }
                            g9.e eVar2 = new g9.e(jVar.namespace(), jVar.name());
                            eVar2.f22224c = strA2;
                            g9.d dVar3 = new g9.d(eVar2, d52);
                            dVar3.d = null;
                            Z8.e eVar3 = gVar2.b;
                            C2841a.b("EngineImpl", "postEvent: event: " + ((g9.i) dVar3.b).a() + ab.b + dVar3.d());
                            if (eVar3.f10509f == null || eVar3.f10512i == null) {
                                c6 = 3;
                                C2841a.d("EngineImpl", "postEvent: already released or disconnected");
                                String strD = dVar3.d();
                                Y8.d dVar4 = (Y8.d) eVar3.a(Y8.d.class);
                                if (dVar4 != null) {
                                    dVar4.a();
                                }
                                C2841a.d("EngineImpl", "Error:" + strD + ":postEvent: already released or disconnected");
                            } else {
                                Z8.j jVar2 = eVar3.f10518o;
                                Z8.e eVar4 = jVar2.f10537c;
                                if (eVar4.b.a("track.enable", false)) {
                                    StringBuilder sb4 = new StringBuilder("trackEvent:");
                                    sb4.append(dVar3.d());
                                    sb4.append(ab.b);
                                    g9.i iVar = (g9.i) dVar3.b;
                                    sb4.append(iVar.a());
                                    C2841a.b("TrackManager", sb4.toString());
                                    eVar4.d.getClass();
                                    boolean zB = Z8.f.b(dVar3);
                                    ConcurrentHashMap concurrentHashMap3 = jVar2.f10538f;
                                    if (zB) {
                                        C2895a c2895a = (C2895a) concurrentHashMap3.get(dVar3.d());
                                        if (c2895a == null) {
                                            c2895a = new C2895a(jVar2.d);
                                            concurrentHashMap3.put(dVar3.d(), c2895a);
                                        }
                                        Context context = eVar4.f10515l;
                                        String strC = NetworkUtils.c(context);
                                        c2895a.d("network", strC);
                                        if ("WIFI".equals(strC)) {
                                            c2895a.c("network.wifi.signal.level", NetworkUtils.d(context));
                                        } else {
                                            c2895a.d("network.data.carrier.type", NetworkUtils.e(context));
                                        }
                                        c2895a.d("request.id", dVar3.d());
                                        if ("SpeechRecognizer.Recognize".equals(iVar.a())) {
                                            c2895a.d("request.cmd", "ASR");
                                            c2895a.e(System.currentTimeMillis(), "v5.sdk.asr.send.recognizer.recognize.in");
                                            jVar2.f10543k = 0L;
                                            jVar2.f10544l = false;
                                            jVar2.f10540h.clear();
                                            jVar2.f10541i.clear();
                                        } else if ("SpeechRecognizer.DuplexRecognizeStarted".equals(iVar.a())) {
                                            c2895a.d("request.cmd", "ASR");
                                            c2895a.e(System.currentTimeMillis(), "v5.sdk.asr.send.recognizer.recognize.in");
                                            jVar2.f10542j.add(dVar3.d());
                                        } else if ("Nlp.Request".equals(iVar.a())) {
                                            c2895a.d("request.cmd", "NLP");
                                            c2895a.e(System.currentTimeMillis(), "v5.sdk.nlp.request.in");
                                        } else if ("SpeechSynthesizer.Synthesize".equals(iVar.a())) {
                                            c2895a.d("request.cmd", "TTS");
                                        }
                                        Handler handler = jVar2.b;
                                        handler.sendMessageDelayed(handler.obtainMessage(3, dVar3.d()), eVar4.b.b("track.max_wait_time", 0) * 1000);
                                    } else if ("SpeechRecognizer.RecognizeStreamFinished".equals(iVar.a())) {
                                        C2895a c2895a2 = (C2895a) concurrentHashMap3.get(dVar3.d());
                                        if (c2895a2 != null) {
                                            c2895a2.e(System.currentTimeMillis(), "v5.sdk.asr.send.recognizer.recognizefinished.in");
                                        }
                                    } else {
                                        "General.ContextUpdate".equals(iVar.a());
                                    }
                                }
                                Z8.f fVar3 = eVar3.d;
                                if (!fVar3.f10520c.contains(((g9.i) dVar3.b).a())) {
                                    fVar3.f10519a.put(dVar3.d(), dVar3);
                                }
                                if (Z8.f.b(dVar3)) {
                                    fVar3.b = dVar3.d();
                                }
                                Z8.k kVar = eVar3.f10512i;
                                Message messageObtainMessage = kVar.obtainMessage(0, dVar3);
                                if (messageObtainMessage.what == 0) {
                                    hVar = kVar.f10545a.f10516m;
                                    dVar = (g9.d) messageObtainMessage.obj;
                                    hVar.c();
                                    concurrentHashMap = hVar.e;
                                    aVar = (h.a) concurrentHashMap.get(dVar.d());
                                    String strA3 = ((g9.i) dVar.b).a();
                                    strA3.getClass();
                                    switch (strA3) {
                                        case "Nlp.Request":
                                            aVar = new h.a(dVar);
                                            aVar.f10529c = false;
                                            concurrentHashMap.put(dVar.d(), aVar);
                                            hVar.b(aVar);
                                            break;
                                        case "SpeechRecognizer.Recognize":
                                        case "SpeechSynthesizer.Synthesize":
                                            aVar = new h.a(dVar);
                                            concurrentHashMap.put(dVar.d(), aVar);
                                            hVar.b(aVar);
                                            break;
                                        case "SpeechRecognizer.RecognizeStreamFinished":
                                            if (aVar == null) {
                                                C2841a.b("TimeoutManager", "record:dialogStatus is null, eventId=" + dVar.d());
                                                break;
                                            } else {
                                                hVar.a(aVar);
                                                aVar.e = 3;
                                                hVar.b(aVar);
                                                break;
                                            }
                                            break;
                                    }
                                }
                                AbstractC2763a abstractC2763a2 = kVar.f10545a.f10509f;
                                if (abstractC2763a2 == null) {
                                    C2841a.d("UploadHandler", "queue: engine has been released!");
                                } else if (abstractC2763a2.g() && NetworkUtils.a(kVar.f10545a.f10515l)) {
                                    synchronized (kVar) {
                                        try {
                                            if (!kVar.f10547f.isEmpty()) {
                                                kVar.c();
                                            }
                                        } finally {
                                        }
                                        break;
                                    }
                                    messageObtainMessage.sendToTarget();
                                } else {
                                    synchronized (kVar) {
                                        kVar.f10547f.add(messageObtainMessage);
                                    }
                                }
                                if (NetworkUtils.a(eVar3.f10515l)) {
                                    AbstractC2763a abstractC2763a3 = eVar3.f10509f;
                                    if (abstractC2763a3 != null && !abstractC2763a3.g()) {
                                        eVar3.d();
                                        eVar3.e.B(false);
                                    }
                                    c6 = 3;
                                } else {
                                    c6 = 3;
                                    if (!eVar3.f10512i.hasMessages(3)) {
                                        eVar3.b.b("connection.net_available_wait_time", 0);
                                        eVar3.f10512i.sendMessageDelayed(eVar3.f10512i.obtainMessage(3), r3.b("connection.net_available_wait_time", 0));
                                    }
                                }
                            }
                        }
                    } else {
                        C2841a.b("InstructionManager", "processACK dialog is null");
                    }
                    c6 = 3;
                    break;
                } else {
                    c6 = 3;
                }
                Z8.j jVar3 = gVar2.b.f10518o;
                if (jVar3.f10537c.b.a("track.enable", false) && (c2588aD2 = fVar2.d()) != null && c2588aD2.b()) {
                    ConcurrentHashMap concurrentHashMap4 = jVar3.f10538f;
                    C2895a c2895a3 = (C2895a) concurrentHashMap4.get(c2588aD2.a());
                    g9.i iVar2 = (g9.i) fVar2.b;
                    ((g9.g) iVar2).getClass();
                    C2588a<?> c2588a = C2588a.b;
                    iVar2.a();
                    Objects.toString(c2588aD2.a());
                    if (c2895a3 != null) {
                        String strA4 = iVar2.a();
                        strA4.getClass();
                        Object obj = fVar2.f22227c;
                        switch (strA4.hashCode()) {
                            case -788476173:
                                b = !strA4.equals("System.TruncationNotification") ? (byte) -1 : (byte) 0;
                                break;
                            case -529211283:
                                if (strA4.equals("Nlp.FinishAnswer")) {
                                    b = 1;
                                    break;
                                }
                                break;
                            case -349709590:
                                if (strA4.equals("SpeechSynthesizer.Speak")) {
                                    b = 2;
                                    break;
                                }
                                break;
                            case 274747385:
                                if (strA4.equals("Dialog.Finish")) {
                                    b = c6;
                                    break;
                                }
                                break;
                            case 978198135:
                                if (strA4.equals("SpeechSynthesizer.FinishSpeakStream")) {
                                    b = 4;
                                    break;
                                }
                                break;
                            case 986531076:
                                if (strA4.equals("Nlp.StartAnswer")) {
                                    b = 5;
                                    break;
                                }
                                break;
                            case 1327948931:
                                if (strA4.equals("SpeechRecognizer.RecognizeResult")) {
                                    b = 6;
                                    break;
                                }
                                break;
                        }
                        switch (b) {
                            case 0:
                                str2 = "v5.sdk.asr.recv.system.truncationnotification.out";
                                c2895a3.e(System.currentTimeMillis(), str2);
                                break;
                            case 1:
                                str2 = "v5.sdk.nlp.recv.finishanswer.out";
                                c2895a3.e(System.currentTimeMillis(), str2);
                                break;
                            case 2:
                                C2509r5 c2509r5 = (C2509r5) obj;
                                if (c2509r5 == null || !c2509r5.f22136a.b()) {
                                    str2 = "v5.sdk.nlp.recv.speak.stream.out";
                                    if (c2895a3.b("v5.sdk.nlp.recv.speak.stream.out") == 0) {
                                        c2895a3.e(System.currentTimeMillis(), str2);
                                    }
                                    break;
                                } else {
                                    str2 = "v5.sdk.nlp.recv.speak.url.out";
                                    if (c2895a3.b("v5.sdk.nlp.recv.speak.url.out") == 0) {
                                    }
                                }
                                break;
                            case 3:
                                c2895a3.e(System.currentTimeMillis(), "v5.sdk.dialog.finish.out");
                                if (c2588a != null && c2588a.b()) {
                                    c2895a3.d("request.id", c2588aD2.a());
                                    c2895a3.d("transaction.id", (String) c2588a.a());
                                    c2895a3.a();
                                }
                                break;
                            case 4:
                                str2 = "v5.sdk.tts.recv.synthesizer.finishspeakstream.out";
                                c2895a3.e(System.currentTimeMillis(), str2);
                                break;
                            case 5:
                                str2 = "v5.sdk.nlp.recv.startanswer.out";
                                c2895a3.e(System.currentTimeMillis(), str2);
                                break;
                            case 6:
                                ((C2366b5) obj).getClass();
                                throw null;
                        }
                    } else if (c2588a != null && c2588a.b()) {
                        c2895a3 = (C2895a) concurrentHashMap4.get((String) c2588a.a());
                        if (c2895a3 != null) {
                        }
                    }
                }
                if (!gVar2.b.d.a(fVar2)) {
                    C2841a.c("InstructionManager", "handleInstruction: discard " + ((g9.i) fVar2.b).a() + ab.b + strA);
                    return;
                }
                synchronized (gVar2) {
                    String strA5 = ((g9.i) fVar2.b).a();
                    strA5.getClass();
                    if (strA5.equals("Dialog.Finish")) {
                        Z8.e eVar5 = gVar2.b;
                        if (eVar5.b.b("connection.keep_alive_type", 0) == 2) {
                            Z8.k kVar2 = eVar5.f10512i;
                            synchronized (kVar2) {
                                size = kVar2.f10547f.size();
                                break;
                            }
                            if (size <= 0) {
                                C2841a.b("InstructionManager", "processFinish: stop Channel because of DO_NOT_KEEP_ALIVE");
                                AbstractC2763a abstractC2763a4 = eVar5.f10509f;
                                if (abstractC2763a4 != null) {
                                    abstractC2763a4.m();
                                }
                            }
                        }
                    }
                }
                if ("System.Heartbeat".equals(((g9.i) fVar2.b).a())) {
                    C2841a.b("InstructionManager", ((g9.i) fVar2.b).a() + ab.b + strA + " no need pass to client");
                    return;
                }
                Y8.e eVar6 = (Y8.e) gVar2.b.a(Y8.e.class);
                if (eVar6 == null || !eVar6.a()) {
                    C2841a.d("InstructionManager", "handleInstruction: failed to handle " + ((g9.i) fVar2.b).a() + ab.b + strA);
                    return;
                }
                Z8.j jVar4 = gVar2.b.f10518o;
                if (jVar4.f10537c.b.a("track.enable", false) && (c2588aD = fVar2.d()) != null && c2588aD.b()) {
                    C2895a c2895a4 = (C2895a) jVar4.f10538f.get(c2588aD.a());
                    g9.i iVar3 = (g9.i) fVar2.b;
                    iVar3.a();
                    Objects.toString(c2588aD.a());
                    if (c2895a4 == null) {
                        return;
                    }
                    String strA6 = iVar3.a();
                    strA6.getClass();
                    if (strA6.equals("SpeechRecognizer.RecognizeResult") && c2895a4.b("v5.sdk.asr.recv.first.partial.call") == 0) {
                        c2895a4.e(System.currentTimeMillis(), "v5.sdk.asr.recv.first.partial.call");
                        return;
                    }
                    return;
                }
                return;
            default:
                super.handleMessage(message);
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(Object obj, Looper looper, int i10) {
        super(looper);
        this.f6860a = i10;
        this.b = obj;
    }
}
