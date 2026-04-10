package Z8;

import A.M2;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.xiaomi.ai.android.codec.AudioEncoder;
import com.xiaomi.ai.android.utils.NetworkUtils;
import e9.InterfaceC2264a;
import f9.C2420h5;
import fc.C2588a;
import g9.C2639a;
import i9.AbstractC2763a;
import java.util.Iterator;
import java.util.LinkedList;
import k9.C2841a;
import l9.C2895a;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f10545a;
    public AudioEncoder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC2264a f10546c;
    public boolean d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinkedList<Message> f10547f;

    public final void a(byte[] bArr, boolean z4) {
        if (bArr == null && this.e.equals("BV32_FLOAT")) {
            return;
        }
        if (bArr == null && !z4) {
            C2841a.d("UploadHandler", "postEncodedData: data error");
            return;
        }
        if (bArr != null && bArr.length > 32768) {
            C2841a.d("UploadHandler", "postEncodedData: data oversize, " + bArr.length + ">32768");
            return;
        }
        AudioEncoder audioEncoder = this.b;
        int iA = audioEncoder.a(bArr, z4);
        byte[] bArr2 = audioEncoder.d;
        e eVar = this.f10545a;
        AbstractC2763a abstractC2763a = eVar.f10509f;
        if (abstractC2763a == null) {
            C2841a.d("UploadHandler", "postEncodedData: engine has been released!");
        } else {
            if (iA <= 0 || iA > bArr2.length) {
                return;
            }
            eVar.f10518o.a(eVar.d.b);
            abstractC2763a.h(iA, bArr2);
        }
    }

    public final void b() {
        synchronized (this) {
            try {
                if (!this.f10547f.isEmpty()) {
                    C2841a.b("UploadHandler", "release: cache queue size=" + this.f10547f.size());
                    this.f10547f.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        removeMessages(0);
        removeMessages(1);
        removeMessages(3);
    }

    public final void c() {
        Message messageElement;
        int i10;
        LinkedList<Message> linkedList = this.f10547f;
        if (linkedList.isEmpty()) {
            return;
        }
        C2841a.b("UploadHandler", "flushCacheQueue: queue size=" + linkedList.size());
        if (!linkedList.isEmpty() && ((i10 = (messageElement = linkedList.element()).what) == 1 || (i10 == 0 && ((g9.i) ((g9.d) messageElement.obj).b).a().equals("SpeechRecognizer.RecognizeStreamFinished")))) {
            while (true) {
                Message messagePeek = linkedList.peek();
                if (messagePeek == null) {
                    break;
                }
                int i11 = messagePeek.what;
                if (i11 == 1) {
                    linkedList.poll();
                } else if (i11 == 0) {
                    g9.d dVar = (g9.d) messagePeek.obj;
                    if (((g9.i) dVar.b).a().equals("SpeechRecognizer.RecognizeStreamFinished")) {
                        C2841a.b("UploadHandler", "removeUnfinishedAsr: remove " + dVar);
                        linkedList.poll();
                    }
                }
            }
        }
        Iterator<Message> it = linkedList.iterator();
        while (it.hasNext()) {
            it.next().sendToTarget();
        }
        linkedList.clear();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C2895a c2895a;
        String str;
        int i10 = message.what;
        e eVar = this.f10545a;
        AbstractC2763a abstractC2763a = eVar.f10509f;
        if (abstractC2763a == null) {
            C2841a.d("UploadHandler", "handleMessage: engine has been released!");
            return;
        }
        AudioEncoder audioEncoder = this.b;
        InterfaceC2264a interfaceC2264a = this.f10546c;
        if (i10 != 0) {
            if (i10 == 1) {
                Bundle data = message.getData();
                byte[] byteArray = data.getByteArray("data");
                boolean z4 = data.getBoolean("raw");
                if (audioEncoder != null && !z4) {
                    a(byteArray, data.getBoolean("eof"));
                } else {
                    if (byteArray == null) {
                        return;
                    }
                    eVar.f10518o.a(eVar.d.b);
                    abstractC2763a.i(byteArray);
                }
                if (interfaceC2264a == null || byteArray == null || !interfaceC2264a.a(byteArray)) {
                    return;
                }
                C2841a.b("UploadHandler", "detect vad, stop capture");
                C2420h5 c2420h5 = new C2420h5();
                String strB = C2639a.b();
                g9.j jVar = (g9.j) C2420h5.class.getAnnotation(g9.j.class);
                if (jVar == null) {
                    throw new UnsupportedOperationException("Cannot find NamespaceName");
                }
                g9.g gVar = new g9.g(jVar.namespace(), jVar.name());
                gVar.f22225c = strB;
                g9.f fVar = new g9.f(gVar, c2420h5);
                gVar.d = C2588a.c(eVar.d.b);
                eVar.f10518o.d(fVar);
                eVar.f10511h.obtainMessage(1, fVar).sendToTarget();
                interfaceC2264a.release();
                return;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    C2841a.d("UploadHandler", "handleMessage: unknown message:" + message.what);
                    return;
                }
                if (NetworkUtils.a(eVar.f10515l)) {
                    b bVar = eVar.e;
                    bVar.f10496a.b.b("connection.keep_alive_type", 0);
                    bVar.B(false);
                    return;
                }
                C2841a.d("UploadHandler", "UploadHandler time out : network not available , feed error");
                Y8.d dVar = (Y8.d) eVar.a(Y8.d.class);
                if (dVar != null) {
                    dVar.a();
                }
                C2841a.d("EngineImpl", "Error:" + ((String) null) + ":network not available");
                b();
                return;
            }
        }
        g9.d dVar2 = (g9.d) message.obj;
        if (this.d && "SpeechRecognizer.Recognize".equals(((g9.i) dVar2.b).a())) {
            interfaceC2264a.release();
            interfaceC2264a.init();
        }
        if (audioEncoder != null && this.e.equals("OPUS") && ("SpeechRecognizer.RecognizeStreamFinished".equals(((g9.i) dVar2.b).a()) || "SpeechWakeup.WakeupStreamFinished".equals(((g9.i) dVar2.b).a()))) {
            a(null, true);
        }
        j jVar2 = eVar.f10518o;
        jVar2.getClass();
        String strD = dVar2.d();
        boolean zB = M2.b(strD);
        g9.i iVar = (g9.i) dVar2.b;
        if (!zB && (c2895a = (C2895a) jVar2.f10538f.get(strD)) != null) {
            if ("SpeechRecognizer.Recognize".equals(iVar.a())) {
                str = "v5.sdk.asr.send.recognizer.recognize.out";
            } else if ("SpeechRecognizer.RecognizeStreamFinished".equals(iVar.a())) {
                str = "v5.sdk.asr.send.recognizer.recognizefinished.out";
            } else if ("General.ContextUpdate".equals(iVar.a())) {
                jVar2.f10544l = true;
            } else if ("Nlp.Request".equals(iVar.a())) {
                str = "v5.sdk.nlp.request.out";
            }
            c2895a.e(System.currentTimeMillis(), str);
        }
        if ("SpeechRecognizer.RecognizeStreamFinished".equals(iVar.a()) && ((Y8.c) eVar.a(Y8.c.class)) != null) {
            dVar2.d();
        }
        abstractC2763a.j(dVar2);
    }
}
