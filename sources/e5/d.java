package e5;

import A.N2;
import Be.j;
import android.app.Application;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.util.Pair;
import com.android.camera.log.Log;
import com.android.camera.module.RunnableC1564x;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f21585a;
    public final Application b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AudioManager f21586c;
    public final C2255b d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2254a f21587f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0294d f21589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f21590i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f21591j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f21592k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b f21593l;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            d dVar = d.this;
            if (dVar.f21590i.isEmpty() || dVar.f21589h == null) {
                dVar.c();
            } else {
                dVar.f21585a.postDelayed(this, dVar.e);
            }
        }
    }

    public class b extends UtteranceProgressListener {
        public b() {
        }

        public final void a(String str, BiConsumer<c, Pair<String, Integer>> biConsumer) {
            d.this.f21585a.post(new j(1, this, str, biConsumer));
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public final void onDone(String str) {
            Log.d("TTSHelper", N2.g("TTS onDone: ", str), new Object[0]);
            a(str, new h());
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public final void onError(String str) {
            Log.d("TTSHelper", N2.g("TTS onError: ", str), new Object[0]);
            a(str, new e());
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public final void onStart(String str) {
            Log.d("TTSHelper", N2.g("TTS onStart: ", str), new Object[0]);
            a(str, new f());
        }

        @Override // android.speech.tts.UtteranceProgressListener
        public final void onStop(String str, boolean z4) {
            Log.d("TTSHelper", N2.g("TTS onStop: ", str), new Object[0]);
            a(str, new g());
        }
    }

    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CameraMainViewModel.a f21596a;
        public boolean b = false;

        public c(CameraMainViewModel.a aVar) {
            this.f21596a = aVar;
        }

        public final void a(Pair<String, Integer> pair, boolean z4) {
            CameraMainViewModel.a aVar = this.f21596a;
            d dVar = d.this;
            dVar.a(aVar, z4);
            dVar.f21590i.remove(pair.first);
        }
    }

    /* JADX INFO: renamed from: e5.d$d, reason: collision with other inner class name */
    public static class C0294d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<CharSequence> f21598a;
        public final CameraMainViewModel.a b;

        public C0294d(List list, CameraMainViewModel.a aVar) {
            this.f21598a = list;
            this.b = aVar;
        }
    }

    public d(Application application) {
        C2254a c2254a = new C2254a();
        this.f21585a = new Handler(Looper.getMainLooper());
        this.d = new C2255b();
        this.f21590i = new HashMap();
        this.f21592k = new a();
        this.f21593l = new b();
        this.b = application;
        this.f21586c = (AudioManager) application.getSystemService("audio");
        this.f21587f = c2254a;
        this.e = 60000L;
        this.f21588g = -2;
    }

    public final void a(CameraMainViewModel.a aVar, boolean z4) {
        this.f21586c.abandonAudioFocus(this.d);
        this.f21585a.post(new RunnableC1564x(aVar, z4));
    }

    public final void b(List list, CameraMainViewModel.a aVar, Bundle bundle) {
        if (this.f21588g == -1) {
            Log.e("TTSHelper", "TTS setup failed!", new Object[0]);
            a(aVar, true);
            return;
        }
        C2254a c2254a = this.f21587f;
        TextToSpeech textToSpeech = c2254a.f21583a;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
        this.f21591j = Integer.toString(aVar.hashCode());
        int size = list.size() - 1;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CharSequence charSequence = (CharSequence) it.next();
            String str = String.format(Locale.ENGLISH, "%s%c%d", this.f21591j, ';', Integer.valueOf(size));
            Log.d("TTSHelper", String.format("Queueing tts: '%s' [%s]", charSequence, str), new Object[0]);
            if (c2254a.f21583a.speak(charSequence, 1, bundle, str) != 0) {
                TextToSpeech textToSpeech2 = c2254a.f21583a;
                if (textToSpeech2 != null) {
                    textToSpeech2.stop();
                }
                this.f21591j = null;
                Log.e("TTSHelper", "Queuing text failed!", new Object[0]);
                a(aVar, true);
                return;
            }
            size--;
        }
        this.f21590i.put(this.f21591j, new c(aVar));
    }

    public final void c() {
        C2254a c2254a = this.f21587f;
        if (c2254a.f21583a != null) {
            Log.d("TTSHelper", "Shutting down TTS Engine", new Object[0]);
            TextToSpeech textToSpeech = c2254a.f21583a;
            if (textToSpeech != null) {
                textToSpeech.stop();
            }
            c2254a.f21583a.shutdown();
            c2254a.f21583a = null;
            this.f21588g = -2;
        }
    }
}
